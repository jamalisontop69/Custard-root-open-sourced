package J;

import K.C0159a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: J.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0151w implements InterfaceC0143s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f2008A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC0145t f2009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0116e f2010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f2011j = new AtomicReference(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2012k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p021i.A f2013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J0 f2014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A.F f2015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p021i.B f2016o;
    public final p021i.B p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final A.F f2017q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0159a f2018r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0159a f2019s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.F f2020t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public A.F f2021u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2022v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0151w f2023w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2024x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0157z f2025y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final r f2026z;

    public C0151w(AbstractC0145t abstractC0145t, p052t0.r0 r0Var) {
        this.f2009h = abstractC0145t;
        this.f2010i = r0Var;
        p021i.A a = new p021i.A(new p021i.B());
        this.f2013l = a;
        J0 j2 = new J0();
        if (abstractC0145t.c()) {
            j2.f1821q = new p021i.q();
        }
        if (abstractC0145t.e()) {
            j2.b();
        }
        this.f2014m = j2;
        this.f2015n = new A.F(8);
        this.f2016o = new p021i.B();
        this.p = new p021i.B();
        this.f2017q = new A.F(8);
        C0159a c0159a = new C0159a();
        this.f2018r = c0159a;
        C0159a c0159a2 = new C0159a();
        this.f2019s = c0159a2;
        this.f2020t = new A.F(8);
        this.f2021u = new A.F(8);
        C0157z c0157z = new C0157z();
        c0157z.a = false;
        this.f2025y = c0157z;
        r rVar = new r(r0Var, abstractC0145t, j2, a, c0159a, c0159a2, this);
        abstractC0145t.l(rVar);
        this.f2026z = rVar;
        boolean z2 = abstractC0145t instanceof D0;
        int i2 = AbstractC0126j.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void A(Object obj) {
        synchronized (this.f2012k) {
            try {
                t(obj);
                Object objE = ((p021i.y) this.f2017q.f23i).e(obj);
                if (objE != null) {
                    if (objE instanceof p021i.B) {
                        p021i.B b2 = (p021i.B) objE;
                        Object[] objArr = b2.f4886b;
                        long[] jArr = b2.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j2 = jArr[i2];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((255 & j2) < 128) {
                                            t((I) objArr[(i2 << 3) + i4]);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i3 != 8) {
                                        break;
                                    } else if (i2 != length) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                    } else {
                        t((I) objE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J.InterfaceC0143s
    public final void a() {
        synchronized (this.f2012k) {
            try {
                r rVar = this.f2026z;
                if (!(!rVar.E)) {
                    C0114d.V("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f2008A) {
                    this.f2008A = true;
                    int i2 = AbstractC0126j.a;
                    C0159a c0159a = rVar.f1959K;
                    if (c0159a != null) {
                        g(c0159a);
                    }
                    boolean z2 = this.f2014m.f1814i > 0;
                    if (z2 || (!this.f2013l.f4890h.g())) {
                        C0149v c0149v = new C0149v(this.f2013l);
                        if (z2) {
                            this.f2010i.getClass();
                            L0 l0D = this.f2014m.d();
                            try {
                                C0114d.Q(l0D, c0149v);
                                l0D.e(true);
                                this.f2010i.clear();
                                this.f2010i.d();
                                c0149v.e();
                            } catch (Throwable th) {
                                l0D.e(false);
                                throw th;
                            }
                        }
                        c0149v.d();
                    }
                    r rVar2 = this.f2026z;
                    rVar2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        rVar2.f1965b.o(rVar2);
                        rVar2.D.f1883h.clear();
                        rVar2.f1980r.clear();
                        rVar2.f1968e.f2063i.T();
                        rVar2.f1983u = null;
                        rVar2.a.clear();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f2009h.p(this);
    }

    public final void b() {
        this.f2011j.set(null);
        this.f2018r.f2063i.T();
        this.f2019s.f2063i.T();
        p021i.A a = this.f2013l;
        if (!a.f4890h.g()) {
            new ArrayList();
            new ArrayList();
            new ArrayList();
            new ArrayList();
            if (!a.f4890h.g()) {
                Trace.beginSection("Compose:abandons");
                try {
                    Iterator it = a.iterator();
                    while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                        E0 e2 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                        ((K1.e) it).remove();
                        e2.d();
                    }
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        }
    }

    public final void c(Object obj, boolean z2) {
        Object objE = ((p021i.y) this.f2015n.f23i).e(obj);
        if (objE == null) {
            return;
        }
        boolean z3 = objE instanceof p021i.B;
        p021i.B b2 = this.f2016o;
        p021i.B b3 = this.p;
        A.F f2 = this.f2020t;
        if (!z3) {
            C0152w0 c0152w0 = (C0152w0) objE;
            if (f2.z(obj, c0152w0) || c0152w0.c(obj) == 1) {
                return;
            }
            if (c0152w0.f2032g == null || z2) {
                b2.a(c0152w0);
                return;
            } else {
                b3.a(c0152w0);
                return;
            }
        }
        p021i.B b4 = (p021i.B) objE;
        Object[] objArr = b4.f4886b;
        long[] jArr = b4.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        C0152w0 c0152w1 = (C0152w0) objArr[(i2 << 3) + i4];
                        if (!f2.z(obj, c0152w1) && c0152w1.c(obj) != 1) {
                            if (c0152w1.f2032g == null || z2) {
                                b2.a(c0152w1);
                            } else {
                                b3.a(c0152w1);
                            }
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x00d4 A[EDGE_INSN: B:194:0x00d4->B:37:0x00d4 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0194 A[EDGE_INSN: B:216:0x0194->B:72:0x0194 BREAK  A[LOOP:13: B:59:0x0150->B:70:0x018c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:13: B:59:0x0150->B:70:0x018c, LOOP_END] */
    public final void d(Set set, boolean z2) {
        A.F f2;
        long[] jArr;
        String str;
        int i2;
        String str2;
        boolean zC;
        Object[] objArr;
        String str3;
        Object[] objArr2;
        String str4;
        long[] jArr2;
        int i3;
        String str5;
        long[] jArr3;
        int i4;
        int i5;
        long j2;
        boolean zG;
        long[] jArr4;
        Object[] objArr3;
        long[] jArr5;
        Object[] objArr4;
        Object[] objArr5;
        A.F f3;
        Object[] objArr6;
        A.F f4;
        int i6;
        int i7;
        int i8;
        boolean z3 = set instanceof L.f;
        A.F f5 = this.f2017q;
        char c2 = 7;
        long j3 = -9187201950435737472L;
        int i9 = 8;
        if (z3) {
            p021i.B b2 = ((L.f) set).f2173h;
            Object[] objArr7 = b2.f4886b;
            long[] jArr6 = b2.a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j4 = jArr6[i10];
                    if ((((~j4) << c2) & j4 & j3) != j3) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j4 & 255) < 128) {
                                Object obj = objArr7[(i10 << 3) + i12];
                                if (obj instanceof C0152w0) {
                                    ((C0152w0) obj).c(null);
                                } else {
                                    c(obj, z2);
                                    Object objE = ((p021i.y) f5.f23i).e(obj);
                                    if (objE != null) {
                                        if (objE instanceof p021i.B) {
                                            p021i.B b3 = (p021i.B) objE;
                                            Object[] objArr8 = b3.f4886b;
                                            long[] jArr7 = b3.a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                f4 = f5;
                                                int i13 = 0;
                                                while (true) {
                                                    long j5 = jArr7[i13];
                                                    i6 = i11;
                                                    i7 = i12;
                                                    if ((((~j5) << c2) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i13 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i13++;
                                                        i11 = i6;
                                                        i12 = i7;
                                                        c2 = 7;
                                                    } else {
                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                        for (int i15 = 0; i15 < i14; i15++) {
                                                            if ((j5 & 255) < 128) {
                                                                c((I) objArr8[(i13 << 3) + i15], z2);
                                                            }
                                                            j5 >>= 8;
                                                        }
                                                        if (i14 != 8) {
                                                            break;
                                                        }
                                                        if (i13 != length2) {
                                                            break;
                                                        }
                                                        i13++;
                                                        i11 = i6;
                                                        i12 = i7;
                                                        c2 = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            f4 = f5;
                                            i6 = i11;
                                            i7 = i12;
                                            c((I) objE, z2);
                                        }
                                    }
                                    i8 = 8;
                                }
                                objArr6 = objArr7;
                                f4 = f5;
                                i6 = i11;
                                i7 = i12;
                                i8 = 8;
                            } else {
                                objArr6 = objArr7;
                                f4 = f5;
                                i6 = i11;
                                i7 = i12;
                                i8 = i9;
                            }
                            j4 >>= i8;
                            i12 = i7 + 1;
                            i9 = i8;
                            f5 = f4;
                            i11 = i6;
                            c2 = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        f3 = f5;
                        if (i11 != i9) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        f3 = f5;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    objArr7 = objArr5;
                    f5 = f3;
                    c2 = 7;
                    j3 = -9187201950435737472L;
                    i9 = 8;
                }
            }
        } else {
            A.F f6 = f5;
            for (Object obj2 : set) {
                if (obj2 instanceof C0152w0) {
                    ((C0152w0) obj2).c(null);
                    f2 = f6;
                } else {
                    c(obj2, z2);
                    f2 = f6;
                    Object objE2 = ((p021i.y) f2.f23i).e(obj2);
                    if (objE2 != null) {
                        if (objE2 instanceof p021i.B) {
                            p021i.B b4 = (p021i.B) objE2;
                            Object[] objArr9 = b4.f4886b;
                            long[] jArr8 = b4.a;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j6 = jArr8[i16];
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i16 != length3) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        int i17 = 8 - ((~(i16 - length3)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j6 & 255) < 128) {
                                                c((I) objArr9[(i16 << 3) + i18], z2);
                                            }
                                            j6 >>= 8;
                                        }
                                        if (i17 != 8) {
                                            break;
                                        } else if (i16 != length3) {
                                            break;
                                        } else {
                                            i16++;
                                        }
                                    }
                                }
                            }
                        } else {
                            c((I) objE2, z2);
                        }
                    }
                }
                f6 = f2;
            }
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        A.F f7 = this.f2015n;
        p021i.B b5 = this.f2016o;
        if (z2) {
            p021i.B b6 = this.p;
            if (b6.h()) {
                p021i.y yVar = (p021i.y) f7.f23i;
                long[] jArr9 = yVar.a;
                int length4 = jArr9.length - 2;
                if (length4 >= 0) {
                    int i19 = 0;
                    while (true) {
                        long j7 = jArr9[i19];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i20 = 8 - ((~(i19 - length4)) >>> 31);
                            int i21 = 0;
                            while (i21 < i20) {
                                if ((j7 & 255) < 128) {
                                    int i22 = (i19 << 3) + i21;
                                    Object obj3 = yVar.f4961b[i22];
                                    Object obj4 = yVar.f4962c[i22];
                                    if (obj4 instanceof p021i.B) {
                                        F1.j.c(obj4, str6);
                                        p021i.B b7 = (p021i.B) obj4;
                                        Object[] objArr10 = b7.f4886b;
                                        long[] jArr10 = b7.a;
                                        jArr3 = jArr9;
                                        int length5 = jArr10.length - 2;
                                        str5 = str6;
                                        i4 = length4;
                                        i5 = i19;
                                        if (length5 >= 0) {
                                            int i23 = 0;
                                            while (true) {
                                                long j8 = jArr10[i23];
                                                j2 = j7;
                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i24 = 8 - ((~(i23 - length5)) >>> 31);
                                                    int i25 = 0;
                                                    while (i25 < i24) {
                                                        if ((j8 & 255) < 128) {
                                                            jArr5 = jArr10;
                                                            int i26 = (i23 << 3) + i25;
                                                            objArr4 = objArr10;
                                                            C0152w0 c0152w0 = (C0152w0) objArr10[i26];
                                                            if (b6.c(c0152w0) || b5.c(c0152w0)) {
                                                                b7.k(i26);
                                                            }
                                                        } else {
                                                            jArr5 = jArr10;
                                                            objArr4 = objArr10;
                                                        }
                                                        j8 >>= 8;
                                                        i25++;
                                                        jArr10 = jArr5;
                                                        objArr10 = objArr4;
                                                    }
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                    if (i24 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                }
                                                if (i23 == length5) {
                                                    break;
                                                }
                                                i23++;
                                                j7 = j2;
                                                jArr10 = jArr4;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            j2 = j7;
                                        }
                                        zG = b7.g();
                                    } else {
                                        str5 = str6;
                                        jArr3 = jArr9;
                                        i4 = length4;
                                        i5 = i19;
                                        j2 = j7;
                                        F1.j.c(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C0152w0 c0152w1 = (C0152w0) obj4;
                                        zG = b6.c(c0152w1) || b5.c(c0152w1);
                                    }
                                    if (zG) {
                                        yVar.h(i22);
                                    }
                                } else {
                                    str5 = str6;
                                    jArr3 = jArr9;
                                    i4 = length4;
                                    i5 = i19;
                                    j2 = j7;
                                }
                                j7 = j2 >> 8;
                                i21++;
                                length4 = i4;
                                jArr9 = jArr3;
                                str6 = str5;
                                i19 = i5;
                            }
                            str4 = str6;
                            jArr2 = jArr9;
                            int i27 = length4;
                            int i28 = i19;
                            if (i20 != 8) {
                                break;
                            }
                            length4 = i27;
                            i3 = i28;
                        } else {
                            str4 = str6;
                            jArr2 = jArr9;
                            i3 = i19;
                        }
                        if (i3 == length4) {
                            break;
                        }
                        i19 = i3 + 1;
                        jArr9 = jArr2;
                        str6 = str4;
                    }
                }
                b6.b();
                j();
                return;
            }
        }
        String str7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (b5.h()) {
            p021i.y yVar2 = (p021i.y) f7.f23i;
            long[] jArr11 = yVar2.a;
            int length6 = jArr11.length - 2;
            if (length6 >= 0) {
                int i29 = 0;
                while (true) {
                    long j9 = jArr11[i29];
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i30 = 8 - ((~(i29 - length6)) >>> 31);
                        int i31 = 0;
                        while (i31 < i30) {
                            if ((j9 & 255) < 128) {
                                int i32 = (i29 << 3) + i31;
                                Object obj5 = yVar2.f4961b[i32];
                                Object obj6 = yVar2.f4962c[i32];
                                if (obj6 instanceof p021i.B) {
                                    String str8 = str7;
                                    F1.j.c(obj6, str8);
                                    p021i.B b8 = (p021i.B) obj6;
                                    Object[] objArr11 = b8.f4886b;
                                    long[] jArr12 = b8.a;
                                    int length7 = jArr12.length - 2;
                                    if (length7 >= 0) {
                                        int i33 = 0;
                                        while (true) {
                                            long j10 = jArr12[i33];
                                            long[] jArr13 = jArr12;
                                            i2 = i30;
                                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                int i35 = 0;
                                                while (i35 < i34) {
                                                    if ((j10 & 255) < 128) {
                                                        str3 = str8;
                                                        int i36 = (i33 << 3) + i35;
                                                        objArr2 = objArr11;
                                                        if (b5.c((C0152w0) objArr11[i36])) {
                                                            b8.k(i36);
                                                        }
                                                    } else {
                                                        str3 = str8;
                                                        objArr2 = objArr11;
                                                    }
                                                    j10 >>= 8;
                                                    i35++;
                                                    str8 = str3;
                                                    objArr11 = objArr2;
                                                }
                                                str2 = str8;
                                                objArr = objArr11;
                                                if (i34 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str8;
                                                objArr = objArr11;
                                            }
                                            if (i33 == length7) {
                                                break;
                                            }
                                            i33++;
                                            i30 = i2;
                                            jArr12 = jArr13;
                                            str8 = str2;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        str2 = str8;
                                        i2 = i30;
                                    }
                                    zC = b8.g();
                                } else {
                                    i2 = i30;
                                    str2 = str7;
                                    F1.j.c(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zC = b5.c((C0152w0) obj6);
                                }
                                if (zC) {
                                    yVar2.h(i32);
                                }
                            } else {
                                jArr11 = jArr11;
                                i29 = i29;
                                i2 = i30;
                                str2 = str7;
                                i31 = i31;
                            }
                            j9 >>= 8;
                            i31++;
                            i29 = i29;
                            jArr11 = jArr11;
                            i30 = i2;
                            str7 = str2;
                        }
                        jArr = jArr11;
                        int i37 = i29;
                        str = str7;
                        if (i30 != 8) {
                            break;
                        } else {
                            i29 = i37;
                        }
                    } else {
                        jArr = jArr11;
                        str = str7;
                    }
                    if (i29 == length6) {
                        break;
                    }
                    i29++;
                    jArr11 = jArr;
                    str7 = str;
                }
            }
            j();
            b5.b();
        }
    }

    @Override // J.InterfaceC0143s
    public final void e(E1.e eVar) {
        l((R.a) eVar);
    }

    public final void f() {
        synchronized (this.f2012k) {
            try {
                g(this.f2018r);
                o();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f2013l.f4890h.g()) {
                            p021i.A a = this.f2013l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a.f4890h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = a.iterator();
                                    while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                                        E0 e2 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                                        ((K1.e) it).remove();
                                        e2.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        b();
                        throw e3;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0208  */
    public final void g(C0159a c0159a) throws Throwable {
        C0149v c0149v;
        boolean z2;
        long[] jArr;
        int i2;
        boolean z3;
        C0149v c0149v2;
        long[] jArr2;
        int i3;
        int i4;
        char c2;
        long j2;
        int i5;
        boolean zG;
        long[] jArr3;
        long[] jArr4;
        InterfaceC0116e interfaceC0116e = this.f2010i;
        C0159a c0159a2 = this.f2019s;
        C0149v c0149v3 = new C0149v(this.f2013l);
        try {
            if (c0159a.f2063i.V()) {
                if (c0159a2.f2063i.V()) {
                    c0149v3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    interfaceC0116e.getClass();
                    L0 l0D = this.f2014m.d();
                    int i6 = 0;
                    try {
                        c0159a.S(interfaceC0116e, l0D, c0149v3);
                        boolean z4 = true;
                        l0D.e(true);
                        interfaceC0116e.d();
                        Trace.endSection();
                        c0149v3.e();
                        ArrayList arrayList = (ArrayList) c0149v3.f1999e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ((E1.a) arrayList.get(i7)).b();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f2022v) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f2022v = false;
                                p021i.y yVar = (p021i.y) this.f2015n.f23i;
                                long[] jArr5 = yVar.a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j3 = jArr5[i8];
                                        char c3 = 7;
                                        long j4 = -9187201950435737472L;
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8;
                                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                                            while (i6 < i10) {
                                                if ((j3 & 255) < 128) {
                                                    int i11 = (i8 << 3) + i6;
                                                    Object obj = yVar.f4961b[i11];
                                                    Object obj2 = yVar.f4962c[i11];
                                                    if (obj2 instanceof p021i.B) {
                                                        F1.j.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        p021i.B b2 = (p021i.B) obj2;
                                                        Object[] objArr = b2.f4886b;
                                                        long[] jArr6 = b2.a;
                                                        int length2 = jArr6.length - 2;
                                                        c0149v2 = c0149v3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i12 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j5 = jArr6[i12];
                                                                    i3 = length;
                                                                    i4 = i8;
                                                                    c2 = 7;
                                                                    j2 = -9187201950435737472L;
                                                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                                                        int i14 = 0;
                                                                        while (i14 < i13) {
                                                                            if ((j5 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i15 = (i12 << 3) + i14;
                                                                                if (!((C0152w0) objArr[i15]).b()) {
                                                                                    b2.k(i15);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j5 >>= 8;
                                                                            i14++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        z3 = true;
                                                                        if (i13 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                        z3 = true;
                                                                    }
                                                                    if (i12 == length2) {
                                                                        break;
                                                                    }
                                                                    i12++;
                                                                    length = i3;
                                                                    i8 = i4;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i3 = length;
                                                            i4 = i8;
                                                            c2 = 7;
                                                            j2 = -9187201950435737472L;
                                                            z3 = true;
                                                        }
                                                        zG = b2.g();
                                                    } else {
                                                        c0149v2 = c0149v3;
                                                        jArr2 = jArr5;
                                                        i3 = length;
                                                        i4 = i8;
                                                        c2 = c3;
                                                        j2 = -9187201950435737472L;
                                                        z3 = true;
                                                        F1.j.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zG = !((C0152w0) obj2).b();
                                                    }
                                                    if (zG) {
                                                        yVar.h(i11);
                                                    }
                                                    i5 = 8;
                                                } else {
                                                    z3 = z4;
                                                    c0149v2 = c0149v3;
                                                    jArr2 = jArr5;
                                                    i3 = length;
                                                    i4 = i8;
                                                    c2 = c3;
                                                    j2 = j4;
                                                    i5 = i9;
                                                }
                                                j3 >>= i5;
                                                i6++;
                                                i9 = i5;
                                                c3 = c2;
                                                j4 = j2;
                                                c0149v3 = c0149v2;
                                                jArr5 = jArr2;
                                                length = i3;
                                                i8 = i4;
                                                z4 = z3;
                                            }
                                            z2 = z4;
                                            c0149v = c0149v3;
                                            jArr = jArr5;
                                            int i16 = length;
                                            int i17 = i8;
                                            if (i10 != i9) {
                                                break;
                                            }
                                            length = i16;
                                            i2 = i17;
                                        } else {
                                            z2 = z4;
                                            c0149v = c0149v3;
                                            jArr = jArr5;
                                            i2 = i8;
                                        }
                                        if (i2 == length) {
                                            break;
                                        }
                                        i8 = i2 + 1;
                                        c0149v3 = c0149v;
                                        jArr5 = jArr;
                                        z4 = z2;
                                        i6 = 0;
                                    }
                                } else {
                                    c0149v = c0149v3;
                                }
                                j();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            c0149v = c0149v3;
                        }
                        if (c0159a2.f2063i.V()) {
                            c0149v.d();
                        }
                    } catch (Throwable th4) {
                        try {
                            l0D.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c0159a2.f2063i.V()) {
                    c0149v3.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c0159a2.f2063i.V()) {
                c0149v3.d();
            }
            throw th;
        }
    }

    public final void h() {
        synchronized (this.f2012k) {
            try {
                if (this.f2019s.f2063i.W()) {
                    g(this.f2019s);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f2013l.f4890h.g()) {
                            p021i.A a = this.f2013l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a.f4890h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = a.iterator();
                                    while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                                        E0 e2 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                                        ((K1.e) it).remove();
                                        e2.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        b();
                        throw e3;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        synchronized (this.f2012k) {
            try {
                this.f2026z.f1983u = null;
                if (!this.f2013l.f4890h.g()) {
                    p021i.A a = this.f2013l;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!a.f4890h.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = a.iterator();
                            while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                                E0 e2 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                                ((K1.e) it).remove();
                                e2.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f2013l.f4890h.g()) {
                            p021i.A a2 = this.f2013l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a2.f4890h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = a2.iterator();
                                    while (((K1.h) ((K1.e) it2).f2136i).hasNext()) {
                                        E0 e3 = (E0) ((K1.h) ((K1.e) it2).f2136i).next();
                                        ((K1.e) it2).remove();
                                        e3.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e4) {
                        b();
                        throw e4;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void j() {
        long[] jArr;
        long[] jArr2;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean zG;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C0151w c0151w = this;
        p021i.y yVar = (p021i.y) c0151w.f2017q.f23i;
        long[] jArr5 = yVar.a;
        int length = jArr5.length - 2;
        long j2 = 255;
        char c2 = 7;
        long j3 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j4 = jArr5[i7];
                if ((((~j4) << c2) & j4 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j4 & j2) < 128) {
                            int i10 = (i7 << 3) + i9;
                            Object obj = yVar.f4961b[i10];
                            Object obj2 = yVar.f4962c[i10];
                            boolean z2 = obj2 instanceof p021i.B;
                            A.F f2 = c0151w.f2015n;
                            if (z2) {
                                F1.j.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                p021i.B b2 = (p021i.B) obj2;
                                Object[] objArr3 = b2.f4886b;
                                long[] jArr6 = b2.a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i2 = length;
                                if (length2 >= 0) {
                                    int i11 = 0;
                                    while (true) {
                                        long j5 = jArr6[i11];
                                        i3 = i8;
                                        i4 = i9;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j5 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i14 = (i11 << 3) + i13;
                                                    objArr2 = objArr3;
                                                    if (!((p021i.y) f2.f23i).b((I) objArr3[i14])) {
                                                        b2.k(i14);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j5 >>= 8;
                                                i13++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i12 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i11 == length2) {
                                            break;
                                        }
                                        i11++;
                                        i8 = i3;
                                        i9 = i4;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i3 = i8;
                                    i4 = i9;
                                }
                                zG = b2.g();
                            } else {
                                jArr2 = jArr5;
                                i2 = length;
                                i3 = i8;
                                i4 = i9;
                                F1.j.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zG = !((p021i.y) f2.f23i).b((I) obj2);
                            }
                            if (zG) {
                                yVar.h(i10);
                            }
                            i5 = 8;
                        } else {
                            jArr2 = jArr5;
                            i2 = length;
                            i3 = i8;
                            i4 = i9;
                            i5 = i6;
                        }
                        j4 >>= i5;
                        i9 = i4 + 1;
                        i6 = i5;
                        jArr5 = jArr2;
                        length = i2;
                        i8 = i3;
                        j2 = 255;
                        c0151w = this;
                    }
                    jArr = jArr5;
                    int i15 = length;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i15;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c0151w = this;
                jArr5 = jArr;
                j2 = 255;
                c2 = 7;
                j3 = -9187201950435737472L;
                i6 = 8;
            }
        }
        p021i.B b3 = this.p;
        if (!b3.h()) {
            return;
        }
        Object[] objArr4 = b3.f4886b;
        long[] jArr7 = b3.a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j6 = jArr7[i16];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i17 = 8 - ((~(i16 - length3)) >>> 31);
                for (int i18 = 0; i18 < i17; i18++) {
                    if ((j6 & 255) < 128) {
                        int i19 = (i16 << 3) + i18;
                        if (!(((C0152w0) objArr4[i19]).f2032g != null)) {
                            b3.k(i19);
                        }
                    }
                    j6 >>= 8;
                }
                if (i17 != 8) {
                    return;
                }
            }
            if (i16 == length3) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final void k(R.a aVar) throws Exception {
        try {
            synchronized (this.f2012k) {
                n();
                A.F f2 = this.f2021u;
                this.f2021u = new A.F(8);
                try {
                    u();
                    r rVar = this.f2026z;
                    if (!rVar.f1968e.f2063i.V()) {
                        C0114d.w("Expected applyChanges() to have been called");
                        throw null;
                    }
                    rVar.p(f2, aVar);
                } catch (Exception e2) {
                    this.f2021u = f2;
                    throw e2;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f2013l.f4890h.g()) {
                    p021i.A a = this.f2013l;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!a.f4890h.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = a.iterator();
                            while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                                E0 e3 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                                ((K1.e) it).remove();
                                e3.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e4) {
                b();
                throw e4;
            }
        }
    }

    public final void l(R.a aVar) {
        if (!this.f2008A) {
            this.f2009h.a(this, aVar);
        } else {
            C0114d.V("The composition is disposed");
            throw null;
        }
    }

    public final void m() {
        synchronized (this.f2012k) {
            try {
                boolean z2 = this.f2014m.f1814i > 0;
                if (z2 || (!this.f2013l.f4890h.g())) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C0149v c0149v = new C0149v(this.f2013l);
                        if (z2) {
                            this.f2010i.getClass();
                            L0 l0D = this.f2014m.d();
                            try {
                                C0114d.B(l0D, c0149v);
                                l0D.e(true);
                                this.f2010i.d();
                                c0149v.e();
                            } catch (Throwable th) {
                                l0D.e(false);
                                throw th;
                            }
                        }
                        c0149v.d();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((p021i.y) this.f2015n.f23i).a();
                ((p021i.y) this.f2017q.f23i).a();
                ((p021i.y) this.f2021u.f23i).a();
                this.f2018r.f2063i.T();
                this.f2019s.f2063i.T();
                r rVar = this.f2026z;
                rVar.D.f1883h.clear();
                rVar.f1980r.clear();
                rVar.f1968e.f2063i.T();
                rVar.f1983u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f2011j;
        Object obj = C0114d.f1906g;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C0114d.x("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                d((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C0114d.x("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                d(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.f2011j;
        Object andSet = atomicReference.getAndSet(null);
        if (F1.j.a(andSet, C0114d.f1906g)) {
            return;
        }
        if (andSet instanceof Set) {
            d((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                d(set, false);
            }
            return;
        }
        if (andSet == null) {
            C0114d.x("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C0114d.x("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void p(ArrayList arrayList) throws Exception {
        int size = arrayList.size();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z2 = true;
                break;
            }
            ((AbstractC0115d0) ((p050s1.f) arrayList.get(i2)).f6499h).getClass();
            if (!F1.j.a(null, this)) {
                break;
            } else {
                i2++;
            }
        }
        C0114d.R(z2);
        try {
            r rVar = this.f2026z;
            rVar.getClass();
            try {
                rVar.B(arrayList);
                rVar.j();
            } catch (Throwable th) {
                rVar.a();
                throw th;
            }
        } catch (Throwable th2) {
            p021i.A a = this.f2013l;
            try {
                if (!a.f4890h.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!a.f4890h.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = a.iterator();
                            while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                                E0 e2 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                                ((K1.e) it).remove();
                                e2.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e3) {
                b();
                throw e3;
            }
        }
    }

    public final int q(C0152w0 c0152w0, Object obj) {
        C0151w c0151w;
        int i2 = c0152w0.a;
        if ((i2 & 2) != 0) {
            c0152w0.a = i2 | 4;
        }
        C0112c c0112c = c0152w0.f2028c;
        if (c0112c != null && c0112c.a()) {
            if (!this.f2014m.e(c0112c)) {
                synchronized (this.f2012k) {
                    c0151w = this.f2023w;
                }
                if (c0151w != null) {
                    r rVar = c0151w.f2026z;
                    if (rVar.E && rVar.a0(c0152w0, obj)) {
                        return 4;
                    }
                }
                return 1;
            }
            if (c0152w0.f2029d != null) {
                return s(c0152w0, c0112c, obj);
            }
        }
        return 1;
    }

    public final void r() {
        C0151w c0151w;
        synchronized (this.f2012k) {
            try {
                for (Object obj : this.f2014m.f1815j) {
                    C0152w0 c0152w0 = obj instanceof C0152w0 ? (C0152w0) obj : null;
                    if (c0152w0 != null && (c0151w = c0152w0.f2027b) != null) {
                        c0151w.q(c0152w0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc A[Catch: all -> 0x0043, LOOP:0: B:50:0x009a->B:65:0x00dc, LOOP_END, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000b, B:6:0x0011, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:19:0x0037, B:20:0x003c, B:21:0x003d, B:22:0x0042, B:27:0x0049, B:29:0x004f, B:37:0x005c, B:39:0x0061, B:40:0x006e, B:42:0x0072, B:43:0x007f, B:45:0x008b, B:47:0x008f, B:50:0x009a, B:52:0x00ad, B:54:0x00b9, B:56:0x00c3, B:61:0x00d2, B:65:0x00dc, B:66:0x00e0, B:69:0x00e5), top: B:81:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5 A[Catch: all -> 0x0043, EDGE_INSN: B:69:0x00e5->B:70:0x00ea BREAK  A[LOOP:0: B:50:0x009a->B:65:0x00dc], TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000b, B:6:0x0011, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:19:0x0037, B:20:0x003c, B:21:0x003d, B:22:0x0042, B:27:0x0049, B:29:0x004f, B:37:0x005c, B:39:0x0061, B:40:0x006e, B:42:0x0072, B:43:0x007f, B:45:0x008b, B:47:0x008f, B:50:0x009a, B:52:0x00ad, B:54:0x00b9, B:56:0x00c3, B:61:0x00d2, B:65:0x00dc, B:66:0x00e0, B:69:0x00e5), top: B:81:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5 A[SYNTHETIC] */
    public final int s(C0152w0 c0152w0, C0112c c0112c, Object obj) {
        int i2;
        synchronized (this.f2012k) {
            try {
                C0151w c0151w = this.f2023w;
                C0151w c0151w2 = null;
                if (c0151w != null) {
                    J0 j2 = this.f2014m;
                    int i3 = this.f2024x;
                    if (!(!j2.f1818m)) {
                        C0114d.w("Writer is active");
                        throw null;
                    }
                    if (i3 < 0 || i3 >= j2.f1814i) {
                        C0114d.w("Invalid group index");
                        throw null;
                    }
                    if (j2.e(c0112c)) {
                        int iJ = C0114d.j(j2.f1813h, i3) + i3;
                        int i4 = c0112c.a;
                        if (i3 > i4 || i4 >= iJ) {
                            c0151w = null;
                        }
                    } else {
                        c0151w = null;
                    }
                    c0151w2 = c0151w;
                }
                if (c0151w2 == null) {
                    r rVar = this.f2026z;
                    if (!(rVar.E && rVar.a0(c0152w0, obj))) {
                        u();
                        if (obj != null) {
                            if (obj instanceof I) {
                                Object objE = ((p021i.y) this.f2021u.f23i).e(c0152w0);
                                if (objE != null) {
                                    if (!(objE instanceof p021i.B)) {
                                        if (objE != Z.f1891l) {
                                            this.f2021u.q(c0152w0, obj);
                                            break;
                                        }
                                    } else {
                                        p021i.B b2 = (p021i.B) objE;
                                        Object[] objArr = b2.f4886b;
                                        long[] jArr = b2.a;
                                        int length = jArr.length - 2;
                                        if (length < 0) {
                                            this.f2021u.q(c0152w0, obj);
                                            break;
                                        }
                                        int i5 = 0;
                                        loop0: while (true) {
                                            long j3 = jArr[i5];
                                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i5 == length) {
                                                    this.f2021u.q(c0152w0, obj);
                                                    break;
                                                }
                                                i5++;
                                            } else {
                                                int i6 = 8;
                                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                                int i8 = 0;
                                                while (i8 < i7) {
                                                    if ((j3 & 255) >= 128) {
                                                        i2 = i6;
                                                    } else {
                                                        if (objArr[(i5 << 3) + i8] == Z.f1891l) {
                                                            break loop0;
                                                        }
                                                        i2 = 8;
                                                    }
                                                    j3 >>= i2;
                                                    i8++;
                                                    i6 = i2;
                                                }
                                                if (i7 == i6) {
                                                    if (i5 == length) {
                                                        i5++;
                                                    }
                                                }
                                                this.f2021u.q(c0152w0, obj);
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    this.f2021u.q(c0152w0, obj);
                                    break;
                                }
                            } else {
                                ((p021i.y) this.f2021u.f23i).i(c0152w0, Z.f1891l);
                            }
                        } else {
                            ((p021i.y) this.f2021u.f23i).i(c0152w0, Z.f1891l);
                        }
                    } else {
                        return 4;
                    }
                }
                if (c0151w2 != null) {
                    return c0151w2.s(c0152w0, c0112c, obj);
                }
                this.f2009h.i(this);
                return this.f2026z.E ? 3 : 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(Object obj) {
        Object objE = ((p021i.y) this.f2015n.f23i).e(obj);
        if (objE == null) {
            return;
        }
        boolean z2 = objE instanceof p021i.B;
        A.F f2 = this.f2020t;
        if (!z2) {
            C0152w0 c0152w0 = (C0152w0) objE;
            if (c0152w0.c(obj) == 4) {
                f2.q(obj, c0152w0);
                return;
            }
            return;
        }
        p021i.B b2 = (p021i.B) objE;
        Object[] objArr = b2.f4886b;
        long[] jArr = b2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        C0152w0 c0152w1 = (C0152w0) objArr[(i2 << 3) + i4];
                        if (c0152w1.c(obj) == 4) {
                            f2.q(obj, c0152w1);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void u() {
        if (this.f2025y.a) {
            return;
        }
        this.f2009h.getClass();
        F1.j.a(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z2 = set instanceof L.f;
        A.F f2 = this.f2017q;
        A.F f3 = this.f2015n;
        if (z2) {
            p021i.B b2 = ((L.f) set).f2173h;
            Object[] objArr = b2.f4886b;
            long[] jArr = b2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                loop0: while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                Object obj = objArr[(i2 << 3) + i4];
                                if (((p021i.y) f3.f23i).b(obj) || ((p021i.y) f2.f23i).b(obj)) {
                                    break loop0;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((p021i.y) f3.f23i).b(obj2) || ((p021i.y) f2.f23i).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        boolean zE;
        synchronized (this.f2012k) {
            try {
                n();
                try {
                    A.F f2 = this.f2021u;
                    this.f2021u = new A.F(8);
                    try {
                        u();
                        zE = this.f2026z.E(f2);
                        if (!zE) {
                            o();
                        }
                    } catch (Exception e2) {
                        this.f2021u = f2;
                        throw e2;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f2013l.f4890h.g()) {
                            p021i.A a = this.f2013l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a.f4890h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = a.iterator();
                                    while (((K1.h) ((K1.e) it).f2136i).hasNext()) {
                                        E0 e3 = (E0) ((K1.h) ((K1.e) it).f2136i).next();
                                        ((K1.e) it).remove();
                                        e3.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e4) {
                        b();
                        throw e4;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zE;
    }

    public final void x() {
        this.f2022v = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(L.f fVar) {
        Object obj;
        while (true) {
            Object obj2 = this.f2011j.get();
            if (obj2 == null ? true : obj2.equals(C0114d.f1906g)) {
                obj = fVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, fVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f2011j).toString());
                }
                F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj2;
                F1.j.e(setArr, "<this>");
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = fVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f2011j;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f2012k) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[LOOP:0: B:28:0x0070->B:43:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[EDGE_INSN: B:50:0x00be->B:44:0x00be BREAK  A[LOOP:0: B:28:0x0070->B:43:0x00bb], SYNTHETIC] */
    public final void z(Object obj) {
        C0152w0 c0152w0Y;
        int i2;
        int i3;
        r rVar = this.f2026z;
        if (rVar.f1988z <= 0 && (c0152w0Y = rVar.y()) != null) {
            int i4 = c0152w0Y.a | 1;
            c0152w0Y.a = i4;
            if ((i4 & 32) == 0) {
                p021i.v vVar = c0152w0Y.f2031f;
                if (vVar == null) {
                    vVar = new p021i.v();
                    c0152w0Y.f2031f = vVar;
                }
                int i5 = c0152w0Y.f2030e;
                int iB = vVar.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i3 = -1;
                } else {
                    i3 = vVar.f4951c[iB];
                }
                vVar.f4950b[iB] = obj;
                vVar.f4951c[iB] = i5;
                if (i3 == c0152w0Y.f2030e) {
                    return;
                }
            }
            if (obj instanceof T.w) {
                ((T.w) obj).f(1);
            }
            this.f2015n.q(obj, c0152w0Y);
            if (obj instanceof I) {
                I i6 = (I) obj;
                G gH = i6.h();
                A.F f2 = this.f2017q;
                f2.A(obj);
                p021i.v vVar2 = gH.f1784e;
                Object[] objArr = vVar2.f4950b;
                long[] jArr = vVar2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j2 = jArr[i7];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i7 != length) {
                                break;
                                break;
                            }
                            i7++;
                        } else {
                            int i8 = 8;
                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                            int i10 = 0;
                            while (i10 < i9) {
                                if ((j2 & 255) < 128) {
                                    T.v vVar3 = (T.v) objArr[(i7 << 3) + i10];
                                    if (vVar3 instanceof T.w) {
                                        ((T.w) vVar3).f(1);
                                    }
                                    f2.q(vVar3, obj);
                                    i2 = 8;
                                } else {
                                    i2 = i8;
                                }
                                j2 >>= i2;
                                i10++;
                                i8 = i2;
                            }
                            if (i9 != i8) {
                                break;
                            } else if (i7 != length) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                Object obj2 = gH.f1785f;
                p021i.y yVar = c0152w0Y.f2032g;
                if (yVar == null) {
                    yVar = new p021i.y();
                    c0152w0Y.f2032g = yVar;
                }
                yVar.i(i6, obj2);
            }
        }
    }
}
