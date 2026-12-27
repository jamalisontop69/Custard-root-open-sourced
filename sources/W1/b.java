package W1;

import F1.u;
import V1.C;
import V1.M;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p053t1.x;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static File f3206b;

    public static File a(Context context) {
        File fileG;
        F1.j.e(context, "context");
        File file = f3206b;
        if (file != null) {
            return file;
        }
        Context applicationContext = context.getApplicationContext();
        F1.j.b(applicationContext);
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        F1.j.d(applicationInfo, "getApplicationInfo(...)");
        ArrayList arrayList = new ArrayList();
        if (applicationInfo.nativeLibraryDir != null) {
            arrayList.add(new File(applicationInfo.nativeLibraryDir, "libadb.so"));
        }
        String str = applicationInfo.sourceDir;
        File file2 = null;
        File parentFile = str != null ? new File(str).getParentFile() : null;
        if (parentFile != null) {
            arrayList.add(new File(parentFile, "lib/arm64/libadb.so"));
            arrayList.add(new File(parentFile, "lib/arm64-v8a/libadb.so"));
            arrayList.add(new File(parentFile, "lib/libadb.so"));
        }
        Iterator it = arrayList.iterator();
        F1.j.d(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            F1.j.d(next, "next(...)");
            fileG = (File) next;
            if (fileG.isFile()) {
                if (fileG.canExecute()) {
                    f3206b = fileG;
                    return fileG;
                }
                if (file2 == null) {
                    file2 = fileG;
                }
            }
        }
        if (file2 != null) {
            File fileG2 = g(applicationContext);
            if (fileG2 != null) {
                file2 = fileG2;
            }
            fileG = file2;
        } else {
            fileG = g(applicationContext);
        }
        f3206b = fileG;
        return fileG;
    }

    public static i e() {
        Object next;
        p071z1.a aVar = i.f3221m;
        aVar.getClass();
        F1.a aVar2 = new F1.a(aVar, 1);
        while (aVar2.hasNext()) {
            next = aVar2.next();
            if (F1.j.a(((i) next).f3222h, Build.DEVICE)) {
                return (i) next;
            }
        }
        next = null;
        return (i) next;
    }

    public static File g(Context context) {
        try {
            File file = new File(context.getApplicationInfo().sourceDir);
            if (!file.isFile()) {
                return null;
            }
            File file2 = new File(context.getCacheDir(), "libadb.so");
            ZipFile zipFile = new ZipFile(file);
            try {
                ZipEntry entry = zipFile.getEntry("lib/arm64-v8a/libadb.so");
                if (entry == null) {
                    H1.a.n(zipFile, null);
                    return null;
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i2 = inputStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i2);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                H1.a.n(inputStream, th);
                                throw th;
                            }
                        }
                        H1.a.n(fileOutputStream, null);
                        H1.a.n(inputStream, null);
                        H1.a.n(zipFile, null);
                        file2.setExecutable(true, false);
                        if (file2.isFile()) {
                            return file2;
                        }
                        return null;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            H1.a.n(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    H1.a.n(zipFile, th5);
                    throw th6;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public a b(Context context, String str, int i2) {
        F1.j.e(context, "ctx");
        F1.j.e(str, "hostPort");
        return k(context, i2, "connect", str);
    }

    public List c(Context context) {
        F1.j.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        LinkedHashSet linkedHashSet = new LinkedHashSet(x.b0(2));
        p053t1.k.f0(new String[]{"localhost:5555", "127.0.0.1:5555"}, linkedHashSet);
        try {
            F1.j.b(applicationContext);
            K1.c cVar = new K1.c(new K1.d(L1.i.h0(k(applicationContext, 4, "mdns", "services").f3205b), true, new C(1)));
            while (cVar.hasNext()) {
                K1.e eVar = new K1.e(L1.h.b(new L1.h("(?:\\d{1,3}\\.){3}\\d{1,3}:\\d+"), (String) cVar.next()));
                while (eVar.hasNext()) {
                    L1.e eVar2 = (L1.e) eVar.next();
                    if (linkedHashSet.size() < 6) {
                        String strGroup = eVar2.a.group();
                        F1.j.d(strGroup, "group(...)");
                        linkedHashSet.add(strGroup);
                    }
                }
            }
        } catch (Throwable th) {
            S0.h.t(th);
        }
        return p053t1.l.w0(linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    public String d(Context context) {
        ?? N2;
        List listF;
        Context applicationContext = context.getApplicationContext();
        F1.j.b(applicationContext);
        String str = k(applicationContext, 5, "devices").f3205b;
        if (str == null) {
            return null;
        }
        String[] strArr = {"\n"};
        String str2 = strArr[0];
        if (str2.length() == 0) {
            L1.c<I1.d> cVarJ0 = L1.i.j0(str, strArr, false, 0);
            N2 = new ArrayList(p053t1.n.d0(new K1.l(cVarJ0)));
            for (I1.d dVar : cVarJ0) {
                F1.j.e(dVar, "range");
                N2.add(str.subSequence(dVar.f1720h, dVar.f1721i + 1).toString());
            }
        } else {
            N2 = L1.i.n0(0, str, str2, false);
        }
        Iterator it = N2.iterator();
        while (it.hasNext()) {
            String string = L1.i.r0((String) it.next()).toString();
            if (string.length() != 0 && !string.startsWith("List of devices") && !string.startsWith("*") && !string.startsWith("adb server")) {
                Pattern patternCompile = Pattern.compile("\\s+");
                F1.j.d(patternCompile, "compile(...)");
                L1.i.m0(0);
                Matcher matcher = patternCompile.matcher(string);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(string.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(string.subSequence(iEnd, string.length()).toString());
                    listF = arrayList;
                } else {
                    listF = S1.a.F(string.toString());
                }
                if (listF.size() >= 2 && F1.j.a(listF.get(1), "device")) {
                    return (String) listF.get(0);
                }
            }
        }
        return null;
    }

    public synchronized String f(Context context) {
        F1.j.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        F1.j.b(applicationContext);
        String strD = d(applicationContext);
        if (strD != null) {
            return strD;
        }
        try {
            k(applicationContext, 12, "start-server");
        } catch (Throwable th) {
            S0.h.t(th);
        }
        String strD2 = d(applicationContext);
        if (strD2 != null) {
            return strD2;
        }
        Iterator it = c(applicationContext).iterator();
        while (it.hasNext()) {
            try {
                b(applicationContext, (String) it.next(), 5);
            } catch (Throwable th2) {
                S0.h.t(th2);
            }
            String strD3 = d(applicationContext);
            if (strD3 != null) {
                return strD3;
            }
        }
        return d(applicationContext);
    }

    public a h(Context context, String str, String str2) {
        F1.j.e(context, "ctx");
        F1.j.e(str, "hostPort");
        F1.j.e(str2, "code");
        return k(context, 70, "pair", str, str2);
    }

    public synchronized void i(Context context) {
        Object objT;
        Object objT2;
        Context applicationContext = context.getApplicationContext();
        F1.j.b(applicationContext);
        File file = new File(applicationContext.getFilesDir(), "adbhome");
        file.mkdirs();
        File file2 = new File(file, ".android");
        file2.mkdirs();
        File file3 = new File(file2, "adbkey");
        File file4 = new File(file2, "adbkey.pub");
        String strP = S1.b.P(S1.b.D(applicationContext));
        String strQ = S1.b.Q(applicationContext);
        if (strQ == null) {
            return;
        }
        try {
            objT = Boolean.valueOf(file3.isFile() && K1.j.P(file3).equals(strP));
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Object obj = Boolean.FALSE;
        if (objT instanceof p050s1.h) {
            objT = obj;
        }
        boolean zBooleanValue = ((Boolean) objT).booleanValue();
        try {
            objT2 = Boolean.valueOf(file4.isFile() && F1.j.a(L1.i.r0(K1.j.P(file4)).toString(), L1.i.r0(strQ).toString()));
        } catch (Throwable th2) {
            objT2 = S0.h.t(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (objT2 instanceof p050s1.h) {
            objT2 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) objT2).booleanValue();
        if (zBooleanValue && zBooleanValue2) {
            return;
        }
        try {
            K1.j.V(file3, strP);
            K1.j.V(file4, strQ);
            try {
                file3.setReadable(false, false);
            } catch (Throwable th3) {
                S0.h.t(th3);
            }
            try {
                file3.setReadable(true, true);
            } catch (Throwable th4) {
                S0.h.t(th4);
            }
            try {
                file3.setWritable(true, true);
            } catch (Throwable th5) {
                S0.h.t(th5);
            }
            try {
                file3.setExecutable(false, false);
            } catch (Throwable th6) {
                S0.h.t(th6);
            }
            try {
                file4.setReadable(true, false);
            } catch (Throwable th7) {
                S0.h.t(th7);
            }
            try {
                file4.setWritable(true, true);
            } catch (Throwable th8) {
                S0.h.t(th8);
            }
        } catch (Throwable th9) {
            S0.h.t(th9);
        }
    }

    public a j(Context context, String str, String str2, String str3) {
        F1.j.e(context, "ctx");
        F1.j.e(str3, "remote");
        return k(context, 120, "-s", str, "push", str2, str3);
    }

    public a k(Context context, int i2, String... strArr) {
        Process process;
        a aVar;
        String string;
        F1.j.e(context, "ctx");
        Context applicationContext = context.getApplicationContext();
        F1.j.b(applicationContext);
        File fileA = a(applicationContext);
        if (fileA == null) {
            return new a("libadb.so not found", -1);
        }
        try {
            i(applicationContext);
        } catch (Throwable th) {
            S0.h.t(th);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(fileA.getAbsolutePath());
        arrayList.add("-P");
        arrayList.add("5038");
        arrayList.addAll(p053t1.k.T(strArr));
        u uVar = new u();
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
            processBuilder.directory(applicationContext.getFilesDir());
            processBuilder.redirectErrorStream(true);
            Map<String, String> mapEnvironment = processBuilder.environment();
            F1.j.b(mapEnvironment);
            File file = new File(applicationContext.getFilesDir(), "adbhome");
            file.mkdirs();
            mapEnvironment.put("HOME", file.getAbsolutePath());
            mapEnvironment.put("TMPDIR", applicationContext.getCacheDir().getAbsolutePath());
            mapEnvironment.put("ADB_MDNS", "1");
            mapEnvironment.put("PATH", "/system/bin:/system/xbin:/vendor/bin");
            Process processStart = processBuilder.start();
            uVar.f805h = processStart;
            try {
                processStart.getOutputStream().close();
            } catch (Throwable unused) {
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Thread thread = new Thread(new M(uVar, 1, byteArrayOutputStream));
            thread.setDaemon(true);
            thread.start();
            boolean zWaitFor = ((Process) uVar.f805h).waitFor(i2, TimeUnit.SECONDS);
            if (!zWaitFor) {
                ((Process) uVar.f805h).destroyForcibly();
            }
            thread.join(1500L);
            synchronized (byteArrayOutputStream) {
                string = byteArrayOutputStream.toString("UTF-8");
            }
            int iExitValue = zWaitFor ? ((Process) uVar.f805h).exitValue() : -9;
            F1.j.b(string);
            aVar = new a(string, iExitValue);
            Process process2 = (Process) uVar.f805h;
            if (process2 != null && process2.isAlive()) {
                process2.destroyForcibly();
            }
        } catch (Throwable th2) {
            try {
                aVar = new a(th2.toString(), -1);
                process = (Process) uVar.f805h;
                if (process != null) {
                }
            } finally {
                process = (Process) uVar.f805h;
                if (process != null && process.isAlive()) {
                    process.destroyForcibly();
                }
            }
        }
        return aVar;
    }

    public a l(Context context, String str, String str2, int i2) {
        F1.j.e(context, "ctx");
        F1.j.e(str, "serial");
        F1.j.e(str2, "cmd");
        return k(context, i2, "-s", str, "shell", str2);
    }
}
