/* ══════════════════════════════════════════════════════════════════
   Custard — music player
   • Search: YouTube results via native bridge `searchMusic` (no API key),
     played through the official YouTube IFrame player hidden off-screen.
   • Local library: device audio via native bridge `getAudioLibrary` and a
     loopback HTTP stream (Range requests) so seeking works.
   ══════════════════════════════════════════════════════════════════ */
(function () {
  'use strict';

  var B = window.Custard || null;
  var audio = new Audio();
  audio.preload = 'auto';
  audio.crossOrigin = 'anonymous';

  /* ───────────── ambient visualizer feed (same contract as Luna's choco-visualizer) ───────────── */
  var audioCtx = null, audioSource = null, analyser = null, freqBuf = null;
  var ytBuf = new Uint8Array(256);
  var ytScaledBuf = new Uint8Array(256);
  var ytSmooth = new Float32Array(256);
  var scaledBuf = new Uint8Array(256);
  window.__chocoAudioState = { playing: false, volume: 0.85, time: 0, analysed: false };
  window.__chocoSpectrum = null;
  function ensureAnalyser() {
    if (analyser) return;
    try {
      var AC = window.AudioContext || window.webkitAudioContext;
      if (!AC) return;
      audioCtx = new AC();
      audioSource = audioCtx.createMediaElementSource(audio);
      analyser = audioCtx.createAnalyser();
      analyser.fftSize = 512;
      analyser.smoothingTimeConstant = 0.88;
      analyser.minDecibels = -88;
      analyser.maxDecibels = -18;
      audioSource.connect(analyser);
      analyser.connect(audioCtx.destination);
      freqBuf = new Uint8Array(analyser.frequencyBinCount);
    } catch (e) { analyser = null; }
  }
  function fillYtSpectrum(t) {
    // The YouTube player is a cross-origin iframe, so its samples cannot be
    // analysed. Synthesize a music-shaped FFT from the playback clock instead:
    // a beat envelope on the low bins plus wandering mid/high energy.
    var beat = Math.pow(Math.max(0, Math.sin(t * 3.35 + 0.4 * Math.sin(t * 0.71))), 2.4);
    var beat2 = Math.pow(Math.max(0, Math.sin(t * 3.35 + 2.2)), 4);
    var swing = 0.5 + 0.5 * Math.sin(t * 0.83);
    for (var b = 0; b < 256; b++) {
      var target = 0;
      if (b >= 1 && b <= 150) {
        var lo = Math.exp(-b / 26);
        var mid = Math.exp(-Math.pow((b - 42 - 18 * swing) / 34, 2));
        var hi = Math.exp(-b / 78) * (0.35 + 0.35 * Math.sin(t * 5.1 + b * 0.37));
        var wob = 0.55 + 0.45 * Math.sin(t * 7.3 + b * 0.19 + 2 * Math.sin(t * 1.7));
        target = (lo * (0.42 + 0.58 * beat) + mid * (0.3 + 0.25 * beat2) * wob + hi * (0.25 + 0.3 * beat)) * 235;
        if (target < 0) target = 0; else if (target > 255) target = 255;
      }
      // Smooth rise/fall so the graph glides like real analysis instead of stepping.
      ytSmooth[b] += (target - ytSmooth[b]) * (target > ytSmooth[b] ? 0.45 : 0.16);
      ytBuf[b] = ytSmooth[b] | 0;
    }
  }
  setInterval(function () {
    var cur = M.current;
    var isEmbed = isEmbedTrack(cur);
    var audioPlaying = !isEmbed && !audio.paused && !audio.ended && !audio.error;
    var embedPlaying = isEmbed && M.playing && yt.playing;
    var playingNow = embedPlaying || audioPlaying;
    var vol = isEmbed ? getVolume() / 100 : audio.volume;
    var t = isEmbed ? (yt.cur || 0) : (audio.currentTime || 0);
    if (!isEmbed && analyser && freqBuf) {
      if (audioCtx && audioCtx.state === 'suspended' && audioPlaying) { try { audioCtx.resume(); } catch (e) {} }
      try { analyser.getByteFrequencyData(freqBuf); } catch (e) {}
      if (audioPlaying) {
        var g = M.vis;
        if (g === 1) { window.__chocoSpectrum = freqBuf; }
        else {
          for (var sb = 0; sb < freqBuf.length; sb++) {
            var sv = freqBuf[sb] * g;
            scaledBuf[sb] = sv > 255 ? 255 : sv | 0;
          }
          window.__chocoSpectrum = scaledBuf;
        }
      } else window.__chocoSpectrum = null;
    } else if (isEmbed) {
      if (embedPlaying) {
        fillYtSpectrum(t);
        if (M.vis !== 1) {
          for (var yb = 0; yb < ytBuf.length; yb++) {
            var yv = ytBuf[yb] * M.vis;
            ytScaledBuf[yb] = yv > 255 ? 255 : yv | 0;
          }
          window.__chocoSpectrum = ytScaledBuf;
        } else window.__chocoSpectrum = ytBuf;
      }
      else window.__chocoSpectrum = null;
    } else {
      window.__chocoSpectrum = null;
    }
    window.__chocoAudioState = {
      playing: playingNow,
      volume: vol,
      time: t,
      duration: isEmbed ? (yt.duration || 0) : (isFinite(audio.duration) ? audio.duration : 0),
      analysed: !isEmbed ? !!analyser : false,
      hasTrack: !!cur,
      trackId: cur ? (cur.yt ? cur.id : '') : '',
      title: cur ? cur.title : '',
      artist: cur ? (cur.artist || '') : ''
    };
  }, 50);

  var M = {
    lib: [],            // local tracks
    rows: [],           // what the library panel is showing right now
    query: '',          // active YouTube search text ('' = local library)
    ytResults: [],
    ytLoading: false,
    ytError: '',
    filter: '',         // local filter text
    tab: 'search',
    queue: [],
    qIndex: -1,
    current: null,
    playing: false,
    shuffle: false,
    repeat: 0,
    favs: [],
    known: {},
    playlists: {},
    activePlaylist: '',
    loaded: false,
    permAsked: false,
    vis: 1
  };

  var yt = { frame: null, host: null, ready: false, loading: false, playing: false, duration: 0, cur: 0, pendingId: '', pendingPlay: false, base: '', token: 0 };
  function ylog() {
    try { console.log.apply(console, ['music'].concat(Array.prototype.slice.call(arguments))); } catch (e) {}
  }

  function $(id) { return document.getElementById(id); }
  function esc(s) {
    return String(s == null ? '' : s).replace(/[&<>"']/g, function (c) {
      return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c];
    });
  }
  function fmt(ms) {
    if (!ms || ms < 0) return '0:00';
    var s = Math.floor(ms / 1000);
    return Math.floor(s / 60) + ':' + ('0' + (s % 60)).slice(-2);
  }
  function bridge(method) {
    if (!B || typeof B[method] !== 'function') return null;
    try { return B[method].apply(B, Array.prototype.slice.call(arguments, 1)); }
    catch (e) { console.warn('music bridge ' + method, e); return null; }
  }
  function bridgeJson(method) {
    var raw = bridge.apply(null, arguments);
    if (raw == null) return null;
    if (typeof raw === 'object') return raw;
    try { return JSON.parse(raw); } catch (e) { return null; }
  }
  function notice(msg) {
    var n = $('mNotice');
    if (!n) return;
    n.textContent = msg || '';
    n.classList.toggle('show', !!msg);
    if (msg) {
      clearTimeout(notice._t);
      notice._t = setTimeout(function () { n.classList.remove('show'); }, 4600);
    }
  }
  function trackKey(t) { return !t ? '' : (t.yt ? 'yt:' + t.id : t.path); }
  // YouTube tracks play through <audio> via the loopback stream proxy when possible
  // (real WebAudio analyser spectrum, seeking); the embed iframe is the fallback.
  function isEmbedTrack(t) { return !!(t && t.yt && !t.stream); }
  function remember(t) {
    if (!t) return;
    var k = trackKey(t);
    if (!k) return;
    M.known[k] = t;
    var keys = Object.keys(M.known);
    if (keys.length > 600) { delete M.known[keys[0]]; }
  }
  function storeKnown() { try { localStorage.setItem('goingpara_music_known', JSON.stringify(M.known)); } catch (e) {} }
  function saveFavs() { try { localStorage.setItem('goingpara_music_favs', JSON.stringify(M.favs)); } catch (e) {} }
  function savePlaylists() { try { localStorage.setItem('goingpara_music_playlists', JSON.stringify(M.playlists)); } catch (e) {} }

  function loadLocal() {
    try {
      var k = JSON.parse(localStorage.getItem('goingpara_music_known') || '{}');
      if (k && typeof k === 'object') M.known = k;
    } catch (e) { M.known = {}; }
    try {
      var f = JSON.parse(localStorage.getItem('goingpara_music_favs') || '[]');
      if (Array.isArray(f)) M.favs = f.filter(function (x) { return typeof x === 'string'; });
    } catch (e) { M.favs = []; }
    try {
      var p = JSON.parse(localStorage.getItem('goingpara_music_playlists') || '{}');
      if (p && typeof p === 'object') M.playlists = p;
    } catch (e) { M.playlists = {}; }
    try {
      var v = localStorage.getItem('goingpara_music_volume');
      if (v != null) setVolume(parseInt(v, 10) || 85, false);
    } catch (e) {}
  }

  /* ───────────── visualizer intensity ───────────── */
  function syncTuningUi() {
    var vi = $('mVis');
    if (vi) vi.value = Math.round(M.vis * 100);
    if ($('mVisVal')) $('mVisVal').textContent = Math.round(M.vis * 100) + '%';
  }
  function loadTuning() {
    try {
      var vi = parseFloat(localStorage.getItem('goingpara_music_vis'));
      if (isFinite(vi) && vi >= 0 && vi <= 2) M.vis = vi;
    } catch (e) {}
    syncTuningUi();
  }
  function saveTuning() {
    try { localStorage.setItem('goingpara_music_vis', String(M.vis)); } catch (e) {}
  }

  /* ───────────── volume ───────────── */
  function setVolume(v, persist) {
    v = Math.max(0, Math.min(100, v));
    audio.volume = v / 100;
    ytPost({ cmd: 'volume', v: v });
    var vol = $('mVolume'), lbl = $('mVolLabel');
    if (vol) vol.value = v;
    if (lbl) lbl.textContent = v + '%';
    if (persist !== false) { try { localStorage.setItem('goingpara_music_volume', String(v)); } catch (e) {} }
  }
  function getVolume() {
    var vol = $('mVolume');
    return vol ? (parseInt(vol.value, 10) || 0) : 85;
  }
  function syncVolumeUi() {
    var vol = $('mVolume'), lbl = $('mVolLabel');
    var v = Math.round(audio.volume * 100);
    if (vol) vol.value = v;
    if (lbl) lbl.textContent = v + '%';
  }

  /* ───────────── local library ───────────── */
  function onShow() {
    loadLocal();
    loadTuning();
    syncVolumeUi();
    if (!M.loaded) loadLibrary();
    renderAll();
  }

  function loadLibrary() {
    var perm = bridgeJson('getAudioPermission');
    if (perm && perm.granted === false) {
      M.lib = [];
      M.loaded = true;
      if (!M.permAsked) { M.permAsked = true; bridge('requestAudioPermission'); }
      renderAll();
      return;
    }
    var res = bridgeJson('getAudioLibrary');
    if (!res || !res.ok) {
      M.libError = (res && res.msg) || 'Could not read the local music library.';
      M.lib = [];
    } else {
      M.libError = '';
      M.lib = (res.list || []).map(function (t) { t.yt = false; remember(t); return t; });
    }
    M.loaded = true;
    renderAll();
  }

  function filteredLocal() {
    var q = (M.filter || '').trim().toLowerCase();
    if (!q) return M.lib;
    return M.lib.filter(function (t) {
      return (t.title || '').toLowerCase().indexOf(q) >= 0
        || (t.artist || '').toLowerCase().indexOf(q) >= 0
        || (t.album || '').toLowerCase().indexOf(q) >= 0;
    });
  }

  /* ───────────── rows ───────────── */
  function trackRowHtml(t, idx, active) {
    var fav = M.favs.indexOf(trackKey(t)) >= 0;
    var thumb;
    if (t.yt) {
      thumb = t.thumb
        ? '<img class="music-thumb" loading="lazy" src="' + esc(t.thumb) + '" alt="" onerror="this.style.visibility=\'hidden\'">'
        : '<span class="music-thumb music-thumb-letter">' + esc((t.title || '?').trim().charAt(0).toUpperCase() || '?') + '</span>';
    } else {
      thumb = '<span class="music-thumb music-thumb-letter">' + esc((t.title || '?').trim().charAt(0).toUpperCase() || '?') + '</span>';
    }
    var meta = t.artist || 'YouTube';
    if (t.yt && t.views) meta += ' · ' + t.views;
    return '<div class="music-item music-track' + (active ? ' active' : '') + '" role="listitem" data-track-idx="' + idx + '">' +
      thumb +
      '<span class="music-item-info">' +
        '<span class="music-item-title">' + esc(t.title) + '</span>' +
        '<span class="music-item-meta">' + esc(meta) + '</span>' +
      '</span>' +
      (fav ? '<span class="music-item-fav">♥</span>' : '') +
      '<span class="music-item-dur">' + fmt(t.duration) + '</span>' +
    '</div>';
  }

  function renderLibrary() {
    var list = $('mMusicList');
    if (!list) return;
    var count = $('mListCount');
    var head = list.parentNode ? list.parentNode.querySelector('.music-list-head span') : null;
    var activeKey = M.current ? trackKey(M.current) : '';
    var html = '';

    if (M.query) {
      if (head) head.textContent = 'YouTube · "' + M.query + '"';
      if (count) count.textContent = M.ytLoading ? 'searching…' : (M.ytResults.length + ' results');
      if (M.ytLoading) {
        list.innerHTML = '<div class="music-empty">Searching YouTube for "' + esc(M.query) + '"…</div>';
        return;
      }
      if (M.ytError) {
        list.innerHTML = '<div class="music-empty">' + esc(M.ytError) + '<br><br><button class="btn btn-glass btn-sm" id="mRetrySearch">TRY AGAIN</button></div>';
        var rb = $('mRetrySearch');
        if (rb) rb.addEventListener('click', function () { runSearch(M.query); });
        return;
      }
      if (M.ytResults.length === 0) {
        list.innerHTML = '<div class="music-empty">No results for "' + esc(M.query) + '".</div>';
        return;
      }
      M.rows = M.ytResults.slice();
      M.rows.forEach(function (t, i) { html += trackRowHtml(t, i, trackKey(t) === activeKey); });
      list.innerHTML = html;
      return;
    }

    if (head) head.textContent = 'Library';
    if (!M.loaded) { list.innerHTML = '<div class="music-empty">Loading local music library…</div>'; return; }
    if (M.libError) {
      list.innerHTML = '<div class="music-empty">' + esc(M.libError) + '<br><br><button class="btn btn-glass btn-sm" id="mReloadBtn">RESCAN LIBRARY</button></div>';
      var rb2 = $('mReloadBtn');
      if (rb2) rb2.addEventListener('click', function () { M.loaded = false; loadLibrary(); });
      return;
    }
    var rows = filteredLocal();
    M.rows = rows.slice();
    if (count) count.textContent = rows.length + ' / ' + M.lib.length;
    if (M.lib.length === 0) {
      list.innerHTML = '<div class="music-empty">No local audio files yet.<br>Search YouTube above, or tap <b>+ ADD MUSIC</b> to copy files into the headset.<br><br>' +
        '<button class="btn btn-glass btn-sm" id="mReloadBtn">RESCAN LIBRARY</button></div>';
      var rb3 = $('mReloadBtn');
      if (rb3) rb3.addEventListener('click', function () { M.loaded = false; loadLibrary(); });
      return;
    }
    if (rows.length === 0) {
      list.innerHTML = '<div class="music-empty">No local tracks match "' + esc(M.filter) + '".</div>';
      return;
    }
    rows.forEach(function (t, i) { html += trackRowHtml(t, i, trackKey(t) === activeKey); });
    list.innerHTML = html;
  }

  function renderFavorites() {
    var list = $('mFavList');
    var fc = $('mFavCount');
    if (fc) fc.textContent = M.favs.length;
    if (!list) return;
    var items = M.favs.map(function (k) { return M.known[k]; }).filter(Boolean);
    var cnt = $('mFavListCount');
    if (cnt) cnt.textContent = items.length + ' tracks';
    if (items.length === 0) {
      list.innerHTML = '<div class="music-empty">No favorites yet — tap Favorite on a playing track.</div>';
      return;
    }
    M.favRows = items;
    var activeKey = M.current ? trackKey(M.current) : '';
    list.innerHTML = items.map(function (t, i) { return trackRowHtml(t, i, trackKey(t) === activeKey); }).join('');
  }

  function renderPlaylists() {
    var chips = $('mPlaylistChips');
    if (!chips) return;
    var names = Object.keys(M.playlists);
    if (names.length === 0) {
      chips.innerHTML = '<span class="music-empty" style="padding:6px 4px">No playlists yet.</span>';
    } else {
      chips.innerHTML = names.map(function (n) {
        return '<button type="button" class="music-chip' + (n === M.activePlaylist ? ' active' : '') + '" data-playlist="' + esc(n) + '">' + esc(n) +
          ' <span class="music-lib-count">' + (M.playlists[n] || []).length + '</span></button>';
      }).join('');
    }
    if (M.activePlaylist && !M.playlists[M.activePlaylist]) M.activePlaylist = '';
    if (!M.activePlaylist && names.length > 0) M.activePlaylist = names[0];
    var title = $('mPlaylistTitle'), count = $('mPlaylistCount'), tracksEl = $('mPlaylistTracks');
    if (!title || !tracksEl) return;
    if (!M.activePlaylist) {
      title.textContent = 'Pick a playlist';
      if (count) count.textContent = '';
      tracksEl.innerHTML = '<div class="music-empty">Create a playlist, then add the playing track from the player.</div>';
      return;
    }
    var paths = M.playlists[M.activePlaylist] || [];
    title.textContent = M.activePlaylist;
    if (count) count.textContent = paths.length + ' tracks';
    var items = paths.map(function (p) { return M.known[p]; }).filter(Boolean);
    M.playlistRows = items;
    if (items.length === 0) {
      tracksEl.innerHTML = '<div class="music-empty">Empty playlist — play a track and tap "Add to playlist".</div>';
      return;
    }
    var activeKey = M.current ? trackKey(M.current) : '';
    tracksEl.innerHTML = items.map(function (t, i) { return trackRowHtml(t, i, trackKey(t) === activeKey); }).join('');
  }

  function renderQueuePanel() {
    var el = $('mLyricsScroll');
    if (!el) return;
    if (!M.queue.length || M.qIndex < 0) {
      el.innerHTML = '<div class="lyrics-empty"><svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M9 18V5l12-2v13"/><circle cx="6" cy="18" r="3"/><circle cx="18" cy="16" r="3"/></svg><span>Play a track and the rest of the list<br>lines up here in play order.</span></div>';
      if ($('mLyricsStatus')) $('mLyricsStatus').textContent = '';
      if ($('mLyricsBadge')) $('mLyricsBadge').textContent = 'Queue';
      return;
    }
    var upcoming = [];
    for (var i = M.qIndex + 1; i < Math.min(M.queue.length, M.qIndex + 40); i++) upcoming.push({ t: M.queue[i], i: i });
    if (upcoming.length === 0 && M.queue.length > 1) upcoming.push({ t: M.queue[0], i: 0 });
    if ($('mLyricsBadge')) $('mLyricsBadge').textContent = (M.qIndex + 1) + ' / ' + M.queue.length;
    if ($('mLyricsStatus')) $('mLyricsStatus').textContent = M.shuffle ? 'Shuffle on' : 'List order';
    el.innerHTML = upcoming.map(function (u) {
      return '<div class="music-item music-track" data-queue-idx="' + u.i + '">' +
        '<span class="music-thumb music-thumb-letter">' + esc((u.t.title || '?').trim().charAt(0).toUpperCase() || '?') + '</span>' +
        '<span class="music-item-info"><span class="music-item-title">' + esc(u.t.title) + '</span>' +
        '<span class="music-item-meta">' + esc(u.t.artist || 'YouTube') + '</span></span>' +
        '<span class="music-item-dur">' + fmt(u.t.duration) + '</span></div>';
    }).join('');
  }

  function renderNow() {
    var t = M.current;
    if ($('mNowTitle')) $('mNowTitle').textContent = t ? t.title : 'Pick a track to play';
    if ($('mNowArtist')) $('mNowArtist').textContent = t ? (t.artist || 'YouTube') : 'Custard Music';
    if ($('mNowSource')) $('mNowSource').textContent = t
      ? (t.yt ? 'Streaming from YouTube' : (t.album || 'Local file'))
      : (M.query ? 'Pick a YouTube result to play.' : 'Search YouTube above, or play a local file — nothing is uploaded.');
    if ($('mDur')) $('mDur').textContent = fmt(t ? t.duration : 0);
    if ($('mSourceLabel')) $('mSourceLabel').textContent = M.lib.length ? 'Local library · ' + M.lib.length + ' tracks' : 'YouTube + local';
    var cover = $('mCover');
    if (cover) {
      var thumb = t && t.yt ? (t.thumb || '') : '';
      if (thumb) { cover.src = thumb; cover.style.visibility = 'visible'; }
      else { cover.removeAttribute('src'); cover.style.visibility = 'hidden'; }
    }
    var fav = t && M.favs.indexOf(trackKey(t)) >= 0;
    if ($('mFavLabel')) $('mFavLabel').textContent = fav ? 'Favorited' : 'Favorite';
    if ($('mFavBtn')) $('mFavBtn').classList.toggle('active', !!fav);
    if ($('mPlayIcon')) $('mPlayIcon').innerHTML = M.playing ? '<path d="M6 5h4v14H6zM14 5h4v14h-4z"/>' : '<path d="M8 5v14l11-7z"/>';
    if ($('mPlay')) $('mPlay').setAttribute('aria-label', M.playing ? 'Pause' : 'Play');
    if ($('mShuffle')) $('mShuffle').classList.toggle('active', M.shuffle);
    if ($('mRepeat')) {
      $('mRepeat').classList.toggle('active', M.repeat > 0);
      $('mRepeat').title = M.repeat === 0 ? 'Repeat off' : (M.repeat === 1 ? 'Repeat all' : 'Repeat one');
    }
  }

  function renderAll() {
    renderLibrary();
    renderFavorites();
    renderPlaylists();
    renderQueuePanel();
    renderNow();
  }

  /* ───────────── search (YouTube via native bridge) ───────────── */
  function clearSearch() {
    M.query = '';
    M.ytResults = [];
    M.ytLoading = false;
    M.ytError = '';
    renderLibrary();
  }
  function runSearch(q) {
    q = String(q || '').trim();
    if (!q) { clearSearch(); return; }
    M.query = q;
    M.ytResults = [];
    M.ytLoading = true;
    M.ytError = '';
    renderLibrary();
    setTimeout(function () {
      var res = bridgeJson('searchMusic', q);
      if (M.query !== q) return; // a newer search replaced this one
      M.ytLoading = false;
      if (!res || !res.ok) {
        M.ytError = (res && res.msg) || 'YouTube search failed. Check this device\'s internet connection.';
        renderLibrary();
        notice(M.ytError);
        return;
      }
      M.ytResults = (res.list || []).map(function (r) {
        var t = { yt: true, id: r.id, title: r.title || r.id, artist: r.artist || 'YouTube', duration: r.duration || 0, thumb: r.thumb || '', views: r.views || '' };
        remember(t);
        return t;
      });
      storeKnown();
      renderLibrary();
    }, 40);
  }

  /* ───────────── YouTube player (loopback page + hidden iframe) ───────────── */
  function ytPost(obj) {
    if (!yt.frame || !yt.frame.contentWindow) return;
    obj.src = 'gp-yt-parent';
    try { yt.frame.contentWindow.postMessage(obj, '*'); } catch (e) {}
  }
  function ensureYtAnchor() {
    if (yt.frame) return yt.frame;
    var host = document.createElement('div');
    host.id = 'ytPlayerHost';
    host.className = 'music-yt-anchor';
    var root = document.querySelector('.view-music .music-root') || document.body;
    root.appendChild(host);
    var ifr = document.createElement('iframe');
    ifr.id = 'ytFrame';
    ifr.setAttribute('allow', 'autoplay; encrypted-media');
    ifr.setAttribute('frameborder', '0');
    ifr.setAttribute('tabindex', '-1');
    ifr.setAttribute('aria-hidden', 'true');
    host.appendChild(ifr);
    yt.host = host;
    yt.frame = ifr;
    return ifr;
  }
  function ytBase() {
    if (!yt.base) {
      var b = bridge('getYtPlayerUrl');
      if (b) yt.base = String(b);
    }
    return yt.base;
  }
  function ytLoad(id) {
    var base = ytBase();
    if (!base) { notice('YouTube player unavailable.'); return; }
    ylog('yt load', id, base);
    var ifr = ensureYtAnchor();
    yt.ready = false;
    yt.playing = false;
    yt.duration = 0;
    yt.cur = 0;
    yt.pendingId = id;
    yt.token++;
    ifr.src = base + '?v=' + encodeURIComponent(id) + '&t=' + yt.token;
    if (M.playing) ytPost({ cmd: 'play', id: id });
  }
  function ytHandleMessage(data) {
    if (!data || data.src !== 'gp-yt') return;
    if (data.type !== 'time') ylog('yt msg', data.type, data.state != null ? data.state : (data.code != null ? data.code : ''));
    if (data.type === 'ready') {
      yt.ready = true;
      if (isEmbedTrack(M.current)) {
        if (data.duration && isFinite(data.duration)) yt.duration = data.duration;
        ytPost({ cmd: 'volume', v: getVolume() });
        ytPost({ cmd: 'play', id: M.current.id });
      }
    } else if (data.type === 'state') {
      var st = data.state;
      if (data.duration && isFinite(data.duration) && data.duration > 0) yt.duration = data.duration;
      if (st === 1) { M.playing = true; yt.playing = true; renderNow(); }
      else if (st === 2 || st === -1 || st === 3 || st === 5) { if (st === -1 || st === 3 || st === 5) { /* buffering / cued */ } else { M.playing = false; yt.playing = false; renderNow(); } }
      else if (st === 0) {
        yt.playing = false;
        if (M.repeat === 2) { ytPost({ cmd: 'seek', t: 0 }); ytPost({ cmd: 'play' }); return; }
        if (M.repeat === 0 && M.qIndex >= M.queue.length - 1) { M.playing = false; renderNow(); return; }
        nextTrack();
      }
    } else if (data.type === 'time') {
      yt.cur = data.cur || 0;
      yt.duration = data.dur || yt.duration;
      if (isEmbedTrack(M.current)) {
        if ($('mDur')) $('mDur').textContent = fmt((yt.duration || 0) * 1000);
        if ($('mCur')) $('mCur').textContent = fmt((yt.cur || 0) * 1000);
        var pct = yt.duration > 0 ? Math.max(0, Math.min(100, (yt.cur / yt.duration) * 100)) : 0;
        if ($('mProgressFill')) $('mProgressFill').style.width = pct + '%';
        if ($('mProgress')) $('mProgress').setAttribute('aria-valuenow', Math.round(pct));
      }
    } else if (data.type === 'error') {
      M.playing = false;
      yt.playing = false;
      renderNow();
      notice('YouTube could not play this track (error ' + data.code + '). Try another result.');
    }
  }
  function playYoutube(t) {
    audio.pause();
    M.current = t;
    M.playing = true;
    remember(t);
    renderAll();
    if (t.stream && t.streamUrl) {
      // Already resolved during this session — restart the stream immediately.
      ensureAnalyser();
      if (audioCtx && audioCtx.state === 'suspended') { try { audioCtx.resume(); } catch (e) {} }
      audio.src = t.streamUrl;
      audio.volume = getVolume() / 100;
      audio.load();
      var p0 = audio.play();
      if (p0 && p0.catch) p0.catch(function () { fallbackEmbed(t); });
      renderAll();
      return;
    }
    // Resolve direct stream shortly after painting the loading state.
    setTimeout(function () {
      if (M.current !== t) return;
      var res = bridgeJson('getYtAudio', t.id);
      if (M.current !== t) return;
      if (res && res.ok && res.url) {
        t.stream = true;
        t.streamUrl = res.url;
        if (res.duration && (!t.duration || t.duration <= 0)) t.duration = res.duration;
        ylog('stream ready', t.id, res.mime || '');
        ensureAnalyser();
        if (audioCtx && audioCtx.state === 'suspended') { try { audioCtx.resume(); } catch (e) {} }
        audio.src = t.streamUrl;
        audio.volume = getVolume() / 100;
        audio.load();
        var p = audio.play();
        if (p && p.catch) p.catch(function () { fallbackEmbed(t); });
        renderAll();
        return;
      }
      ylog('stream failed, embed', t.id, res && res.msg);
      fallbackEmbed(t);
    }, 20);
  }
  function fallbackEmbed(t) {
    if (M.current !== t) return;
    if (t._embFallback) return;
    t._embFallback = true;
    t.stream = false;
    t.streamUrl = '';
    ytLoad(t.id);
  }
  function pauseYoutube() {
    ytPost({ cmd: 'pause' });
    yt.playing = false;
    if (isEmbedTrack(M.current)) { M.playing = false; renderNow(); }
  }
  function resumeYoutube() {
    if (yt.ready && isEmbedTrack(M.current)) { ytPost({ cmd: 'volume', v: getVolume() }); ytPost({ cmd: 'play' }); yt.playing = true; M.playing = true; renderNow(); }
    else if (M.current && isEmbedTrack(M.current)) { ytLoad(M.current.id); M.playing = true; renderNow(); }
  }

  /* ───────────── local playback ───────────── */
  function playLocal(t) {
    pauseYoutube();
    ensureAnalyser();
    if (audioCtx && audioCtx.state === 'suspended') { try { audioCtx.resume(); } catch (e) {} }
    M.current = t;
    audio.src = t.url || ('file://' + encodeURI(t.path));
    audio.volume = getVolume() / 100;
    audio.load();
    var p = audio.play();
    if (p && p.then) {
      p.catch(function (e) {
        M.playing = false;
        renderNow();
        notice('Couldn\'t play this file (' + (e && e.name ? e.name : 'error') + ') — unsupported codec or file moved.');
      });
    }
    notice('');
    renderAll();
  }

  /* ───────────── queue & transport ───────────── */
  function playFromQueue(idx) {
    if (idx < 0 || idx >= M.queue.length) return;
    M.qIndex = idx;
    var t = M.queue[idx];
    remember(t);
    if (t.yt) playYoutube(t); else playLocal(t);
  }
  function shuffleCopy(arr) {
    var a = arr.slice();
    for (var i = a.length - 1; i > 0; i--) {
      var j = Math.floor(Math.random() * (i + 1));
      var tmp = a[i]; a[i] = a[j]; a[j] = tmp;
    }
    return a;
  }
  function playTrack(t) {
    if (!t) return;
    var src = M.rows && M.rows.length ? M.rows.slice() : [];
    if (src.indexOf(t) < 0) src = [t].concat(src);
    if (M.shuffle) src = shuffleCopy(src);
    var idx = src.indexOf(t);
    if (idx < 0) { src.unshift(t); idx = 0; }
    M.queue = src;
    playFromQueue(idx);
  }
  function togglePlay() {
    if (!M.current) {
      var rows = M.rows && M.rows.length ? M.rows : filteredLocal();
      if (rows.length === 0) { notice(M.query ? 'No results to play.' : 'Search YouTube or add local music, then press play.'); return; }
      playTrack(rows[0]);
      return;
    }
    if (isEmbedTrack(M.current)) {
      if (M.playing) pauseYoutube(); else resumeYoutube();
      return;
    }
    if (M.current._embFallback) { playYoutube(M.current); return; }
    if (audio.paused) {
      ensureAnalyser();
      if (audioCtx && audioCtx.state === 'suspended') { try { audioCtx.resume(); } catch (e) {} }
      var p = audio.play();
      if (p && p.catch) p.catch(function () { if (M.current && M.current.yt) fallbackEmbed(M.current); else notice('Playback failed for this file.'); });
    } else audio.pause();
  }
  function nextTrack() {
    if (M.queue.length === 0) return;
    if (M.shuffle) { playFromQueue(Math.floor(Math.random() * M.queue.length)); return; }
    playFromQueue((M.qIndex + 1) % M.queue.length);
  }
  function prevTrack() {
    if (M.queue.length === 0) return;
    if (M.current && isEmbedTrack(M.current)) {
      if (yt.ready && yt.cur > 4) { ytPost({ cmd: 'seek', t: 0 }); return; }
    } else if (audio.currentTime > 4) { audio.currentTime = 0; return; }
    playFromQueue((M.qIndex - 1 + M.queue.length) % M.queue.length);
  }

  audio.addEventListener('play', function () { M.playing = true; renderNow(); });
  audio.addEventListener('pause', function () { if (isEmbedTrack(M.current)) return; M.playing = false; renderNow(); });
  audio.addEventListener('ended', function () {
    if (isEmbedTrack(M.current)) return;
    if (M.repeat === 2) { audio.currentTime = 0; audio.play(); return; }
    if (M.repeat === 0 && M.qIndex >= M.queue.length - 1) { M.playing = false; renderNow(); return; }
    nextTrack();
  });
  audio.addEventListener('error', function () {
    if (!M.current || isEmbedTrack(M.current)) return;
    if (M.current.yt) {
      // Stream URL rejected/expired — hand this track to the YouTube embed player.
      ylog('audio error on yt stream, embed fallback', M.current.id);
      M.current.stream = false;
      M.current.streamUrl = '';
      fallbackEmbed(M.current);
      return;
    }
    M.playing = false;
    renderNow();
    notice('Playback error: codec unsupported or file unavailable.');
  });
  audio.addEventListener('loadedmetadata', function () {
    if (M.current && !isEmbedTrack(M.current) && isFinite(audio.duration) && audio.duration > 0) {
      if ($('mDur')) $('mDur').textContent = fmt(audio.duration * 1000);
    }
  });
  audio.addEventListener('timeupdate', function () {
    if (isEmbedTrack(M.current)) return;
    var d = isFinite(audio.duration) ? audio.duration : (M.current ? M.current.duration / 1000 : 0);
    var cur = audio.currentTime || 0;
    if ($('mCur')) $('mCur').textContent = fmt(cur * 1000);
    var pct = d > 0 ? Math.max(0, Math.min(100, (cur / d) * 100)) : 0;
    if ($('mProgressFill')) $('mProgressFill').style.width = pct + '%';
    if ($('mProgress')) $('mProgress').setAttribute('aria-valuenow', Math.round(pct));
  });

  /* ───────────── favorites & playlists ───────────── */
  function toggleFav() {
    if (!M.current) { notice('Play a track first.'); return; }
    var k = trackKey(M.current), i = M.favs.indexOf(k);
    if (i >= 0) { M.favs.splice(i, 1); notice('Removed from favorites.'); }
    else { M.favs.push(k); remember(M.current); storeKnown(); notice('Added to favorites.'); }
    saveFavs();
    renderFavorites();
    renderLibrary();
    renderNow();
  }
  function addCurrentToPlaylist(name) {
    if (!M.current) { notice('Play a track first.'); return; }
    name = String(name || '').trim();
    if (!name) { notice('Enter a playlist name.'); return; }
    if (!M.playlists[name]) M.playlists[name] = [];
    var k = trackKey(M.current);
    remember(M.current);
    storeKnown();
    if (M.playlists[name].indexOf(k) < 0) M.playlists[name].push(k);
    M.activePlaylist = name;
    savePlaylists();
    renderPlaylists();
    notice('Added to "' + name + '".');
  }
  function openPlaylistModal() {
    if (!M.current) { notice('Play a track first.'); return; }
    var modal = $('mPlaylistModal');
    if (!modal) return;
    $('mPlaylistModalTrack').textContent = M.current.title + ' — ' + (M.current.artist || 'YouTube');
    var names = Object.keys(M.playlists);
    $('mPlaylistModalList').innerHTML = names.length === 0
      ? '<div class="music-empty" style="padding:10px">No playlists yet — create one below.</div>'
      : names.map(function (n) {
          return '<button type="button" class="music-item music-track" data-modal-pl="' + esc(n) + '"><span class="music-item-info"><span class="music-item-title">' + esc(n) + '</span><span class="music-item-meta">' + (M.playlists[n] || []).length + ' tracks</span></span></button>';
        }).join('');
    $('mPlaylistModalName').value = '';
    modal.hidden = false;
    modal.classList.add('show');
  }
  function closePlaylistModal() {
    var modal = $('mPlaylistModal');
    if (modal) { modal.hidden = true; modal.classList.remove('show'); }
  }

  /* ───────────── tabs + wiring ───────────── */
  function setTab(tab) {
    M.tab = tab;
    Array.prototype.forEach.call(document.querySelectorAll('#mLibTabs .music-lib-tab'), function (b) {
      b.classList.toggle('active', b.getAttribute('data-lib') === tab);
    });
    if ($('mLibSearch')) $('mLibSearch').hidden = tab !== 'search';
    if ($('mLibFavorites')) $('mLibFavorites').hidden = tab !== 'favorites';
    if ($('mLibPlaylists')) $('mLibPlaylists').hidden = tab !== 'playlists';
  }

  function wire() {
    window.addEventListener('message', function (ev) { ytHandleMessage(ev.data); });
    var search = $('mSearchInput');
    if (search) {
      var deb = null;
      search.addEventListener('input', function () {
        if (!search.value.trim() && M.query) { clearSearch(); }
        if (M.query) return; // YouTube search runs on submit, not per keystroke
        M.filter = search.value || '';
        clearTimeout(deb);
        deb = setTimeout(renderLibrary, 120);
      });
      search.addEventListener('keydown', function (e) {
        if (e.key === 'Enter') { e.preventDefault(); runSearch(search.value); }
      });
    }
    var go = $('mSearchGo');
    if (go) go.addEventListener('click', function () { runSearch(search ? search.value : ''); });
    var addBtn = $('mAddBtn');
    if (addBtn) addBtn.addEventListener('click', function () { bridge('importAudio'); });
    var refreshBtn = $('mRefreshBtn');
    if (refreshBtn) refreshBtn.addEventListener('click', function () {
      M.loaded = false;
      loadLibrary();
      if (M.query) runSearch(M.query);
      notice('Rescanning device audio…');
    });
    var chips = $('mChips');
    if (chips) chips.addEventListener('click', function (e) {
      var c = e.target.closest ? e.target.closest('.music-chip') : null;
      if (!c) return;
      var q = c.getAttribute('data-q') || '';
      if (search) search.value = q;
      if (q) runSearch(q);
      else { clearSearch(); M.filter = ''; renderLibrary(); }
    });
    var tabs = $('mLibTabs');
    if (tabs) tabs.addEventListener('click', function (e) {
      var b = e.target.closest ? e.target.closest('.music-lib-tab') : null;
      if (b) setTab(b.getAttribute('data-lib'));
    });
    var list = $('mMusicList');
    if (list) list.addEventListener('click', function (e) {
      var row = e.target.closest ? e.target.closest('.music-track') : null;
      if (!row) return;
      var idx = parseInt(row.getAttribute('data-track-idx'), 10);
      if (idx >= 0 && M.rows[idx]) playTrack(M.rows[idx]);
    });
    var fav = $('mFavList');
    if (fav) fav.addEventListener('click', function (e) {
      var row = e.target.closest ? e.target.closest('.music-track') : null;
      if (!row) return;
      var idx = parseInt(row.getAttribute('data-track-idx'), 10);
      if (M.favRows && M.favRows[idx]) {
        M.rows = M.favRows.slice();
        playTrack(M.favRows[idx]);
      }
    });
    var plChips = $('mPlaylistChips');
    if (plChips) plChips.addEventListener('click', function (e) {
      var c = e.target.closest ? e.target.closest('[data-playlist]') : null;
      if (!c) return;
      M.activePlaylist = c.getAttribute('data-playlist');
      renderPlaylists();
    });
    var plCreate = $('mPlaylistCreate');
    if (plCreate) plCreate.addEventListener('click', function () {
      var inp = $('mPlaylistName');
      var n = (inp.value || '').trim();
      if (!n) { notice('Enter a playlist name.'); return; }
      if (!M.playlists[n]) M.playlists[n] = [];
      M.activePlaylist = n;
      inp.value = '';
      savePlaylists();
      renderPlaylists();
      notice('Playlist "' + n + '" created.');
    });
    var plTracks = $('mPlaylistTracks');
    if (plTracks) plTracks.addEventListener('click', function (e) {
      var row = e.target.closest ? e.target.closest('.music-track') : null;
      if (!row || !M.playlistRows) return;
      var idx = parseInt(row.getAttribute('data-track-idx'), 10);
      if (!M.playlistRows[idx]) return;
      M.queue = M.playlistRows.slice();
      M.qIndex = idx;
      playFromQueue(idx);
    });
    var queueEl = $('mLyricsScroll');
    if (queueEl) queueEl.addEventListener('click', function (e) {
      var row = e.target.closest ? e.target.closest('[data-queue-idx]') : null;
      if (!row) return;
      var idx = parseInt(row.getAttribute('data-queue-idx'), 10);
      if (!isNaN(idx)) playFromQueue(idx);
    });

    var on = function (id, ev, fn) { var el = $(id); if (el) el.addEventListener(ev, fn); };
    on('mPlay', 'click', togglePlay);
    on('mNext', 'click', nextTrack);
    on('mPrev', 'click', prevTrack);
    on('mShuffle', 'click', function () { M.shuffle = !M.shuffle; renderNow(); notice(M.shuffle ? 'Shuffle on' : 'Shuffle off'); });
    on('mRepeat', 'click', function () {
      M.repeat = (M.repeat + 1) % 3;
      renderNow();
      notice(M.repeat === 0 ? 'Repeat off' : (M.repeat === 1 ? 'Repeat all' : 'Repeat one'));
    });
    on('mFavBtn', 'click', toggleFav);
    on('mAddPlaylistBtn', 'click', openPlaylistModal);
    on('mPlaylistModalClose', 'click', closePlaylistModal);
    on('mPlaylistModalCreate', 'click', function () {
      var n = ($('mPlaylistModalName').value || '').trim();
      if (!n) { notice('Enter a playlist name.'); return; }
      addCurrentToPlaylist(n);
      closePlaylistModal();
    });
    var modalList = $('mPlaylistModalList');
    if (modalList) modalList.addEventListener('click', function (e) {
      var b = e.target.closest ? e.target.closest('[data-modal-pl]') : null;
      if (!b) return;
      addCurrentToPlaylist(b.getAttribute('data-modal-pl'));
      closePlaylistModal();
    });
    var modal = $('mPlaylistModal');
    if (modal) modal.addEventListener('click', function (e) { if (e.target === modal) closePlaylistModal(); });

    var visEl = $('mVis');
    if (visEl) visEl.addEventListener('input', function () {
      M.vis = Math.max(0, Math.min(2, (parseInt(visEl.value, 10) || 100) / 100));
      syncTuningUi(); saveTuning();
    });
    var vol = $('mVolume');
    if (vol) vol.addEventListener('input', function () { setVolume(parseInt(vol.value, 10) || 0, true); });
    var prog = $('mProgress');
    if (prog) prog.addEventListener('click', function (e) {
      if (!M.current) return;
      var r = prog.getBoundingClientRect();
      var ratio = Math.max(0, Math.min(1, (e.clientX - r.left) / r.width));
      if (isEmbedTrack(M.current)) {
        if (yt.ready && yt.duration > 0) ytPost({ cmd: 'seek', t: ratio * yt.duration });
        return;
      }
      if (!isFinite(audio.duration) || audio.duration <= 0) return;
      try { audio.currentTime = ratio * audio.duration; } catch (err) {}
    });
  }

  window.GoingparaMusic = {
    onShow: onShow,
    onAudioPerm: function (payload) {
      var granted = payload && payload.granted;
      if (granted) { M.loaded = false; M.permAsked = false; loadLibrary(); }
      else { notice('Audio permission denied — allow it in system settings to list local music.'); }
    },
    onAudioImported: function (payload) {
      if (payload && payload.cancelled) return;
      M.loaded = false;
      loadLibrary();
      if (payload && payload.msg) notice(payload.msg);
    }
  };
  window.CustardMusic = window.GoingparaMusic;

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', function () { wire(); syncVolumeUi(); });
  else { wire(); syncVolumeUi(); }
})();
