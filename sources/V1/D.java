package V1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile p050s1.f f3069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p050s1.f f3070c;
    public static final SimpleDateFormat a = new SimpleDateFormat("h:mm:ss a", Locale.US);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f3071d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p053t1.j f3072e = new p053t1.j();

    public static boolean a(Context context) {
        S0.h.a = context.getApplicationContext();
        if (!h(context, true)) {
            e("systemux staging deferred - root is not active yet");
            return false;
        }
        File fileD = d(context);
        if (fileD == null) {
            e("systemux.apk asset missing from the app build");
            return false;
        }
        p050s1.f fVarK = S0.h.K("mkdir -p /data/local/tmp/.tiramisu-ux && rm -f /data/local/tmp/.tiramisu-ux/systemux.apk && cp '" + fileD.getAbsolutePath() + "' /data/local/tmp/.tiramisu-ux/systemux.apk && chmod 644 /data/local/tmp/.tiramisu-ux/systemux.apk && (chcon u:object_r:system_file:s0 /data/local/tmp/.tiramisu-ux/systemux.apk 2>/dev/null || true) && rm -f /data/local/tmp/.tiramisu/systemux.apk 2>/dev/null; test -s /data/local/tmp/.tiramisu-ux/systemux.apk && echo STAGED");
        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
        String str = (String) fVarK.f6500i;
        if (!zBooleanValue || !L1.i.a0(str, "STAGED", false)) {
            e("could not stage systemux.apk" + (L1.i.g0(str) ^ true ? ": ".concat(L1.i.q0(L1.i.r0(str).toString(), 120)) : ""));
            return false;
        }
        e("systemux.apk staged over su (" + (fileD.length() / ((long) 1024)) + " KB)");
        return true;
    }

    public static boolean b(Context context, boolean z2) {
        F1.j.e(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        p050s1.f fVar = f3069b;
        if (!z2 && fVar != null && jCurrentTimeMillis - ((Number) fVar.f6499h).longValue() < 4000) {
            return ((Boolean) fVar.f6500i).booleanValue();
        }
        p050s1.f fVarK = S0.h.K("if grep -qF ' /system_ext/priv-app/SystemUX/SystemUX.apk ' /proc/mounts || grep -qF ' /system/system_ext/priv-app/SystemUX/SystemUX.apk ' /proc/mounts; then echo MOUNTED; else echo STOCK; fi");
        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
        String str = (String) fVarK.f6500i;
        boolean z3 = false;
        if (zBooleanValue && L1.i.a0(str, "MOUNTED", false)) {
            z3 = true;
        }
        f3069b = new p050s1.f(Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(z3));
        return z3;
    }

    public static p050s1.f c(Context context, z zVar) {
        String strConcat;
        F1.j.e(context, "context");
        F1.j.e(zVar, "screen");
        S0.h.a = context.getApplicationContext();
        if (!h(context, true)) {
            return new p050s1.f(Boolean.FALSE, "root is not active - tap root first");
        }
        if (!b(context, true)) {
            return new p050s1.f(Boolean.FALSE, "custom SystemUX is not active");
        }
        String str = zVar.f3184j;
        if (str == null || (strConcat = " -c ".concat(str)) == null) {
            strConcat = "";
        }
        p050s1.f fVarK = S0.h.K("am start --user 0 -a android.intent.action.MAIN" + strConcat + " -n com.oculus.systemux/" + zVar.f3183i + " 2>&1");
        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
        String str2 = (String) fVarK.f6500i;
        if (zBooleanValue && !L1.i.a0(str2, "Error:", true) && !L1.i.a0(str2, "Exception", true) && !L1.i.a0(str2, "does not exist", true)) {
            e("opened " + zVar.f3182h + " in the custom shell");
            Boolean bool = Boolean.TRUE;
            String lowerCase = zVar.f3182h.toLowerCase(Locale.ROOT);
            F1.j.d(lowerCase, "toLowerCase(...)");
            return new p050s1.f(bool, "opening ".concat(lowerCase));
        }
        e("open " + zVar.f3182h + " failed: " + L1.i.q0(L1.i.r0(str2).toString(), 120));
        Boolean bool2 = Boolean.FALSE;
        String lowerCase2 = zVar.f3182h.toLowerCase(Locale.ROOT);
        F1.j.d(lowerCase2, "toLowerCase(...)");
        return new p050s1.f(bool2, "could not open ".concat(lowerCase2));
    }

    public static File d(Context context) {
        Object objT;
        try {
            File file = new File(context.getFilesDir(), "systemux.apk");
            InputStream inputStreamOpen = context.getAssets().open("systemux/systemux.apk");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    F1.j.b(inputStreamOpen);
                    p031l0.c.o(inputStreamOpen, fileOutputStream);
                    H1.a.n(fileOutputStream, null);
                    H1.a.n(inputStreamOpen, null);
                    long length = file.length();
                    objT = file;
                    if (length <= 0) {
                        objT = null;
                    }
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
        } catch (Throwable th5) {
            objT = S0.h.t(th5);
        }
        return (File) (objT instanceof p050s1.h ? null : objT);
    }

    public static void e(String str) {
        F1.j.e(str, "line");
        String str2 = a.format(new Date()) + "  " + str;
        synchronized (f3071d) {
            f3072e.c(str2);
            while (true) {
                p053t1.j jVar = f3072e;
                if (jVar.f6909j > 80) {
                    jVar.k();
                }
            }
        }
    }

    public static String f(String str) {
        p050s1.f fVarK = S0.h.K("md5sum " + str + " 2>/dev/null");
        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
        String str2 = (String) fVarK.f6500i;
        if (!zBooleanValue) {
            return null;
        }
        Pattern patternCompile = Pattern.compile("[0-9a-fA-F]{32}");
        F1.j.d(patternCompile, "compile(...)");
        F1.j.e(str2, "input");
        Matcher matcher = patternCompile.matcher(str2);
        F1.j.d(matcher, "matcher(...)");
        L1.e eVarG = p031l0.c.g(matcher, 0, str2);
        if (eVarG == null) {
            return null;
        }
        String strGroup = eVarG.a.group();
        F1.j.d(strGroup, "group(...)");
        String lowerCase = strGroup.toLowerCase(Locale.ROOT);
        F1.j.d(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static boolean g(Context context, boolean z2) {
        F1.j.e(context, "context");
        boolean zBooleanValue = ((Boolean) S0.h.K("pkill -9 -f 'com\\.oculus\\.systemux' 2>/dev/null; " + (z2 ? "nohup setsid sh -c 'sleep 1; am start -n com.oculus.systemux/com.oculus.panelapp.library.LibraryActivity -a android.intent.action.MAIN -c com.oculus.intent.category.2D --user 0 >/dev/null 2>&1' >/dev/null 2>&1 </dev/null & " : "") + " true").f6499h).booleanValue();
        e(z2 ? "SystemUX reload requested" : "SystemUX processes stopped");
        return zBooleanValue;
    }

    public static boolean h(Context context, boolean z2) {
        Object objT;
        F1.j.e(context, "context");
        S0.h.a = context.getApplicationContext();
        if (!z2 && ((Boolean) y.f3175b.getValue()).booleanValue()) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        p050s1.f fVar = f3070c;
        if (!z2 && fVar != null && jCurrentTimeMillis - ((Number) fVar.f6499h).longValue() < 8000) {
            return ((Boolean) fVar.f6500i).booleanValue();
        }
        try {
            objT = (Boolean) S0.h.K("id").f6499h;
            objT.getClass();
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Object obj = Boolean.FALSE;
        if (objT instanceof p050s1.h) {
            objT = obj;
        }
        Boolean bool = (Boolean) objT;
        boolean zBooleanValue = bool.booleanValue();
        f3070c = new p050s1.f(Long.valueOf(jCurrentTimeMillis), bool);
        y.a(zBooleanValue);
        return zBooleanValue;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:118:0x0223  */
    /* JADX WARN: Code duplicated, block: B:119:0x0225  */
    /* JADX WARN: Code duplicated, block: B:120:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0229  */
    /* JADX WARN: Code duplicated, block: B:123:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x022e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Code duplicated, block: B:157:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00e8 A[EDGE_INSN: B:158:0x00e8->B:50:0x00e8 BREAK  A[LOOP:1: B:42:0x00bd->B:160:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[LOOP:2: B:91:0x0196->B:163:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[EDGE_INSN: B:49:0x00e7->B:50:0x00e8 BREAK  A[LOOP:1: B:42:0x00bd->B:160:?]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x010c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:75:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x0134  */
    /* JADX WARN: Code duplicated, block: B:81:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Code duplicated, block: B:83:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0152  */
    /* JADX WARN: Code duplicated, block: B:87:0x015b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:90:0x016c  */
    /* JADX WARN: Code duplicated, block: B:93:0x019c  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b0  */
    public static p050s1.f i(Context context, boolean z2, boolean z3, boolean z4, boolean z5) {
        Object objT;
        String string;
        String strF;
        String strF2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean zBooleanValue;
        ListIterator listIterator;
        boolean z9;
        String str;
        p050s1.f fVar;
        boolean z10;
        p050s1.f fVar2;
        Object objPrevious;
        String str2;
        boolean zBooleanValue2;
        String str3;
        boolean zBooleanValue3;
        String str4;
        Iterator it;
        F1.j.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        S0.h.a = applicationContext;
        F1.j.b(applicationContext);
        if (!h(applicationContext, true)) {
            e("systemux toggle deferred - root is not active yet");
            return new p050s1.f(Boolean.FALSE, "root is not active - tap root first");
        }
        String str5 = "";
        if (!z2) {
            p050s1.f fVarK = k(applicationContext);
            boolean zBooleanValue4 = ((Boolean) fVarK.f6499h).booleanValue();
            String str6 = (String) fVarK.f6500i;
            if (!zBooleanValue4) {
                e("disabling SystemUX failed: " + str6);
                return new p050s1.f(Boolean.FALSE, str6);
            }
            H.a(S1.b.M(applicationContext), false, false, false, false, 0, null, false, 247).b(applicationContext);
            if (z3 && !g(applicationContext, z4)) {
                e("SystemUX reload after restoring stock failed");
            }
            e("auto shell on root disabled");
            Boolean bool = Boolean.TRUE;
            if (z3 && z4) {
                str5 = " - reloading";
            }
            return new p050s1.f(bool, "stock SystemUX restored".concat(str5));
        }
        S0.h.a = applicationContext.getApplicationContext();
        if (h(applicationContext, true)) {
            File fileD = d(applicationContext);
            if (fileD == null) {
                fVar2 = new p050s1.f(Boolean.FALSE, "systemux.apk asset missing from the app build");
            } else {
                boolean zB = b(applicationContext, true);
                Object obj = null;
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    FileInputStream fileInputStream = new FileInputStream(fileD);
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i2);
                            objT = S0.h.t(th);
                            if (objT instanceof p050s1.h) {
                                objT = null;
                            }
                            String str7 = (String) objT;
                            if (zB) {
                                string = null;
                                break;
                            }
                            p050s1.f fVarK2 = S0.h.K("if grep -qF ' /system_ext/priv-app/SystemUX/SystemUX.apk ' /proc/mounts; then echo /system_ext/priv-app/SystemUX/SystemUX.apk; elif grep -qF ' /system/system_ext/priv-app/SystemUX/SystemUX.apk ' /proc/mounts; then echo /system/system_ext/priv-app/SystemUX/SystemUX.apk; fi");
                            zBooleanValue3 = ((Boolean) fVarK2.f6499h).booleanValue();
                            str4 = (String) fVarK2.f6500i;
                            if (zBooleanValue3) {
                                string = null;
                                break;
                            }
                            it = L1.i.h0(str4).iterator();
                            do {
                                if (it.hasNext()) {
                                    string = null;
                                    break;
                                }
                                String str8 = (String) it.next();
                                F1.j.e(str8, "it");
                                string = L1.i.r0(str8).toString();
                                if (!F1.j.a(string, "/system_ext/priv-app/SystemUX/SystemUX.apk")) {
                                    break;
                                }
                            } while (!F1.j.a(string, "/system/system_ext/priv-app/SystemUX/SystemUX.apk"));
                            if (zB || str7 == null) {
                                strF = null;
                            } else {
                                strF = f("/data/local/tmp/.tiramisu-ux/systemux.apk");
                            }
                            if (zB || str7 == null || string == null) {
                                strF2 = null;
                            } else {
                                strF2 = f(string);
                            }
                            if (strF != null || str7 == null || strF.equals(str7)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (strF2 != null || str7 == null || strF2.equals(str7)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (zB || !(z6 || z7)) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (!zB && !z5 && !z8) {
                                fVar2 = new p050s1.f(Boolean.TRUE, "custom SystemUX already mounted");
                            } else if (zB) {
                                if (z8) {
                                    str2 = "outdated SystemUX shell detected - replacing mounted APK";
                                } else {
                                    str2 = "remounting custom SystemUX";
                                }
                                e(str2);
                                p050s1.f fVarK3 = k(applicationContext);
                                zBooleanValue2 = ((Boolean) fVarK3.f6499h).booleanValue();
                                str3 = (String) fVarK3.f6500i;
                                if (!zBooleanValue2) {
                                    fVar2 = new p050s1.f(Boolean.FALSE, str3);
                                } else if (a(applicationContext)) {
                                    f3069b = null;
                                    f3070c = null;
                                    p050s1.f fVarK4 = S0.h.K("SRC=/data/local/tmp/.tiramisu-ux/systemux.apk\nif [ ! -f \"$SRC\" ]; then echo \"MISSING_SRC\"; exit 2; fi\nT=/system_ext/priv-app/SystemUX/SystemUX.apk\nif [ ! -f \"$T\" ]; then T=/system/system_ext/priv-app/SystemUX/SystemUX.apk; fi\nif [ ! -f \"$T\" ]; then echo \"MISSING_TARGET\"; exit 3; fi\nchmod 644 \"$SRC\" 2>/dev/null\nif command -v chcon >/dev/null 2>&1; then\n  chcon u:object_r:system_file:s0 \"$SRC\" 2>/dev/null || chcon --reference=\"$T\" \"$SRC\" 2>/dev/null\nfi\numount \"$T\" 2>/dev/null\nif mount -o bind \"$SRC\" \"$T\" 2>/data/local/tmp/.tiramisu/ux_mnt_err; then\n  if grep -qF \" $T \" /proc/mounts; then echo \"MOUNTED $T\"; exit 0; fi\n  echo \"NOT_MOUNTED\"; exit 4\nelse\n  echo \"BIND_FAILED $(cat /data/local/tmp/.tiramisu/ux_mnt_err 2>/dev/null)\"\n  exit 5\nfi");
                                    zBooleanValue = ((Boolean) fVarK4.f6499h).booleanValue();
                                    List listI0 = L1.i.i0(L1.i.r0((String) fVarK4.f6500i).toString());
                                    listIterator = listI0.listIterator(listI0.size());
                                    while (listIterator.hasPrevious()) {
                                        objPrevious = listIterator.previous();
                                        if (!L1.i.g0((String) objPrevious)) {
                                            obj = objPrevious;
                                            break;
                                        }
                                    }
                                    String str9 = (String) obj;
                                    if (str9 != null) {
                                    }
                                    if (zBooleanValue) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    f3069b = new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(z9));
                                    if (z9) {
                                        e("SystemUX bind-mounted over the stock APK");
                                        fVar = new p050s1.f(Boolean.TRUE, "custom SystemUX mounted");
                                    } else {
                                        if (L1.i.g0(str5)) {
                                            str = "no answer from su";
                                        } else {
                                            str = str5;
                                        }
                                        e("SystemUX mount failed: ".concat(L1.i.q0(str, 120)));
                                        Boolean bool2 = Boolean.FALSE;
                                        if (L1.i.g0(str5)) {
                                            str5 = "no answer from su";
                                        }
                                        fVar = new p050s1.f(bool2, "mount failed: " + ((Object) str5));
                                    }
                                    if (((Boolean) fVar.f6499h).booleanValue()) {
                                        if (z3) {
                                        }
                                        if (z10) {
                                            if (z8) {
                                                z4 = true;
                                            }
                                            g(applicationContext, z4);
                                        }
                                        fVar2 = new p050s1.f(Boolean.TRUE, z10 ? "custom SystemUX mounted and reloaded" : "custom SystemUX mounted");
                                    } else {
                                        fVar2 = fVar;
                                    }
                                } else {
                                    fVar2 = new p050s1.f(Boolean.FALSE, "could not stage custom SystemUX APK (connect ADB and retry)");
                                }
                            } else if (a(applicationContext)) {
                                fVar2 = new p050s1.f(Boolean.FALSE, "could not stage custom SystemUX APK (connect ADB and retry)");
                            } else {
                                f3069b = null;
                                f3070c = null;
                                p050s1.f fVarK5 = S0.h.K("SRC=/data/local/tmp/.tiramisu-ux/systemux.apk\nif [ ! -f \"$SRC\" ]; then echo \"MISSING_SRC\"; exit 2; fi\nT=/system_ext/priv-app/SystemUX/SystemUX.apk\nif [ ! -f \"$T\" ]; then T=/system/system_ext/priv-app/SystemUX/SystemUX.apk; fi\nif [ ! -f \"$T\" ]; then echo \"MISSING_TARGET\"; exit 3; fi\nchmod 644 \"$SRC\" 2>/dev/null\nif command -v chcon >/dev/null 2>&1; then\n  chcon u:object_r:system_file:s0 \"$SRC\" 2>/dev/null || chcon --reference=\"$T\" \"$SRC\" 2>/dev/null\nfi\numount \"$T\" 2>/dev/null\nif mount -o bind \"$SRC\" \"$T\" 2>/data/local/tmp/.tiramisu/ux_mnt_err; then\n  if grep -qF \" $T \" /proc/mounts; then echo \"MOUNTED $T\"; exit 0; fi\n  echo \"NOT_MOUNTED\"; exit 4\nelse\n  echo \"BIND_FAILED $(cat /data/local/tmp/.tiramisu/ux_mnt_err 2>/dev/null)\"\n  exit 5\nfi");
                                zBooleanValue = ((Boolean) fVarK5.f6499h).booleanValue();
                                List listI1 = L1.i.i0(L1.i.r0((String) fVarK5.f6500i).toString());
                                listIterator = listI1.listIterator(listI1.size());
                                while (listIterator.hasPrevious()) {
                                    objPrevious = listIterator.previous();
                                    if (!L1.i.g0((String) objPrevious)) {
                                        obj = objPrevious;
                                        break;
                                    }
                                }
                                String str10 = (String) obj;
                                str5 = str10 != null ? str10 : "";
                                if (zBooleanValue || !str5.startsWith("MOUNTED")) {
                                    z9 = false;
                                } else {
                                    z9 = true;
                                }
                                f3069b = new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(z9));
                                if (z9) {
                                    e("SystemUX bind-mounted over the stock APK");
                                    fVar = new p050s1.f(Boolean.TRUE, "custom SystemUX mounted");
                                } else {
                                    if (L1.i.g0(str5)) {
                                        str = "no answer from su";
                                    } else {
                                        str = str5;
                                    }
                                    e("SystemUX mount failed: ".concat(L1.i.q0(str, 120)));
                                    Boolean bool3 = Boolean.FALSE;
                                    if (L1.i.g0(str5)) {
                                        str5 = "no answer from su";
                                    }
                                    fVar = new p050s1.f(bool3, "mount failed: " + ((Object) str5));
                                }
                                if (((Boolean) fVar.f6499h).booleanValue()) {
                                    fVar2 = fVar;
                                } else {
                                    z10 = !z3 || z8;
                                    if (z10) {
                                        if (z8) {
                                            z4 = true;
                                        }
                                        g(applicationContext, z4);
                                    }
                                    fVar2 = new p050s1.f(Boolean.TRUE, z10 ? "custom SystemUX mounted and reloaded" : "custom SystemUX mounted");
                                }
                            }
                        }
                        H1.a.n(fileInputStream, null);
                        byte[] bArrDigest = messageDigest.digest();
                        F1.j.d(bArrDigest, "digest(...)");
                        objT = p053t1.k.e0(bArrDigest, new C(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            H1.a.n(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objT = S0.h.t(th3);
                }
                if (objT instanceof p050s1.h) {
                    objT = null;
                }
                String str11 = (String) objT;
                if (zB) {
                    string = null;
                    break;
                }
                p050s1.f fVarK6 = S0.h.K("if grep -qF ' /system_ext/priv-app/SystemUX/SystemUX.apk ' /proc/mounts; then echo /system_ext/priv-app/SystemUX/SystemUX.apk; elif grep -qF ' /system/system_ext/priv-app/SystemUX/SystemUX.apk ' /proc/mounts; then echo /system/system_ext/priv-app/SystemUX/SystemUX.apk; fi");
                zBooleanValue3 = ((Boolean) fVarK6.f6499h).booleanValue();
                str4 = (String) fVarK6.f6500i;
                if (zBooleanValue3) {
                    it = L1.i.h0(str4).iterator();
                    do {
                        if (it.hasNext()) {
                            string = null;
                            break;
                        }
                        String str12 = (String) it.next();
                        F1.j.e(str12, "it");
                        string = L1.i.r0(str12).toString();
                        if (!F1.j.a(string, "/system_ext/priv-app/SystemUX/SystemUX.apk")) {
                            break;
                            break;
                        }
                    } while (!F1.j.a(string, "/system/system_ext/priv-app/SystemUX/SystemUX.apk"));
                } else {
                    string = null;
                    break;
                }
                if (zB) {
                    strF = null;
                } else {
                    strF = null;
                }
                if (zB) {
                    strF2 = null;
                } else {
                    strF2 = null;
                }
                if (strF != null) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (strF2 != null) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (zB) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (!zB) {
                    if (zB) {
                        if (z8) {
                            str2 = "outdated SystemUX shell detected - replacing mounted APK";
                        } else {
                            str2 = "remounting custom SystemUX";
                        }
                        e(str2);
                        p050s1.f fVarK7 = k(applicationContext);
                        zBooleanValue2 = ((Boolean) fVarK7.f6499h).booleanValue();
                        str3 = (String) fVarK7.f6500i;
                        if (!zBooleanValue2) {
                            fVar2 = new p050s1.f(Boolean.FALSE, str3);
                        } else if (a(applicationContext)) {
                            fVar2 = new p050s1.f(Boolean.FALSE, "could not stage custom SystemUX APK (connect ADB and retry)");
                        } else {
                            f3069b = null;
                            f3070c = null;
                            p050s1.f fVarK8 = S0.h.K("SRC=/data/local/tmp/.tiramisu-ux/systemux.apk\nif [ ! -f \"$SRC\" ]; then echo \"MISSING_SRC\"; exit 2; fi\nT=/system_ext/priv-app/SystemUX/SystemUX.apk\nif [ ! -f \"$T\" ]; then T=/system/system_ext/priv-app/SystemUX/SystemUX.apk; fi\nif [ ! -f \"$T\" ]; then echo \"MISSING_TARGET\"; exit 3; fi\nchmod 644 \"$SRC\" 2>/dev/null\nif command -v chcon >/dev/null 2>&1; then\n  chcon u:object_r:system_file:s0 \"$SRC\" 2>/dev/null || chcon --reference=\"$T\" \"$SRC\" 2>/dev/null\nfi\numount \"$T\" 2>/dev/null\nif mount -o bind \"$SRC\" \"$T\" 2>/data/local/tmp/.tiramisu/ux_mnt_err; then\n  if grep -qF \" $T \" /proc/mounts; then echo \"MOUNTED $T\"; exit 0; fi\n  echo \"NOT_MOUNTED\"; exit 4\nelse\n  echo \"BIND_FAILED $(cat /data/local/tmp/.tiramisu/ux_mnt_err 2>/dev/null)\"\n  exit 5\nfi");
                            zBooleanValue = ((Boolean) fVarK8.f6499h).booleanValue();
                            List listI2 = L1.i.i0(L1.i.r0((String) fVarK8.f6500i).toString());
                            listIterator = listI2.listIterator(listI2.size());
                            while (listIterator.hasPrevious()) {
                                objPrevious = listIterator.previous();
                                if (!L1.i.g0((String) objPrevious)) {
                                    obj = objPrevious;
                                    break;
                                }
                            }
                            String str13 = (String) obj;
                            if (str13 != null) {
                            }
                            if (zBooleanValue) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            f3069b = new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(z9));
                            if (z9) {
                                e("SystemUX bind-mounted over the stock APK");
                                fVar = new p050s1.f(Boolean.TRUE, "custom SystemUX mounted");
                            } else {
                                if (L1.i.g0(str5)) {
                                    str = "no answer from su";
                                } else {
                                    str = str5;
                                }
                                e("SystemUX mount failed: ".concat(L1.i.q0(str, 120)));
                                Boolean bool4 = Boolean.FALSE;
                                if (L1.i.g0(str5)) {
                                    str5 = "no answer from su";
                                }
                                fVar = new p050s1.f(bool4, "mount failed: " + ((Object) str5));
                            }
                            if (((Boolean) fVar.f6499h).booleanValue()) {
                                fVar2 = fVar;
                            } else {
                                if (z3) {
                                }
                                if (z10) {
                                    if (z8) {
                                        z4 = true;
                                    }
                                    g(applicationContext, z4);
                                }
                                fVar2 = new p050s1.f(Boolean.TRUE, z10 ? "custom SystemUX mounted and reloaded" : "custom SystemUX mounted");
                            }
                        }
                    } else if (a(applicationContext)) {
                        fVar2 = new p050s1.f(Boolean.FALSE, "could not stage custom SystemUX APK (connect ADB and retry)");
                    } else {
                        f3069b = null;
                        f3070c = null;
                        p050s1.f fVarK9 = S0.h.K("SRC=/data/local/tmp/.tiramisu-ux/systemux.apk\nif [ ! -f \"$SRC\" ]; then echo \"MISSING_SRC\"; exit 2; fi\nT=/system_ext/priv-app/SystemUX/SystemUX.apk\nif [ ! -f \"$T\" ]; then T=/system/system_ext/priv-app/SystemUX/SystemUX.apk; fi\nif [ ! -f \"$T\" ]; then echo \"MISSING_TARGET\"; exit 3; fi\nchmod 644 \"$SRC\" 2>/dev/null\nif command -v chcon >/dev/null 2>&1; then\n  chcon u:object_r:system_file:s0 \"$SRC\" 2>/dev/null || chcon --reference=\"$T\" \"$SRC\" 2>/dev/null\nfi\numount \"$T\" 2>/dev/null\nif mount -o bind \"$SRC\" \"$T\" 2>/data/local/tmp/.tiramisu/ux_mnt_err; then\n  if grep -qF \" $T \" /proc/mounts; then echo \"MOUNTED $T\"; exit 0; fi\n  echo \"NOT_MOUNTED\"; exit 4\nelse\n  echo \"BIND_FAILED $(cat /data/local/tmp/.tiramisu/ux_mnt_err 2>/dev/null)\"\n  exit 5\nfi");
                        zBooleanValue = ((Boolean) fVarK9.f6499h).booleanValue();
                        List listI3 = L1.i.i0(L1.i.r0((String) fVarK9.f6500i).toString());
                        listIterator = listI3.listIterator(listI3.size());
                        while (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                            if (!L1.i.g0((String) objPrevious)) {
                                obj = objPrevious;
                                break;
                            }
                        }
                        String str14 = (String) obj;
                        if (str14 != null) {
                        }
                        if (zBooleanValue) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        f3069b = new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(z9));
                        if (z9) {
                            e("SystemUX bind-mounted over the stock APK");
                            fVar = new p050s1.f(Boolean.TRUE, "custom SystemUX mounted");
                        } else {
                            if (L1.i.g0(str5)) {
                                str = "no answer from su";
                            } else {
                                str = str5;
                            }
                            e("SystemUX mount failed: ".concat(L1.i.q0(str, 120)));
                            Boolean bool5 = Boolean.FALSE;
                            if (L1.i.g0(str5)) {
                                str5 = "no answer from su";
                            }
                            fVar = new p050s1.f(bool5, "mount failed: " + ((Object) str5));
                        }
                        if (((Boolean) fVar.f6499h).booleanValue()) {
                            fVar2 = fVar;
                        } else {
                            if (z3) {
                            }
                            if (z10) {
                                if (z8) {
                                    z4 = true;
                                }
                                g(applicationContext, z4);
                            }
                            fVar2 = new p050s1.f(Boolean.TRUE, z10 ? "custom SystemUX mounted and reloaded" : "custom SystemUX mounted");
                        }
                    }
                } else if (zB) {
                    if (z8) {
                        str2 = "outdated SystemUX shell detected - replacing mounted APK";
                    } else {
                        str2 = "remounting custom SystemUX";
                    }
                    e(str2);
                    p050s1.f fVarK10 = k(applicationContext);
                    zBooleanValue2 = ((Boolean) fVarK10.f6499h).booleanValue();
                    str3 = (String) fVarK10.f6500i;
                    if (!zBooleanValue2) {
                        fVar2 = new p050s1.f(Boolean.FALSE, str3);
                    } else if (a(applicationContext)) {
                        fVar2 = new p050s1.f(Boolean.FALSE, "could not stage custom SystemUX APK (connect ADB and retry)");
                    } else {
                        f3069b = null;
                        f3070c = null;
                        p050s1.f fVarK11 = S0.h.K("SRC=/data/local/tmp/.tiramisu-ux/systemux.apk\nif [ ! -f \"$SRC\" ]; then echo \"MISSING_SRC\"; exit 2; fi\nT=/system_ext/priv-app/SystemUX/SystemUX.apk\nif [ ! -f \"$T\" ]; then T=/system/system_ext/priv-app/SystemUX/SystemUX.apk; fi\nif [ ! -f \"$T\" ]; then echo \"MISSING_TARGET\"; exit 3; fi\nchmod 644 \"$SRC\" 2>/dev/null\nif command -v chcon >/dev/null 2>&1; then\n  chcon u:object_r:system_file:s0 \"$SRC\" 2>/dev/null || chcon --reference=\"$T\" \"$SRC\" 2>/dev/null\nfi\numount \"$T\" 2>/dev/null\nif mount -o bind \"$SRC\" \"$T\" 2>/data/local/tmp/.tiramisu/ux_mnt_err; then\n  if grep -qF \" $T \" /proc/mounts; then echo \"MOUNTED $T\"; exit 0; fi\n  echo \"NOT_MOUNTED\"; exit 4\nelse\n  echo \"BIND_FAILED $(cat /data/local/tmp/.tiramisu/ux_mnt_err 2>/dev/null)\"\n  exit 5\nfi");
                        zBooleanValue = ((Boolean) fVarK11.f6499h).booleanValue();
                        List listI4 = L1.i.i0(L1.i.r0((String) fVarK11.f6500i).toString());
                        listIterator = listI4.listIterator(listI4.size());
                        while (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                            if (!L1.i.g0((String) objPrevious)) {
                                obj = objPrevious;
                                break;
                            }
                        }
                        String str15 = (String) obj;
                        if (str15 != null) {
                        }
                        if (zBooleanValue) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        f3069b = new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(z9));
                        if (z9) {
                            e("SystemUX bind-mounted over the stock APK");
                            fVar = new p050s1.f(Boolean.TRUE, "custom SystemUX mounted");
                        } else {
                            if (L1.i.g0(str5)) {
                                str = "no answer from su";
                            } else {
                                str = str5;
                            }
                            e("SystemUX mount failed: ".concat(L1.i.q0(str, 120)));
                            Boolean bool6 = Boolean.FALSE;
                            if (L1.i.g0(str5)) {
                                str5 = "no answer from su";
                            }
                            fVar = new p050s1.f(bool6, "mount failed: " + ((Object) str5));
                        }
                        if (((Boolean) fVar.f6499h).booleanValue()) {
                            fVar2 = fVar;
                        } else {
                            if (z3) {
                            }
                            if (z10) {
                                if (z8) {
                                    z4 = true;
                                }
                                g(applicationContext, z4);
                            }
                            fVar2 = new p050s1.f(Boolean.TRUE, z10 ? "custom SystemUX mounted and reloaded" : "custom SystemUX mounted");
                        }
                    }
                } else if (a(applicationContext)) {
                    fVar2 = new p050s1.f(Boolean.FALSE, "could not stage custom SystemUX APK (connect ADB and retry)");
                } else {
                    f3069b = null;
                    f3070c = null;
                    p050s1.f fVarK12 = S0.h.K("SRC=/data/local/tmp/.tiramisu-ux/systemux.apk\nif [ ! -f \"$SRC\" ]; then echo \"MISSING_SRC\"; exit 2; fi\nT=/system_ext/priv-app/SystemUX/SystemUX.apk\nif [ ! -f \"$T\" ]; then T=/system/system_ext/priv-app/SystemUX/SystemUX.apk; fi\nif [ ! -f \"$T\" ]; then echo \"MISSING_TARGET\"; exit 3; fi\nchmod 644 \"$SRC\" 2>/dev/null\nif command -v chcon >/dev/null 2>&1; then\n  chcon u:object_r:system_file:s0 \"$SRC\" 2>/dev/null || chcon --reference=\"$T\" \"$SRC\" 2>/dev/null\nfi\numount \"$T\" 2>/dev/null\nif mount -o bind \"$SRC\" \"$T\" 2>/data/local/tmp/.tiramisu/ux_mnt_err; then\n  if grep -qF \" $T \" /proc/mounts; then echo \"MOUNTED $T\"; exit 0; fi\n  echo \"NOT_MOUNTED\"; exit 4\nelse\n  echo \"BIND_FAILED $(cat /data/local/tmp/.tiramisu/ux_mnt_err 2>/dev/null)\"\n  exit 5\nfi");
                    zBooleanValue = ((Boolean) fVarK12.f6499h).booleanValue();
                    List listI5 = L1.i.i0(L1.i.r0((String) fVarK12.f6500i).toString());
                    listIterator = listI5.listIterator(listI5.size());
                    while (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (!L1.i.g0((String) objPrevious)) {
                            obj = objPrevious;
                            break;
                        }
                    }
                    String str16 = (String) obj;
                    if (str16 != null) {
                    }
                    if (zBooleanValue) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    f3069b = new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(z9));
                    if (z9) {
                        e("SystemUX bind-mounted over the stock APK");
                        fVar = new p050s1.f(Boolean.TRUE, "custom SystemUX mounted");
                    } else {
                        if (L1.i.g0(str5)) {
                            str = "no answer from su";
                        } else {
                            str = str5;
                        }
                        e("SystemUX mount failed: ".concat(L1.i.q0(str, 120)));
                        Boolean bool7 = Boolean.FALSE;
                        if (L1.i.g0(str5)) {
                            str5 = "no answer from su";
                        }
                        fVar = new p050s1.f(bool7, "mount failed: " + ((Object) str5));
                    }
                    if (((Boolean) fVar.f6499h).booleanValue()) {
                        fVar2 = fVar;
                    } else {
                        if (z3) {
                        }
                        if (z10) {
                            if (z8) {
                                z4 = true;
                            }
                            g(applicationContext, z4);
                        }
                        fVar2 = new p050s1.f(Boolean.TRUE, z10 ? "custom SystemUX mounted and reloaded" : "custom SystemUX mounted");
                    }
                }
            }
        } else {
            e("systemux install waiting - root is not active yet");
            fVar2 = new p050s1.f(Boolean.FALSE, "root is not active - tap root first");
        }
        if (((Boolean) fVar2.f6499h).booleanValue()) {
            H.a(S1.b.M(applicationContext), false, false, false, true, 0, null, false, 247).b(applicationContext);
            e("auto shell on root enabled");
        } else {
            e("enabling SystemUX failed: " + fVar2.f6500i);
        }
        return fVar2;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0256  */
    public static Bundle j(Context context) {
        Object objT;
        int i2;
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ListIterator listIterator;
        Object objT2;
        boolean z2;
        Object objT3;
        Object objT4;
        Object objT5;
        Object objT6;
        Object objT7;
        int streamVolume;
        Object objT8;
        int streamMaxVolume;
        Object objT9;
        ArrayList<String> arrayList5;
        Object objT10;
        Context applicationContext = context.getApplicationContext();
        S0.h.a = applicationContext;
        F1.j.b(applicationContext);
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("tiramisu_tweaks", 0);
        F1.j.d(sharedPreferences, "getSharedPreferences(...)");
        H hM = S1.b.M(applicationContext);
        boolean zH = h(applicationContext, false);
        boolean zB = zH ? b(applicationContext, false) : false;
        ArrayList<String> arrayList6 = new ArrayList<>();
        ArrayList<String> arrayList7 = new ArrayList<>();
        ArrayList<String> arrayList8 = new ArrayList<>();
        ArrayList<String> arrayList9 = new ArrayList<>();
        ArrayList<String> arrayList10 = new ArrayList<>();
        ArrayList<String> arrayList11 = new ArrayList<>();
        for (I i3 : N.f3102b) {
            arrayList7.add(i3.a);
            arrayList8.add(i3.f3083b);
            arrayList9.add(i3.f3084c);
            arrayList10.add(i3.f3087f == K.f3095i ? "action" : "toggle");
            arrayList11.add(i3.f3085d);
            if (i3.f3087f == K.f3094h) {
                String str = i3.a;
                F1.j.e(str, "id");
                if (sharedPreferences.getBoolean(str, false)) {
                    arrayList6.add(i3.a);
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("ok", true);
        bundle.putBoolean("rooted", zH);
        bundle.putBoolean("root_on_boot", hM.a);
        bundle.putBoolean("keep_screen_on", hM.f3077c);
        bundle.putBoolean("auto_open_manager", hM.f3076b);
        bundle.putBoolean("auto_shell_on_root", hM.f3078d);
        bundle.putBoolean("systemux_mounted", zB);
        bundle.putString("systemux_version", "1.0.0-tiramisu");
        try {
            objT = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
            if (objT == null) {
                objT = "?";
            }
            while (true) {
                T.u uVar = (T.u) listIterator;
                if (!uVar.hasNext()) {
                    break;
                }
                X1.d dVar = (X1.d) uVar.next();
                arrayList.add(dVar.a);
                arrayList2.add(dVar.f3296b);
                arrayList3.add(dVar.f3299e ? "on" : "off");
                ListIterator listIterator2 = listIterator;
                arrayList4.add(F1.j.a(dVar.f3298d, "ALL") ? "all games" : dVar.f3298d);
                listIterator = listIterator2;
            }
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        bundle.putString("tiramisu_version", (String) (objT instanceof p050s1.h ? "?" : objT));
        bundle.putString("device", L1.i.r0(Build.MANUFACTURER + " " + Build.MODEL).toString());
        bundle.putString("android", "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")");
        bundle.putBoolean("scripts_running", ((Boolean) X1.c.f3287d.getValue()).booleanValue());
        T.q qVar = X1.g.f3307c;
        if ((qVar instanceof Collection) && qVar.isEmpty()) {
            i2 = 0;
        } else {
            ListIterator listIterator3 = qVar.listIterator();
            i2 = 0;
            while (true) {
                T.u uVar2 = (T.u) listIterator3;
                if (!uVar2.hasNext()) {
                    break;
                }
                if (((X1.d) uVar2.next()).f3299e && (i2 = i2 + 1) < 0) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
            }
        }
        bundle.putInt("script_count", i2);
        bundle.putInt("script_sessions", ((Number) X1.c.f3288e.getValue()).intValue());
        arrayList = new ArrayList<>();
        arrayList2 = new ArrayList<>();
        arrayList3 = new ArrayList<>();
        arrayList4 = new ArrayList<>();
        listIterator = X1.g.f3307c.listIterator();
        bundle.putStringArrayList("script_ids", arrayList);
        bundle.putStringArrayList("script_names", arrayList2);
        bundle.putStringArrayList("script_states", arrayList3);
        bundle.putStringArrayList("script_targets", arrayList4);
        try {
            objT2 = applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Throwable th2) {
            objT2 = S0.h.t(th2);
        }
        if (objT2 instanceof p050s1.h) {
            objT2 = null;
        }
        Intent intent = (Intent) objT2;
        int intExtra = intent != null ? intent.getIntExtra("level", -1) : -1;
        int intExtra2 = intent != null ? intent.getIntExtra("scale", 100) : 100;
        int i4 = (intExtra < 0 || intExtra2 <= 0) ? -1 : (intExtra * 100) / intExtra2;
        int intExtra3 = intent != null ? intent.getIntExtra("status", -1) : -1;
        if (intExtra3 == 2 || intExtra3 == 5) {
            z2 = true;
        } else if ((intent != null ? intent.getIntExtra("plugged", 0) : 0) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bundle.putInt("battery_level", i4);
        bundle.putBoolean("battery_charging", z2);
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            bundle.putLong("storage_total_mb", statFs.getTotalBytes() / 1048576);
            bundle.putLong("storage_free_mb", statFs.getAvailableBytes() / 1048576);
        } catch (Throwable th3) {
            S0.h.t(th3);
        }
        bundle.putLong("uptime_ms", SystemClock.elapsedRealtime());
        ContentResolver contentResolver = applicationContext.getContentResolver();
        try {
            objT3 = Boolean.valueOf(Settings.Global.getInt(contentResolver, "wifi_on", 1) != 0);
        } catch (Throwable th4) {
            objT3 = S0.h.t(th4);
        }
        Object obj = Boolean.FALSE;
        if (objT3 instanceof p050s1.h) {
            objT3 = obj;
        }
        boolean zBooleanValue = ((Boolean) objT3).booleanValue();
        try {
            objT4 = Boolean.valueOf(Settings.Global.getInt(contentResolver, "bluetooth_on", 0) != 0);
        } catch (Throwable th5) {
            objT4 = S0.h.t(th5);
        }
        Object obj2 = Boolean.FALSE;
        if (objT4 instanceof p050s1.h) {
            objT4 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) objT4).booleanValue();
        try {
            objT5 = Integer.valueOf(Settings.Global.getInt(contentResolver, "zen_mode", 0));
        } catch (Throwable th6) {
            objT5 = S0.h.t(th6);
        }
        if (objT5 instanceof p050s1.h) {
            objT5 = 0;
        }
        int iIntValue = ((Number) objT5).intValue();
        try {
            objT6 = Integer.valueOf(Settings.System.getInt(contentResolver, "screen_brightness_for_vr"));
        } catch (Throwable th7) {
            objT6 = S0.h.t(th7);
        }
        if (p050s1.i.a(objT6) != null) {
            try {
                objT10 = Integer.valueOf(Settings.System.getInt(contentResolver, "screen_brightness", 128));
            } catch (Throwable th8) {
                objT10 = S0.h.t(th8);
            }
            if (objT10 instanceof p050s1.h) {
                objT10 = 128;
            }
            objT6 = Integer.valueOf(((Number) objT10).intValue());
        }
        int iT = K1.j.t(((Number) objT6).intValue(), 0, 255);
        try {
            Object systemService = applicationContext.getSystemService("audio");
            objT7 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        } catch (Throwable th9) {
            objT7 = S0.h.t(th9);
        }
        AudioManager audioManager = (AudioManager) (objT7 instanceof p050s1.h ? null : objT7);
        if (audioManager != null) {
            try {
                streamVolume = audioManager.getStreamVolume(3);
            } catch (Throwable th10) {
                objT8 = S0.h.t(th10);
            }
        } else {
            streamVolume = 0;
        }
        objT8 = Integer.valueOf(streamVolume);
        if (objT8 instanceof p050s1.h) {
            objT8 = 0;
        }
        int iIntValue2 = ((Number) objT8).intValue();
        if (audioManager != null) {
            try {
                streamMaxVolume = audioManager.getStreamMaxVolume(3);
            } catch (Throwable th11) {
                objT9 = S0.h.t(th11);
            }
        } else {
            streamMaxVolume = 15;
        }
        objT9 = Integer.valueOf(streamMaxVolume);
        if (objT9 instanceof p050s1.h) {
            objT9 = 15;
        }
        int iIntValue3 = ((Number) objT9).intValue();
        if (iIntValue3 < 1) {
            iIntValue3 = 1;
        }
        bundle.putBoolean("wifi_on", zBooleanValue);
        bundle.putBoolean("bluetooth_on", zBooleanValue2);
        bundle.putBoolean("dnd_on", iIntValue != 0);
        bundle.putInt("brightness", iT);
        bundle.putInt("volume", iIntValue2);
        bundle.putInt("volume_max", iIntValue3);
        bundle.putBoolean("ok", true);
        bundle.putBoolean("rooted", zH);
        bundle.putStringArrayList("tweaks", arrayList6);
        bundle.putStringArrayList("tweak_ids", arrayList7);
        bundle.putStringArrayList("tweak_labels", arrayList8);
        bundle.putStringArrayList("tweak_descs", arrayList9);
        bundle.putStringArrayList("tweak_kinds", arrayList10);
        bundle.putStringArrayList("tweak_categories", arrayList11);
        synchronized (f3071d) {
            arrayList5 = new ArrayList<>(f3072e);
        }
        bundle.putStringArrayList("logs", arrayList5);
        return bundle;
    }

    public static p050s1.f k(Context context) {
        Object objPrevious;
        f3069b = null;
        f3070c = null;
        p050s1.f fVarK = S0.h.K("for T in /system_ext/priv-app/SystemUX/SystemUX.apk /system/system_ext/priv-app/SystemUX/SystemUX.apk; do\n  if grep -qF \" $T \" /proc/mounts; then\n    umount \"$T\" 2>/dev/null || umount -l \"$T\" 2>/dev/null\n  fi\ndone\nif grep -qF \" /system_ext/priv-app/SystemUX/SystemUX.apk \" /proc/mounts || grep -qF \" /system/system_ext/priv-app/SystemUX/SystemUX.apk \" /proc/mounts; then\n  echo STILL_MOUNTED; exit 4\nfi\necho UNMOUNTED");
        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
        List listI0 = L1.i.i0(L1.i.r0((String) fVarK.f6500i).toString());
        ListIterator listIterator = listI0.listIterator(listI0.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!(!L1.i.g0((String) objPrevious)));
        String str = (String) objPrevious;
        if (str == null) {
            str = "";
        }
        boolean z2 = zBooleanValue && L1.i.a0(str, "UNMOUNTED", false);
        f3069b = z2 ? new p050s1.f(Long.valueOf(System.currentTimeMillis()), Boolean.FALSE) : null;
        if (z2) {
            e("SystemUX restored to the stock APK");
            return new p050s1.f(Boolean.TRUE, "stock SystemUX restored");
        }
        e("SystemUX unmount failed: ".concat(L1.i.q0(L1.i.g0(str) ? "no answer from su" : str, 120)));
        Boolean bool = Boolean.FALSE;
        if (L1.i.g0(str)) {
            str = "no answer from su";
        }
        return new p050s1.f(bool, "unmount failed: " + ((Object) str));
    }
}
