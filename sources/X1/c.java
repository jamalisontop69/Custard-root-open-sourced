package X1;

import F1.j;
import J.C0114d;
import J.C0135n0;
import J.Z;
import L1.i;
import L1.p;
import S0.h;
import T.q;
import T.u;
import V1.C;
import V1.C0216h;
import W1.m;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p053t1.l;
import p053t1.n;
import p053t1.v;
import p053t1.w;
import p053t1.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Thread f3285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Context f3286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0135n0 f3287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0135n0 f3288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f3289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SimpleDateFormat f3290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap f3291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Handler f3292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ConcurrentHashMap f3293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f3294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Set f3295l;

    static {
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        f3287d = C0114d.M(bool, z2);
        f3288e = C0114d.M(0, z2);
        f3289f = new q();
        f3290g = new SimpleDateFormat("h:mm:ss a", Locale.US);
        f3291h = new ConcurrentHashMap();
        f3292i = new Handler(Looper.getMainLooper());
        f3293j = new ConcurrentHashMap();
        f3295l = h.P("com.android.systemui", "com.oculus.systemux", "com.oculus.vrshell", "com.oculus.home", "com.oculus.pixelcast", "com.android.settings");
    }

    public static void a(String str) {
        ConcurrentHashMap concurrentHashMap = f3291h;
        if (!concurrentHashMap.isEmpty()) {
            for (p050s1.f fVar : w.d0(concurrentHashMap)) {
                String str2 = (String) fVar.f6499h;
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) fVar.f6500i;
                g gVar = g.a;
                d dVarA = g.a(str2);
                if (dVarA != null) {
                    d(dVarA, concurrentHashMap2);
                } else {
                    Collection collectionValues = concurrentHashMap2.values();
                    j.d(collectionValues, "<get-values>(...)");
                    c(l.w0(collectionValues));
                }
            }
            concurrentHashMap.clear();
            e("WARN", "scripts disarmed: ".concat(str));
        }
        concurrentHashMap.clear();
        f3293j.clear();
        g(new C0216h(7));
    }

    public static void b(d dVar, String str, int i2, ConcurrentHashMap concurrentHashMap) {
        Object objPutIfAbsent;
        Context context = f3286c;
        if (context == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = f3293j;
        Set set = (Set) concurrentHashMap2.get(dVar.a);
        if (set == null || !set.contains(Integer.valueOf(i2))) {
            g gVar = g.a;
            File file = new File(context.getFilesDir(), "scripts");
            file.mkdirs();
            File file2 = new File(file, dVar.f3300f);
            if (file2.isFile()) {
                String absolutePath = file2.getAbsolutePath();
                j.d(absolutePath, "getAbsolutePath(...)");
                p050s1.f fVarK = h.K("LOG=/data/local/tmp/.tiramisu/inject.log; : > $LOG; setsid /data/local/tmp/.tiramisu/inject -p " + i2 + " -s '" + p.W(absolutePath, "'", "'\\''") + "' </dev/null >>$LOG 2>&1 & sleep 1; if pgrep -f \"[.]tiramisu/inject -p " + i2 + " \" >/dev/null 2>&1; then echo INJECT_OK; exit 0; fi; if [ -s $LOG ] && ! grep -qiE 'error|fail|unable|exception|invalid' $LOG; then echo INJECT_OK; exit 0; fi; echo INJECT_FAIL; cat $LOG 2>/dev/null; exit 1");
                boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
                String str2 = (String) fVarK.f6500i;
                if (zBooleanValue && i.a0(str2, "INJECT_OK", false)) {
                    concurrentHashMap.put(str, Integer.valueOf(i2));
                    concurrentHashMap2.remove(dVar.a);
                    e("OK", dVar.f3296b + " -> " + str + " (pid " + i2 + ")");
                    return;
                }
                String str3 = dVar.a;
                Object objNewKeySet = concurrentHashMap2.get(str3);
                if (objNewKeySet == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(str3, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
                    objNewKeySet = objPutIfAbsent;
                }
                ((Set) objNewKeySet).add(Integer.valueOf(i2));
                List listI0 = i.i0(i.r0(str2).toString());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listI0) {
                    String str4 = (String) obj;
                    if ((!i.g0(str4)) && !i.a0(str4, "INJECT_", false)) {
                        arrayList.add(obj);
                    }
                }
                String strO0 = l.o0(l.t0(arrayList, 2), " ", null, null, null, 62);
                e("ERR", dVar.f3296b + " -> " + str + " failed (pid " + i2 + ")" + (strO0.length() > 0 ? ": ".concat(i.q0(strO0, 160)) : ""));
            }
        }
    }

    public static void c(List list) {
        if (list.isEmpty()) {
            return;
        }
        h.J(l.o0(list, "; ", null, null, new C(4), 30));
    }

    public static void d(d dVar, ConcurrentHashMap concurrentHashMap) {
        Collection collectionValues = concurrentHashMap.values();
        j.d(collectionValues, "<get-values>(...)");
        c(l.w0(collectionValues));
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            e("WARN", "stopped " + dVar.f3296b + " (" + ((String) ((Map.Entry) it.next()).getKey()) + ")");
        }
    }

    public static void e(String str, String str2) {
        g(new m(str, 1, str2));
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:126:0x0307  */
    /* JADX WARN: Code duplicated, block: B:194:0x042a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00d2, please report this as an issue */
    public static void f() {
        boolean zBooleanValue;
        List list;
        Integer num;
        Object objT;
        boolean z2;
        Object next;
        Object objPutIfAbsent;
        L1.e eVarG;
        List listF;
        Object objT2;
        boolean zJ;
        boolean z3;
        Object next2;
        int i2 = 6;
        final int size = 0;
        int i3 = 1;
        Context context = f3286c;
        if (context == null) {
            return;
        }
        g gVar = g.a;
        ArrayList<d> arrayList = new ArrayList();
        ListIterator listIterator = g.f3307c.listIterator();
        while (true) {
            u uVar = (u) listIterator;
            if (!uVar.hasNext()) {
                break;
            }
            Object next3 = uVar.next();
            d dVar = (d) next3;
            if (dVar.f3299e) {
                String str = dVar.f3297c;
                if (str != null) {
                    ListIterator listIterator2 = g.f3306b.listIterator();
                    do {
                        u uVar2 = (u) listIterator2;
                        if (!uVar2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = uVar2.next();
                    } while (!j.a(((a) next2).a, str));
                    a aVar = (a) next2;
                    if (!(aVar != null ? aVar.f3282c : true)) {
                        z3 = false;
                    }
                }
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                arrayList.add(next3);
            }
        }
        if (arrayList.isEmpty()) {
            a("everything is toggled off");
            return;
        }
        if (!f3294k) {
            W1.b bVar = W1.b.a;
            File file = new File(context.getApplicationInfo().nativeLibraryDir, "libfrida-inject.so");
            if (file.isFile()) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    j.d(applicationContext, "getApplicationContext(...)");
                    objT2 = bVar.f(applicationContext);
                } catch (Throwable th) {
                    objT2 = h.t(th);
                }
                if (objT2 instanceof p050s1.h) {
                    objT2 = null;
                }
                String str2 = (String) objT2;
                if (str2 != null) {
                    bVar.l(context, str2, "mkdir -p /data/local/tmp/.tiramisu", 60);
                    String absolutePath = file.getAbsolutePath();
                    j.d(absolutePath, "getAbsolutePath(...)");
                    if (bVar.j(context, str2, absolutePath, "/data/local/tmp/.tiramisu/inject").a == 0) {
                        bVar.l(context, str2, "chmod 755 /data/local/tmp/.tiramisu/inject", 60);
                        e("EXEC", "frida-inject staged");
                        zJ = true;
                    } else {
                        zJ = h.J("mkdir -p /data/local/tmp/.tiramisu && cp '" + file.getAbsolutePath() + "' /data/local/tmp/.tiramisu/inject && chmod 755 /data/local/tmp/.tiramisu/inject");
                        if (zJ) {
                            e("EXEC", "frida-inject staged over su");
                        }
                    }
                } else {
                    zJ = h.J("mkdir -p /data/local/tmp/.tiramisu && cp '" + file.getAbsolutePath() + "' /data/local/tmp/.tiramisu/inject && chmod 755 /data/local/tmp/.tiramisu/inject");
                    if (zJ) {
                        e("EXEC", "frida-inject staged over su");
                    }
                }
            } else {
                e("ERR", "frida-inject missing from the install - reinstall the app");
                zJ = false;
            }
            f3294k = zJ;
        }
        if (!f3294k) {
            if ((!f3291h.isEmpty()) || (!f3293j.isEmpty())) {
                a("injector unavailable");
            }
            g(new C0216h(i2));
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (d dVar2 : arrayList) {
            if (!j.a(dVar2.f3298d, "ALL")) {
                linkedHashSet.add(dVar2.f3298d);
            }
        }
        for (Object obj : f3291h.values()) {
            j.d(obj, "next(...)");
            linkedHashSet.addAll(((ConcurrentHashMap) obj).keySet());
        }
        StringBuilder sb = new StringBuilder("echo ==PIDS==; ");
        Iterator it = linkedHashSet.iterator();
        j.d(it, "iterator(...)");
        while (it.hasNext()) {
            Object next4 = it.next();
            j.d(next4, "next(...)");
            String str3 = (String) next4;
            sb.append("echo \"" + str3 + " $(pidof " + str3 + ")\"; ");
        }
        sb.append("echo ==FG==; dumpsys activity activities 2>/dev/null | grep -E 'topResumedActivity|mResumedActivity' | head -2");
        String string = sb.toString();
        j.d(string, "toString(...)");
        p050s1.f fVarK = h.K(string);
        boolean zBooleanValue2 = ((Boolean) fVarK.f6499h).booleanValue();
        String str4 = (String) fVarK.f6500i;
        if (!zBooleanValue2) {
            str4 = "";
        }
        if (i.g0(str4)) {
            Collection collectionValues = f3291h.values();
            j.d(collectionValues, "<get-values>(...)");
            Iterator it2 = collectionValues.iterator();
            final int size2 = 0;
            while (it2.hasNext()) {
                size2 += ((ConcurrentHashMap) it2.next()).size();
            }
            g(new E1.a() { // from class: X1.b
                @Override // E1.a
                public final Object b() {
                    switch (size) {
                        case 0:
                            c.f3288e.setValue(Integer.valueOf(size2));
                            break;
                        default:
                            c.f3288e.setValue(Integer.valueOf(size2));
                            break;
                    }
                    return p050s1.m.a;
                }
            });
            return;
        }
        HashMap map = new HashMap();
        Iterator it3 = i.i0(str4).iterator();
        Object obj2 = "";
        String str5 = null;
        while (it3.hasNext()) {
            String string2 = i.r0((String) it3.next()).toString();
            if (p.X(string2, "==PIDS==")) {
                obj2 = "PIDS";
            } else if (string2.startsWith("==FG==")) {
                obj2 = "FG";
            } else {
                if (obj2.equals("PIDS")) {
                    if ((string2.length() > 0 ? i3 : 0) != 0) {
                        int iE0 = i.e0(string2, ' ', 0, false, i2);
                        if (iE0 > 0) {
                            String strQ0 = i.q0(string2, iE0);
                            String string3 = i.r0(i.b0(string2, iE0 + i3)).toString();
                            Pattern patternCompile = Pattern.compile("\\s+");
                            j.d(patternCompile, "compile(...)");
                            j.e(string3, "input");
                            i.m0(0);
                            Matcher matcher = patternCompile.matcher(string3);
                            if (matcher.find()) {
                                ArrayList arrayList2 = new ArrayList(10);
                                int iEnd = 0;
                                do {
                                    arrayList2.add(string3.subSequence(iEnd, matcher.start()).toString());
                                    iEnd = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(string3.subSequence(iEnd, string3.length()).toString());
                                listF = arrayList2;
                            } else {
                                listF = S1.a.F(string3.toString());
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it4 = listF.iterator();
                            while (it4.hasNext()) {
                                Integer numY = p.Y((String) it4.next());
                                if (numY != null) {
                                    arrayList3.add(numY);
                                }
                            }
                            map.put(strQ0, arrayList3);
                        }
                    } else if (obj2.equals("FG")) {
                        Pattern patternCompile2 = Pattern.compile("u(?:\\d+|r)\\s+([A-Za-z0-9._]+)/");
                        j.d(patternCompile2, "compile(...)");
                        Matcher matcher2 = patternCompile2.matcher(string2);
                        j.d(matcher2, "matcher(...)");
                        eVarG = p031l0.c.g(matcher2, 0, string2);
                        if (eVarG != null) {
                            str5 = (String) ((L1.d) eVarG.a()).get(1);
                        } else {
                            str5 = null;
                        }
                    }
                } else if (obj2.equals("FG") && str5 == null) {
                    Pattern patternCompile3 = Pattern.compile("u(?:\\d+|r)\\s+([A-Za-z0-9._]+)/");
                    j.d(patternCompile3, "compile(...)");
                    Matcher matcher3 = patternCompile3.matcher(string2);
                    j.d(matcher3, "matcher(...)");
                    eVarG = p031l0.c.g(matcher3, 0, string2);
                    if (eVarG != null) {
                        str5 = (String) ((L1.d) eVarG.a()).get(1);
                    } else {
                        str5 = null;
                    }
                }
                i2 = 6;
                i3 = 1;
            }
        }
        for (d dVar3 : arrayList) {
            ConcurrentHashMap concurrentHashMap = f3291h;
            String str6 = dVar3.a;
            Object concurrentHashMap2 = concurrentHashMap.get(str6);
            if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str6, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
                concurrentHashMap2 = objPutIfAbsent;
            }
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap2;
            List list2 = (List) map.get(dVar3.f3298d);
            if (j.a(dVar3.f3298d, "ALL")) {
                for (p050s1.f fVar : w.d0(concurrentHashMap3)) {
                    String str7 = (String) fVar.f6499h;
                    int iIntValue = ((Number) fVar.f6500i).intValue();
                    List list3 = (List) map.get(str7);
                    if (!(list3 != null && list3.contains(Integer.valueOf(iIntValue)))) {
                        concurrentHashMap3.remove(str7);
                        Set set = (Set) f3293j.get(dVar3.a);
                        if (set != null) {
                            set.remove(Integer.valueOf(iIntValue));
                        }
                    }
                }
                if (str5 != null && !concurrentHashMap3.containsKey(str5)) {
                    if (str5.equals(context.getPackageName()) || f3295l.contains(str5)) {
                        zBooleanValue = false;
                    } else {
                        try {
                            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str5, 0);
                            j.d(applicationInfo, "getApplicationInfo(...)");
                            if (applicationInfo.category != 0) {
                                String str8 = applicationInfo.sourceDir;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                z2 = str8.startsWith("/data/app");
                            }
                            objT = Boolean.valueOf(z2);
                        } catch (Throwable th2) {
                            objT = h.t(th2);
                        }
                        Object obj3 = Boolean.FALSE;
                        if (objT instanceof p050s1.h) {
                            objT = obj3;
                        }
                        zBooleanValue = ((Boolean) objT).booleanValue();
                    }
                    if (zBooleanValue && (list = (List) map.get(str5)) != null && (num = (Integer) l.l0(list)) != null) {
                        b(dVar3, str5, num.intValue(), concurrentHashMap3);
                    }
                }
            } else {
                Integer num2 = list2 != null ? (Integer) l.l0(list2) : null;
                Set setEntrySet = concurrentHashMap3.entrySet();
                j.d(setEntrySet, "<get-entries>(...)");
                Set set2 = setEntrySet;
                if (set2 instanceof List) {
                    List list4 = (List) set2;
                    if (list4.isEmpty()) {
                        next = null;
                    } else {
                        next = list4.get(0);
                    }
                } else {
                    Iterator it5 = set2.iterator();
                    if (it5.hasNext()) {
                        next = it5.next();
                    } else {
                        next = null;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                p050s1.f fVar2 = entry != null ? new p050s1.f(entry.getKey(), entry.getValue()) : new p050s1.f("", -1);
                String str9 = (String) fVar2.f6499h;
                int iIntValue2 = ((Number) fVar2.f6500i).intValue();
                if (num2 == null) {
                    if (str9.length() > 0) {
                        d(dVar3, concurrentHashMap3);
                        concurrentHashMap3.clear();
                    }
                } else if (!j.a(str9, dVar3.f3298d) || iIntValue2 != num2.intValue()) {
                    if (str9.length() > 0) {
                        d(dVar3, concurrentHashMap3);
                    }
                    concurrentHashMap3.clear();
                    b(dVar3, dVar3.f3298d, num2.intValue(), concurrentHashMap3);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList(n.d0(arrayList));
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            arrayList4.add(((d) it6.next()).a);
        }
        v vVar = v.f6913h;
        int size3 = arrayList4.size();
        Set set3 = vVar;
        if (size3 != 0) {
            if (size3 != 1) {
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(x.b0(arrayList4.size()));
                l.u0(arrayList4, linkedHashSet2);
                set3 = linkedHashSet2;
            } else {
                Set setSingleton = Collections.singleton(arrayList4.get(0));
                j.d(setSingleton, "singleton(...)");
                set3 = setSingleton;
            }
        }
        for (p050s1.f fVar3 : w.d0(f3291h)) {
            String str10 = (String) fVar3.f6499h;
            ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) fVar3.f6500i;
            if (!set3.contains(str10)) {
                g gVar2 = g.a;
                d dVarA = g.a(str10);
                if (dVarA != null) {
                    d(dVarA, concurrentHashMap4);
                }
                f3291h.remove(str10);
                f3293j.remove(str10);
            }
        }
        Collection collectionValues2 = f3291h.values();
        j.d(collectionValues2, "<get-values>(...)");
        Iterator it7 = collectionValues2.iterator();
        while (it7.hasNext()) {
            size += ((ConcurrentHashMap) it7.next()).size();
        }
        final int i4 = 1;
        g(new E1.a() { // from class: X1.b
            @Override // E1.a
            public final Object b() {
                switch (i4) {
                    case 0:
                        c.f3288e.setValue(Integer.valueOf(size));
                        break;
                    default:
                        c.f3288e.setValue(Integer.valueOf(size));
                        break;
                }
                return p050s1.m.a;
            }
        });
    }

    public static void g(E1.a aVar) {
        if (j.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.b();
        } else {
            f3292i.post(new R0.a(aVar, 4));
        }
    }
}
