// tiramisu agent - hooks com.oculus.appsafety so its root/binaries checks stay quiet.

var COLOR_END = "\x1b[0m";
var COLOR_BOLD = "\x1b[1m";

var SHADE_A = "\x1b[38;5;236m";
var SHADE_B = "\x1b[38;5;242m";
var SHADE_C = "\x1b[38;5;250m";

console.log("");
console.log(SHADE_A + COLOR_BOLD + " tiramisu safety agent " + COLOR_END);
console.log(SHADE_B + COLOR_BOLD + " anti-root hooks active" + COLOR_END);
console.log("");
function now() {
  try { return Java.use("java.text.SimpleDateFormat")
        .$new("MM-dd HH:mm:ss.SSS").format(Java.use("java.util.Date").$new()); }
  catch (e) { return "" + Date.now(); }
}

function log(tag, msg) {
  var line = now() + " [pid " + Process.id + "] " + tag + " " + msg;
  send(line);
  try { Java.use("android.util.Log").w("tiramisu", tag + " " + msg); } catch (e) {}
}

function dump(o) {
  try {
    if (o === null) return "null";
    var s = o.toString();
    if (s && s.indexOf("@") < 0) return s;
    var cls = o.getClass(); var fs = cls.getDeclaredFields(); var parts = [];
    for (var i = 0; i < fs.length; i++) {
      try { fs[i].setAccessible(true); parts.push(fs[i].getName() + "=" + fs[i].get(o)); } catch (e) {}
    }
    return cls.getSimpleName() + "{" + parts.join(",") + "}";
  } catch (e) { return "<obj>"; }
}

function dumpList(lst) {
  try { var n = lst.size(), out = [];
    for (var i = 0; i < n; i++) out.push(dump(lst.get(i)));
    return "[" + out.join(", ") + "]";
  } catch (e) { return "<list>"; }
}

Java.perform(function () {
  log(" [boot]", "loaded, spoofing checks");

  var SU = Java.use("com.oculus.appsafety.signals.SuperUserSafetySignal");
  var AL = Java.use("java.util.ArrayList");
  SU.checkBinaries.overload('java.util.List').implementation = function (inp) {
    var real = this.checkBinaries(inp);
    log(" [binaries scan]", "server wanted=" + dumpList(inp) + " real found=" + dumpList(real) + " -> returning []");
    return AL.$new();
  };
  SU.checkPackages.overload('java.util.List').implementation = function (inp) {
    var real = this.checkPackages(inp);
    log(" [packages scan]", "server wanted=" + dumpList(inp) + " real found=" + dumpList(real) + " -> returning []");
    return AL.$new();
  };
  SU.collect.implementation = function () {
    var r = this.collect(); log(" [SUPERUSER.collect]", r ? r.toString() : "null"); return r;
  };

  try {
    var FP = Java.use("com.oculus.appsafety.signals.utils.SimpleFileInfoProvider");
    FP.fileExists.implementation = function (p) {
      var real = this.fileExists(p); var spoof = /su$|supersu|ksu|\/data\/adb/i.test(p);
      log("[spoof root (file exists)]", p + " real=" + real + (spoof ? " -> spoofed false" : ""));
      return spoof ? false : real;
    };
    FP.getFileSha256.implementation = function (p) { log(" [root spoof sha256]", p); return this.getFileSha256(p); };
    FP.getFileContentAsString.implementation = function (p, n) { log(" [root spoofer read]", p + " (" + n + "b)"); return this.getFileContentAsString(p, n); };
  } catch (e) { log(" [!]", "fileprovider hook failed: " + e); }

  ["ShellPropsSafetySignal", "SystemPropsSafetySignal"].forEach(function (n) {
    try {
      var C = Java.use("com.oculus.appsafety.signals." + n);
      C.collect.implementation = function () { var r = this.collect(); log("[" + n + "]", r ? r.toString() : "null"); return r; };
    } catch (e) {}
  });

  ["PlatformAttestationBinder", "PlatformAttestationSupplementBinder"].forEach(function (bn) {
    try {
      var B = Java.use("com.oculus.appsafety.PlatformAttestationService$" + bn);
      B.getAttestationToken.overload('[B', 'java.lang.String').implementation = function (nonce, t) {
        var uid = -1, pid = -1, pkgs = "?";
        try {
          var Binder = Java.use("android.os.Binder");
          uid = Binder.getCallingUid(); pid = Binder.getCallingPid();
          var ctx = this.mContext.value; var pm = ctx.getPackageManager();
          var arr = pm.getPackagesForUid(uid);
          if (arr) pkgs = Java.use("java.util.Arrays").toString(arr);
        } catch (e) {}
        var b64 = ""; try { b64 = Java.use("android.util.Base64").encodeToString(nonce, 2); } catch (e) {}
        log(" [attest request]", ">> app asked for attest / root check " + pkgs + " (uid=" + uid + " pid=" + pid + ") type=" + t + " nonce=" + b64);
        var tok = this.getAttestationToken(nonce, t);
        log(" [attestation result]", "<< " + pkgs + " token_len=" + (tok ? tok.length : 0));
        log(" [attestation token]", "" + tok);
        return tok;
      };
    } catch (e) { log(" [!]", bn + " hook failed: " + e); }
  });

  try {
    var PV = Java.use("com.oculus.appsafety.PackageVerifier");
    PV.class.getDeclaredMethods().forEach(function (m) {
      var nm = m.getName();
      if (/verify|check|scan/i.test(nm)) {
        try {
          PV[nm].overloads.forEach(function (ov) {
            ov.implementation = function () {
              log(" [package verification]", nm + "(" + Array.prototype.slice.call(arguments).map(function (a) {
                try { return a === null ? "null" : a.toString(); } catch (e) { return "?"; }
              }).join(", ") + ")");
              return ov.apply(this, arguments);
            };
          });
        } catch (e) {}
      }
    });
  } catch (e) {}

  log(" [ready]", "all hooks installed");
});
