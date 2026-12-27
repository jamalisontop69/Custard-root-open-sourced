/* ============================================================
 *  쵸콜라 — audio-reactive pulse line (v11.4)
 *  Flat glowing baseline at the bottom of the window. Only
 *  strong sounds punch upward into sharp peaks, then settle
 *  back to flat. Runs at full 60 fps via rAF.
 *
 *  Input: window.__chocoSpectrum (real FFT from the music page)
 *         window.__chocoAudioState (playing / volume)
 *  Perf: preallocated buffers, no shadowBlur, DPR capped 2.
 * ============================================================ */
(function () {
  if (window.__chocoVisualizer) return;
  window.__chocoVisualizer = true;

  var canvas, ctx, W = 0, H = 0, DPR = 1;
  var POINTS = 88;

  var accent = [244, 195, 106];
  var accent2 = [201, 138, 75];
  var tone = [255, 246, 232];

  function parseColor(value, fallback) {
    var s = String(value || "").trim();
    var m = s.match(/^#([0-9a-f]{6})$/i);
    if (m) {
      var n = parseInt(m[1], 16);
      return [(n >> 16) & 255, (n >> 8) & 255, n & 255];
    }
    m = s.match(/^#([0-9a-f]{3})$/i);
    if (m) {
      var h = m[1];
      return [parseInt(h[0] + h[0], 16), parseInt(h[1] + h[1], 16), parseInt(h[2] + h[2], 16)];
    }
    m = s.match(/rgba?\(\s*([\d.]+)[,\s]+([\d.]+)[,\s]+([\d.]+)/i);
    if (m) return [Number(m[1]), Number(m[2]), Number(m[3])];
    return fallback;
  }
  function rgba(c, a) {
    return "rgba(" + c[0] + "," + c[1] + "," + c[2] + "," + (a < 0 ? 0 : a > 1 ? 1 : a) + ")";
  }
  function mix(a, b, t) {
    return [
      Math.round(a[0] + (b[0] - a[0]) * t),
      Math.round(a[1] + (b[1] - a[1]) * t),
      Math.round(a[2] + (b[2] - a[2]) * t),
    ];
  }
  function clamp(v, a, b) { return v < a ? a : v > b ? b : v; }

  function refreshPalette() {
    try {
      var cs = getComputedStyle(document.documentElement);
      var a = parseColor(cs.getPropertyValue("--choco-gold"), accent);
      var b = parseColor(cs.getPropertyValue("--choco-caramel"), accent2);
      if (a[0] + a[1] + a[2] > 120) accent = a;
      if (b[0] + b[1] + b[2] > 100) accent2 = b;
      tone = mix(accent, [255, 255, 255], 0.42);
    } catch (_) {}
  }

  function ensureCanvas() {
    if (canvas) return;
    canvas = document.createElement("canvas");
    canvas.id = "choco-visualizer";
    canvas.setAttribute("aria-hidden", "true");
    canvas.style.cssText =
      "position:absolute;left:0;top:0;width:100%;height:100%;z-index:4;pointer-events:none;display:block;";
    var host = document.querySelector(".main");
    if (host) host.insertBefore(canvas, host.firstChild);
    else document.body.insertBefore(canvas, document.body.firstChild);
    ctx = canvas.getContext("2d", { alpha: true, desynchronized: true });
    resize();
  }

  function resize() {
    if (!canvas) return;
    DPR = Math.min(2, window.devicePixelRatio || 1);
    W = window.innerWidth;
    H = window.innerHeight;
    canvas.width = Math.max(1, Math.round(W * DPR));
    canvas.height = Math.max(1, Math.round(H * DPR));
    ctx.setTransform(DPR, 0, 0, DPR, 0, 0);
  }

  // ---- curve state ----
  var val = new Float32Array(POINTS);
  var target = new Float32Array(POINTS);
  var smooth = new Float32Array(POINTS);
  var slow = new Float32Array(POINTS);
  var slowReady = false;
  var px = new Float32Array(POINTS);
  var py = new Float32Array(POINTS);
  var pyEcho = new Float32Array(POINTS);
  var lastFrame = 0, paletteAt = 0;
  var rafId = 0;
  var clock = 0;
  var globalLevel = 0;

  // bin windows over the 256-bin FFT — music energy mostly lives < 150
  var binLo = new Int32Array(POINTS);
  var binHi = new Int32Array(POINTS);
  (function () {
    var minBin = 1, maxBin = 150;
    for (var i = 0; i < POINTS; i++) {
      var f0 = i / POINTS, f1 = (i + 1) / POINTS;
      var lo = Math.floor(minBin + Math.pow(f0, 1.45) * (maxBin - minBin));
      var hi = Math.ceil(minBin + Math.pow(f1, 1.45) * (maxBin - minBin));
      if (hi <= lo) hi = lo + 1;
      binLo[i] = lo;
      binHi[i] = hi;
    }
  })();

  var GATE = 0.04;   // excursion below this stays flat
  var RANGE = 0.4;   // excursion that maps to a full-height peak

  function computeTargets(sp, playing, gain, dt) {
    var i;
    if (sp && sp.length > 32) {
      var n = sp.length;
      var adapt = 1 - Math.exp(-dt * 1.35); // slow baseline follows the track's average level
      for (i = 0; i < POINTS; i++) {
        var lo = binLo[i], hi = binHi[i];
        if (hi > n) hi = n;
        var sum = 0, mx = 0, cnt = 0;
        for (var b = lo; b < hi; b++) {
          var s = sp[b];
          sum += s;
          if (s > mx) mx = s;
          cnt++;
        }
        if (!cnt) { target[i] = 0; continue; }
        var raw = ((mx * 0.75 + (sum / cnt) * 0.25) / 255) * gain;
        if (!slowReady) slow[i] = raw;
        else slow[i] += (raw - slow[i]) * adapt;
        // Only the part above the rolling average counts — sustained
        // energy stays flat, sudden strong hits punch upward.
        var e = raw - slow[i];
        var v = e > GATE ? (e - GATE) / RANGE : 0;
        v = Math.pow(clamp(v, 0, 1), 1.15) * (0.9 + 0.2 * (i / POINTS));
        target[i] = clamp(v, 0, 1);
      }
      slowReady = true;
    } else if (playing) {
      // No FFT yet: rare synthetic thumps so the line still breathes.
      var t = clock;
      for (i = 0; i < POINTS; i++) {
        var x = i / (POINTS - 1);
        var p1 = Math.pow(Math.max(0, Math.sin(t * 3.1 + x * 7.4)), 22);
        var p2 = Math.pow(Math.max(0, Math.sin(t * 2.3 - x * 11.0 + 1.3)), 26);
        var env = Math.sin(Math.PI * x);
        target[i] = clamp((p1 * 0.9 + p2 * 0.65) * env * (0.4 + 0.4 * gain), 0, 1);
      }
      slowReady = false;
    } else {
      for (i = 0; i < POINTS; i++) target[i] = 0;
      slowReady = false;
    }
  }

  function draw(now) {
    var dt = Math.min(0.05, Math.max(0.001, (now - lastFrame) / 1000));
    lastFrame = now;

    if (now - paletteAt > 2000) { paletteAt = now; refreshPalette(); }

    var st = window.__chocoAudioState || {};
    var playing = !!st.playing;
    var vol = clamp(Number(st.volume) || 0, 0, 1);
    var sp = window.__chocoSpectrum;
    var gain = playing ? 0.35 + 0.75 * Math.pow(vol, 1.05) : 1;

    clock += dt;
    computeTargets(sp, playing, gain, dt);

    // Fast snap up on a hit, fluid drop back down.
    var attack = 1 - Math.exp(-dt * 48);
    var release = 1 - Math.exp(-dt * 8.0);
    var i, sum = 0;
    for (i = 0; i < POINTS; i++) {
      var tv = target[i];
      var cur = val[i];
      cur += (tv - cur) * (tv > cur ? attack : release);
      if (cur < 0.0005) cur = 0;
      val[i] = cur;
      sum += cur;
    }
    globalLevel += (sum / POINTS - globalLevel) * (1 - Math.exp(-dt * 9));

    // Light spatial soften — keep peaks pointy but smooth.
    for (i = 0; i < POINTS; i++) {
      var l = val[i > 0 ? i - 1 : 0];
      var r = val[i < POINTS - 1 ? i + 1 : POINTS - 1];
      smooth[i] = val[i] * 0.8 + (l + r) * 0.1;
    }

    ctx.clearRect(0, 0, W, H);

    var padX = 0;
    var usableW = W;
    var baseY = H - 1;
    var maxH = Math.max(140, H * 0.62);

    for (i = 0; i < POINTS; i++) {
      var u = i / (POINTS - 1);
      px[i] = padX + u * usableW;
      var hgt = Math.pow(smooth[i], 0.9) * maxH;
      py[i] = baseY - hgt;
      pyEcho[i] = baseY - hgt * 0.42;
    }

    // ---- soft floor bloom (full-canvas fill: no hard seam) ----
    var gx = W * 0.5;
    var g = ctx.createRadialGradient(gx, H * 1.02, 0, gx, H * 1.02, Math.max(W * 0.6, H * 0.7));
    var gi = 0.03 + 0.25 * globalLevel;
    g.addColorStop(0, rgba(accent, gi));
    g.addColorStop(0.55, rgba(accent2, gi * 0.4));
    g.addColorStop(1, rgba(accent2, 0));
    ctx.fillStyle = g;
    ctx.fillRect(0, 0, W, H);

    function traceCurve(arr) {
      ctx.beginPath();
      ctx.moveTo(px[0], arr[0]);
      for (var k = 1; k < POINTS; k++) {
        var mx = (px[k - 1] + px[k]) * 0.5;
        var my = (arr[k - 1] + arr[k]) * 0.5;
        ctx.quadraticCurveTo(px[k - 1], arr[k - 1], mx, my);
      }
      ctx.lineTo(px[POINTS - 1], arr[POINTS - 1]);
    }

    // ---- faint echo behind the main line ----
    traceCurve(pyEcho);
    ctx.lineTo(px[POINTS - 1], baseY);
    ctx.lineTo(px[0], baseY);
    ctx.closePath();
    var echoGrad = ctx.createLinearGradient(0, baseY - maxH * 0.42, 0, baseY);
    echoGrad.addColorStop(0, rgba(accent2, 0.04 + 0.14 * globalLevel));
    echoGrad.addColorStop(1, rgba(accent2, 0));
    ctx.fillStyle = echoGrad;
    ctx.fill();
    if (globalLevel > 0.01) {
      traceCurve(pyEcho);
      ctx.strokeStyle = rgba(accent2, 0.1 + 0.25 * globalLevel);
      ctx.lineWidth = 1.2;
      ctx.lineJoin = "round";
      ctx.stroke();
    }

    // ---- main fill under the active curve ----
    ctx.save();
    ctx.globalCompositeOperation = "lighter";
    if (globalLevel > 0.002) {
      traceCurve(py);
      ctx.lineTo(px[POINTS - 1], baseY);
      ctx.lineTo(px[0], baseY);
      ctx.closePath();
      var fillGrad = ctx.createLinearGradient(0, baseY - maxH, 0, baseY);
      fillGrad.addColorStop(0, rgba(accent, 0.22 + 0.36 * globalLevel));
      fillGrad.addColorStop(0.5, rgba(accent2, 0.08 + 0.16 * globalLevel));
      fillGrad.addColorStop(1, rgba(accent2, 0.005));
      ctx.fillStyle = fillGrad;
      ctx.fill();
    }

    // ---- crest line (halo + crisp stroke) ----
    traceCurve(py);
    var strokeGrad = ctx.createLinearGradient(0, 0, W, 0);
    strokeGrad.addColorStop(0, rgba(accent, 0.25));
    strokeGrad.addColorStop(0.14, rgba(accent, 0.8));
    strokeGrad.addColorStop(0.5, rgba(tone, 1));
    strokeGrad.addColorStop(0.86, rgba(accent, 0.8));
    strokeGrad.addColorStop(1, rgba(accent, 0.25));
    ctx.lineJoin = "round";
    ctx.lineCap = "round";
    ctx.strokeStyle = strokeGrad;
    if (globalLevel > 0.004) {
      ctx.globalAlpha = 0.16 + 0.28 * globalLevel;
      ctx.lineWidth = 7 + 8 * globalLevel;
      ctx.stroke();
      ctx.globalAlpha = 0.3 + 0.2 * globalLevel;
      ctx.lineWidth = 3;
      ctx.stroke();
    }
    ctx.globalAlpha = 0.6 + 0.4 * Math.min(1, globalLevel * 4);
    ctx.lineWidth = 1.6 + 1.2 * globalLevel;
    ctx.stroke();
    ctx.restore();

    // ---- baseline floor glow strip (always present, flat when silent) ----
    var baseGrad = ctx.createLinearGradient(0, 0, W, 0);
    baseGrad.addColorStop(0, rgba(accent, 0));
    baseGrad.addColorStop(0.2, rgba(accent, 0.12 + 0.15 * globalLevel));
    baseGrad.addColorStop(0.5, rgba(tone, 0.22 + 0.25 * globalLevel));
    baseGrad.addColorStop(0.8, rgba(accent, 0.12 + 0.15 * globalLevel));
    baseGrad.addColorStop(1, rgba(accent, 0));
    ctx.fillStyle = baseGrad;
    ctx.fillRect(0, baseY - 0.5, W, 1.4);
  }

  function loop(ts) {
    rafId = 0;
    if (!canvas) return;
    rafId = requestAnimationFrame(loop);
    if (document.hidden) return;
    var now = typeof ts === "number" ? ts : performance.now();
    draw(now);
  }

  function startLoop() {
    if (!rafId) rafId = requestAnimationFrame(loop);
  }

  function onVisibility() {
    if (!document.hidden) {
      lastFrame = performance.now();
      startLoop();
    }
  }

  function boot() {
    ensureCanvas();
    refreshPalette();
    window.addEventListener("resize", resize);
    document.addEventListener("choco-theme-changed", function () { setTimeout(refreshPalette, 40); });
    document.addEventListener("pageReady", function () { setTimeout(refreshPalette, 60); });
    window.addEventListener("focus", startLoop);
    document.addEventListener("visibilitychange", onVisibility);
    startLoop();
  }

  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", boot);
  else boot();
})();
