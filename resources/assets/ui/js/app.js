/* ══════════════════════════════════════════════════════════════════
   Custard (konata.app) — front-end controller
   Talks to the native side through window.Custard (JavascriptInterface).
   ══════════════════════════════════════════════════════════════════ */
(function () {
  'use strict';

  var B = window.Custard || null;
  var DISCORD_URL = 'https://discord.gg/WAEUHwFyha';
  var CHANGELOG = [
    {
      ver: '0.3.0', tag: 'LATEST', title: 'Luna-style interface, SukiSU manager built in',
      items: [
        'New black-caramel glass UI with the liquid capsule dock, hero custard and text glow.',
        'First-run setup pairs the headset, then drops you straight into the root menu.',
        'Superuser grants (user + system apps, live search), modules (ZIP install, enable, disable, uninstall, undo) and SukiSU kernel switches are all inside Custard.',
        'Free-resize panel restored; fixed 560x480 window lock removed.',
        'Theme presets, changelog, Discord link (discord.gg/WAEUHwFyha) and developer-settings shortcut.'
      ]
    },
    {
      ver: '0.2.0', tag: '', title: 'Custard (konata.app) rename & auto-root pipeline',
      items: [
        'Package renamed to konata.app; legacy t1ramisu.app and the separate SukiSU Nova app removed.',
        'Auto-root on boot re-runs the SukiSU chain and authorizes the Custard manager entry.',
        'Wireless ADB keep-alive persists adb_wifi_enabled, adb_enabled and the Custard ADB key across reboots.'
      ]
    },
    {
      ver: '0.1.0', tag: '', title: 'Root chain verified on Quest 2',
      items: [
        'End-to-end SukiSU root flow with progress, live log and root-on-boot toggle.'
      ]
    }
  ];

  var THEMES = {
    cocoa:   { name: 'Milk Yellow', sub: 'Default',  accent: '#f4c36a', second: '#c98a4b', bg0: '#0c0806', bg1: '#160d09', bg2: '#1a100c', panel: '28, 18, 12', panel2: '44, 28, 17' },
    cherry:  { name: 'Cherry',      sub: 'Preset',   accent: '#ff7fa8', second: '#e0447a', bg0: '#0b0508', bg1: '#12070c', bg2: '#1f0d16', panel: '30, 14, 22', panel2: '46, 20, 34' },
    mint:    { name: 'Mint',        sub: 'Preset',   accent: '#5eead4', second: '#2bb8a6', bg0: '#040b0a', bg1: '#05100e', bg2: '#0c1d1a', panel: '12, 30, 27', panel2: '20, 44, 39' },
    sky:     { name: 'Sky',         sub: 'Preset',   accent: '#7cc4ff', second: '#3d8df5', bg0: '#050a11', bg1: '#060c15', bg2: '#0e1828', panel: '14, 24, 40', panel2: '22, 38, 62' },
    matcha:  { name: 'Matcha',      sub: 'Preset',   accent: '#b8e06a', second: '#7da93c', bg0: '#070b04', bg1: '#0a0f06', bg2: '#151d0e', panel: '22, 31, 15', panel2: '34, 46, 23' },
    crimson: { name: 'Crimson',     sub: 'Preset',   accent: '#ff8a6b', second: '#e5533d', bg0: '#0c0504', bg1: '#110706', bg2: '#1e0e0b', panel: '32, 16, 13', panel2: '48, 24, 19' },
    mono:    { name: 'Mono',        sub: 'Preset',   accent: '#e8e8ec', second: '#a1a1aa', bg0: '#08080a', bg1: '#09090b', bg2: '#131317', panel: '22, 22, 26', panel2: '34, 34, 40' }
  };

  var S = {
    state: null,
    view: 'home',
    onboarded: false,
    apps: [],
    appsLoaded: false,
    appsLoading: false,
    appFilter: '',
    tab: 'superuser',
    modules: [],
    modulesLoaded: false,
    kernel: null,
    kernelSwitches: [],
    theme: 'cocoa',
    glow: true,
    helloIndex: 0,
    helloSeen: false,
    onboardStage: 'hello',
    pairStartedAt: 0,
    rootStartedAt: 0,
    lastRootLog: '',
    lastRootState: '',
    lastPairing: false
  };

  function $(id) { return document.getElementById(id); }
  function qsa(sel, root) { return Array.prototype.slice.call((root || document).querySelectorAll(sel)); }
  function esc(s) {
    return String(s == null ? '' : s).replace(/[&<>"']/g, function (c) {
      return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c];
    });
  }
  function hexToRgb(h) {
    h = String(h || '').replace('#', '');
    if (h.length === 3) h = h[0] + h[0] + h[1] + h[1] + h[2] + h[2];
    return [parseInt(h.slice(0, 2), 16) || 0, parseInt(h.slice(2, 4), 16) || 0, parseInt(h.slice(4, 6), 16) || 0];
  }

  /* ───────────── bridge helpers ───────────── */
  function native(method) {
    if (!B || typeof B[method] !== 'function') return null;
    try { return B[method].apply(B, Array.prototype.slice.call(arguments, 1)); }
    catch (e) { console.warn('bridge ' + method + ' failed', e); return null; }
  }
  function nativeJson(method) {
    var raw = native.apply(null, arguments);
    if (raw == null) return null;
    try { return JSON.parse(raw); } catch (e) { return null; }
  }
  function getState() {
    var st = nativeJson('getState');
    if (st) S.state = st;
    return S.state || {};
  }

  /* ───────────── toast ───────────── */
  function toast(msg, kind) {
    var wrap = $('toasts');
    if (!wrap) return;
    var t = document.createElement('div');
    t.className = 'toast ' + (kind || '');
    t.innerHTML = '<span class="t-ico"></span><span>' + esc(msg) + '</span>';
    wrap.appendChild(t);
    setTimeout(function () { t.classList.add('out'); }, 2600);
    setTimeout(function () { if (t.parentNode) t.parentNode.removeChild(t); }, 3000);
    while (wrap.children.length > 4) wrap.removeChild(wrap.firstChild);
  }

  /* tap ripple on every button */
  document.addEventListener('pointerdown', function (ev) {
    var btn = ev.target && ev.target.closest ? ev.target.closest('.btn, .dock-item, .tab, .theme-tile, .chip') : null;
    if (!btn) return;
    var r = btn.getBoundingClientRect();
    var size = Math.max(r.width, r.height);
    var rp = document.createElement('span');
    rp.className = 'ripple';
    rp.style.width = rp.style.height = size + 'px';
    rp.style.left = (ev.clientX - r.left - size / 2) + 'px';
    rp.style.top = (ev.clientY - r.top - size / 2) + 'px';
    if (getComputedStyle(btn).position === 'static') btn.style.position = 'relative';
    btn.appendChild(rp);
    setTimeout(function () { if (rp.parentNode) rp.parentNode.removeChild(rp); }, 680);
  }, true);

  /* ───────────── modal ───────────── */
  function openModal(title, html) {
    closeModal();
    var root = $('modalRoot');
    var back = document.createElement('div');
    back.className = 'modal-backdrop';
    back.id = 'modalBackdrop';
    back.innerHTML =
      '<div class="modal glass" role="dialog" aria-modal="true">' +
        '<div class="modal-head"><div class="modal-title">' + esc(title) + '</div>' +
        '<button class="modal-x" id="modalX" aria-label="Close">✕</button></div>' +
        '<div class="modal-body">' + html + '</div>' +
      '</div>';
    root.appendChild(back);
    back.addEventListener('click', function (ev) { if (ev.target === back) closeModal(); });
    $('modalX').addEventListener('click', closeModal);
  }
  function closeModal() {
    var m = $('modalBackdrop');
    if (m && m.parentNode) m.parentNode.removeChild(m);
  }
  function changelogHtml() {
    var h = '';
    CHANGELOG.forEach(function (en) {
      h += '<div class="cl-entry"><div class="cl-ver">v' + esc(en.ver) +
        (en.tag ? ' <span class="cl-tag">' + esc(en.tag) + '</span>' : '') + '</div>' +
        '<div class="cl-title">' + esc(en.title) + '</div><ul class="cl-list">';
      en.items.forEach(function (it) { h += '<li>' + esc(it) + '</li>'; });
      h += '</ul></div>';
    });
    return h;
  }
  function openChangelog() { openModal('Changelog', changelogHtml()); }
  function confirmDialog(title, text, okLabel, onOk) {
    openModal(title,
      '<div style="font-size:13.5px;line-height:1.6;color:rgba(255,255,255,.72);margin-bottom:18px">' + esc(text) + '</div>' +
      '<div class="btn-row" style="justify-content:flex-end;margin-top:0">' +
        '<button class="btn btn-glass btn-sm" id="dlgCancel">CANCEL</button>' +
        '<button class="btn btn-primary btn-sm" id="dlgOk">' + esc(okLabel) + '</button>' +
      '</div>');
    $('dlgCancel').addEventListener('click', closeModal);
    $('dlgOk').addEventListener('click', function () { closeModal(); onOk(); });
  }

  /* ───────────── theme ───────────── */
  function loadPrefs() {
    try {
      var th = localStorage.getItem('custard_theme');
      if (th && THEMES[th]) S.theme = th;
      var gl = localStorage.getItem('custard_glow');
      if (gl === '0') S.glow = false;
      if (gl === '1') S.glow = true;
    } catch (e) {}
  }
  function applyTheme() {
    var t = THEMES[S.theme] || THEMES.cocoa;
    var r = document.documentElement.style;
    var a = hexToRgb(t.accent), b = hexToRgb(t.second);
    r.setProperty('--accent', t.accent);
    r.setProperty('--accent-rgb', a.join(', '));
    r.setProperty('--accent-2', t.second);
    r.setProperty('--second-rgb', b.join(', '));
    r.setProperty('--gold', t.accent);
    r.setProperty('--gold-pale', mixHex(t.accent, '#ffffff', .62));
    r.setProperty('--gold-rgb', a.join(', '));
    r.setProperty('--caramel', t.second);
    r.setProperty('--caramel-rgb', b.join(', '));
    r.setProperty('--bg-0', t.bg0);
    r.setProperty('--bg-1', t.bg1);
    r.setProperty('--bg-2', t.bg2);
    r.setProperty('--glow-strength', S.glow ? '1' : '0.15');
    try { localStorage.setItem('custard_theme', S.theme); localStorage.setItem('custard_glow', S.glow ? '1' : '0'); } catch (e) {}
    qsa('.theme-tile').forEach(function (el) { el.classList.toggle('active', el.getAttribute('data-theme') === S.theme); });
    var sw = $('swGlow');
    if (sw) { sw.classList.toggle('on', S.glow); sw.setAttribute('aria-checked', S.glow ? 'true' : 'false'); }
  }
  function mixHex(h1, h2, t) {
    var a = hexToRgb(h1), b = hexToRgb(h2);
    function p(n) { n = Math.max(0, Math.min(255, Math.round(n))); return ('0' + n.toString(16)).slice(-2); }
    return '#' + p(a[0] + (b[0] - a[0]) * t) + p(a[1] + (b[1] - a[1]) * t) + p(a[2] + (b[2] - a[2]) * t);
  }
  function buildThemes() {
    var grid = $('themeGrid');
    grid.innerHTML = '';
    Object.keys(THEMES).forEach(function (key) {
      var t = THEMES[key];
      var b = document.createElement('button');
      b.className = 'theme-tile' + (key === S.theme ? ' active' : '');
      b.setAttribute('data-theme', key);
      b.innerHTML = '<span class="theme-swatch" style="background:linear-gradient(135deg,' + t.accent + ' 0%,' + t.second + ' 55%,' + t.bg2 + ' 56%,' + t.bg0 + ' 100%)"></span>' +
        '<span><span class="theme-name">' + esc(t.name) + '</span><br><span class="theme-sub">' + esc(t.sub) + '</span></span>';
      b.addEventListener('click', function () {
        S.theme = key; applyTheme();
        toast(t.name + ' theme applied');
      });
      grid.appendChild(b);
    });
  }

  /* ══════════════════════════ ONBOARDING ══════════════════════════ */
  var HELLO_WORDS = ['Hello', 'Welcome to Custard', 'Hello'];
  var helloAutoTimer = null;
  var helloWordTimer = null;

  function resetOnboarding() {
    if (helloAutoTimer) { clearTimeout(helloAutoTimer); helloAutoTimer = null; }
    if (helloWordTimer) { clearInterval(helloWordTimer); helloWordTimer = null; }
    $('onbHello').classList.remove('leaving', 'show');
    $('onbSetup').classList.remove('show');
    $('onbDone').classList.remove('show');
    $('onbProgress').classList.remove('indeterminate');
    $('onbProgress').style.width = '0%';
    $('onbReconnectBtn').classList.remove('hidden');
    S.onboardStage = 'hello';
  }

  function showOnboarding(force) {
    resetOnboarding();
    $('onboarding').classList.remove('hidden', 'leaving');
    var st = getState();
    // prefill
    $('onbHost').value = st.pairHost || '';
    $('onbCode').value = '';
    $('setupHost').value = st.pairHost || '';
    $('setupCode').value = '';
    // hello stage
    S.helloIndex = 0;
    $('onbHelloText').textContent = HELLO_WORDS[0];
    setTimeout(function () { $('onbHello').classList.add('show'); }, 60);
    helloWordTimer = setInterval(function () {
      if (S.onboardStage !== 'hello') return;
      S.helloIndex = (S.helloIndex + 1) % (HELLO_WORDS.length - 1);
      var txt = $('onbHelloText');
      txt.style.opacity = '0'; txt.style.transform = 'translateY(-10px)';
      setTimeout(function () {
        if (S.onboardStage !== 'hello') return;
        txt.textContent = HELLO_WORDS[S.helloIndex];
        txt.style.opacity = '1'; txt.style.transform = 'none';
      }, 220);
    }, 1050);
    helloAutoTimer = setTimeout(function () {
      if (S.onboardStage === 'hello') switchToSetup();
    }, S.onboarded ? 3000 : 3200);
  }

  function switchToSetup() {
    if (helloAutoTimer) { clearTimeout(helloAutoTimer); helloAutoTimer = null; }
    if (helloWordTimer) { clearInterval(helloWordTimer); helloWordTimer = null; }
    if (S.onboarded) {
      // Splash only on later launches — reveal the main app immediately after Hello.
      S.onboardStage = 'done';
      enterCustard();
      return;
    }
    S.onboardStage = 'setup';
    var hello = $('onbHello');
    hello.classList.add('leaving');
    setTimeout(function () {
      hello.classList.remove('show');
      if (S.onboardStage !== 'setup') return;
      var st = getState();
      if (st.adbConnected) { switchToDone(); return; }
      $('onbSetup').classList.add('show');
      applyOnbState(st);
    }, 320);
  }

  function switchToDone() {
    S.onboardStage = 'done';
    $('onbSetup').classList.remove('show');
    $('onbHello').classList.remove('show');
    var st = getState();
    $('onbDoneSub').textContent = 'konata.app · ' + (st.adbSerial ? 'ADB ' + st.adbSerial : 'ADB online');
    $('onbDone').classList.add('show');
    setTimeout(function () {
      if (S.onboardStage === 'done') enterCustard();
    }, 2600);
  }

  function enterCustard() {
    if (S.onboardStage === 'done' && $('onboarding').classList.contains('hidden')) return;
    native('setOnboarded', true);
    S.onboarded = true;
    if (helloAutoTimer) clearTimeout(helloAutoTimer);
    if (helloWordTimer) clearInterval(helloWordTimer);
    $('onboarding').classList.add('leaving');
    setTimeout(function () {
      $('onboarding').classList.add('hidden');
      $('main').classList.remove('hidden');
      S.onboardStage = 'closed';
      var st = getState();
      if (st.adbConnected && !st.rootLive) navigate('setup');
      else if (st.rootLive) navigate('home');
      else navigate('home');
      pollNow();
    }, 420);
  }

  function applyOnbState(st) {
    // detected endpoint line
    var det = $('onbDetect');
    if (st.pairEndpoint) {
      det.classList.add('found');
      det.textContent = '● Found pairing endpoint  ' + st.pairEndpoint + '  — tap to fill';
      det.onclick = function () { $('onbHost').value = st.pairEndpoint; $('onbCode').focus(); };
    } else if (st.connectEndpoint) {
      det.classList.add('found');
      det.textContent = '● Found headset  ' + st.connectEndpoint + '  — already paired? Reconnect below';
      det.onclick = function () { native('reconnect'); };
    } else {
      det.classList.remove('found');
      det.textContent = 'Scanning mDNS for pairing endpoints… (or enter the IP:port from the headset dialog)';
      det.onclick = null;
    }
    // status + progress
    var led = $('onbLed'), txt = $('onbStatusText'), prog = $('onbProgress');
    led.className = 'status-led';
    prog.classList.remove('indeterminate');
    if (st.pairing) {
      led.classList.add('busy');
      txt.textContent = st.pairStatus || 'Pairing with headset…';
      prog.classList.add('indeterminate');
      $('onbPairBtn').disabled = true;
    } else {
      $('onbPairBtn').disabled = false;
      if (st.adbConnected) {
        if (S.onboardStage === 'setup') switchToDone();
      } else if (st.pairFailed) {
        led.classList.add('bad');
        txt.textContent = st.pairStatus || 'Pairing failed — check IP:port and code, then try again.';
        prog.style.width = '0%';
      } else if (st.pairStatus) {
        led.classList.add('ok');
        txt.textContent = st.pairStatus;
        prog.style.width = '0%';
      } else {
        txt.textContent = 'Waiting for pairing details — or reconnect to an already-paired headset.';
        prog.style.width = '0%';
      }
    }
  }

  function onbPair() {
    var host = $('onbHost').value.trim(), code = $('onbCode').value.trim();
    if (!host || host.indexOf(':') < 1) { toast('Enter the pairing IP:port shown on the headset.', 'bad'); $('onbHost').focus(); return; }
    if (code.length < 4) { toast('Enter the 6-digit pairing code.', 'bad'); $('onbCode').focus(); return; }
    native('pair', host, code);
    S.pairStartedAt = Date.now();
    $('onbPairBtn').disabled = true;
    $('onbLed').className = 'status-led busy';
    $('onbStatusText').textContent = 'Pairing with ' + host + '…';
    $('onbProgress').classList.add('indeterminate');
  }

  /* ══════════════════════════ MAIN / ROUTER ══════════════════════════ */
  function navigate(view) {
    if (view === S.view) { onViewShown(view); return; }
    S.view = view;
    qsa('.view').forEach(function (v) { v.classList.toggle('active', v.getAttribute('data-view') === view); });
    qsa('.dock-item[data-nav]').forEach(function (b) { b.classList.toggle('active', b.getAttribute('data-nav') === view); });
    try { history.replaceState(null, '', '#' + view); } catch (e) {}
    onViewShown(view);
  }
  function onViewShown(view) {
    if (view === 'manager') {
      native('openManager');
      navigate('home');
    } else if (view === 'setup') {
      refreshWifiDbg();
    } else if (view === 'settings') {
      loadSettingsKernel();
    } else if (view === 'music') {
      if (window.CustardMusic) window.CustardMusic.onShow();
    }
  }

  /* SukiSU kernel flags rendered inside the Settings page */
  function loadSettingsKernel() {
    var list = $('setKernelList'), infoBox = $('setKernelInfo'), sub = $('setSukiSub');
    if (!list) return;
    if (!S.kernelSwitches.length) list.innerHTML = '<div class="empty">Checking SukiSU kernel flags…</div>';
    setTimeout(function () {
      var k = nativeJson('getKernel');
      if (!k) { list.innerHTML = '<div class="empty">No response from SukiSU kernel.</div>'; if (infoBox) infoBox.innerHTML = ''; return; }
      S.kernel = k;
      if (sub) sub.textContent = k.ok ? 'Reads and writes every SukiSU kernel feature flag directly through the driver.' : (k.msg || 'Root the headset first.');
      renderSettingsKernel(k);
      loadManagerInfo();
    }, 20);
  }
  function renderSettingsKernel(k) {
    var list = $('setKernelList'), infoBox = $('setKernelInfo');
    if (!list) return;
    if (!k || !k.ok) {
      list.innerHTML = '<div class="empty">' + esc((k && k.msg) || 'SukiSU kernel not reachable — root the headset first.') + '</div>';
      if (infoBox) infoBox.innerHTML = '';
      return;
    }
    S.kernelSwitches = k.switches || [];
    if (!S.kernelSwitches.length) {
      list.innerHTML = '<div class="empty">No kernel switches reported.</div>';
    } else {
      var html = '';
      S.kernelSwitches.forEach(function (sw, i) {
        html += '<div class="suki-row">' +
          '<div class="option-text"><div class="option-title">' + esc(sw.label) + '</div>' +
          '<div class="option-sub">' + esc(sw.desc || '') + '</div></div>' +
          '<button class="switch' + (sw.value ? ' on' : '') + '" role="switch" aria-checked="' + (sw.value ? 'true' : 'false') + '" data-kernel-key="' + esc(sw.key) + '" data-kernel-idx="' + i + '"' + (sw.enabled ? '' : ' disabled') + '><span class="knob"></span></button>' +
          '</div>';
      });
      list.innerHTML = html;
    }
    var info = k.info || {};
    if (infoBox) infoBox.innerHTML = '<div class="kernel-info-title">SUKISU KERNEL</div><div class="kernel-info-grid">' +
      '<div class="kernel-info-row"><span>version</span><b>' + esc(info.fullVersion || '—') + '</b></div>' +
      '<div class="kernel-info-row"><span>hook type</span><b>' + esc(info.hookType || '—') + '</b></div>' +
      '<div class="kernel-info-row"><span>kernel API</span><b>' + esc(info.kernelApi != null ? info.kernelApi : '—') + '</b></div>' +
      '<div class="kernel-info-row"><span>manager API</span><b>' + esc(info.managerApi != null ? info.managerApi : '—') + '</b></div>' +
      '<div class="kernel-info-row"><span>LKM mode</span><b>' + esc(String(info.lkm)) + '</b></div>' +
      '<div class="kernel-info-row"><span>safe mode</span><b>' + esc(String(info.safeMode)) + '</b></div>' +
      '<div class="kernel-info-row"><span>manager authorized</span><b>' + esc(String(info.isManager)) + '</b></div>' +
      '<div class="kernel-info-row"><span>allowed apps</span><b>' + esc(info.suCount) + '</b></div>' +
      '</div>';
  }

  function setPill(id, text) { var e = $(id); if (e) e.textContent = text; }

  function renderState(st) {
    // chips
    var chipAdb = $('chipAdb'), chipRoot = $('chipRoot');
    chipAdb.classList.toggle('on', !!st.adbConnected);
    chipAdb.classList.toggle('busy', !!st.pairing);
    setPill('chipAdbText', st.pairing ? 'Pairing…' : (st.adbConnected ? 'ADB ' + (st.adbSerial || 'online') : 'ADB offline'));
    var running = st.rootState === 'RUNNING';
    var failed = st.rootState === 'FAILED';
    chipRoot.classList.toggle('on', !!st.rootLive);
    chipRoot.classList.toggle('busy', running);
    setPill('chipRootText', st.rootLive ? 'SukiSU active' : (running ? 'Rooting…' : (failed ? 'Root failed' : 'Not rooted')));

    // home description + primary CTA (optional nodes — Luna home has neither)
    var primaryText = 'OPEN SETUP';
    if (st.rootLive) primaryText = 'OPEN SUKISU MANAGER';
    else if (running) primaryText = 'VIEW ROOT PROGRESS';
    else if (st.adbConnected) primaryText = 'ROOT HEADSET';
    setPill('homePrimaryText', primaryText);
    var homeDesc = $('homeDesc');
    if (homeDesc) homeDesc.textContent = st.rootLive
      ? 'SukiSU root is live on this boot. Superuser grants, modules and kernel switches are ready in the manager — auto-root stays armed for the next reboot.'
      : (st.adbConnected
        ? 'Headset connected over ADB. One tap runs the SukiSU root chain — then superuser, modules and kernel flags unlock inside Custard.'
        : 'The all-in-one Quest 2 root kit. Pair your headset, run the SukiSU root chain, keep wireless ADB alive across reboots, and manage superuser, modules and kernel flags in one place.');

    // about
    var aboutRoot = $('aboutRoot');
    if (aboutRoot) aboutRoot.textContent = st.rootLive ? 'SukiSU active' : (running ? 'Rooting…' : 'Not rooted');
    var aboutVer = $('aboutVersion');
    if (aboutVer && st.versionName) aboutVer.textContent = st.versionName;

    // setup view
    var connLed = $('connLed'), connText = $('connStatusText');
    connLed.className = 'led' + (st.pairing ? ' busy' : (st.adbConnected ? ' ok' : ''));
    connText.textContent = st.pairing ? 'Pairing with headset…' : (st.adbConnected ? 'Connected · ' + (st.adbSerial || st.connectEndpoint || 'ADB online') : 'ADB offline — pair your headset below.');
    var det = $('detectLine');
    if (st.pairEndpoint && !st.adbConnected) {
      det.classList.add('found');
      det.textContent = '● Found pairing endpoint ' + st.pairEndpoint + ' — tap to fill';
      det.onclick = function () { $('setupHost').value = st.pairEndpoint; $('setupCode').focus(); };
    } else if (st.adbConnected) {
      det.classList.add('found');
      det.textContent = '● Headset online at ' + (st.adbSerial || st.connectEndpoint || 'ADB');
      det.onclick = null;
    } else {
      det.classList.remove('found');
      det.textContent = st.connectEndpoint ? ('Headset seen at ' + st.connectEndpoint + ' — tap RECONNECT') : 'Scanning mDNS for pairing endpoints… (or enter IP:port manually)';
      det.onclick = function () { if (st.connectEndpoint) native('reconnect'); };
    }
    $('setupPairBtn').disabled = !!st.pairing;
    $('setupHint').textContent = st.pairConfirmHint || 'On the headset: Settings → System → Developer → Wireless debugging → Pair device with pairing code. Keep that dialog open while pairing.';

    // root card
    var title = $('setupStatusTitle'), detail = $('setupStatusDetail'), fill = $('setupProgress'), log = $('setupLog'), btn = $('setupRootBtn');
    var rootLed = $('rootLed');
    rootLed.className = 'led' + (st.rootLive ? ' ok' : (running ? ' busy' : (failed ? ' bad' : '')));
    title.className = 'root-status-title';
    if (st.rootLive) {
      title.classList.add('ok');
      title.textContent = 'Root active';
      detail.textContent = 'SukiSU superuser is live (su → uid 0, u:r:ksu:s0). Open SUKISU MANAGER for app grants, modules and kernel flags. Auto-root stays armed for the next boot.';
      fill.style.width = '100%';
      btn.disabled = false; btn.textContent = 'OPEN SUKISU NOVA';
      log.textContent = 'ROOT ACTIVE\n· SukiSU Nova manager app + kernel module active\n· su verified (uid 0)\n· superuser + modules available in-app\n· wireless debugging keep-alive ' + (st.keepAdb ? 'armed' : 'off');
    } else if (running) {
      title.classList.add('busy');
      title.textContent = 'Running SukiSU root chain…';
      detail.textContent = st.rootMessage || 'Checking kernel, build and payload, then running the Quest 2 root chain.';
      var elapsed = S.rootStartedAt ? Math.min(95, 6 + Math.floor((Date.now() - S.rootStartedAt) / 1000) * 2.2) : 8;
      fill.style.width = elapsed + '%';
      btn.disabled = true; btn.textContent = 'RUNNING…';
      log.textContent = 'Starting root flow...\n· kernel 4.19.325-cip132 check\n· KASLR leak\n· module load + SukiSU install\n' +
        (st.rootLog ? '\n' + st.rootLog : '') + (st.rootMessage ? '\n> ' + st.rootMessage : '');
    } else if (failed) {
      title.classList.add('bad');
      title.textContent = 'Root failed';
      detail.textContent = st.rootMessage || 'The root chain stopped early. Check the log, then retry.';
      fill.style.width = '100%';
      btn.disabled = !st.adbConnected; btn.textContent = st.adbConnected ? 'RETRY ROOT' : 'CONNECT HEADSET FIRST';
      log.textContent = 'ROOT FAILED\n' + (st.rootLog ? '\n' + st.rootLog : '') + (st.rootMessage ? '\n> ' + st.rootMessage : '');
    } else if (S.rootRequested && Date.now() - S.rootRequested < 6000) {
      title.classList.add('busy');
      title.textContent = 'Starting root…';
      detail.textContent = 'Waking the root chain. Keep the headset awake and connected.';
      fill.style.width = '6%';
      btn.disabled = true; btn.textContent = 'STARTING…';
      log.textContent = 'Starting root flow...\n· kernel 4.19.325-cip132 check\n· KASLR leak\n· module load + SukiSU install';
    } else {
      title.textContent = st.adbConnected ? 'Ready to root' : 'Waiting for headset';
      detail.textContent = st.adbConnected
        ? 'Headset connected (' + (st.adbSerial || 'ADB') + '). Tap ROOT to install SukiSU; superuser and modules are then handled in-app.'
        : 'Pair and connect your headset over ADB first. Root unlocks once the headset is connected.';
      fill.style.width = '0%';
      btn.disabled = !st.adbConnected;
      btn.textContent = st.adbConnected ? 'ROOT' : 'CONNECT HEADSET FIRST';
      log.textContent = st.adbConnected
        ? 'Headset connected: ' + (st.adbSerial || 'ADB') + '\nTap ROOT to start. When done, superuser and modules are managed inside Custard.'
        : 'Headset not connected.\nOn the headset: open the Pairing code dialog (Wireless debugging → Pair device with pairing code), then enter IP:port and the 6-digit code.';
    }

    // options
    syncSwitch('swBoot', !!st.rootOnBoot);
    syncSwitch('swAdb', !!st.keepAdb);
    if (st.wifiDbgText) setPill('wifiDbgText', st.wifiDbgText);
  }
  function syncSwitch(id, on) {
    var sw = $(id);
    if (!sw) return;
    sw.classList.toggle('on', on);
    sw.setAttribute('aria-checked', on ? 'true' : 'false');
  }

  function refreshWifiDbg() {
    var res = nativeJson('getWifiDebug');
    if (res && res.text) $('wifiDbgText').textContent = res.text;
  }

  /* ───────────── actions ───────────── */
  var S_rootRequested = false;
  Object.defineProperty(S, 'rootRequested', { get: function () { return S_rootRequested; }, set: function (v) { S_rootRequested = v; } });

  function doPairFromSetup() {
    var host = $('setupHost').value.trim(), code = $('setupCode').value.trim();
    if (!host || host.indexOf(':') < 1) { toast('Enter the pairing IP:port shown on the headset.', 'bad'); $('setupHost').focus(); return; }
    if (code.length < 4) { toast('Enter the 6-digit pairing code.', 'bad'); $('setupCode').focus(); return; }
    native('pair', host, code);
    toast('Pairing with ' + host + '…');
    pollNow();
  }
  function doReconnect() {
    native('reconnect');
    toast('Reconnecting to headset…');
    setTimeout(pollNow, 400);
  }
  function doStartRoot() {
    var st = getState();
    if (!st.adbConnected) { toast('Connect your headset first.', 'bad'); navigate('setup'); return; }
    if (st.rootLive) { toast('Already rooted — SukiSU is active.'); return; }
    if (st.rootState === 'RUNNING') { navigate('setup'); return; }
    S.rootRequested = true;
    S.rootRequestedAt = Date.now();
    native('startRoot');
    pollNow();
  }

  /* ══════════════════════════ MANAGER ══════════════════════════ */
  function selectTab(tab) {
    S.tab = tab;
    qsa('#mgrTabs .tab').forEach(function (b) { b.classList.toggle('active', b.getAttribute('data-tab') === tab); });
    qsa('.tab-panel').forEach(function (p) { p.classList.toggle('active', p.id === 'tab-' + tab); });
    updateTabGlider();
    if (tab === 'superuser') { if (!S.appsLoaded) loadApps(); }
    else if (tab === 'modules') { loadModules(); }
    else if (tab === 'kernel') { loadKernel(); }
  }
  function updateTabGlider() {
    var active = document.querySelector('#mgrTabs .tab.active');
    var gl = $('tabGlider');
    if (!active || !gl) return;
    var pr = $('mgrTabs').getBoundingClientRect(), ar = active.getBoundingClientRect();
    gl.style.left = (ar.left - pr.left) + 'px';
    gl.style.width = ar.width + 'px';
  }

  function loadManagerInfo() {
    if (!$('mgrInfoTitle')) return;
    if (!S.kernel) {
      var k = nativeJson('getKernel');
      if (k) { S.kernel = k; }
    }
    var info = S.kernel && S.kernel.info ? S.kernel.info : null;
    var t = $('mgrInfoTitle'), sub = $('mgrInfoSub'), pills = $('mgrInfoPills');
    if (!info || !info.ok) {
      t.textContent = S.kernel && S.kernel.msg ? 'SukiSU kernel not reachable' : 'Checking SukiSU kernel…';
      sub.textContent = (S.kernel && S.kernel.msg) || 'Reading version, kernel API and manager authorization.';
      pills.innerHTML = '<span class="mini-pill bad">root required</span>';
      return;
    }
    t.textContent = 'SukiSU ' + info.fullVersion;
    sub.textContent = 'Hook type ' + info.hookType + ' · kernel API ' + info.kernelApi + ' · manager API ' + info.managerApi + ' · ' + (info.isManager ? 'manager authorized' : 'not authorized as manager');
    pills.innerHTML =
      '<span class="mini-pill ok">kernel API ' + esc(info.kernelApi) + '</span>' +
      '<span class="mini-pill ' + (info.isManager ? 'ok' : 'bad') + '">' + (info.isManager ? 'manager authorized' : 'manager unauthorized') + '</span>' +
      '<span class="mini-pill">allowed apps ' + esc(info.suCount) + '</span>' +
      '<span class="mini-pill">' + (info.lkm ? 'LKM' : 'GKI') + (info.safeMode ? ' · safe mode' : '') + '</span>';
  }

  function loadApps() {
    if (S.appsLoading) return;
    S.appsLoading = true;
    var list = $('appsList');
    if (!S.appsLoaded) list.innerHTML = '<div class="empty">Loading installed apps (user + system)…</div>';
    setTimeout(function () {
      var res = nativeJson('getApps');
      S.appsLoading = false;
      if (!res || !res.ok) {
        list.innerHTML = '<div class="empty">' + esc((res && res.msg) || 'Could not load apps — root is required.') + '</div>';
        $('appCount').textContent = '—';
        return;
      }
      S.apps = res.list || [];
      S.appsLoaded = true;
      renderApps();
    }, 20);
  }

  function sortApps() {
    S.apps.sort(function (a, b) {
      if (!!a.allowSu !== !!b.allowSu) return a.allowSu ? -1 : 1;
      return String(a.label || '').localeCompare(String(b.label || ''), undefined, { sensitivity: 'base' });
    });
  }

  function renderApps() {
    var list = $('appsList');
    if (!list) return;
    sortApps();
    var q = (S.appFilter || '').trim().toLowerCase();
    var html = '', shown = 0, granted = 0, systemCount = 0;
    for (var i = 0; i < S.apps.length; i++) {
      var e = S.apps[i];
      if (e.system) systemCount++;
      if (e.allowSu) granted++;
      var lbl = String(e.label || '').toLowerCase(), pkg = String(e.pkg || '').toLowerCase();
      if (q.length > 0 && lbl.indexOf(q) < 0 && pkg.indexOf(q) < 0) continue;
      shown++;
      var icon = e.icon
        ? '<img src="' + e.icon + '" alt="">'
        : esc(String(e.label || '?').trim().charAt(0).toUpperCase() || '?');
      html += '<div class="app-row' + (e.allowSu ? ' allowed' : '') + '" data-pkg="' + esc(e.pkg) + '" data-uid="' + esc(e.uid) + '">' +
        '<div class="app-icon">' + icon + '</div>' +
        '<div class="app-meta"><div class="app-label">' + esc(e.label || e.pkg) +
          (e.allowSu ? '<span class="tag-allow">ROOT ALLOWED</span>' : '') + '</div>' +
          '<div class="app-pkg">' + esc(e.pkg) + ' · uid ' + esc(e.uid) + (e.system ? '<span class="tag-sys">SYSTEM</span>' : '') + '</div></div>' +
        '<button class="switch' + (e.allowSu ? ' on' : '') + '" role="switch" aria-checked="' + (e.allowSu ? 'true' : 'false') + '" data-pkg="' + esc(e.pkg) + '" data-uid="' + esc(e.uid) + '"><span class="knob"></span></button>' +
        '</div>';
    }
    if (shown === 0) {
      list.innerHTML = '<div class="empty">' + (S.apps.length === 0 ? 'No apps found.' : 'No apps match "' + esc((S.appFilter || '').trim()) + '".') + '</div>';
    } else {
      list.innerHTML = '<div class="hint" style="padding:2px 4px 6px">' + shown + ' of ' + S.apps.length + ' apps · ' + granted + ' root allowed · ' + systemCount + ' system</div>' + html;
    }
    $('appCount').textContent = S.apps.length ? (shown + ' / ' + S.apps.length) : '—';
  }

  function onAppToggle(btn) {
    if (btn.disabled) return;
    var pkg = btn.getAttribute('data-pkg'), uid = parseInt(btn.getAttribute('data-uid'), 10);
    var e = null;
    for (var i = 0; i < S.apps.length; i++) if (S.apps[i].pkg === pkg && S.apps[i].uid === uid) { e = S.apps[i]; break; }
    if (!e) return;
    var allow = !e.allowSu;
    btn.disabled = true;
    setTimeout(function () {
      var r = nativeJson('setAllowSu', pkg, uid, allow);
      if (r && r.ok) {
        e.allowSu = allow;
        toast((allow ? 'Root allowed for ' : 'Root revoked for ') + (e.label || e.pkg), allow ? 'ok' : '');
        renderApps();
      } else {
        btn.disabled = false;
        toast((r && r.msg) || 'Kernel rejected the change', 'bad');
      }
    }, 20);
  }

  function loadModules() {
    var list = $('modsList');
    if (!S.modulesLoaded) list.innerHTML = '<div class="empty">Loading modules…</div>';
    setModsStatus('Loading modules…', '');
    setTimeout(function () {
      var res = nativeJson('getModules');
      if (!res) { setModsStatus('No response from kernel manager.', 'bad'); list.innerHTML = '<div class="empty">Root is required to manage modules.</div>'; return; }
      if (!res.ok) {
        S.modulesLoaded = false;
        S.modules = [];
        setModsStatus(res.msg || 'Could not read module list.', 'bad');
        list.innerHTML = '<div class="empty">' + esc(res.msg || 'Could not read module list.') + '</div>';
        return;
      }
      S.modules = res.list || [];
      S.modulesLoaded = true;
      setModsStatus(S.modules.length === 0 ? 'No modules installed. Tap INSTALL MODULE to add a ZIP.' : S.modules.length + ' module(s) installed', '');
      renderModules();
    }, 20);
  }
  function setModsStatus(text, kind) {
    var e = $('modsStatus');
    if (!e) return;
    e.textContent = text;
    e.className = 'mods-status' + (kind ? ' ' + kind : '');
  }
  function renderModules() {
    var list = $('modsList');
    if (!S.modules.length) { list.innerHTML = '<div class="empty">No modules installed.</div>'; return; }
    var html = '';
    S.modules.forEach(function (m) {
      var meta = 'id ' + m.id + (m.version ? ' · ' + m.version : '') + (m.author ? ' · ' + m.author : '');
      html += '<div class="card glass mod-card">' +
        '<div class="mod-top"><div><div class="mod-name">' + esc(m.name) + '</div><div class="mod-meta">' + esc(meta) + '</div></div>' +
        '<button class="switch' + (m.enabled ? ' on' : '') + '" role="switch" aria-checked="' + (m.enabled ? 'true' : 'false') + '" data-mod-toggle="' + esc(m.id) + '"' + (m.removePending ? ' disabled' : '') + '><span class="knob"></span></button></div>' +
        (m.description ? '<div class="mod-desc">' + esc(m.description) + '</div>' : '') +
        (m.removePending ? '<div class="mod-pending">Pending removal on next reboot</div>' : '') +
        '<div class="mod-controls">' +
          '<span class="mod-state">' + (m.removePending ? 'REMOVE PENDING' : (m.enabled ? 'ENABLED' : 'DISABLED')) + '</span>' +
          (m.hasAction && !m.removePending ? '<button class="btn btn-glass btn-sm" data-mod-action="action" data-mod-id="' + esc(m.id) + '">ACTION</button>' : '') +
          (m.removePending
            ? '<button class="btn btn-glass btn-sm" data-mod-action="undo-uninstall" data-mod-id="' + esc(m.id) + '">UNDO</button>'
            : '<button class="btn btn-ghost btn-sm" style="color:#ffb4a4" data-mod-action="uninstall" data-mod-id="' + esc(m.id) + '">UNINSTALL</button>') +
        '</div></div>';
    });
    list.innerHTML = html;
  }
  function modById(id) { for (var i = 0; i < S.modules.length; i++) if (S.modules[i].id === id) return S.modules[i]; return null; }
  function onModuleToggle(btn) {
    var id = btn.getAttribute('data-mod-toggle'), m = modById(id);
    if (!m || btn.disabled || m.removePending) return;
    var enable = !m.enabled;
    btn.disabled = true;
    runModuleCmd((enable ? 'enable' : 'disable'), id, enable ? 'Module enabled' : 'Module disabled', 'module ' + (enable ? 'enable ' : 'disable ') + id);
  }
  function runModuleCmd(kind, id, okMsg, cmdline) {
    setModsStatus('Running ksud ' + cmdline + '…', '');
    setTimeout(function () {
      var r = nativeJson('runModuleCmd', cmdline);
      if (r && r.ok) { setModsStatus(okMsg + ' · ' + (r.out || 'ok'), 'ok'); toast(okMsg, 'ok'); }
      else {
        var out = r && r.out ? String(r.out).replace(/\s+/g, ' ').slice(0, 140) : '';
        setModsStatus('ksud failed' + (out ? ': ' + out : ''), 'bad');
        toast('ksud failed', 'bad');
      }
      loadModules();
    }, 20);
  }
  function onModuleAction(cmd, id) {
    if (cmd === 'uninstall') {
      var m = modById(id);
      confirmDialog('Uninstall ' + (m ? m.name : id) + '?', 'The module is marked for removal and deleted on the next reboot. You can undo this until then.', 'UNINSTALL', function () {
        runModuleCmd('uninstall', id, 'Uninstall scheduled', 'module uninstall ' + id);
      });
      return;
    }
    if (cmd === 'action') { runModuleCmd('action', id, 'Action started', 'module action ' + id); return; }
    if (cmd === 'undo-uninstall') { runModuleCmd('undo', id, 'Removal undone', 'module undo-uninstall ' + id); return; }
  }
  function installModule() {
    setModsStatus('Pick a module ZIP (max 32 MB)…', '');
    native('pickModule');
  }
  function onModuleInstallEvent(payload) {
    // Called from native after the picker + ksud install finishes.
    try {
      var r = typeof payload === 'string' ? JSON.parse(payload) : payload;
      if (!r) return;
      if (r.cancelled) { setModsStatus('', ''); return; }
      setModsStatus(r.msg || (r.ok ? 'Module installed' : 'Install failed'), r.ok ? 'ok' : 'bad');
      if (!r.silent) toast(r.ok ? 'Module installed' : (r.msg || 'Install failed'), r.ok ? 'ok' : 'bad');
      if (!r.pending) loadModules();
    } catch (e) { console.warn(e); }
  }

  function loadKernel() {
    var list = $('kernelList'), infoBox = $('kernelInfo');
    if (!list) { loadSettingsKernel(); return; }
    list.innerHTML = '<div class="empty">Checking SukiSU kernel flags…</div>';
    setTimeout(function () {
      var k = nativeJson('getKernel');
      if (!k) { list.innerHTML = '<div class="empty">No response from SukiSU kernel.</div>'; infoBox.innerHTML = ''; return; }
      S.kernel = k;
      loadManagerInfo();
      if (!k.ok) {
        list.innerHTML = '<div class="empty">' + esc(k.msg || 'SukiSU kernel not reachable — root the headset first.') + '</div>';
        infoBox.innerHTML = '';
        return;
      }
      S.kernelSwitches = k.switches || [];
      if (!S.kernelSwitches.length) { list.innerHTML = '<div class="empty">No kernel switches reported.</div>'; }
      else {
        var html = '';
        S.kernelSwitches.forEach(function (sw, i) {
          html += '<div class="card glass" style="padding:12px 18px;margin-bottom:6px"><div class="option-row" style="padding:0">' +
            '<div class="option-text"><div class="option-title">' + esc(sw.label) + '</div>' +
            '<div class="option-sub">' + esc(sw.desc || '') + '</div></div>' +
            '<button class="switch' + (sw.value ? ' on' : '') + '" role="switch" aria-checked="' + (sw.value ? 'true' : 'false') + '" data-kernel-key="' + esc(sw.key) + '" data-kernel-idx="' + i + '"' + (sw.enabled ? '' : ' disabled') + '><span class="knob"></span></button>' +
            '</div></div>';
        });
        list.innerHTML = html;
      }
      var info = k.info || {};
      infoBox.innerHTML = '<div class="kernel-info-title">SUKISU KERNEL</div><div class="kernel-info-grid">' +
        '<div class="kernel-info-row"><span>version</span><b>' + esc(info.fullVersion || '—') + '</b></div>' +
        '<div class="kernel-info-row"><span>hook type</span><b>' + esc(info.hookType || '—') + '</b></div>' +
        '<div class="kernel-info-row"><span>kernel API</span><b>' + esc(info.kernelApi != null ? info.kernelApi : '—') + '</b></div>' +
        '<div class="kernel-info-row"><span>manager API</span><b>' + esc(info.managerApi != null ? info.managerApi : '—') + '</b></div>' +
        '<div class="kernel-info-row"><span>LKM mode</span><b>' + esc(String(info.lkm)) + '</b></div>' +
        '<div class="kernel-info-row"><span>safe mode</span><b>' + esc(String(info.safeMode)) + '</b></div>' +
        '<div class="kernel-info-row"><span>manager authorized</span><b>' + esc(String(info.isManager)) + '</b></div>' +
        '<div class="kernel-info-row"><span>allowed apps</span><b>' + esc(info.suCount) + '</b></div>' +
        '</div>';
    }, 20);
  }
  function onKernelToggle(btn) {
    if (btn.disabled) return;
    var key = btn.getAttribute('data-kernel-key');
    var idx = parseInt(btn.getAttribute('data-kernel-idx'), 10);
    var sw = S.kernelSwitches[idx];
    if (!sw) return;
    var want = !sw.value;
    btn.disabled = true;
    setTimeout(function () {
      var r = nativeJson('setKernel', key, want);
      if (r && r.ok && r.value === want) {
        sw.value = want;
        qsa('[data-kernel-key="' + key + '"]').forEach(function (b) {
          b.classList.toggle('on', want);
          b.setAttribute('aria-checked', want ? 'true' : 'false');
          b.disabled = false;
        });
        toast(sw.label + (want ? ' enabled' : ' disabled'), 'ok');
        loadManagerInfo();
      } else {
        btn.disabled = false;
        toast((r && r.msg) || 'Kernel rejected the change', 'bad');
      }
    }, 20);
  }

  /* ══════════════════════════ HOME HERO EFFECT ══════════════════════════ */
  function heroBurst(x, y) {
    var stage = $('heroWrap');
    if (!stage) return;
    var sr = stage.getBoundingClientRect();
    for (var i = 0; i < 16; i++) {
      var p = document.createElement('span');
      p.className = 'spark';
      var ang = Math.random() * Math.PI * 2, dist = 50 + Math.random() * 110;
      p.style.left = (x - sr.left) + 'px';
      p.style.top = (y - sr.top) + 'px';
      p.style.setProperty('--dx', (Math.cos(ang) * dist).toFixed(1) + 'px');
      p.style.setProperty('--dy', (Math.sin(ang) * dist).toFixed(1) + 'px');
      var sz = 4 + Math.random() * 7;
      p.style.width = p.style.height = sz + 'px';
      p.style.animationDelay = (Math.random() * 80) + 'ms';
      stage.appendChild(p);
      setTimeout((function (el) { return function () { if (el.parentNode) el.parentNode.removeChild(el); }; })(p), 1100);
    }
    var img = $('heroWrap');
    img.style.transition = 'transform .12s ease';
    img.style.transform = 'scale(.93) rotate(-4deg)';
    setTimeout(function () { img.style.transform = ''; img.style.transition = ''; }, 170);
  }

  /* ══════════════════════════ POLLING ══════════════════════════ */
  var pollTimer = null;
  var lastLogRender = '';
  function pollNow() {
    var st = getState();
    if (!st) return;
    if (S.view === 'home' || S.view === 'setup' || S.view === 'settings' || S.view === 'manager') {
      // renderState touches setup/home nodes only; safe even when hidden
    }
    // overview chip root uses kernel api if we know it
    if (st.rootLive && S.kernel && S.kernel.info) st.kernelApi = S.kernel.info.kernelApi;
    renderState(st);
    // onboarding stage updates
    if (!$('onboarding').classList.contains('hidden')) {
      if (S.onboardStage === 'setup') applyOnbState(st);
      else if (S.onboardStage === 'done' && !st.adbConnected) {
        // headset dropped before entering — back to setup
        $('onbDone').classList.remove('show');
        $('onbSetup').classList.add('show');
        S.onboardStage = 'setup';
      }
    }
    // root finished -> load kernel info for chip + toast
    if (st.rootLive && !S.rootWasLive) {
      if (S.rootRequested) { toast('Root active — SukiSU is live.', 'ok'); S.rootRequested = false; }
      setTimeout(function () { var k = nativeJson('getKernel'); if (k) { S.kernel = k; loadManagerInfo(); } }, 400);
    }
    if (st.rootState === 'FAILED' && S.lastRootState !== 'FAILED') {
      if (S.rootRequested) { toast('Root failed — check the log.', 'bad'); S.rootRequested = false; }
    }
    S.rootWasLive = !!st.rootLive;
    S.lastRootState = st.rootState;
    if (st.pairing) { S.lastPairing = true; }
    else if (S.lastPairing) {
      S.lastPairing = false;
      if (st.adbConnected) toast('Headset connected: ' + (st.adbSerial || 'ADB'), 'ok');
    }
    // auto-refresh manager module/app list when live tab visible is handled by actions
  }
  function startPolling() {
    if (pollTimer) clearInterval(pollTimer);
    pollTimer = setInterval(pollNow, 700);
    pollNow();
  }

  /* ══════════════════════════ WIRING ══════════════════════════ */
  function wire() {
    // onboarding
    $('onbHello').addEventListener('click', function () { if (S.onboardStage === 'hello') switchToSetup(); });
    $('onbPairBtn').addEventListener('click', onbPair);
    $('onbDevBtn').addEventListener('click', function () { native('openDevSettings'); });
    $('onbReconnectBtn').addEventListener('click', function () { native('reconnect'); S.lastPairing = true; toast('Reconnecting to headset…'); });
    $('onbSkipBtn').addEventListener('click', function () { native('setOnboarded', true); S.onboarded = true; enterCustard(); });
    $('onbEnterBtn').addEventListener('click', enterCustard);
    $('onbCode').addEventListener('keydown', function (e) { if (e.key === 'Enter') onbPair(); });
    $('onbHost').addEventListener('keydown', function (e) { if (e.key === 'Enter') $('onbCode').focus(); });

    // dock navigation
    qsa('.dock-item[data-nav]').forEach(function (b) {
      b.addEventListener('click', function () { navigate(b.getAttribute('data-nav')); });
    });
    $('dockDiscord').addEventListener('click', function () { native('openDiscord'); });

    // home
    var homePrimary = $('homePrimary');
    if (homePrimary) homePrimary.addEventListener('click', function () {
      var st = getState();
      if (st.rootLive) { native('openManager'); }
      else if (st.rootState === 'RUNNING') { navigate('setup'); }
      else if (S.rootRequested && Date.now() - S.rootRequestedAt < 6000) { navigate('setup'); }
      else if (st.adbConnected) { navigate('setup'); setTimeout(doStartRoot, 220); }
      else { navigate('setup'); setTimeout(function () { $('setupHost').focus(); }, 320); }
    });
    var homeManagerBtn = $('homeManagerBtn');
    if (homeManagerBtn) homeManagerBtn.addEventListener('click', function () { native('openManager'); });
    var noticeMore = $('noticeMore');
    if (noticeMore) noticeMore.addEventListener('click', function () {
      var card = $('update-notice');
      if (card) card.classList.toggle('expanded');
    });
    $('chipAdb').addEventListener('click', function () { navigate('setup'); });
    $('chipRoot').addEventListener('click', function () { var st = getState(); if (st.rootLive) native('openManager'); else navigate('setup'); });
    var hero = $('heroImg');
    if (hero) hero.parentNode.addEventListener('click', function (ev) { heroBurst(ev.clientX, ev.clientY); });

    // setup
    $('setupPairBtn').addEventListener('click', doPairFromSetup);
    $('setupReconnectBtn').addEventListener('click', doReconnect);
    $('setupDevBtn').addEventListener('click', function () { native('openDevSettings'); });
    $('setupRootBtn').addEventListener('click', doStartRoot);
    $('setupManagerBtn2').addEventListener('click', function () { native('openManager'); });
    $('setupCode').addEventListener('keydown', function (e) { if (e.key === 'Enter') doPairFromSetup(); });
    $('setupHost').addEventListener('keydown', function (e) { if (e.key === 'Enter') $('setupCode').focus(); });
    $('swBoot').addEventListener('click', function () {
      var on = !this.classList.contains('on');
      syncSwitch('swBoot', on);
      native('setRootOnBoot', on);
      toast(on ? 'Auto-root on boot armed.' : 'Auto-root on boot turned off.');
    });
    $('swAdb').addEventListener('click', function () {
      var on = !this.classList.contains('on');
      syncSwitch('swAdb', on);
      native('setKeepAdb', on);
      toast(on ? 'Wireless ADB keep-alive armed.' : 'Wireless ADB keep-alive off.');
      refreshWifiDbg();
    });
    $('wifiDbgBtn').addEventListener('click', function () { refreshWifiDbg(); toast('Wireless debugging status refreshed.'); });

    // kernel flag switches (Settings)
    document.addEventListener('click', function (ev) {
      var t = ev.target;
      if (!t || !t.closest) return;
      var kSw = t.closest('[data-kernel-key]');
      if (kSw) { onKernelToggle(kSw); return; }
    });

    // settings
    $('swGlow').addEventListener('click', function () { S.glow = !S.glow; applyTheme(); });
    $('setRerunSetup').addEventListener('click', function () { showOnboarding(true); });
    $('setDevBtn').addEventListener('click', function () { native('openDevSettings'); });
    $('setManagerBtn').addEventListener('click', function () { native('openManager'); });
    $('setDiscordBtn').addEventListener('click', function () { native('openDiscord'); });
    $('setChangelogBtn').addEventListener('click', openChangelog);
    var kr = $('setKernelRefresh');
    if (kr) kr.addEventListener('click', function () { loadSettingsKernel(); toast('Reloading SukiSU kernel flags…'); });

    document.addEventListener('keydown', function (ev) {
      if (ev.key === 'Escape') {
        if ($('modalBackdrop')) closeModal();
      }
    });
    window.addEventListener('resize', function () { updateTabGlider(); });
  }

  /* callable from native: window.custardEvent('moduleInstall', json) / ('toast', json) */
  window.custardEvent = function (event, payload) {
    if (event === 'moduleInstall') { onModuleInstallEvent(payload); return; }
    if (event === 'toast') {
      try { var t = typeof payload === 'string' ? JSON.parse(payload) : payload; toast(t.msg || t, t.kind || ''); } catch (e) {}
      return;
    }
    if (event === 'audioPerm') {
      try { var ap = typeof payload === 'string' ? JSON.parse(payload) : payload; if (window.CustardMusic) window.CustardMusic.onAudioPerm(ap); } catch (e) {}
      return;
    }
    if (event === 'audioImported') {
      try { var ai = typeof payload === 'string' ? JSON.parse(payload) : payload; if (window.CustardMusic) window.CustardMusic.onAudioImported(ai); } catch (e) {}
      return;
    }
    if (event === 'state') { pollNow(); }
    if (event === 'nav') { try { var n = typeof payload === 'string' ? JSON.parse(payload) : payload; navigate(n.view); } catch (e) {} }
  };

  /* ══════════════════════════ BOOT ══════════════════════════ */
  /* WebView uses wide viewport + <meta viewport width=1600>, so the page lays
     out on a 1600px canvas and Chromium scales it to the 3664x1920 panel. */
  function boot() {
    console.log('custard boot · bridge=' + (B ? 'present' : 'missing') + ' · panel=' + window.innerWidth + 'x' + window.innerHeight + ' screen=' + (window.screen ? screen.width + 'x' + screen.height : '?'));
    loadPrefs();
    buildThemes();
    applyTheme();
    wire();
    var st = getState();
    console.log('custard state ' + JSON.stringify(st));
    // The multilingual Hello splash plays on every launch. After it, already-set-up
    // devices go straight into the main app; first-run devices get the pairing setup.
    S.onboarded = !!(st && st.onboarded);
    $('main').classList.add('hidden');
    showOnboarding(true);
    startPolling();
  }

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', boot);
  else boot();
})();
