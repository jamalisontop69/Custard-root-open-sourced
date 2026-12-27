package W1;

import J.C0114d;
import J.C0135n0;
import J.Z;
import V1.A;
import V1.C;
import V1.C0216h;
import V1.y;
import Y1.V;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final r f3242o = new r();
    public static final String p = "#!/system/bin/sh\n# TIRAMISU_KSUD_GUARD_V2\nREAL=/data/local/tmp/.tiramisu/ksud.real\ncase \"$1\" in\n  soft-reboot|reboot)\n    echo \"[tiramisu] $1 suppressed; TIRAMISU never auto-reboots the headset\"\n    exit 0\n    ;;\n  late-load)\n    PATH=\"/system/bin:/system/xbin:/vendor/bin\"\n    export PATH\n    exec \"$REAL\" \"$@\"\n    ;;\nesac\nexec \"$REAL\" \"$@\"\n";
    public final C0135n0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0135n0 f3243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0135n0 f3244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f3245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f3246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f3247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T.q f3248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f3249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SimpleDateFormat f3251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p050s1.j f3252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f3253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p050s1.j f3254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f3255n;

    public r() {
        o oVar = o.f3234h;
        Z z2 = Z.f1892m;
        this.a = C0114d.M(oVar, z2);
        this.f3243b = C0114d.M(Boolean.FALSE, z2);
        this.f3244c = C0114d.M("", z2);
        this.f3245d = C0114d.M("", z2);
        this.f3246e = C0114d.M(null, z2);
        this.f3247f = C0114d.M(null, z2);
        this.f3248g = new T.q();
        this.f3250i = new AtomicBoolean(false);
        this.f3251j = new SimpleDateFormat("h:mm:ss a", Locale.US);
        this.f3252k = S1.b.K(new C0216h(2));
        this.f3254m = S1.b.K(new C0216h(3));
        this.f3255n = new AtomicBoolean(false);
    }

    public static String A(Context context, String str) {
        Object objT;
        try {
            objT = L1.i.r0(b.a.l(context, str, "(su -c id 2>/dev/null || /data/adb/ksu/bin/su -c id 2>/dev/null || /data/local/tmp/su -c id 2>/dev/null || /system/bin/su -c id 2>/dev/null)", 20).f3205b).toString();
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = "";
        }
        return (String) objT;
    }

    public static boolean K() {
        Object objT;
        try {
            objT = S0.h.a;
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = null;
        }
        Context context = (Context) objT;
        if (context == null || !L(context)) {
            return v();
        }
        return true;
    }

    public static boolean L(Context context) {
        F1.j.e(context, "context");
        String strK = k(context);
        if (strK == null) {
            return false;
        }
        return L1.i.a0(A(context, strK), "uid=0", false);
    }

    public static String M(Context context, String str) {
        p050s1.h hVarT;
        if (str.length() == 0) {
            return null;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("fugu/targets.json");
            F1.j.d(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, L1.a.a), 8192);
            try {
                String strN = p031l0.c.N(bufferedReader);
                H1.a.n(bufferedReader, null);
                JSONArray jSONArray = new JSONObject(strN).getJSONArray("targets");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    if (F1.j.a(jSONObject.optString("incremental"), str)) {
                        String strOptString = jSONObject.optString("status", "OK");
                        F1.j.d(strOptString, "optString(...)");
                        Locale locale = Locale.US;
                        F1.j.d(locale, "US");
                        String upperCase = strOptString.toUpperCase(locale);
                        F1.j.d(upperCase, "toUpperCase(...)");
                        if (upperCase.equals("PATCHED")) {
                            return null;
                        }
                        return jSONObject.getString("name");
                    }
                }
                hVarT = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    H1.a.n(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            hVarT = S0.h.t(th3);
        }
        return (String) (hVarT instanceof p050s1.h ? null : hVarT);
    }

    public static File a(Context context, String str, String str2) throws IOException {
        File file = new File(context.getFilesDir(), "root-staging");
        file.mkdirs();
        File file2 = new File(file, str2);
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                F1.j.b(inputStreamOpen);
                p031l0.c.o(inputStreamOpen, fileOutputStream);
                H1.a.n(fileOutputStream, null);
                H1.a.n(inputStreamOpen, null);
                return file2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    H1.a.n(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                H1.a.n(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    public static String b() {
        Object objT;
        try {
            objT = L1.i.r0(K1.j.P(new File("/proc/sys/kernel/random/boot_id"))).toString();
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = "";
        }
        return (String) objT;
    }

    public static final boolean c(ArrayList arrayList, r rVar, Context context, String str, String str2, String str3, String str4) {
        try {
            rVar.getClass();
            arrayList.add(new p(a(context, str, str2), str3, str4));
            return true;
        } catch (Throwable th) {
            rVar.w("ERR", "bundled asset missing: " + str + " (" + th.getMessage() + ")");
            return false;
        }
    }

    public static final boolean d(ArrayList arrayList, String str, r rVar, String str2, String str3, String str4) {
        File file = new File(str, str2);
        if (!file.isFile()) {
            rVar.w("ERR", "bundled payload missing: ".concat(str2));
            file = null;
        }
        if (file == null) {
            return false;
        }
        arrayList.add(new p(file, str3, str4));
        return true;
    }

    public static n e(Context context, String str) {
        Object objT;
        try {
            objT = b.a.l(context, str, "printf 'DEV=%s\\nINC=%s\\nKER=%s\\n' \"$(getprop ro.product.device)\" \"$(getprop ro.build.version.incremental)\" \"$(uname -r)\"", 20).f3205b;
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = "";
        }
        Iterator it = L1.i.i0((String) objT).iterator();
        String lowerCase = "";
        String string = lowerCase;
        String string2 = string;
        while (it.hasNext()) {
            String string3 = L1.i.r0((String) it.next()).toString();
            if (L1.p.X(string3, "DEV=")) {
                lowerCase = L1.i.r0(L1.i.l0(string3, "DEV=")).toString();
            } else if (string3.startsWith("INC=")) {
                string = L1.i.r0(L1.i.l0(string3, "INC=")).toString();
            } else if (string3.startsWith("KER=")) {
                string2 = L1.i.r0(L1.i.l0(string3, "KER=")).toString();
            }
        }
        if (lowerCase.length() == 0 && string.length() == 0 && string2.length() == 0) {
            String str2 = Build.DEVICE;
            if (str2 == null) {
                str2 = "";
            }
            Locale locale = Locale.US;
            F1.j.d(locale, "US");
            lowerCase = str2.toLowerCase(locale);
            F1.j.d(lowerCase, "toLowerCase(...)");
            String str3 = Build.VERSION.INCREMENTAL;
            string = str3 == null ? "" : str3;
            String property = System.getProperty("os.version");
            string2 = property != null ? property : "";
        }
        Locale locale2 = Locale.US;
        F1.j.d(locale2, "US");
        String lowerCase2 = lowerCase.toLowerCase(locale2);
        F1.j.d(lowerCase2, "toLowerCase(...)");
        return new n(lowerCase2, string, string2);
    }

    public static String k(Context context) {
        Object objT;
        try {
            b bVar = b.a;
            Context applicationContext = context.getApplicationContext();
            F1.j.d(applicationContext, "getApplicationContext(...)");
            objT = bVar.f(applicationContext);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = null;
        }
        return (String) objT;
    }

    public static String n(String str, String str2) {
        List listF;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("\\r?\\n");
            F1.j.d(patternCompile, "compile(...)");
            L1.i.m0(0);
            Matcher matcher = patternCompile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(iEnd, str.length()).toString());
                listF = arrayList;
            } else {
                listF = S1.a.F(str.toString());
            }
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                String string = L1.i.r0((String) it.next()).toString();
                if (string.length() > 0) {
                    if (string.length() <= 140) {
                        return string;
                    }
                    String strSubstring = string.substring(0, 139);
                    F1.j.d(strSubstring, "substring(...)");
                    return strSubstring.concat("...");
                }
            }
        }
        return str2;
    }

    public static String o(n nVar) {
        boolean zA;
        String str;
        String str2 = nVar.a;
        boolean zA2 = F1.j.a(str2, "panther");
        String str3 = nVar.f3232b;
        if (zA2) {
            str = "4183210024500610";
            zA = F1.j.a(str3, "4183210024500610");
        } else {
            if (!F1.j.a(str2, "eureka")) {
                if (str2.length() == 0) {
                    str2 = "unknown";
                }
                return "Unsupported device \"" + ((Object) str2) + "\": profiles exist only for panther (Quest 3S) and eureka (Quest 3).";
            }
            zA = F1.j.a(str3, "53145330037100520") || F1.j.a(str3, "52433670036000520");
            str = "53145330037100520 or 52433670036000520";
        }
        String str4 = nVar.f3233c;
        if (!L1.p.X(str4, "5.10.")) {
            return "Unsupported kernel \"" + ((Object) (str4.length() != 0 ? str4 : "unknown")) + "\": payloads target the 5.10 series.";
        }
        if (zA) {
            return null;
        }
        return "Unsupported firmware incremental \"" + ((Object) (str3.length() != 0 ? str3 : "unknown")) + "\" for " + str2 + " (expected " + str + ").";
    }

    public static boolean v() {
        Object objT;
        try {
            p050s1.f fVarU = S0.h.u("id");
            boolean zBooleanValue = ((Boolean) fVarU.f6499h).booleanValue();
            String str = (String) fVarU.f6500i;
            boolean z2 = false;
            if (zBooleanValue && L1.i.a0(str, "uid=0", false)) {
                z2 = true;
            }
            objT = Boolean.valueOf(z2);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Object obj = Boolean.FALSE;
        if (objT instanceof p050s1.h) {
            objT = obj;
        }
        return ((Boolean) objT).booleanValue();
    }

    public final boolean B(Context context, String str) {
        String property;
        String str2;
        F1.j.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        S0.h.a = applicationContext;
        this.f3249h = false;
        String str3 = this.f3253l;
        if (str3 == null) {
            str3 = applicationContext.getApplicationInfo().nativeLibraryDir;
        }
        this.f3253l = str3;
        D(null);
        i.f3217i.getClass();
        i iVarE = b.e();
        if ((iVarE != null && (iVarE == i.f3218j || iVarE == i.f3219k)) || ((property = System.getProperty("os.version")) != null && property.startsWith("4.19."))) {
            F1.j.b(applicationContext);
            if (i(applicationContext, str, null)) {
                b bVar = b.a;
                try {
                    return C(applicationContext, str, false);
                } finally {
                    if (this.f3249h) {
                        bVar.l(applicationContext, str, "pkill -x tiramisu-q2 2>/dev/null; true", 15);
                    }
                }
            }
            D("Staging failed - see console.");
            String strQ = q();
            F1.j.b(strQ);
            w("ERR", strQ);
            return false;
        }
        F1.j.b(applicationContext);
        n nVarE = e(applicationContext, str);
        String strO = o(nVarE);
        if (strO != null) {
            D(strO);
            w("ERR", strO);
            return false;
        }
        String strM = M(applicationContext, nVarE.f3232b);
        String str4 = strM == null ? "q3_52433670036000520" : strM;
        F("Staging payloads...");
        if (!i(applicationContext, str, str4)) {
            D("Staging failed - see console.");
            String strQ2 = q();
            F1.j.b(strQ2);
            w("ERR", strQ2);
            return false;
        }
        try {
            str2 = str4;
            try {
                S1.a.S(applicationContext, str, new q(2, this, r.class, "log", "log(Ljava/lang/String;Ljava/lang/String;)V", 0, 0));
            } catch (Throwable th) {
                th = th;
                S0.h.t(th);
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = str4;
        }
        if (F1.j.a(nVarE.f3232b, "52433670036000520")) {
            if (f(applicationContext, str, false, str2) != 0) {
                return false;
            }
            g(applicationContext, str);
            if (O(applicationContext, str, 2000L)) {
                return true;
            }
            x(applicationContext, str);
            return false;
        }
        int iH = h(applicationContext, str, false);
        if (iH == 2) {
            E(b());
            return false;
        }
        if (iH == 0 && O(applicationContext, str, 2000L)) {
            N(applicationContext, str);
            return true;
        }
        x(applicationContext, str);
        w("INFO", "main route did not answer - trying the alternate chain");
        if (f(applicationContext, str, true, "q3_52433670036000520") != 0) {
            return false;
        }
        g(applicationContext, str);
        if (O(applicationContext, str, 2000L)) {
            return true;
        }
        x(applicationContext, str);
        return false;
    }

    public final boolean C(Context context, String str, boolean z2) {
        String strConcat;
        String str2;
        String str3;
        String strB = b();
        b bVar = b.a;
        String string = L1.i.r0(bVar.l(context, str, "cat /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 30).f3205b).toString();
        if (strB.length() > 0 && strB.equals(string) && !z2) {
            w("WARN", "root path already attempted this boot (" + L1.i.q0(strB, 8) + ") - reboot the headset before trying again");
            E(strB);
            D("This boot already ran the root path. Reboot before trying again.");
            return false;
        }
        F("Checking compatibility...");
        String strN = n(bVar.l(context, str, "uname -r 2>/dev/null", 20).f3205b, "");
        String strN2 = n(bVar.l(context, str, "getprop ro.build.version.incremental 2>/dev/null", 20).f3205b, "");
        if (!L1.i.a0(strN, "4.19.325-cip132-st16-g78e749c3966f", false) || (!F1.j.a(strN2, "52371960023100150") && !F1.j.a(strN2, "52371960021400150"))) {
            w("ERR", "q2 root path is not compatible with kernel '" + strN + "' build '" + strN2 + "'");
            D("unsupported kernel or build for the Quest 2 root path");
            return false;
        }
        if (!L1.i.a0(bVar.l(context, str, "test -x /data/local/tmp/.tiramisu/tiramisu-q2 && test -x /data/local/tmp/.tiramisu/tiramisu-q2-exploit && test -x /data/local/tmp/.tiramisu/root_setup.sh && test -x /data/local/tmp/.tiramisu/post_setup.sh && test -f /data/local/tmp/.tiramisu/susfs_guard_lkm.ko && echo READY || echo MISSING", 20).f3205b, "READY", false)) {
            w("WARN", "staged q2 payload missing - restaging");
            if (!i(context, str, null)) {
                D("Staging failed - see console.");
                String strQ = q();
                F1.j.b(strQ);
                w("ERR", strQ);
                return false;
            }
        }
        if (z2) {
            w("WARN", "force retry at user request - clearing stale q2 helper");
            bVar.l(context, str, "pkill -x tiramisu-q2 2>/dev/null; true", 30);
        }
        F("Running the KASLR leak...");
        bVar.l(context, str, "rm -f /data/local/tmp/.tiramisu/q2-leak.out 2>/dev/null; true", 20);
        a aVarL = bVar.l(context, str, "echo 1 > /sys/kernel/tracing/tracing_on 2>/dev/null; /data/local/tmp/.tiramisu/tiramisu-q2 > /data/local/tmp/.tiramisu/q2-leak.out 2>&1; echo __LEAK_RC=$?", 120);
        Pattern patternCompile = Pattern.compile("__LEAK_RC=(-?\\d+)");
        F1.j.d(patternCompile, "compile(...)");
        String str4 = aVarL.f3205b;
        F1.j.e(str4, "input");
        Matcher matcher = patternCompile.matcher(str4);
        F1.j.d(matcher, "matcher(...)");
        L1.e eVarG = p031l0.c.g(matcher, 0, str4);
        Integer numY = (eVarG == null || (str3 = (String) ((L1.d) eVarG.a()).get(1)) == null) ? null : L1.p.Y(str3);
        String str5 = bVar.l(context, str, "cat /data/local/tmp/.tiramisu/q2-leak.out 2>/dev/null", 20).f3205b;
        if (!L1.i.g0(str5)) {
            str4 = str5;
        }
        boolean z3 = L1.i.a0(str4, "kbase gate:", false) || L1.i.a0(str4, "refusing to touch kgsl", false);
        boolean zA0 = L1.i.a0(str4, "kbase gate ok:", false);
        L1.e eVarA = j.a.a(str4, 0);
        if (eVarA == null) {
            strConcat = null;
        } else {
            String lowerCase = ((String) ((L1.d) eVarA.a()).get(1)).toLowerCase(Locale.ROOT);
            F1.j.d(lowerCase, "toLowerCase(...)");
            strConcat = "0x".concat(lowerCase);
        }
        Long lZ = strConcat != null ? L1.p.Z(L1.i.l0(strConcat, "0x"), 16) : null;
        boolean z4 = lZ != null && lZ.longValue() >= 0 && lZ.longValue() < 274877906944L && (lZ.longValue() & 2097151) == 0;
        if (numY == null || numY.intValue() != 0 || z3 || !zA0 || !z4) {
            if (str4.length() == 0) {
                str4 = "KASLR leak produced no output (exit " + aVarL.a + ")";
            }
            y("q2", str4, true);
            if (numY == null) {
                str2 = "KASLR leak helper did not report an exit code";
            } else if (numY.intValue() != 0) {
                str2 = "KASLR leak helper exited " + numY;
            } else if (z3) {
                str2 = "KASLR leak helper rejected the base";
            } else {
                str2 = !zA0 ? "KASLR leak helper did not confirm the kbase gate" : "KASLR leak produced an invalid KASLR slide";
            }
            D(str2 + " - refusing to run the root flow.");
            String strQ2 = q();
            F1.j.b(strQ2);
            w("ERR", strQ2);
            return false;
        }
        F1.j.b(strConcat);
        w("OK", "KASLR slide ".concat(strConcat));
        w("EXEC", "leak log: /data/local/tmp/.tiramisu/q2-leak.out");
        bVar.l(context, str, "cat /proc/sys/kernel/random/boot_id > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null; true", 30);
        F("Running the root flow...");
        a aVarL2 = bVar.l(context, str, "cd /data/local/tmp/.tiramisu && ./tiramisu-q2-exploit " + strConcat + " /data/local/tmp/.tiramisu/root_setup.sh > /data/local/tmp/.tiramisu/q2-exploit.out 2>&1; echo __EXPLOIT_RC=$?", 240);
        a aVarL3 = bVar.l(context, str, "tail -n 16 /data/local/tmp/.tiramisu/q2-exploit.out 2>/dev/null", 20);
        String string2 = L1.i.r0(bVar.l(context, str, "grep -c '^kernelsu ' /proc/modules 2>/dev/null", 20).f3205b).toString();
        boolean z5 = string2.length() > 0 && !string2.equals("0");
        String str6 = aVarL3.f3205b;
        if (!L1.i.g0(str6)) {
            y("q2", str6, !z5);
        }
        if (!z5) {
            if (aVarL2.a == -9) {
                w("WARN", "root flow timed out after 240 s");
            }
            D("root flow did not load the kernelsu module - see console");
            String strQ3 = q();
            F1.j.b(strQ3);
            w("ERR", strQ3);
            return false;
        }
        w("OK", "kernelsu module live");
        F("Waiting for su...");
        if (!O(context, str, 1000L)) {
            D("module loaded but su did not answer uid 0 - reboot before retrying");
            String strQ4 = q();
            F1.j.b(strQ4);
            w("ERR", strQ4);
            return false;
        }
        F("Finalizing SukiSU under enforcing SELinux...");
        a aVarL4 = bVar.l(context, str, "/system/bin/su -c \"sh /data/local/tmp/.tiramisu/post_setup.sh\" > /data/local/tmp/.tiramisu/post-stage.out 2>&1; echo __POST_RC=$?", 240);
        a aVarL5 = bVar.l(context, str, "grep -q 'tiramisu stage complete' /data/local/tmp/.tiramisu/post-stage.out && grep -q 'sepolicy_ok=true' /data/local/tmp/.tiramisu/post-stage.out && grep -q 'enforce=1' /data/local/tmp/.tiramisu/post-stage.out && echo OK || echo FAILED", 20);
        String str7 = bVar.l(context, str, "tail -n 24 /data/local/tmp/.tiramisu/post-stage.out 2>/dev/null", 20).f3205b;
        boolean zG0 = L1.i.g0(str7);
        String str8 = aVarL4.f3205b;
        if (zG0) {
            str7 = str8;
        }
        boolean z6 = L1.i.a0(str8, "__POST_RC=0", false) && L1.i.a0(aVarL5.f3205b, "OK", false);
        if (!L1.i.g0(str7)) {
            y("stage", str7, !z6);
        }
        if (!z6) {
            if (aVarL4.a == -9) {
                w("WARN", "post stage timed out after 240 s");
            }
            D("SukiSU post stage failed - see console");
            String strQ5 = q();
            F1.j.b(strQ5);
            w("ERR", strQ5);
            return false;
        }
        if (j(context, str)) {
            w("OK", "SukiSU live - SELinux enforcing - su verified");
            return true;
        }
        D("su verification failed after post stage - reboot before retrying");
        String strQ6 = q();
        F1.j.b(strQ6);
        w("ERR", strQ6);
        return false;
    }

    public final void D(String str) {
        this.f3246e.setValue(str);
    }

    public final void E(String str) {
        this.f3247f.setValue(str);
    }

    public final void F(String str) {
        F1.j.e(str, "<set-?>");
        this.f3244c.setValue(str);
    }

    public final void G() {
        this.f3243b.setValue(Boolean.TRUE);
    }

    public final boolean H(long j2) {
        if (this.f3249h) {
            return false;
        }
        try {
            Thread.sleep(j2);
            return !this.f3249h;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final void I(Context context, boolean z2) {
        F1.j.e(context, "context");
        if (r() == o.f3235i) {
            return;
        }
        AtomicBoolean atomicBoolean = this.f3250i;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                J(context, z2);
            } finally {
                atomicBoolean.set(false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    public final void J(Context context, final boolean z2) {
        String str;
        final Context applicationContext = context.getApplicationContext();
        S0.h.a = applicationContext;
        E(null);
        this.f3249h = false;
        String str2 = this.f3253l;
        if (str2 == null) {
            str2 = applicationContext.getApplicationInfo().nativeLibraryDir;
        }
        this.f3253l = str2;
        boolean zS = s();
        o oVar = o.f3237k;
        if (!zS && (!p().exists() || !p().canExecute())) {
            D("runner binary missing from the install");
            this.a.setValue(oVar);
            w("ERR", "runner binary missing - reinstall the app");
            return;
        }
        String property = System.getProperty("os.version");
        if (property == null) {
            property = "";
        }
        if (((i) this.f3254m.getValue()) == null) {
            str = "unsupported device '" + Build.DEVICE + "'";
        } else if (s()) {
            if (property.startsWith("4.19.")) {
                str = null;
            } else {
                str = "the q2 root path targets the 4.19 kernel tree (found '" + property + "')";
            }
        } else if (property.startsWith("5.10.")) {
            str = null;
        } else {
            str = "unexpected kernel '" + property + "' - profiles are built for 5.10";
        }
        if (str != null) {
            D(str);
            this.a.setValue(oVar);
            w("ERR", str);
            return;
        }
        D(null);
        this.f3245d.setValue("");
        this.a.setValue(o.f3235i);
        F("Connecting to adb...");
        w("EXEC", "starting runner");
        new Thread(new Runnable() { // from class: W1.l
            @Override // java.lang.Runnable
            public final void run() {
                String str3;
                String str4;
                String str5;
                n nVar;
                boolean zO;
                r rVar = this.f3226h;
                Context context2 = applicationContext;
                boolean z3 = z2;
                try {
                    F1.j.b(context2);
                    rVar.getClass();
                    String strK = r.k(context2);
                    if (strK == null) {
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.l("headset adb not connected - pair in the ADB tab");
                        return;
                    }
                    if (rVar.f3249h) {
                        return;
                    }
                    rVar.w("INFO", "adb connected: ".concat(strK));
                    if (rVar.j(context2, strK)) {
                        rVar.w("OK", "su already live this boot");
                        rVar.m(rVar.z(context2, strK) ? "Root complete - su verified - SukiSU installed - no reboot performed." : "Root complete - su verified - manager install failed (see console) - no reboot performed.");
                        return;
                    }
                    if (rVar.f3249h) {
                        return;
                    }
                    n nVarE = r.e(context2, strK);
                    String str6 = nVarE.a;
                    String str7 = "?";
                    if (str6.length() == 0) {
                        str6 = "?";
                    }
                    String str8 = nVarE.f3232b;
                    if (str8.length() == 0) {
                        str8 = "?";
                    }
                    String str9 = nVarE.f3233c;
                    if (str9.length() != 0) {
                        str7 = str9;
                    }
                    rVar.w("INFO", "device " + ((Object) str6) + " - build " + ((Object) str8) + " - kernel " + ((Object) str7));
                    if (rVar.s()) {
                        rVar.F("Staging payloads...");
                        if (!rVar.i(context2, strK, null)) {
                            if (rVar.f3249h) {
                                return;
                            }
                            rVar.l("Staging failed - see console.");
                            return;
                        }
                        b bVar = b.a;
                        try {
                            boolean zC = rVar.C(context2, strK, z3);
                            if (rVar.f3249h) {
                                bVar.l(context2, strK, "pkill -x tiramisu-q2 2>/dev/null; true", 15);
                            }
                            if (rVar.f3249h) {
                                return;
                            }
                            if (zC) {
                                rVar.m(rVar.z(context2, strK) ? "Root complete - su verified - SukiSU installed - no reboot performed." : "Root complete - su verified - manager install failed (see console) - no reboot performed.");
                                return;
                            }
                            String strQ = rVar.q();
                            if (strQ == null) {
                                strQ = "Root failed - see console.";
                            }
                            rVar.l(strQ);
                            return;
                        } catch (Throwable th) {
                            if (!rVar.f3249h) {
                                throw th;
                            }
                            bVar.l(context2, strK, "pkill -x tiramisu-q2 2>/dev/null; true", 15);
                            throw th;
                        }
                    }
                    String strO = r.o(nVarE);
                    if (strO != null) {
                        rVar.w("WARN", "[root] gate: ".concat(strO));
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.l(strO);
                        return;
                    }
                    String strM = r.M(context2, nVarE.f3232b);
                    String str10 = strM == null ? "q3_52433670036000520" : strM;
                    rVar.F("Staging payloads...");
                    if (!rVar.i(context2, strK, str10)) {
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.l("Staging failed - see console.");
                        return;
                    }
                    if (rVar.f3249h) {
                        return;
                    }
                    try {
                        str3 = "q3_52433670036000520";
                        str4 = "WARN";
                        str5 = "Root complete - su verified - manager install failed (see console) - no reboot performed.";
                        nVar = nVarE;
                        try {
                            S1.a.S(context2, strK, new q(2, rVar, r.class, "log", "log(Ljava/lang/String;Ljava/lang/String;)V", 0, 1));
                        } catch (Throwable th2) {
                            th = th2;
                            S0.h.t(th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str3 = "q3_52433670036000520";
                        str4 = "WARN";
                        str5 = "Root complete - su verified - manager install failed (see console) - no reboot performed.";
                        nVar = nVarE;
                    }
                    if (F1.j.a(nVar.f3232b, "52433670036000520")) {
                        rVar.w("INFO", "running alternate chain for ".concat(strM == null ? str3 : strM));
                        rVar.F("Running alternate chain...");
                        int iF = rVar.f(context2, strK, z3, strM == null ? str3 : strM);
                        if (iF == 2) {
                            rVar.E(r.b());
                            if (rVar.f3249h) {
                                return;
                            }
                            rVar.l("This boot already ran the root chain - reboot the headset before trying again.");
                            return;
                        }
                        if (iF != 0) {
                            if (rVar.f3249h) {
                                return;
                            }
                            rVar.l("Alternate chain did not complete - see console.");
                            return;
                        }
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.F("Root adb ready - running KernelSU stage as uid 0...");
                        if (!rVar.g(context2, strK)) {
                            rVar.w(str4, "root stage did not report full success");
                        }
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.F("Waiting for su...");
                        boolean zO2 = rVar.O(context2, strK, 2000L);
                        if (rVar.f3249h) {
                            return;
                        }
                        if (zO2) {
                            rVar.m(rVar.z(context2, strK) ? "Root complete via alternate chain - su verified - SukiSU installed - no reboot performed." : "Root complete via alternate chain - su verified - manager install failed (see console) - no reboot performed.");
                            return;
                        } else {
                            rVar.x(context2, strK);
                            rVar.l("Root stage ran but su did not answer - reboot the headset before trying again; loader output is in the console.");
                            return;
                        }
                    }
                    String str11 = str4;
                    rVar.F("Launching root engine...");
                    int iH = rVar.h(context2, strK, z3);
                    if (iH == 2) {
                        rVar.E(r.b());
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.l("This boot already ran the root engine - reboot the headset, re-enable Wireless debugging, then tap Root.");
                        return;
                    }
                    if (iH == 0) {
                        rVar.F("Waiting for su...");
                        zO = rVar.O(context2, strK, 2000L);
                    } else {
                        rVar.w(str11, "main engine launch did not start");
                        zO = false;
                    }
                    if (rVar.f3249h) {
                        return;
                    }
                    if (zO) {
                        String strN = rVar.N(context2, strK);
                        rVar.m(strN != null ? L1.i.a0(strN, "manager_install_ok=true", false) : rVar.z(context2, strK) ? "Root complete - su verified - SukiSU installed - no reboot performed." : str5);
                        return;
                    }
                    rVar.x(context2, strK);
                    rVar.w("INFO", "main route did not answer - trying the alternate chain");
                    rVar.F("Running alternate chain...");
                    int iF2 = rVar.f(context2, strK, true, str3);
                    if (iF2 == 2) {
                        rVar.E(r.b());
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.l("This boot already ran the root engine - reboot the headset before trying again.");
                        return;
                    }
                    if (iF2 != 0) {
                        if (rVar.f3249h) {
                            return;
                        }
                        rVar.l("Main route and alternate chain did not complete - see console.");
                        return;
                    }
                    if (rVar.f3249h) {
                        return;
                    }
                    rVar.F("Root adb ready - running KernelSU stage as uid 0...");
                    if (!rVar.g(context2, strK)) {
                        rVar.w(str11, "root stage did not report full success");
                    }
                    if (rVar.f3249h) {
                        return;
                    }
                    rVar.F("Waiting for su...");
                    boolean zO3 = rVar.O(context2, strK, 2000L);
                    if (rVar.f3249h) {
                        return;
                    }
                    if (zO3) {
                        rVar.m(rVar.z(context2, strK) ? "Root complete via alternate chain - su verified - SukiSU installed - no reboot performed." : "Root complete via alternate chain - su verified - manager install failed (see console) - no reboot performed.");
                    } else {
                        rVar.x(context2, strK);
                        rVar.l("Alternate chain ran but su did not answer - reboot the headset before trying again; loader output is in the console.");
                    }
                } catch (Exception e2) {
                    rVar.getClass();
                    if (rVar.f3249h) {
                        return;
                    }
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "runner crashed";
                    }
                    rVar.D(message);
                    rVar.a.setValue(o.f3237k);
                    String message2 = e2.getMessage();
                    rVar.w("ERR", message2 != null ? message2 : "runner crashed");
                }
            }
        }).start();
    }

    public final String N(Context context, String str) {
        for (int i2 = 0; i2 < 45; i2++) {
            String string = L1.i.r0(b.a.l(context, str, "grep -F '[+] tiramisu stage complete:' /data/local/tmp/.tiramisu/run-out.txt 2>/dev/null | tail -n 1", 20).f3205b).toString();
            if (string.length() > 0) {
                w("OK", "stage: ".concat(string));
                return string;
            }
            if (!H(1000L)) {
                return null;
            }
        }
        return null;
    }

    public final boolean O(Context context, String str, long j2) {
        String str2 = "";
        int i2 = 0;
        while (i2 < 900 && H(j2)) {
            String strA = A(context, str);
            if (L1.i.a0(strA, "uid=0", false)) {
                y("su", strA, false);
                return true;
            }
            if (strA.length() == 0) {
                strA = "no su response";
            }
            if (i2 == 0 || i2 == 14 || !strA.equals(str2)) {
                y("su", strA, true);
            }
            i2++;
            str2 = strA;
        }
        return false;
    }

    public final int f(Context context, String str, boolean z2, String str2) {
        String strB = b();
        b bVar = b.a;
        String string = L1.i.r0(bVar.l(context, str, "cat /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 30).f3205b).toString();
        if (strB.length() > 0 && strB.equals(string) && !z2) {
            w("WARN", "alternate chain already attempted this boot (" + L1.i.q0(strB, 8) + ") - reboot the headset before trying again");
            return 2;
        }
        if (strB.length() == 0) {
            w("WARN", "boot_id unreadable locally - boot guard skipped");
        }
        if (z2) {
            F("Clearing previous chain processes...");
            w("WARN", "force retry at user request - clearing stale chain processes");
            bVar.l(context, str, "pkill -x fugu 2>/dev/null; pkill -x dfpoison 2>/dev/null; pkill -f 'q3.Stager' 2>/dev/null; true", 30);
        }
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_]{3,64}");
        F1.j.d(patternCompile, "compile(...)");
        if (!patternCompile.matcher(str2).matches()) {
            w("ERR", "invalid bundled target '" + str2 + "'");
            return 1;
        }
        if (!L1.i.a0(bVar.l(context, str, "test -f /data/local/tmp/.tiramisu/fugu/targets/" + str2 + ".json && test -f /data/local/tmp/.tiramisu/fugu/targets/" + str2 + "/init.insmod.cfg && echo READY || echo MISSING", 30).f3205b, "READY", false)) {
            w("WARN", "staged target " + str2 + " missing - restaging");
            if (!i(context, str, str2)) {
                return 1;
            }
        }
        F("Running alternate chain for " + str2 + " (about 60-90 s)...");
        a aVarL = bVar.l(context, str, "cat /proc/sys/kernel/random/boot_id > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null; rm -f /data/local/tmp/.tiramisu/run-out.txt; /system/bin/sh /data/local/tmp/.tiramisu/fugu-root.sh " + str2 + " > /data/local/tmp/.tiramisu/run-out.txt 2>&1; echo FUGU_EXIT=$? >> /data/local/tmp/.tiramisu/run-out.txt", 180);
        a aVarL2 = bVar.l(context, str, "tail -n 12 /data/local/tmp/.tiramisu/run-out.txt 2>/dev/null", 30);
        String str3 = aVarL.f3205b;
        int i2 = aVarL2.a;
        String str4 = aVarL2.f3205b;
        String str5 = (i2 != 0 || L1.i.r0(str4).toString().length() <= 0) ? str3 : str4;
        boolean z3 = aVarL.a == -9;
        if (i2 == 0 && L1.i.r0(str4).toString().length() > 0) {
            y("fugu", str4, false);
        } else if (L1.i.r0(str3).toString().length() > 0) {
            y("fugu", str3, true);
        }
        if (z3) {
            w("WARN", "alternate chain timed out after 180 s");
            return 1;
        }
        if (!L1.i.a0(str4, "root adb ready", false) || !L1.i.a0(str4, "FUGU_EXIT=0", false)) {
            w("WARN", "alternate chain did not report root adb ready (" + n(str5, "no output") + ")");
            return 1;
        }
        String string2 = L1.i.r0(bVar.l(context, str, "id", 30).f3205b).toString();
        y("fugu", string2, !L1.i.a0(string2, "uid=0", false));
        if (string2.length() == 0 || !L1.i.a0(string2, "uid=0", false)) {
            w("WARN", "adb shell is not uid 0 after alternate chain");
            return 1;
        }
        w("INFO", "alternate chain complete (" + str2 + ") - root adb ready - no reboot issued");
        return 0;
    }

    public final boolean g(Context context, String str) {
        F("Running KernelSU stage as uid 0...");
        a aVarL = b.a.l(context, str, "TIRAMISU_STAGE_DIR=/data/local/tmp/.tiramisu TIRAMISU_KMI=android12-5.10 /data/local/tmp/.tiramisu/tiramisu-root", 180);
        int i2 = aVarL.a;
        boolean z2 = i2 == 0;
        String strF = aVarL.f3205b;
        if (strF.length() == 0) {
            strF = B.j.f("helper exited ", i2);
        }
        y("helper", strF, !z2);
        if (!z2) {
            w("WARN", "root stage exited nonzero or timed out (code " + i2 + ")");
        }
        return z2;
    }

    public final int h(Context context, String str, boolean z2) {
        String strB = b();
        b bVar = b.a;
        String string = L1.i.r0(bVar.l(context, str, "cat /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 30).f3205b).toString();
        if (strB.length() > 0 && strB.equals(string) && !z2) {
            w("WARN", "root engine already attempted this boot (" + L1.i.q0(strB, 8) + ") - reboot the headset before trying again; running it twice in one boot can crash or restart VR");
            return 2;
        }
        if (strB.length() == 0) {
            w("WARN", "boot_id unreadable locally - boot guard skipped");
        }
        if (z2) {
            F("Clearing previous attempt...");
            w("WARN", "force retry at user request - clearing stale root processes");
            bVar.l(context, str, "pkill -x engine 2>/dev/null; pkill -x tiramisu 2>/dev/null; pkill -x tiramisu-root 2>/dev/null; pkill -x tiramisu-q2 2>/dev/null; true", 30);
        }
        bVar.l(context, str, "rm -f /data/local/tmp/.tiramisu/run-out.txt /data/local/tmp/.tiramisu/boot.pid 2>/dev/null; true", 30);
        F("Starting root engine...");
        a aVarL = bVar.l(context, str, "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec /data/local/tmp/.tiramisu/engine' </dev/null > /data/local/tmp/.tiramisu/run-out.txt 2>&1 & echo LAUNCHED", 30);
        String str2 = aVarL.f3205b;
        int i2 = aVarL.a;
        boolean z3 = i2 == 0 && L1.i.a0(str2, "LAUNCHED", false);
        y("launch", str2, !z3);
        if (!z3) {
            w("ERR", i2 == -9 ? "root engine launch timed out" : "root engine launch command failed");
            return 1;
        }
        bVar.l(context, str, "cat /proc/sys/kernel/random/boot_id > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null; true", 30);
        w("INFO", "root engine started - no reboot issued");
        F("Waiting for loader output...");
        for (int i3 = 0; i3 < 5; i3++) {
            if (!H(1500L)) {
                return 1;
            }
            a aVarL2 = bVar.l(context, str, "tail -n 3 /data/local/tmp/.tiramisu/run-out.txt 2>/dev/null", 30);
            if (aVarL2.a == 0) {
                String str3 = aVarL2.f3205b;
                if (L1.i.r0(str3).toString().length() > 0) {
                    y("loader", str3, false);
                    break;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0455  */
    /* JADX WARN: Code duplicated, block: B:171:0x045a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0460  */
    /* JADX WARN: Code duplicated, block: B:174:0x046d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0473  */
    /* JADX WARN: Code duplicated, block: B:187:0x0493  */
    /* JADX WARN: Code duplicated, block: B:190:0x0498  */
    /* JADX WARN: Code duplicated, block: B:191:0x049f  */
    /* JADX WARN: Code duplicated, block: B:193:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:196:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:201:0x04ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:203:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x0505  */
    /* JADX WARN: Code duplicated, block: B:212:0x0531  */
    /* JADX WARN: Code duplicated, block: B:214:0x053d  */
    /* JADX WARN: Code duplicated, block: B:217:0x054b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0557  */
    /* JADX WARN: Code duplicated, block: B:224:0x05da A[LOOP:0: B:215:0x0543->B:224:0x05da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x061f  */
    /* JADX WARN: Code duplicated, block: B:234:0x0657  */
    /* JADX WARN: Code duplicated, block: B:239:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:241:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:243:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:245:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:261:0x0556 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x05b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x062e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0619 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0668 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:220:0x0557, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:224:0x05da, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:243:0x06d1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:245:0x06ec, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final boolean i(Context context, String str, String str2) throws IOException {
        String str3;
        b bVar;
        String str4;
        Context context2;
        String str5;
        Object objT;
        Object objT2;
        Integer numValueOf;
        Object objT3;
        File file;
        Object objT4;
        File file2;
        File parentFile;
        ArrayList arrayList;
        Object objT5;
        List listT;
        String strConcat;
        b bVar2;
        a aVarL;
        String str6;
        boolean z2;
        int i2;
        Iterator it;
        int i3;
        String str7;
        ArrayList arrayList2;
        ArrayList arrayList3;
        a aVarL2;
        String str8;
        p pVar;
        int i4;
        Iterator it2;
        String str9;
        a aVarJ;
        b bVar3 = b.a;
        if (str2 == null) {
            String strM = M(context, n(bVar3.l(context, str, "getprop ro.build.version.incremental", 20).f3205b, ""));
            if (strM == null) {
                String strN = n(bVar3.l(context, str, "getprop ro.product.device", 20).f3205b, "");
                Locale locale = Locale.US;
                F1.j.d(locale, "US");
                String lowerCase = strN.toLowerCase(locale);
                F1.j.d(lowerCase, "toLowerCase(...)");
                strM = (lowerCase.equals("panther") || lowerCase.equals("eureka")) ? "q3_52433670036000520" : null;
            }
            str3 = strM;
        } else {
            str3 = str2;
        }
        Object obj = t.f6911h;
        String str10 = this.f3253l;
        if (str10 == null && (str10 = context.getApplicationInfo().nativeLibraryDir) == null) {
            w("ERR", "native lib dir missing from the install");
            str5 = "/";
            context2 = context;
            bVar = bVar3;
            str4 = "755";
        } else {
            ArrayList arrayList4 = new ArrayList();
            bVar = bVar3;
            str4 = "755";
            String str11 = "/";
            if (d(arrayList4, str10, this, "libtiramisu.so", "engine", "755") && d(arrayList4, str10, this, "libtiramisu-root.so", "tiramisu-root", "755") && d(arrayList4, str10, this, "libksud.so", "ksud.real", "755") && d(arrayList4, str10, this, "libkernelsu-quest.so", "kernelsu-quest.ko", "644") && d(arrayList4, str10, this, "libkernelsu-q2.so", "kernelsu-q2.ko", "644") && d(arrayList4, str10, this, "libSukiSU_Nova.so", "SukiSU_Nova.apk", "644") && d(arrayList4, str10, this, "libsusfs_module.so", "susfs_module.zip", "644") && d(arrayList4, str10, this, "libsusfs_q2_module.so", "susfs_guard_lkm.ko", "644") && d(arrayList4, str10, this, "libfrida-server.so", "fr1day", "755") && d(arrayList4, str10, this, "libfrida-inject.so", "inject", "755") && c(arrayList4, this, context, "fugu/fugu", "fugu.bin", "fugu/fugu", "755") && c(arrayList4, this, context, "fugu/dfpoison", "dfpoison.bin", "dfpoison", "755") && c(arrayList4, this, context, "fugu/e2e.dex", "e2e.dex", "e2e.dex", "644") && c(arrayList4, this, context, "q2/tiramisu-q2", "tiramisu-q2", "tiramisu-q2", "755") && c(arrayList4, this, context, "q2/tiramisu-q2-exploit", "tiramisu-q2-exploit", "tiramisu-q2-exploit", "755") && c(arrayList4, this, context, "q2/root_setup.sh", "root_setup.sh", "root_setup.sh", "755") && c(arrayList4, this, context, "q2/post_setup.sh", "post_setup.sh", "post_setup.sh", "755")) {
                try {
                    objT = a(context, "fugu/targets.json", "targets.json");
                } catch (Throwable th) {
                    objT = S0.h.t(th);
                }
                if (objT instanceof p050s1.h) {
                    objT = null;
                }
                File file3 = (File) objT;
                if (file3 == null) {
                    w("ERR", "bundled asset missing: fugu/targets.json");
                    context2 = context;
                } else {
                    try {
                        objT2 = K1.j.P(file3);
                    } catch (Throwable th2) {
                        objT2 = S0.h.t(th2);
                    }
                    if (objT2 instanceof p050s1.h) {
                        objT2 = "";
                    }
                    try {
                        JSONObject jSONObject = new JSONObject((String) objT2);
                        JSONArray jSONArray = jSONObject.getJSONArray("targets");
                        if (jSONArray.length() > 400) {
                            numValueOf = null;
                            break;
                        }
                        HashSet hashSet = new HashSet();
                        int length = jSONArray.length();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                if (!hashSet.isEmpty() && jSONObject.optInt("count", -1) == hashSet.size()) {
                                    numValueOf = Integer.valueOf(hashSet.size());
                                    break;
                                }
                                break;
                            }
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                            JSONArray jSONArray2 = jSONArray;
                            String string = jSONObject2.getString("name");
                            int i6 = length;
                            String string2 = jSONObject2.getString("incremental");
                            F1.j.b(string);
                            Pattern patternCompile = Pattern.compile("[A-Za-z0-9_]{3,64}");
                            F1.j.d(patternCompile, "compile(...)");
                            if (patternCompile.matcher(string).matches()) {
                                F1.j.b(string2);
                                Pattern patternCompile2 = Pattern.compile("[0-9]{5,32}");
                                F1.j.d(patternCompile2, "compile(...)");
                                if (patternCompile2.matcher(string2).matches() && hashSet.add(string2)) {
                                    String strOptString = jSONObject2.optString("status", "OK");
                                    F1.j.d(strOptString, "optString(...)");
                                    Locale locale2 = Locale.US;
                                    F1.j.d(locale2, "US");
                                    String upperCase = strOptString.toUpperCase(locale2);
                                    F1.j.d(upperCase, "toUpperCase(...)");
                                    if (upperCase.equals("OK") || upperCase.equals("PATCHED")) {
                                        i5++;
                                        jSONArray = jSONArray2;
                                        length = i6;
                                    }
                                }
                            }
                            numValueOf = null;
                            break;
                        }
                    } catch (Throwable unused) {
                    }
                    if (numValueOf != null && numValueOf.intValue() > 0) {
                        arrayList4.add(new p(file3, "fugu/targets.json", "644"));
                        if (str3 == null || str3.length() == 0) {
                            str5 = str11;
                            context2 = context;
                            try {
                                objT3 = a(context2, "fugu/fugu-root.sh", "fugu-root.sh");
                            } catch (Throwable th3) {
                                objT3 = S0.h.t(th3);
                            }
                            if (objT3 instanceof p050s1.h) {
                                objT3 = null;
                            }
                            file = (File) objT3;
                            if (file == null) {
                                w("ERR", "bundled asset missing: fugu/fugu-root.sh");
                            } else if (L1.i.a0(K1.j.P(file), "TIRAMISU_FUGU_ALL_V2", false)) {
                                str4 = str4;
                                arrayList4.add(new p(file, "fugu-root.sh", str4));
                                try {
                                    objT4 = a(context2, "fugu/appsafety.js", "appsafety.js");
                                } catch (Throwable th4) {
                                    objT4 = S0.h.t(th4);
                                }
                                if (objT4 instanceof p050s1.h) {
                                    objT4 = null;
                                }
                                file2 = (File) objT4;
                                if (file2 == null) {
                                    w("ERR", "bundled asset missing: fugu/appsafety.js");
                                } else if (L1.i.a0(K1.j.P(file2), "tiramisu agent", false)) {
                                    arrayList4.add(new p(file2, "appsafety.js", "644"));
                                    File file4 = new File(context.getFilesDir(), "root-staging/ksud");
                                    parentFile = file4.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    K1.j.V(file4, p);
                                    arrayList4.add(new p(file4, "ksud", str4));
                                    arrayList = arrayList4;
                                } else {
                                    w("ERR", "bundled safety agent marker missing");
                                }
                            } else {
                                w("ERR", "bundled root script marker missing");
                            }
                            str4 = str4;
                        } else {
                            Pattern patternCompile3 = Pattern.compile("[A-Za-z0-9_]{3,64}");
                            F1.j.d(patternCompile3, "compile(...)");
                            if (patternCompile3.matcher(str3).matches()) {
                                if (c(arrayList4, this, context, "fugu/targets/" + str3 + ".json", str3.concat(".json"), "fugu/targets/" + str3 + ".json", "644")) {
                                    try {
                                        String[] list = context.getAssets().list("fugu/targets/" + str3);
                                        objT5 = list != null ? p053t1.k.g0(list) : obj;
                                    } catch (Throwable th5) {
                                        objT5 = S0.h.t(th5);
                                    }
                                    if (!(objT5 instanceof p050s1.h)) {
                                        obj = objT5;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj2 : (Iterable) obj) {
                                        String str12 = (String) obj2;
                                        F1.j.b(str12);
                                        Pattern patternCompile4 = Pattern.compile("[A-Za-z0-9_.-]{1,64}");
                                        F1.j.d(patternCompile4, "compile(...)");
                                        if (patternCompile4.matcher(str12).matches()) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    if (arrayList5.size() <= 1) {
                                        listT = p053t1.l.w0(arrayList5);
                                    } else {
                                        Object[] array = arrayList5.toArray(new Comparable[0]);
                                        Comparable[] comparableArr = (Comparable[]) array;
                                        F1.j.e(comparableArr, "<this>");
                                        if (comparableArr.length > 1) {
                                            Arrays.sort(comparableArr);
                                        }
                                        listT = p053t1.k.T(array);
                                    }
                                    if (listT.isEmpty() || listT.size() > 8) {
                                        str5 = str11;
                                        w("ERR", "bundled target file list invalid for ".concat(str3));
                                    } else {
                                        Iterator it3 = listT.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                String str13 = (String) it3.next();
                                                StringBuilder sb = new StringBuilder("fugu/targets/");
                                                sb.append(str3);
                                                str5 = str11;
                                                sb.append(str5);
                                                sb.append(str13);
                                                if (c(arrayList4, this, context, sb.toString(), str3 + "-" + str13, "fugu/targets/" + str3 + str5 + str13, "644")) {
                                                    str11 = str5;
                                                }
                                            } else {
                                                str5 = str11;
                                                context2 = context;
                                                objT3 = a(context2, "fugu/fugu-root.sh", "fugu-root.sh");
                                                if (objT3 instanceof p050s1.h) {
                                                    objT3 = null;
                                                }
                                                file = (File) objT3;
                                                if (file == null) {
                                                    w("ERR", "bundled asset missing: fugu/fugu-root.sh");
                                                } else if (L1.i.a0(K1.j.P(file), "TIRAMISU_FUGU_ALL_V2", false)) {
                                                    w("ERR", "bundled root script marker missing");
                                                } else {
                                                    str4 = str4;
                                                    arrayList4.add(new p(file, "fugu-root.sh", str4));
                                                    objT4 = a(context2, "fugu/appsafety.js", "appsafety.js");
                                                    if (objT4 instanceof p050s1.h) {
                                                        objT4 = null;
                                                    }
                                                    file2 = (File) objT4;
                                                    if (file2 == null) {
                                                        w("ERR", "bundled asset missing: fugu/appsafety.js");
                                                    } else if (L1.i.a0(K1.j.P(file2), "tiramisu agent", false)) {
                                                        w("ERR", "bundled safety agent marker missing");
                                                    } else {
                                                        arrayList4.add(new p(file2, "appsafety.js", "644"));
                                                        File file5 = new File(context.getFilesDir(), "root-staging/ksud");
                                                        parentFile = file5.getParentFile();
                                                        if (parentFile != null) {
                                                            parentFile.mkdirs();
                                                        }
                                                        K1.j.V(file5, p);
                                                        arrayList4.add(new p(file5, "ksud", str4));
                                                        arrayList = arrayList4;
                                                    }
                                                }
                                                str4 = str4;
                                            }
                                        }
                                    }
                                    context2 = context;
                                    str4 = str4;
                                }
                            } else {
                                w("ERR", "invalid target name '" + str3 + "'");
                            }
                            context2 = context;
                        }
                        if (arrayList == null) {
                            return false;
                        }
                        F("Preparing payload folders...");
                        if (str3 != null || str3.length() == 0) {
                            strConcat = "";
                        } else {
                            strConcat = " /data/local/tmp/.tiramisu/fugu/targets/".concat(str3);
                        }
                        bVar2 = bVar;
                        aVarL = bVar2.l(context2, str, "rm -rf /data/local/tmp/.tiramisu 2>/dev/null; rm -rf /data/local/tmp/tiramisu 2>/dev/null; mkdir -p /data/local/tmp/.tiramisu /data/local/tmp/.tiramisu/fugu /data/local/tmp/.tiramisu/fugu/targets" + strConcat + " && echo READY", 30);
                        str6 = "READY";
                        z2 = false;
                        if (!L1.i.a0(aVarL.f3205b, "READY", false)) {
                            y("stage", aVarL.f3205b, true);
                            w("ERR", "could not prepare /data/local/tmp/.tiramisu");
                            return false;
                        }
                        i2 = 1;
                        it = arrayList.iterator();
                        i3 = 0;
                        while (it.hasNext()) {
                            pVar = (p) it.next();
                            i4 = i3 + i2;
                            if (this.f3249h) {
                                return z2;
                            }
                            it2 = it;
                            str9 = str6;
                            F("Pushing " + L1.i.p0(pVar.f3240b, '/') + " (" + i4 + str5 + arrayList.size() + ")...");
                            String absolutePath = pVar.a.getAbsolutePath();
                            F1.j.d(absolutePath, "getAbsolutePath(...)");
                            String str14 = pVar.f3240b;
                            StringBuilder sb2 = new StringBuilder("/data/local/tmp/.tiramisu/");
                            sb2.append(str14);
                            aVarJ = bVar2.j(context2, str, absolutePath, sb2.toString());
                            if (aVarJ.a != 0) {
                                y("stage", aVarJ.f3205b, true);
                                w("ERR", "staging " + pVar.f3240b + " failed (exit " + aVarJ.a + ")");
                                return false;
                            }
                            w("EXEC", "[stage] pushed " + pVar.f3240b + " (" + pVar.a.length() + " B)");
                            it = it2;
                            str6 = str9;
                            i3 = i4;
                            str5 = str5;
                            i2 = 1;
                            z2 = false;
                        }
                        str7 = str6;
                        arrayList2 = new ArrayList();
                        for (Object obj3 : arrayList) {
                            if (F1.j.a(((p) obj3).f3241c, str4)) {
                                arrayList2.add(obj3);
                            }
                        }
                        String strO0 = p053t1.l.o0(arrayList2, " ", null, null, new C(2), 30);
                        arrayList3 = new ArrayList();
                        for (Object obj4 : arrayList) {
                            if (!F1.j.a(((p) obj4).f3241c, str4)) {
                                arrayList3.add(obj4);
                            }
                        }
                        String str15 = "chmod 755 " + strO0 + " && chmod 644 " + p053t1.l.o0(arrayList3, " ", null, null, new C(3), 30) + " && echo STAGED";
                        F1.j.d(str15, "toString(...)");
                        aVarL2 = bVar2.l(context2, str, str15, 30);
                        if (!L1.i.a0(aVarL2.f3205b, "STAGED", false)) {
                            y("stage", aVarL2.f3205b, true);
                            w("ERR", "could not set staged file permissions");
                            return false;
                        }
                        str8 = bVar2.l(context2, str, "test -x /data/local/tmp/.tiramisu/engine && test -x /data/local/tmp/.tiramisu/tiramisu-root && test -x /data/local/tmp/.tiramisu/ksud.real && grep -q TIRAMISU_KSUD_GUARD_V2 /data/local/tmp/.tiramisu/ksud && test -f /data/local/tmp/.tiramisu/SukiSU_Nova.apk && test -f /data/local/tmp/.tiramisu/kernelsu-quest.ko && test -f /data/local/tmp/.tiramisu/kernelsu-q2.ko && test -x /data/local/tmp/.tiramisu/tiramisu-q2 && test -x /data/local/tmp/.tiramisu/tiramisu-q2-exploit && test -x /data/local/tmp/.tiramisu/root_setup.sh && test -x /data/local/tmp/.tiramisu/post_setup.sh && test -f /data/local/tmp/.tiramisu/susfs_module.zip && test -f /data/local/tmp/.tiramisu/susfs_guard_lkm.ko && test -x /data/local/tmp/.tiramisu/fr1day && test -x /data/local/tmp/.tiramisu/fugu/fugu && test -x /data/local/tmp/.tiramisu/dfpoison && test -f /data/local/tmp/.tiramisu/e2e.dex && test -x /data/local/tmp/.tiramisu/inject && test -f /data/local/tmp/.tiramisu/appsafety.js && grep -q TIRAMISU_FUGU_ALL_V2 /data/local/tmp/.tiramisu/fugu-root.sh && echo READY || echo MISSING", 30).f3205b;
                        if (!L1.i.a0(str8, str7, false)) {
                            w("WARN", "staged layout failed verification: " + n(str8, "no output"));
                            return false;
                        }
                        w("EXEC", "[stage] " + arrayList.size() + " payloads staged in /data/local/tmp/.tiramisu");
                        return true;
                    }
                    context2 = context;
                    str4 = str4;
                    str5 = str11;
                    w("ERR", "bundled target index is invalid");
                }
            } else {
                context2 = context;
            }
            str5 = str11;
        }
        arrayList = null;
        if (arrayList == null) {
            return false;
        }
        F("Preparing payload folders...");
        if (str3 != null) {
            strConcat = "";
        } else {
            strConcat = "";
        }
        bVar2 = bVar;
        aVarL = bVar2.l(context2, str, "rm -rf /data/local/tmp/.tiramisu 2>/dev/null; rm -rf /data/local/tmp/tiramisu 2>/dev/null; mkdir -p /data/local/tmp/.tiramisu /data/local/tmp/.tiramisu/fugu /data/local/tmp/.tiramisu/fugu/targets" + strConcat + " && echo READY", 30);
        str6 = "READY";
        z2 = false;
        if (!L1.i.a0(aVarL.f3205b, "READY", false)) {
            y("stage", aVarL.f3205b, true);
            w("ERR", "could not prepare /data/local/tmp/.tiramisu");
            return false;
        }
        i2 = 1;
        it = arrayList.iterator();
        i3 = 0;
        while (it.hasNext()) {
            pVar = (p) it.next();
            i4 = i3 + i2;
            if (this.f3249h) {
                return z2;
            }
            it2 = it;
            str9 = str6;
            F("Pushing " + L1.i.p0(pVar.f3240b, '/') + " (" + i4 + str5 + arrayList.size() + ")...");
            String absolutePath2 = pVar.a.getAbsolutePath();
            F1.j.d(absolutePath2, "getAbsolutePath(...)");
            String str16 = pVar.f3240b;
            StringBuilder sb3 = new StringBuilder("/data/local/tmp/.tiramisu/");
            sb3.append(str16);
            aVarJ = bVar2.j(context2, str, absolutePath2, sb3.toString());
            if (aVarJ.a != 0) {
                y("stage", aVarJ.f3205b, true);
                w("ERR", "staging " + pVar.f3240b + " failed (exit " + aVarJ.a + ")");
                return false;
            }
            w("EXEC", "[stage] pushed " + pVar.f3240b + " (" + pVar.a.length() + " B)");
            it = it2;
            str6 = str9;
            i3 = i4;
            str5 = str5;
            i2 = 1;
            z2 = false;
        }
        str7 = str6;
        arrayList2 = new ArrayList();
        while (r6.hasNext()) {
            if (F1.j.a(((p) obj3).f3241c, str4)) {
                arrayList2.add(obj3);
            }
        }
        String strO1 = p053t1.l.o0(arrayList2, " ", null, null, new C(2), 30);
        arrayList3 = new ArrayList();
        while (r7.hasNext()) {
            if (!F1.j.a(((p) obj4).f3241c, str4)) {
                arrayList3.add(obj4);
            }
        }
        String str17 = "chmod 755 " + strO1 + " && chmod 644 " + p053t1.l.o0(arrayList3, " ", null, null, new C(3), 30) + " && echo STAGED";
        F1.j.d(str17, "toString(...)");
        aVarL2 = bVar2.l(context2, str, str17, 30);
        if (!L1.i.a0(aVarL2.f3205b, "STAGED", false)) {
            y("stage", aVarL2.f3205b, true);
            w("ERR", "could not set staged file permissions");
            return false;
        }
        str8 = bVar2.l(context2, str, "test -x /data/local/tmp/.tiramisu/engine && test -x /data/local/tmp/.tiramisu/tiramisu-root && test -x /data/local/tmp/.tiramisu/ksud.real && grep -q TIRAMISU_KSUD_GUARD_V2 /data/local/tmp/.tiramisu/ksud && test -f /data/local/tmp/.tiramisu/SukiSU_Nova.apk && test -f /data/local/tmp/.tiramisu/kernelsu-quest.ko && test -f /data/local/tmp/.tiramisu/kernelsu-q2.ko && test -x /data/local/tmp/.tiramisu/tiramisu-q2 && test -x /data/local/tmp/.tiramisu/tiramisu-q2-exploit && test -x /data/local/tmp/.tiramisu/root_setup.sh && test -x /data/local/tmp/.tiramisu/post_setup.sh && test -f /data/local/tmp/.tiramisu/susfs_module.zip && test -f /data/local/tmp/.tiramisu/susfs_guard_lkm.ko && test -x /data/local/tmp/.tiramisu/fr1day && test -x /data/local/tmp/.tiramisu/fugu/fugu && test -x /data/local/tmp/.tiramisu/dfpoison && test -f /data/local/tmp/.tiramisu/e2e.dex && test -x /data/local/tmp/.tiramisu/inject && test -f /data/local/tmp/.tiramisu/appsafety.js && grep -q TIRAMISU_FUGU_ALL_V2 /data/local/tmp/.tiramisu/fugu-root.sh && echo READY || echo MISSING", 30).f3205b;
        if (!L1.i.a0(str8, str7, false)) {
            w("WARN", "staged layout failed verification: " + n(str8, "no output"));
            return false;
        }
        w("EXEC", "[stage] " + arrayList.size() + " payloads staged in /data/local/tmp/.tiramisu");
        return true;
    }

    public final boolean j(Context context, String str) {
        String strA = A(context, str);
        boolean zA0 = L1.i.a0(strA, "uid=0", false);
        if (strA.length() == 0) {
            strA = "no su response";
        }
        y("su", strA, !zA0);
        return zA0;
    }

    public final void l(String str) {
        if (this.f3249h) {
            return;
        }
        D(str);
        this.a.setValue(o.f3237k);
        w("ERR", str);
    }

    public final void m(String str) {
        if (this.f3249h) {
            return;
        }
        D(null);
        this.f3245d.setValue(str);
        this.a.setValue(o.f3236j);
        G();
        y.a(true);
        w("OK", "ROOT VERIFIED - ".concat(str));
        try {
            Context context = S0.h.a;
            if (context == null) {
                return;
            }
            new Thread(new A(context, 1)).start();
        } catch (Throwable th) {
            S0.h.t(th);
        }
    }

    public final File p() {
        String str = this.f3253l;
        File file = str != null ? new File(str, "libtiramisu.so") : null;
        return (file != null && file.exists() && file.canExecute()) ? file : new File("/data/local/tmp/.tiramisu/engine");
    }

    public final String q() {
        return (String) this.f3246e.getValue();
    }

    public final o r() {
        return (o) this.a.getValue();
    }

    public final boolean s() {
        i iVar = (i) this.f3254m.getValue();
        if (iVar != null && (iVar == i.f3218j || iVar == i.f3219k)) {
            return true;
        }
        String property = System.getProperty("os.version");
        return property != null && property.startsWith("4.19.");
    }

    public final boolean t() {
        return ((Boolean) this.f3243b.getValue()).booleanValue();
    }

    public final void u(Context context) {
        F1.j.e(context, "context");
        if (r() == o.f3235i || !this.f3255n.compareAndSet(false, true)) {
            t();
        } else {
            new Thread(new k(this, context)).start();
            t();
        }
    }

    public final void w(String str, String str2) {
        String str3;
        F1.j.e(str, "tag");
        F1.j.e(str2, "message");
        synchronized (this.f3251j) {
            str3 = this.f3251j.format(new Date());
        }
        F1.j.b(str3);
        m mVar = new m(this, 0, new V(str3, str, str2));
        if (F1.j.a(Looper.myLooper(), Looper.getMainLooper())) {
            mVar.b();
        } else {
            ((Handler) this.f3252k.getValue()).post(new R0.a(mVar, 3));
        }
    }

    public final void x(Context context, String str) {
        b bVar = b.a;
        String str2 = bVar.l(context, str, "tail -n 8 /data/local/tmp/.tiramisu/run-out.txt 2>/dev/null", 30).f3205b;
        if (L1.i.r0(str2).toString().length() > 0) {
            y("loader", str2, false);
        }
        if (L1.i.a0(bVar.l(context, str, "[ -e /dev/.root_success ] && echo yes || echo no", 30).f3205b, "yes", false)) {
            w("INFO", "/dev/.root_success present");
        }
    }

    public final void y(String str, String str2, boolean z2) {
        List listF;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        Pattern patternCompile = Pattern.compile("\\r?\\n");
        F1.j.d(patternCompile, "compile(...)");
        L1.i.m0(0);
        Matcher matcher = patternCompile.matcher(str2);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(str2.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(str2.subSequence(iEnd, str2.length()).toString());
            listF = arrayList;
        } else {
            listF = S1.a.F(str2.toString());
        }
        Iterator it = listF.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String string = L1.i.r0((String) it.next()).toString();
            if (string.length() != 0) {
                if (i3 >= 10) {
                    i2++;
                } else {
                    if (string.length() > 200) {
                        String strSubstring = string.substring(0, 199);
                        F1.j.d(strSubstring, "substring(...)");
                        string = strSubstring.concat("...");
                    }
                    w(z2 ? "ERR" : "EXEC", "[" + str + "] " + string);
                    i3++;
                }
            }
        }
        if (i2 > 0) {
            w(z2 ? "ERR" : "EXEC", "[" + str + "] ... " + i2 + " more line(s) omitted");
        }
    }

    public final boolean z(Context context, String str) {
        a aVarL = b.a.l(context, str, "pm path konata.app 2>/dev/null || cmd package path konata.app 2>/dev/null", 30);
        int i2 = aVarL.a;
        boolean z2 = false;
        String str2 = aVarL.f3205b;
        if (i2 == 0 && L1.i.a0(str2, "package:", false)) {
            z2 = true;
        }
        if (str2.length() == 0) {
            str2 = "custard.app package not installed";
        }
        y("manager", str2, !z2);
        return z2;
    }
}
