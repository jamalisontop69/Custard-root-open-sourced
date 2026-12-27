package J;

import C0.C0037a;
import K.C0159a;
import K.C0160b;
import K.C0161c;
import K.C0163e;
import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f1951A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f1952B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0138p f1953C;
    public final V0 D;
    public boolean E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public I0 f1954F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public J0 f1955G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public L0 f1956H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f1957I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public InterfaceC0142r0 f1958J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0159a f1959K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0160b f1960L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0112c f1961M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0161c f1962N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f1963O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f1964P;
    public final InterfaceC0116e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0145t f1965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J0 f1966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f1967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0159a f1968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0159a f1969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0151w f1970g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0141q0 f1972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1974k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1975l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f1977n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p021i.o f1978o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1979q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public A.F f1983u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1984v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1986x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1988z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V0 f1971h = new V0(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Q f1976m = new Q();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f1980r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Q f1981s = new Q();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0142r0 f1982t = R.d.f2603k;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Q f1985w = new Q();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1987y = -1;

    public r(p052t0.r0 r0Var, AbstractC0145t abstractC0145t, J0 j2, p021i.A a, C0159a c0159a, C0159a c0159a2, C0151w c0151w) {
        this.a = r0Var;
        this.f1965b = abstractC0145t;
        this.f1966c = j2;
        this.f1967d = a;
        this.f1968e = c0159a;
        this.f1969f = c0159a2;
        this.f1970g = c0151w;
        this.f1952B = abstractC0145t.e() || abstractC0145t.c();
        this.f1953C = new C0138p(this, 0);
        this.D = new V0(0);
        I0 i0C = j2.c();
        i0C.c();
        this.f1954F = i0C;
        J0 j3 = new J0();
        if (abstractC0145t.e()) {
            j3.b();
        }
        if (abstractC0145t.c()) {
            j3.f1821q = new p021i.q();
        }
        this.f1955G = j3;
        L0 l0D = j3.d();
        l0D.e(true);
        this.f1956H = l0D;
        this.f1960L = new C0160b(this, c0159a);
        I0 i0C2 = this.f1955G.c();
        try {
            C0112c c0112cA = i0C2.a(0);
            i0C2.c();
            this.f1961M = c0112cA;
            this.f1962N = new C0161c();
        } catch (Throwable th) {
            i0C2.c();
            throw th;
        }
    }

    public static final int M(r rVar, int i2, boolean z2, int i3) {
        I0 i4 = rVar.f1954F;
        int[] iArr = i4.f1798b;
        int i5 = i2 * 5;
        if (!((iArr[i5 + 1] & 134217728) != 0)) {
            if (!C0114d.h(iArr, i2)) {
                if (C0114d.m(iArr, i2)) {
                    return 1;
                }
                return C0114d.o(iArr, i2);
            }
            int i6 = iArr[i5 + 3] + i2;
            int iM = 0;
            for (int i7 = i2 + 1; i7 < i6; i7 += iArr[(i7 * 5) + 3]) {
                boolean zM = C0114d.m(iArr, i7);
                C0160b c0160b = rVar.f1960L;
                if (zM) {
                    c0160b.g();
                    Object objI = i4.i(i7);
                    c0160b.g();
                    c0160b.f2070h.f1883h.add(objI);
                }
                iM += M(rVar, i7, zM || z2, zM ? 0 : i3 + iM);
                if (zM) {
                    c0160b.g();
                    c0160b.e();
                }
            }
            if (C0114d.m(iArr, i2)) {
                return 1;
            }
            return iM;
        }
        int i8 = iArr[i5];
        Object objJ = i4.j(iArr, i2);
        if (i8 != 206 || !F1.j.a(objJ, C0114d.f1904e)) {
            if (C0114d.m(iArr, i2)) {
                return 1;
            }
            return C0114d.o(iArr, i2);
        }
        Object objG = i4.g(i2, 0);
        C0134n c0134n = objG instanceof C0134n ? (C0134n) objG : null;
        if (c0134n != null) {
            for (r rVar2 : c0134n.f1924h.f1930e) {
                C0160b c0160b2 = rVar2.f1960L;
                J0 j2 = rVar2.f1966c;
                if (j2.f1814i > 0 && C0114d.h(j2.f1813h, 0)) {
                    C0159a c0159a = new C0159a();
                    rVar2.f1959K = c0159a;
                    I0 i0C = j2.c();
                    try {
                        rVar2.f1954F = i0C;
                        C0159a c0159a2 = c0160b2.f2064b;
                        try {
                            c0160b2.f2064b = c0159a;
                            rVar2.L(0);
                            c0160b2.f();
                            if (c0160b2.f2065c) {
                                C0159a c0159a3 = c0160b2.f2064b;
                                c0159a3.getClass();
                                c0159a3.f2063i.Y(K.A.f2049c);
                                if (c0160b2.f2065c) {
                                    c0160b2.h(false);
                                    c0160b2.h(false);
                                    C0159a c0159a4 = c0160b2.f2064b;
                                    c0159a4.getClass();
                                    c0159a4.f2063i.Y(K.m.f2086c);
                                    c0160b2.f2065c = false;
                                }
                            }
                            c0160b2.f2064b = c0159a2;
                            i0C.c();
                        } catch (Throwable th) {
                            c0160b2.f2064b = c0159a2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        i0C.c();
                        throw th2;
                    }
                }
                rVar.f1965b.m(rVar2.f1970g);
            }
        }
        return C0114d.o(iArr, i2);
    }

    public static final void b(r rVar, InterfaceC0142r0 interfaceC0142r0, Object obj) {
        rVar.Q(126665345, 0, null, null);
        rVar.C();
        rVar.f0(obj);
        int i2 = rVar.f1964P;
        try {
            rVar.f1964P = 126665345;
            if (rVar.f1963O) {
                L0.u(rVar.f1956H);
            }
            boolean z2 = (rVar.f1963O || F1.j.a(rVar.f1954F.e(), interfaceC0142r0)) ? false : true;
            if (z2) {
                rVar.I(interfaceC0142r0);
            }
            rVar.Q(202, 0, C0114d.f1902c, interfaceC0142r0);
            rVar.f1958J = null;
            boolean z3 = rVar.f1984v;
            rVar.f1984v = z2;
            C0114d.I(rVar, new R.a(316014703, new C0037a(obj, 1), true));
            rVar.f1984v = z3;
        } finally {
            rVar.r(false);
            rVar.f1958J = null;
            rVar.f1964P = i2;
            rVar.r(false);
        }
    }

    public final boolean A() {
        C0152w0 c0152w0Y;
        return (this.f1963O || this.f1986x || this.f1984v || (c0152w0Y = y()) == null || (c0152w0Y.a & 8) != 0) ? false : true;
    }

    public final void B(ArrayList arrayList) {
        C0159a c0159a = this.f1969f;
        C0160b c0160b = this.f1960L;
        C0159a c0159a2 = c0160b.f2064b;
        try {
            c0160b.f2064b = c0159a;
            c0159a.getClass();
            c0159a.f2063i.Y(K.y.f2102c);
            if (arrayList.size() > 0) {
                p050s1.f fVar = (p050s1.f) arrayList.get(0);
                AbstractC0115d0 abstractC0115d0 = (AbstractC0115d0) fVar.f6499h;
                abstractC0115d0.getClass();
                abstractC0115d0.getClass();
                throw null;
            }
            C0159a c0159a3 = c0160b.f2064b;
            c0159a3.getClass();
            c0159a3.f2063i.Y(K.n.f2087c);
            c0160b.f2068f = 0;
            c0160b.f2064b = c0159a2;
        } catch (Throwable th) {
            c0160b.f2064b = c0159a2;
            throw th;
        }
    }

    public final Object C() {
        boolean z2 = this.f1963O;
        Z z3 = C0132m.a;
        if (z2) {
            i0();
            return z3;
        }
        Object objH = this.f1954F.h();
        return (!this.f1986x || (objH instanceof C0134n)) ? objH : z3;
    }

    public final int D(int i2) {
        int iP = C0114d.p(this.f1954F.f1798b, i2) + 1;
        int i3 = 0;
        while (iP < i2) {
            if (!C0114d.l(this.f1954F.f1798b, iP)) {
                i3++;
            }
            iP += C0114d.j(this.f1954F.f1798b, iP);
        }
        return i3;
    }

    public final boolean E(A.F f2) {
        C0159a c0159a = this.f1968e;
        if (!c0159a.f2063i.V()) {
            C0114d.w("Expected applyChanges() to have been called");
            throw null;
        }
        if (((p021i.y) f2.f23i).f4964e <= 0 && !(!this.f1980r.isEmpty())) {
            return false;
        }
        p(f2, null);
        return c0159a.f2063i.W();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:18:0x0038, B:21:0x0040, B:23:0x0048, B:25:0x004e, B:26:0x0052, B:27:0x0053, B:29:0x0059, B:22:0x0044), top: B:34:0x0005, inners: #1 }] */
    public final Object F(C0151w c0151w, C0151w c0151w2, Integer num, List list, E1.a aVar) {
        Object objB;
        boolean z2 = this.E;
        int i2 = this.f1973j;
        try {
            this.E = true;
            this.f1973j = 0;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                p050s1.f fVar = (p050s1.f) list.get(i3);
                C0152w0 c0152w0 = (C0152w0) fVar.f6499h;
                Object obj = fVar.f6500i;
                if (obj != null) {
                    a0(c0152w0, obj);
                } else {
                    a0(c0152w0, null);
                }
            }
            if (c0151w == null) {
                objB = aVar.b();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (c0151w2 == null || c0151w2.equals(c0151w) || iIntValue < 0) {
                    objB = aVar.b();
                } else {
                    c0151w.f2023w = c0151w2;
                    c0151w.f2024x = iIntValue;
                    try {
                        objB = aVar.b();
                        c0151w.f2023w = null;
                        c0151w.f2024x = 0;
                    } catch (Throwable th) {
                        c0151w.f2023w = null;
                        c0151w.f2024x = 0;
                        throw th;
                    }
                }
                if (objB == null) {
                    objB = aVar.b();
                }
            }
            this.E = z2;
            this.f1973j = i2;
            return objB;
        } catch (Throwable th2) {
            this.E = z2;
            this.f1973j = i2;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:140:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:70:0x0165
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void G() {
        /*
            Method dump skipped, instruction units count: 788
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J.r.G():void");
    }

    public final void H() {
        L(this.f1954F.f1803g);
        C0160b c0160b = this.f1960L;
        c0160b.h(false);
        r rVar = c0160b.a;
        I0 i2 = rVar.f1954F;
        if (i2.f1799c > 0) {
            int i3 = i2.f1805i;
            Q q2 = c0160b.f2066d;
            int i4 = q2.f1858b;
            if ((i4 > 0 ? q2.a[i4 - 1] : -2) != i3) {
                if (!c0160b.f2065c && c0160b.f2067e) {
                    c0160b.h(false);
                    C0159a c0159a = c0160b.f2064b;
                    c0159a.getClass();
                    c0159a.f2063i.Y(K.p.f2089c);
                    c0160b.f2065c = true;
                }
                if (i3 > 0) {
                    C0112c c0112cA = i2.a(i3);
                    q2.b(i3);
                    c0160b.h(false);
                    C0159a c0159a2 = c0160b.f2064b;
                    c0159a2.getClass();
                    K.o oVar = K.o.f2088c;
                    K.H h2 = c0159a2.f2063i;
                    h2.Z(oVar);
                    p031l0.c.Q(h2, 0, c0112cA);
                    int i5 = h2.f2062o;
                    int i6 = oVar.a;
                    int iS = K.H.S(h2, i6);
                    int i7 = oVar.f2055b;
                    if (i5 != iS || h2.p != K.H.S(h2, i7)) {
                        StringBuilder sb = new StringBuilder();
                        int i8 = 0;
                        for (int i9 = 0; i9 < i6; i9++) {
                            if (((1 << i9) & h2.f2062o) != 0) {
                                if (i8 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(oVar.b(i9));
                                i8++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                        int i10 = 0;
                        for (int i11 = 0; i11 < i7; i11++) {
                            if (((1 << i11) & h2.p) != 0) {
                                if (i8 > 0) {
                                    sbK.append(", ");
                                }
                                sbK.append(oVar.c(i11));
                                i10++;
                            }
                        }
                        String string2 = sbK.toString();
                        F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                        sb2.append(oVar);
                        sb2.append(". Not all arguments were provided. Missing ");
                        B.j.p(sb2, i8, " int arguments (", string, ") and ");
                        B.j.r(sb2, i10, " object arguments (", string2, ").");
                        throw null;
                    }
                    c0160b.f2065c = true;
                }
            }
        }
        C0159a c0159a3 = c0160b.f2064b;
        c0159a3.getClass();
        c0159a3.f2063i.Y(K.w.f2100c);
        int i12 = c0160b.f2068f;
        I0 i13 = rVar.f1954F;
        c0160b.f2068f = C0114d.j(i13.f1798b, i13.f1803g) + i12;
    }

    public final void I(InterfaceC0142r0 interfaceC0142r0) {
        A.F f2 = this.f1983u;
        if (f2 == null) {
            f2 = new A.F(7);
            this.f1983u = f2;
        }
        ((SparseArray) f2.f23i).put(this.f1954F.f1803g, interfaceC0142r0);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public final void J(int i2, int i3, int i4) {
        I0 i5 = this.f1954F;
        if (i2 == i3) {
            i4 = i2;
        } else if (i2 != i4 && i3 != i4) {
            if (C0114d.p(i5.f1798b, i2) == i3) {
                i4 = i3;
            } else {
                int[] iArr = i5.f1798b;
                if (C0114d.p(iArr, i3) == i2) {
                    i4 = i2;
                } else {
                    int i6 = iArr[(i2 * 5) + 2];
                    if (i6 == iArr[(i3 * 5) + 2]) {
                        i4 = i6;
                    } else {
                        int iP = i2;
                        int i7 = 0;
                        while (iP > 0 && iP != i4) {
                            iP = C0114d.p(iArr, iP);
                            i7++;
                        }
                        int iP2 = i3;
                        int i8 = 0;
                        while (iP2 > 0 && iP2 != i4) {
                            iP2 = C0114d.p(iArr, iP2);
                            i8++;
                        }
                        int i9 = i7 - i8;
                        int i10 = i2;
                        for (int i11 = 0; i11 < i9; i11++) {
                            i10 = iArr[(i10 * 5) + 2];
                        }
                        int i12 = i8 - i7;
                        int i13 = i3;
                        for (int i14 = 0; i14 < i12; i14++) {
                            i13 = iArr[(i13 * 5) + 2];
                        }
                        i4 = i10;
                        for (int i15 = i13; i4 != i15; i15 = iArr[(i15 * 5) + 2]) {
                            i4 = iArr[(i4 * 5) + 2];
                        }
                    }
                }
            }
        }
        while (i2 > 0 && i2 != i4) {
            if (C0114d.m(i5.f1798b, i2)) {
                this.f1960L.e();
            }
            i2 = C0114d.p(i5.f1798b, i2);
        }
        q(i3, i4);
    }

    public final Object K() {
        boolean z2 = this.f1963O;
        Z z3 = C0132m.a;
        if (z2) {
            i0();
            return z3;
        }
        Object objH = this.f1954F.h();
        if (!this.f1986x || (objH instanceof C0134n)) {
            return objH instanceof F0 ? ((F0) objH).a : objH;
        }
        return z3;
    }

    public final void L(int i2) {
        M(this, i2, false, 0);
        this.f1960L.g();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    public final void N() {
        int iRotateLeft;
        int iHashCode;
        int iHashCode2;
        if (this.f1980r.isEmpty()) {
            this.f1974k = this.f1954F.l() + this.f1974k;
            return;
        }
        I0 i2 = this.f1954F;
        int iF = i2.f();
        int i3 = i2.f1803g;
        int i4 = i2.f1804h;
        int[] iArr = i2.f1798b;
        Object objJ = i3 < i4 ? i2.j(iArr, i3) : null;
        Object objE = i2.e();
        int i5 = this.f1975l;
        Z z2 = C0132m.a;
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(z2)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.f1964P, 3) ^ iF, 3) ^ i5;
            } else {
                this.f1964P = Integer.rotateLeft(objE.hashCode() ^ Integer.rotateLeft(this.f1964P, 3), 3) ^ i5;
            }
            T(null, C0114d.m(iArr, i2.f1803g));
            G();
            i2.d();
            if (objJ != null) {
                if (objJ instanceof Enum) {
                    iHashCode = ((Enum) objJ).ordinal();
                } else {
                    iHashCode = objJ.hashCode();
                }
                iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.f1964P, 3);
            } else {
                if (objE == null && iF == 207 && !objE.equals(z2)) {
                    this.f1964P = Integer.rotateRight(Integer.hashCode(objE.hashCode()) ^ Integer.rotateRight(this.f1964P ^ i5, 3), 3);
                    return;
                }
                iHashCode2 = Integer.rotateRight(this.f1964P ^ i5, 3) ^ Integer.hashCode(iF);
            }
            this.f1964P = Integer.rotateRight(iHashCode2, 3);
        }
        iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.f1964P, 3), 3);
        this.f1964P = iRotateLeft;
        T(null, C0114d.m(iArr, i2.f1803g));
        G();
        i2.d();
        if (objJ != null) {
            if (objE == null) {
            }
            iHashCode2 = Integer.rotateRight(this.f1964P ^ i5, 3) ^ Integer.hashCode(iF);
        } else {
            if (objJ instanceof Enum) {
                iHashCode = ((Enum) objJ).ordinal();
            } else {
                iHashCode = objJ.hashCode();
            }
            iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.f1964P, 3);
        }
        this.f1964P = Integer.rotateRight(iHashCode2, 3);
    }

    public final void O() {
        I0 i2 = this.f1954F;
        int i3 = i2.f1805i;
        this.f1974k = i3 >= 0 ? C0114d.o(i2.f1798b, i3) : 0;
        this.f1954F.m();
    }

    public final void P() {
        if (this.f1974k != 0) {
            C0114d.w("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C0152w0 c0152w0Y = y();
        if (c0152w0Y != null) {
            c0152w0Y.a |= 16;
        }
        if (this.f1980r.isEmpty()) {
            O();
        } else {
            G();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0205 A[LOOP:1: B:106:0x01c0->B:121:0x0205, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:212:0x040b A[PHI: r0
  0x040b: PHI (r0v1 J.r) = (r0v0 J.r), (r0v3 J.r) binds: [B:72:0x0135, B:211:0x0408] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:215:0x0422  */
    /* JADX WARN: Code duplicated, block: B:218:0x043e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0443 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0445 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0447  */
    /* JADX WARN: Code duplicated, block: B:223:0x044d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0450  */
    /* JADX WARN: Code duplicated, block: B:229:0x0481  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:230:0x0483  */
    /* JADX WARN: Code duplicated, block: B:239:0x0279 A[EDGE_INSN: B:239:0x0279->B:150:0x0279 BREAK  A[LOOP:1: B:106:0x01c0->B:121:0x0205], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x0114  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0139  */
    /* JADX WARN: Code duplicated, block: B:75:0x0143  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157  */
    /* JADX WARN: Code duplicated, block: B:87:0x0176  */
    /* JADX WARN: Code duplicated, block: B:89:0x0180  */
    public final void Q(int i2, int i3, Object obj, Object obj2) {
        int iRotateLeft;
        boolean z2;
        boolean z3;
        C0141q0 c0141q0;
        C0141q0 c0141q1;
        Object objValueOf;
        p021i.y yVar;
        Object objE;
        Object objRemove;
        ArrayList arrayList;
        p021i.q qVar;
        int i4;
        L0 l2;
        int i5;
        int i6;
        int i7;
        int i8;
        I0 i9;
        ArrayList arrayList2;
        int i10;
        int[] iArr;
        int iO;
        L0 l3;
        int i11;
        C0141q0 c0141q2;
        r rVar = this;
        Object obj3 = obj;
        i0();
        int i12 = rVar.f1975l;
        Z z4 = C0132m.a;
        if (obj3 == null) {
            if (obj2 == null || i2 != 207 || obj2.equals(z4)) {
                iRotateLeft = i12 ^ Integer.rotateLeft(Integer.rotateLeft(rVar.f1964P, 3) ^ i2, 3);
            } else {
                rVar.f1964P = i12 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(rVar.f1964P, 3), 3);
            }
            if (obj3 == null) {
                rVar.f1975l++;
            }
            if (i3 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (rVar.f1963O) {
                rVar.f1954F.f1807k++;
                l3 = rVar.f1956H;
                i11 = l3.f1842t;
                if (z2) {
                    l3.L(i2, z4, true, z4);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = z4;
                    }
                    l3.L(i2, obj3, false, obj2);
                } else {
                    if (obj3 == null) {
                        obj3 = z4;
                    }
                    l3.L(i2, obj3, false, z4);
                }
                c0141q2 = rVar.f1972i;
                if (c0141q2 != null) {
                    int i13 = (-2) - i11;
                    U u2 = new U(-1, i2, i13, -1);
                    c0141q2.f1949e.i(i13, new N(-1, rVar.f1973j - c0141q2.f1946b, 0));
                    c0141q2.f1948d.add(u2);
                }
                rVar.w(z2, null);
                return;
            }
            if (i3 != 1 && rVar.f1986x) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (rVar.f1972i == null) {
                int iF = rVar.f1954F.f();
                if (z3 && iF == i2) {
                    I0 i14 = rVar.f1954F;
                    int i15 = i14.f1803g;
                    if (F1.j.a(obj3, i15 < i14.f1804h ? i14.j(i14.f1798b, i15) : null)) {
                        rVar.T(obj2, z2);
                    } else {
                        i9 = rVar.f1954F;
                        i9.getClass();
                        arrayList2 = new ArrayList();
                        if (i9.f1807k <= 0) {
                            i10 = i9.f1803g;
                            while (i10 < i9.f1804h) {
                                int i16 = i10 * 5;
                                iArr = i9.f1798b;
                                int i17 = iArr[i16];
                                Object objJ = i9.j(iArr, i10);
                                if (C0114d.m(iArr, i10)) {
                                    iO = 1;
                                } else {
                                    iO = C0114d.o(iArr, i10);
                                }
                                arrayList2.add(new U(objJ, i17, i10, iO));
                                i10 += iArr[i16 + 3];
                            }
                        }
                        rVar.f1972i = new C0141q0(arrayList2, rVar.f1973j);
                    }
                } else {
                    i9 = rVar.f1954F;
                    i9.getClass();
                    arrayList2 = new ArrayList();
                    if (i9.f1807k <= 0) {
                        i10 = i9.f1803g;
                        while (i10 < i9.f1804h) {
                            int i18 = i10 * 5;
                            iArr = i9.f1798b;
                            int i19 = iArr[i18];
                            Object objJ2 = i9.j(iArr, i10);
                            if (C0114d.m(iArr, i10)) {
                                iO = 1;
                            } else {
                                iO = C0114d.o(iArr, i10);
                            }
                            arrayList2.add(new U(objJ2, i19, i10, iO));
                            i10 += iArr[i18 + 3];
                        }
                    }
                    rVar.f1972i = new C0141q0(arrayList2, rVar.f1973j);
                }
            }
            c0141q0 = rVar.f1972i;
            if (c0141q0 == null) {
                c0141q1 = null;
            } else {
                if (obj3 != null) {
                    objValueOf = new T(Integer.valueOf(i2), obj3);
                } else {
                    objValueOf = Integer.valueOf(i2);
                }
                yVar = ((C0117e0) c0141q0.f1950f.getValue()).a;
                objE = yVar.e(objValueOf);
                if (objE != null) {
                    if ((objE instanceof List) || ((objE instanceof G1.a) && !(objE instanceof G1.c))) {
                        yVar.g(objValueOf);
                        objRemove = objE;
                    } else {
                        List listB = F1.x.b(objE);
                        objRemove = listB.remove(0);
                        if (listB.isEmpty()) {
                            yVar.g(objValueOf);
                        }
                    }
                    F1.j.c(objRemove, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                } else {
                    objRemove = null;
                }
                U u3 = (U) objRemove;
                arrayList = c0141q0.f1948d;
                qVar = c0141q0.f1949e;
                i4 = c0141q0.f1946b;
                if (!z3 || u3 == null) {
                    rVar.f1954F.f1807k++;
                    rVar.f1963O = true;
                    rVar.f1958J = null;
                    if (rVar.f1956H.f1845w) {
                        L0 l0D = rVar.f1955G.d();
                        rVar.f1956H = l0D;
                        l0D.G();
                        rVar.f1957I = false;
                        rVar.f1958J = null;
                    }
                    rVar.f1956H.d();
                    l2 = rVar.f1956H;
                    int i20 = l2.f1842t;
                    if (z2) {
                        l2.L(i2, z4, true, z4);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = z4;
                        }
                        l2.L(i2, obj3, false, obj2);
                    } else {
                        if (obj3 == null) {
                            obj3 = z4;
                        }
                        l2.L(i2, obj3, false, z4);
                    }
                    rVar.f1961M = rVar.f1956H.b(i20);
                    int i21 = (-2) - i20;
                    U u4 = new U(-1, i2, i21, -1);
                    qVar.i(i21, new N(-1, rVar.f1973j - i4, 0));
                    arrayList.add(u4);
                    ArrayList arrayList3 = new ArrayList();
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = rVar.f1973j;
                    }
                    c0141q1 = new C0141q0(arrayList3, i5);
                } else {
                    arrayList.add(u3);
                    int i22 = u3.f1875c;
                    N n2 = (N) qVar.f(i22);
                    rVar.f1973j = (n2 != null ? n2.f1848b : -1) + i4;
                    N n3 = (N) qVar.f(i22);
                    int i23 = n3 != null ? n3.a : -1;
                    int i24 = c0141q0.f1947c;
                    int i25 = i23 - i24;
                    char c2 = 7;
                    int i26 = 8;
                    if (i23 <= i24) {
                        i6 = i25;
                        if (i24 > i23) {
                            Object[] objArr = qVar.f4928c;
                            long[] jArr = qVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i27 = 0;
                                while (true) {
                                    long j2 = jArr[i27];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i28 = 8 - ((~(i27 - length)) >>> 31);
                                        int i29 = 0;
                                        while (i29 < i28) {
                                            if ((j2 & 255) < 128) {
                                                N n4 = (N) objArr[(i27 << 3) + i29];
                                                int i30 = n4.a;
                                                if (i30 == i23) {
                                                    n4.a = i24;
                                                } else if (i23 + 1 <= i30 && i30 < i24) {
                                                    n4.a = i30 - 1;
                                                }
                                                i8 = 8;
                                            } else {
                                                i8 = i26;
                                            }
                                            j2 >>= i8;
                                            i29++;
                                            i26 = i8;
                                        }
                                        i7 = i26;
                                        if (i28 != i7) {
                                            break;
                                        }
                                    } else {
                                        i7 = i26;
                                    }
                                    if (i27 == length) {
                                        break;
                                    }
                                    i27++;
                                    i26 = i7;
                                }
                            }
                        }
                    } else {
                        Object[] objArr2 = qVar.f4928c;
                        long[] jArr2 = qVar.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i31 = 0;
                            while (true) {
                                long j3 = jArr2[i31];
                                i6 = i25;
                                if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i32 = 8 - ((~(i31 - length2)) >>> 31);
                                    for (int i33 = 0; i33 < i32; i33++) {
                                        if ((j3 & 255) < 128) {
                                            N n5 = (N) objArr2[(i31 << 3) + i33];
                                            int i34 = n5.a;
                                            if (i34 == i23) {
                                                n5.a = i24;
                                            } else if (i24 <= i34 && i34 < i23) {
                                                n5.a = i34 + 1;
                                            }
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i32 != 8) {
                                        break;
                                    }
                                    if (i31 != length2) {
                                        break;
                                    }
                                    i31++;
                                    i25 = i6;
                                    c2 = 7;
                                } else if (i31 != length2) {
                                    break;
                                    break;
                                } else {
                                    i31++;
                                    i25 = i6;
                                    c2 = 7;
                                }
                            }
                        } else {
                            i6 = i25;
                        }
                    }
                    C0160b c0160b = rVar.f1960L;
                    int i35 = c0160b.f2068f;
                    r rVar2 = c0160b.a;
                    c0160b.f2068f = (i22 - rVar2.f1954F.f1803g) + i35;
                    rVar.f1954F.k(i22);
                    if (i6 > 0) {
                        c0160b.h(false);
                        I0 i36 = rVar2.f1954F;
                        if (i36.f1799c > 0) {
                            int i37 = i36.f1805i;
                            Q q2 = c0160b.f2066d;
                            int i38 = q2.f1858b;
                            if ((i38 > 0 ? q2.a[i38 - 1] : -2) != i37) {
                                if (!c0160b.f2065c && c0160b.f2067e) {
                                    c0160b.h(false);
                                    C0159a c0159a = c0160b.f2064b;
                                    c0159a.getClass();
                                    c0159a.f2063i.Y(K.p.f2089c);
                                    c0160b.f2065c = true;
                                }
                                if (i37 > 0) {
                                    C0112c c0112cA = i36.a(i37);
                                    q2.b(i37);
                                    c0160b.h(false);
                                    C0159a c0159a2 = c0160b.f2064b;
                                    c0159a2.getClass();
                                    K.o oVar = K.o.f2088c;
                                    K.H h2 = c0159a2.f2063i;
                                    h2.Z(oVar);
                                    p031l0.c.Q(h2, 0, c0112cA);
                                    int i39 = h2.f2062o;
                                    int i40 = oVar.a;
                                    int iS = K.H.S(h2, i40);
                                    int i41 = oVar.f2055b;
                                    if (i39 != iS || h2.p != K.H.S(h2, i41)) {
                                        int i42 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i43 = 0;
                                        int i44 = 0;
                                        while (i43 < i40) {
                                            if (((i42 << i43) & h2.f2062o) != 0) {
                                                if (i44 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(oVar.b(i43));
                                                i44++;
                                            }
                                            i43++;
                                            i42 = 1;
                                        }
                                        String string = sb.toString();
                                        StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                                        int i45 = 0;
                                        int i46 = 0;
                                        while (i45 < i41) {
                                            int i47 = i41;
                                            if (((1 << i45) & h2.p) != 0) {
                                                if (i44 > 0) {
                                                    sbK.append(", ");
                                                }
                                                sbK.append(oVar.c(i45));
                                                i46++;
                                            }
                                            i45++;
                                            i41 = i47;
                                        }
                                        String string2 = sbK.toString();
                                        F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                                        sb2.append(oVar);
                                        sb2.append(". Not all arguments were provided. Missing ");
                                        B.j.p(sb2, i44, " int arguments (", string, ") and ");
                                        B.j.r(sb2, i46, " object arguments (", string2, ").");
                                        throw null;
                                    }
                                    c0160b.f2065c = true;
                                }
                            }
                        }
                        C0159a c0159a3 = c0160b.f2064b;
                        c0159a3.getClass();
                        K.t tVar = K.t.f2097c;
                        K.H h3 = c0159a3.f2063i;
                        h3.Z(tVar);
                        p031l0.c.P(h3, 0, i6);
                        int i48 = h3.f2062o;
                        int i49 = tVar.a;
                        int iS2 = K.H.S(h3, i49);
                        int i50 = tVar.f2055b;
                        if (i48 != iS2 || h3.p != K.H.S(h3, i50)) {
                            StringBuilder sb3 = new StringBuilder();
                            int i51 = 0;
                            for (int i52 = 0; i52 < i49; i52++) {
                                if (((1 << i52) & h3.f2062o) != 0) {
                                    if (i51 > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(tVar.b(i52));
                                    i51++;
                                }
                            }
                            String string3 = sb3.toString();
                            StringBuilder sbK2 = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
                            int i53 = 0;
                            int i54 = 0;
                            while (i53 < i50) {
                                int i55 = i50;
                                if (((1 << i53) & h3.p) != 0) {
                                    if (i51 > 0) {
                                        sbK2.append(", ");
                                    }
                                    sbK2.append(tVar.c(i53));
                                    i54++;
                                }
                                i53++;
                                i50 = i55;
                            }
                            String string4 = sbK2.toString();
                            F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(tVar);
                            sb4.append(". Not all arguments were provided. Missing ");
                            B.j.p(sb4, i51, " int arguments (", string3, ") and ");
                            B.j.r(sb4, i54, " object arguments (", string4, ").");
                            throw null;
                        }
                    }
                    rVar = this;
                    rVar.T(obj2, z2);
                    c0141q1 = null;
                }
            }
            rVar.w(z2, c0141q1);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(rVar.f1964P, 3), 3);
        rVar.f1964P = iRotateLeft;
        if (obj3 == null) {
            rVar.f1975l++;
        }
        if (i3 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (rVar.f1963O) {
            rVar.f1954F.f1807k++;
            l3 = rVar.f1956H;
            i11 = l3.f1842t;
            if (z2) {
                l3.L(i2, z4, true, z4);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = z4;
                }
                l3.L(i2, obj3, false, obj2);
            } else {
                if (obj3 == null) {
                    obj3 = z4;
                }
                l3.L(i2, obj3, false, z4);
            }
            c0141q2 = rVar.f1972i;
            if (c0141q2 != null) {
                int i110 = (-2) - i11;
                U u5 = new U(-1, i2, i110, -1);
                c0141q2.f1949e.i(i110, new N(-1, rVar.f1973j - c0141q2.f1946b, 0));
                c0141q2.f1948d.add(u5);
            }
            rVar.w(z2, null);
            return;
        }
        if (i3 != 1) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (rVar.f1972i == null) {
            int iF2 = rVar.f1954F.f();
            if (z3) {
                i9 = rVar.f1954F;
                i9.getClass();
                arrayList2 = new ArrayList();
                if (i9.f1807k <= 0) {
                    i10 = i9.f1803g;
                    while (i10 < i9.f1804h) {
                        int i111 = i10 * 5;
                        iArr = i9.f1798b;
                        int i112 = iArr[i111];
                        Object objJ3 = i9.j(iArr, i10);
                        if (C0114d.m(iArr, i10)) {
                            iO = 1;
                        } else {
                            iO = C0114d.o(iArr, i10);
                        }
                        arrayList2.add(new U(objJ3, i112, i10, iO));
                        i10 += iArr[i111 + 3];
                    }
                }
                rVar.f1972i = new C0141q0(arrayList2, rVar.f1973j);
            } else {
                i9 = rVar.f1954F;
                i9.getClass();
                arrayList2 = new ArrayList();
                if (i9.f1807k <= 0) {
                    i10 = i9.f1803g;
                    while (i10 < i9.f1804h) {
                        int i113 = i10 * 5;
                        iArr = i9.f1798b;
                        int i114 = iArr[i113];
                        Object objJ4 = i9.j(iArr, i10);
                        if (C0114d.m(iArr, i10)) {
                            iO = 1;
                        } else {
                            iO = C0114d.o(iArr, i10);
                        }
                        arrayList2.add(new U(objJ4, i114, i10, iO));
                        i10 += iArr[i113 + 3];
                    }
                }
                rVar.f1972i = new C0141q0(arrayList2, rVar.f1973j);
            }
        }
        c0141q0 = rVar.f1972i;
        if (c0141q0 == null) {
            c0141q1 = null;
        } else {
            if (obj3 != null) {
                objValueOf = new T(Integer.valueOf(i2), obj3);
            } else {
                objValueOf = Integer.valueOf(i2);
            }
            yVar = ((C0117e0) c0141q0.f1950f.getValue()).a;
            objE = yVar.e(objValueOf);
            if (objE != null) {
                if (objE instanceof List) {
                    yVar.g(objValueOf);
                    objRemove = objE;
                } else {
                    yVar.g(objValueOf);
                    objRemove = objE;
                }
                F1.j.c(objRemove, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
            } else {
                objRemove = null;
            }
            U u6 = (U) objRemove;
            arrayList = c0141q0.f1948d;
            qVar = c0141q0.f1949e;
            i4 = c0141q0.f1946b;
            if (z3) {
            }
            rVar.f1954F.f1807k++;
            rVar.f1963O = true;
            rVar.f1958J = null;
            if (rVar.f1956H.f1845w) {
                L0 l0D2 = rVar.f1955G.d();
                rVar.f1956H = l0D2;
                l0D2.G();
                rVar.f1957I = false;
                rVar.f1958J = null;
            }
            rVar.f1956H.d();
            l2 = rVar.f1956H;
            int i210 = l2.f1842t;
            if (z2) {
                l2.L(i2, z4, true, z4);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = z4;
                }
                l2.L(i2, obj3, false, obj2);
            } else {
                if (obj3 == null) {
                    obj3 = z4;
                }
                l2.L(i2, obj3, false, z4);
            }
            rVar.f1961M = rVar.f1956H.b(i210);
            int i211 = (-2) - i210;
            U u7 = new U(-1, i2, i211, -1);
            qVar.i(i211, new N(-1, rVar.f1973j - i4, 0));
            arrayList.add(u7);
            ArrayList arrayList4 = new ArrayList();
            if (z2) {
                i5 = 0;
            } else {
                i5 = rVar.f1973j;
            }
            c0141q1 = new C0141q0(arrayList4, i5);
        }
        rVar.w(z2, c0141q1);
    }

    public final void R() {
        Q(-127, 0, null, null);
    }

    public final void S(int i2, C0123h0 c0123h0) {
        Q(i2, 0, c0123h0, null);
    }

    public final void T(Object obj, boolean z2) {
        if (z2) {
            I0 i2 = this.f1954F;
            if (i2.f1807k <= 0) {
                if (C0114d.m(i2.f1798b, i2.f1803g)) {
                    i2.n();
                    return;
                } else {
                    C0114d.U("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f1954F.e() != obj) {
            C0160b c0160b = this.f1960L;
            c0160b.getClass();
            c0160b.h(false);
            C0159a c0159a = c0160b.f2064b;
            c0159a.getClass();
            K.C c2 = K.C.f2051c;
            K.H h2 = c0159a.f2063i;
            h2.Z(c2);
            p031l0.c.Q(h2, 0, obj);
            int i3 = h2.f2062o;
            int i4 = c2.a;
            int iS = K.H.S(h2, i4);
            int i5 = c2.f2055b;
            if (i3 != iS || h2.p != K.H.S(h2, i5)) {
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i4; i7++) {
                    if (((1 << i7) & h2.f2062o) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c2.b(i7));
                        i6++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                int i8 = 0;
                for (int i9 = 0; i9 < i5; i9++) {
                    if (((1 << i9) & h2.p) != 0) {
                        if (i6 > 0) {
                            sbK.append(", ");
                        }
                        sbK.append(c2.c(i9));
                        i8++;
                    }
                }
                String string2 = sbK.toString();
                F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(c2);
                sb2.append(". Not all arguments were provided. Missing ");
                B.j.p(sb2, i6, " int arguments (", string, ") and ");
                B.j.r(sb2, i8, " object arguments (", string2, ").");
                throw null;
            }
        }
        this.f1954F.n();
    }

    public final void U(int i2) {
        int i3;
        int i4;
        if (this.f1972i != null) {
            Q(i2, 0, null, null);
            return;
        }
        i0();
        this.f1964P = this.f1975l ^ Integer.rotateLeft(Integer.rotateLeft(this.f1964P, 3) ^ i2, 3);
        this.f1975l++;
        I0 i5 = this.f1954F;
        boolean z2 = this.f1963O;
        Z z3 = C0132m.a;
        if (z2) {
            i5.f1807k++;
            this.f1956H.L(i2, z3, false, z3);
            w(false, null);
            return;
        }
        if (i5.f() == i2 && ((i4 = i5.f1803g) >= i5.f1804h || !C0114d.l(i5.f1798b, i4))) {
            i5.n();
            w(false, null);
            return;
        }
        if (i5.f1807k <= 0 && (i3 = i5.f1803g) != i5.f1804h) {
            int i6 = this.f1973j;
            H();
            this.f1960L.i(i6, i5.l());
            C0114d.q(this.f1980r, i3, i5.f1803g);
        }
        i5.f1807k++;
        this.f1963O = true;
        this.f1958J = null;
        if (this.f1956H.f1845w) {
            L0 l0D = this.f1955G.d();
            this.f1956H = l0D;
            l0D.G();
            this.f1957I = false;
            this.f1958J = null;
        }
        L0 l2 = this.f1956H;
        l2.d();
        int i7 = l2.f1842t;
        l2.L(i2, z3, false, z3);
        this.f1961M = l2.b(i7);
        w(false, null);
    }

    public final void V(int i2) {
        Q(i2, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    public final r W(int i2) {
        C0152w0 c0152w0;
        U(i2);
        boolean z2 = this.f1963O;
        V0 v2 = this.D;
        C0151w c0151w = this.f1970g;
        if (z2) {
            F1.j.c(c0151w, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C0152w0 c0152w1 = new C0152w0(c0151w);
            v2.f1883h.add(c0152w1);
            f0(c0152w1);
            c0152w1.f2030e = this.f1951A;
            c0152w1.a &= -17;
        } else {
            ArrayList arrayList = this.f1980r;
            int iF = C0114d.F(this.f1954F.f1805i, arrayList);
            S s2 = iF >= 0 ? (S) arrayList.remove(iF) : null;
            Object objH = this.f1954F.h();
            if (F1.j.a(objH, C0132m.a)) {
                F1.j.c(c0151w, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
                c0152w0 = new C0152w0(c0151w);
                f0(c0152w0);
            } else {
                F1.j.c(objH, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                c0152w0 = (C0152w0) objH;
            }
            if (s2 == null) {
                int i3 = c0152w0.a;
                boolean z3 = (i3 & 64) != 0;
                if (z3) {
                    c0152w0.a = i3 & (-65);
                }
                if (z3) {
                    c0152w0.a |= 8;
                } else {
                    c0152w0.a &= -9;
                }
            } else {
                c0152w0.a |= 8;
            }
            v2.f1883h.add(c0152w0);
            c0152w0.f2030e = this.f1951A;
            c0152w0.a &= -17;
        }
        return this;
    }

    public final void X(Object obj) {
        if (!this.f1963O && this.f1954F.f() == 207 && !F1.j.a(this.f1954F.e(), obj) && this.f1987y < 0) {
            this.f1987y = this.f1954F.f1803g;
            this.f1986x = true;
        }
        Q(207, 0, null, obj);
    }

    public final void Y() {
        Q(125, 2, null, null);
        this.f1979q = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void Z() {
        this.f1975l = 0;
        J0 j2 = this.f1966c;
        this.f1954F = j2.c();
        Q(100, 0, null, null);
        AbstractC0145t abstractC0145t = this.f1965b;
        abstractC0145t.n();
        this.f1982t = abstractC0145t.f();
        this.f1985w.b(this.f1984v ? 1 : 0);
        this.f1984v = g(this.f1982t);
        this.f1958J = null;
        if (!this.p) {
            this.p = abstractC0145t.d();
        }
        if (!this.f1952B) {
            this.f1952B = abstractC0145t.e();
        }
        Set set = (Set) C0114d.N(this.f1982t, U.b.a);
        if (set != null) {
            set.add(j2);
            abstractC0145t.k(set);
        }
        Q(abstractC0145t.g(), 0, null, null);
    }

    public final void a() {
        j();
        this.f1971h.f1883h.clear();
        this.f1976m.f1858b = 0;
        this.f1981s.f1858b = 0;
        this.f1985w.f1858b = 0;
        this.f1983u = null;
        C0161c c0161c = this.f1962N;
        c0161c.f2076j.T();
        c0161c.f2075i.T();
        this.f1964P = 0;
        this.f1988z = 0;
        this.f1979q = false;
        this.f1963O = false;
        this.f1986x = false;
        this.E = false;
        this.f1987y = -1;
        I0 i2 = this.f1954F;
        if (!i2.f1802f) {
            i2.c();
        }
        if (this.f1956H.f1845w) {
            return;
        }
        x();
    }

    public final boolean a0(C0152w0 c0152w0, Object obj) {
        C0112c c0112c = c0152w0.f2028c;
        if (c0112c == null) {
            return false;
        }
        int iA = this.f1954F.a.a(c0112c);
        if (!this.E || iA < this.f1954F.f1803g) {
            return false;
        }
        ArrayList arrayList = this.f1980r;
        int iF = C0114d.F(iA, arrayList);
        if (iF < 0) {
            int i2 = -(iF + 1);
            if (!(obj instanceof I)) {
                obj = null;
            }
            arrayList.add(i2, new S(c0152w0, iA, obj));
        } else {
            S s2 = (S) arrayList.get(iF);
            if (obj instanceof I) {
                Object obj2 = s2.f1861c;
                if (obj2 == null) {
                    s2.f1861c = obj;
                } else if (obj2 instanceof p021i.B) {
                    ((p021i.B) obj2).a(obj);
                } else {
                    int i3 = p021i.G.a;
                    p021i.B b2 = new p021i.B(2);
                    b2.f4886b[b2.d(obj2)] = obj2;
                    b2.f4886b[b2.d(obj)] = obj;
                    s2.f1861c = b2;
                }
            } else {
                s2.f1861c = null;
            }
        }
        return true;
    }

    public final void b0(int i2, int i3) {
        if (g0(i2) != i3) {
            if (i2 < 0) {
                p021i.o oVar = this.f1978o;
                if (oVar == null) {
                    oVar = new p021i.o();
                    this.f1978o = oVar;
                }
                oVar.g(i2, i3);
                return;
            }
            int[] iArr = this.f1977n;
            if (iArr == null) {
                int i4 = this.f1954F.f1799c;
                int[] iArr2 = new int[i4];
                Arrays.fill(iArr2, 0, i4, -1);
                this.f1977n = iArr2;
                iArr = iArr2;
            }
            iArr[i2] = i3;
        }
    }

    public final void c(Object obj, E1.e eVar) {
        int i2 = 1;
        int i3 = 0;
        if (this.f1963O) {
            C0161c c0161c = this.f1962N;
            c0161c.getClass();
            K.D d2 = K.D.f2052c;
            K.H h2 = c0161c.f2075i;
            h2.Z(d2);
            p031l0.c.Q(h2, 0, obj);
            F1.j.c(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            F1.x.d(2, eVar);
            p031l0.c.Q(h2, 1, eVar);
            int i4 = h2.f2062o;
            int i5 = d2.a;
            int iS = K.H.S(h2, i5);
            int i6 = d2.f2055b;
            if (i4 == iS && h2.p == K.H.S(h2, i6)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            while (i7 < i5) {
                if (((i2 << i7) & h2.f2062o) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(d2.b(i7));
                    i3++;
                }
                i7++;
                i2 = 1;
            }
            String string = sb.toString();
            StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            int i9 = 0;
            while (i8 < i6) {
                int i10 = i6;
                if (((1 << i8) & h2.p) != 0) {
                    if (i3 > 0) {
                        sbK.append(", ");
                    }
                    sbK.append(d2.c(i8));
                    i9++;
                }
                i8++;
                i6 = i10;
            }
            String string2 = sbK.toString();
            F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(d2);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.p(sb2, i3, " int arguments (", string, ") and ");
            B.j.r(sb2, i9, " object arguments (", string2, ").");
            throw null;
        }
        C0160b c0160b = this.f1960L;
        c0160b.f();
        C0159a c0159a = c0160b.f2064b;
        c0159a.getClass();
        K.D d3 = K.D.f2052c;
        K.H h3 = c0159a.f2063i;
        h3.Z(d3);
        p031l0.c.Q(h3, 0, obj);
        F1.j.c(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        F1.x.d(2, eVar);
        p031l0.c.Q(h3, 1, eVar);
        int i11 = h3.f2062o;
        int i12 = d3.a;
        int iS2 = K.H.S(h3, i12);
        int i13 = d3.f2055b;
        if (i11 == iS2 && h3.p == K.H.S(h3, i13)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            if (((1 << i15) & h3.f2062o) != 0) {
                if (i14 > 0) {
                    sb3.append(", ");
                }
                sb3.append(d3.b(i15));
                i14++;
            }
        }
        String string3 = sb3.toString();
        StringBuilder sbK2 = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
        int i16 = 0;
        int i17 = 0;
        while (i16 < i13) {
            int i18 = i13;
            if (((1 << i16) & h3.p) != 0) {
                if (i14 > 0) {
                    sbK2.append(", ");
                }
                sbK2.append(d3.c(i16));
                i17++;
            }
            i16++;
            i13 = i18;
        }
        String string4 = sbK2.toString();
        F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(d3);
        sb4.append(". Not all arguments were provided. Missing ");
        B.j.p(sb4, i14, " int arguments (", string3, ") and ");
        B.j.r(sb4, i17, " object arguments (", string4, ").");
        throw null;
    }

    public final void c0(int i2, int i3) {
        int iG0 = g0(i2);
        if (iG0 != i3) {
            int i4 = i3 - iG0;
            V0 v2 = this.f1971h;
            int size = v2.f1883h.size() - 1;
            while (i2 != -1) {
                int iG1 = g0(i2) + i4;
                b0(i2, iG1);
                for (int i5 = size; -1 < i5; i5--) {
                    C0141q0 c0141q0 = (C0141q0) v2.f1883h.get(i5);
                    if (c0141q0 != null && c0141q0.a(i2, iG1)) {
                        size = i5 - 1;
                        break;
                    }
                }
                if (i2 < 0) {
                    i2 = this.f1954F.f1805i;
                } else if (C0114d.m(this.f1954F.f1798b, i2)) {
                    return;
                } else {
                    i2 = C0114d.p(this.f1954F.f1798b, i2);
                }
            }
        }
    }

    public final boolean d(float f2) {
        Object objC = C();
        if ((objC instanceof Float) && f2 == ((Number) objC).floatValue()) {
            return false;
        }
        f0(Float.valueOf(f2));
        return true;
    }

    public final R.d d0(InterfaceC0142r0 interfaceC0142r0, R.d dVar) {
        R.d dVar2 = (R.d) interfaceC0142r0;
        dVar2.getClass();
        R.c cVar = new R.c(dVar2);
        cVar.putAll(dVar);
        R.d dVarA = cVar.a();
        S(204, C0114d.f1903d);
        C();
        f0(dVarA);
        C();
        f0(dVar);
        r(false);
        return dVarA;
    }

    public final boolean e(int i2) {
        Object objC = C();
        if ((objC instanceof Integer) && i2 == ((Number) objC).intValue()) {
            return false;
        }
        f0(Integer.valueOf(i2));
        return true;
    }

    public final void e0(Object obj) {
        int i2;
        I0 i3;
        int i4;
        L0 l2;
        if (obj instanceof E0) {
            C0112c c0112cA = null;
            if (this.f1963O) {
                C0159a c0159a = this.f1960L.f2064b;
                c0159a.getClass();
                K.v vVar = K.v.f2099c;
                K.H h2 = c0159a.f2063i;
                h2.Z(vVar);
                p031l0.c.Q(h2, 0, (E0) obj);
                int i5 = h2.f2062o;
                int i6 = vVar.a;
                int iS = K.H.S(h2, i6);
                int i7 = vVar.f2055b;
                if (i5 != iS || h2.p != K.H.S(h2, i7)) {
                    StringBuilder sb = new StringBuilder();
                    int i8 = 0;
                    for (int i9 = 0; i9 < i6; i9++) {
                        if (((1 << i9) & h2.f2062o) != 0) {
                            if (i8 > 0) {
                                sb.append(", ");
                            }
                            sb.append(vVar.b(i9));
                            i8++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                    int i10 = 0;
                    for (int i11 = 0; i11 < i7; i11++) {
                        if (((1 << i11) & h2.p) != 0) {
                            if (i8 > 0) {
                                sbK.append(", ");
                            }
                            sbK.append(vVar.c(i11));
                            i10++;
                        }
                    }
                    String string2 = sbK.toString();
                    F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(vVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb2, i8, " int arguments (", string, ") and ");
                    B.j.r(sb2, i10, " object arguments (", string2, ").");
                    throw null;
                }
            }
            this.f1967d.add(obj);
            E0 e2 = (E0) obj;
            if (this.f1963O) {
                L0 l3 = this.f1956H;
                int i12 = l3.f1842t;
                if (i12 > l3.f1844v + 1) {
                    int i13 = i12 - 1;
                    int iZ = l3.z(l3.f1825b, i13);
                    while (true) {
                        i4 = i13;
                        i13 = iZ;
                        l2 = this.f1956H;
                        if (i13 == l2.f1844v || i13 < 0) {
                            break;
                        } else {
                            iZ = l2.z(l2.f1825b, i13);
                        }
                    }
                    c0112cA = l2.b(i4);
                }
            } else {
                I0 i14 = this.f1954F;
                int i15 = i14.f1803g;
                if (i15 > i14.f1805i + 1) {
                    int i16 = i15 - 1;
                    int iP = C0114d.p(i14.f1798b, i16);
                    while (true) {
                        i2 = i16;
                        i16 = iP;
                        i3 = this.f1954F;
                        if (i16 == i3.f1805i || i16 < 0) {
                            break;
                        } else {
                            iP = C0114d.p(i3.f1798b, i16);
                        }
                    }
                    c0112cA = i3.a(i2);
                }
            }
            F0 f2 = new F0();
            f2.a = e2;
            f2.f1780b = c0112cA;
            obj = f2;
        }
        f0(obj);
    }

    public final boolean f(long j2) {
        Object objC = C();
        if ((objC instanceof Long) && j2 == ((Number) objC).longValue()) {
            return false;
        }
        f0(Long.valueOf(j2));
        return true;
    }

    public final void f0(Object obj) {
        if (this.f1963O) {
            this.f1956H.N(obj);
            return;
        }
        I0 i2 = this.f1954F;
        boolean z2 = i2.f1810n;
        C0160b c0160b = this.f1960L;
        if (!z2) {
            C0112c c0112cA = i2.a(i2.f1805i);
            C0159a c0159a = c0160b.f2064b;
            c0159a.getClass();
            C0163e c0163e = C0163e.f2078c;
            K.H h2 = c0159a.f2063i;
            h2.Z(c0163e);
            p031l0.c.Q(h2, 0, c0112cA);
            p031l0.c.Q(h2, 1, obj);
            int i3 = h2.f2062o;
            int i4 = c0163e.a;
            int iS = K.H.S(h2, i4);
            int i5 = c0163e.f2055b;
            if (i3 == iS && h2.p == K.H.S(h2, i5)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & h2.f2062o) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0163e.b(i7));
                    i6++;
                }
            }
            String string = sb.toString();
            StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            int i9 = 0;
            while (i8 < i5) {
                int i10 = i5;
                if (((1 << i8) & h2.p) != 0) {
                    if (i6 > 0) {
                        sbK.append(", ");
                    }
                    sbK.append(c0163e.c(i8));
                    i9++;
                }
                i8++;
                i5 = i10;
            }
            String string2 = sbK.toString();
            F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0163e);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.p(sb2, i6, " int arguments (", string, ") and ");
            B.j.r(sb2, i9, " object arguments (", string2, ").");
            throw null;
        }
        int iR = (i2.f1808l - C0114d.r(i2.f1798b, i2.f1805i)) - 1;
        if (c0160b.a.f1954F.f1805i - c0160b.f2068f >= 0) {
            c0160b.h(true);
            C0159a c0159a2 = c0160b.f2064b;
            K.q qVar = K.q.f2093g;
            K.H h3 = c0159a2.f2063i;
            h3.Z(qVar);
            p031l0.c.Q(h3, 0, obj);
            p031l0.c.P(h3, 0, iR);
            if (h3.f2062o == K.H.S(h3, 1) && h3.p == K.H.S(h3, 1)) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            int i11 = 0;
            for (int i12 = 0; i12 < 1; i12++) {
                if (((1 << i12) & h3.f2062o) != 0) {
                    if (i11 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(qVar.b(i12));
                    i11++;
                }
            }
            String string3 = sb3.toString();
            StringBuilder sbK2 = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 1; i14 < i15; i15 = 1) {
                if (((i15 << i14) & h3.p) != 0) {
                    if (i11 > 0) {
                        sbK2.append(", ");
                    }
                    sbK2.append(qVar.c(i14));
                    i13++;
                }
                i14++;
            }
            String string4 = sbK2.toString();
            F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(qVar);
            sb4.append(". Not all arguments were provided. Missing ");
            B.j.p(sb4, i11, " int arguments (", string3, ") and ");
            B.j.r(sb4, i13, " object arguments (", string4, ").");
            throw null;
        }
        I0 i16 = this.f1954F;
        C0112c c0112cA2 = i16.a(i16.f1805i);
        C0159a c0159a3 = c0160b.f2064b;
        K.q qVar2 = K.q.f2092f;
        K.H h4 = c0159a3.f2063i;
        h4.Z(qVar2);
        p031l0.c.Q(h4, 0, obj);
        p031l0.c.Q(h4, 1, c0112cA2);
        p031l0.c.P(h4, 0, iR);
        if (h4.f2062o == K.H.S(h4, 1) && h4.p == K.H.S(h4, 2)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        int i17 = 0;
        for (int i18 = 0; i18 < 1; i18++) {
            if (((1 << i18) & h4.f2062o) != 0) {
                if (i17 > 0) {
                    sb5.append(", ");
                }
                sb5.append(qVar2.b(i18));
                i17++;
            }
        }
        String string5 = sb5.toString();
        StringBuilder sbK3 = B.j.k(string5, "StringBuilder().apply(builderAction).toString()");
        int i19 = 0;
        int i20 = 0;
        for (int i21 = 2; i20 < i21; i21 = 2) {
            if (((1 << i20) & h4.p) != 0) {
                if (i17 > 0) {
                    sbK3.append(", ");
                }
                sbK3.append(qVar2.c(i20));
                i19++;
            }
            i20++;
        }
        String string6 = sbK3.toString();
        F1.j.d(string6, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(qVar2);
        sb6.append(". Not all arguments were provided. Missing ");
        B.j.p(sb6, i17, " int arguments (", string5, ") and ");
        B.j.r(sb6, i19, " object arguments (", string6, ").");
        throw null;
    }

    public final boolean g(Object obj) {
        if (F1.j.a(C(), obj)) {
            return false;
        }
        f0(obj);
        return true;
    }

    public final int g0(int i2) {
        int i3;
        if (i2 >= 0) {
            int[] iArr = this.f1977n;
            return (iArr == null || (i3 = iArr[i2]) < 0) ? C0114d.o(this.f1954F.f1798b, i2) : i3;
        }
        p021i.o oVar = this.f1978o;
        if (oVar == null || oVar.c(i2) < 0) {
            return 0;
        }
        return oVar.d(i2);
    }

    public final boolean h(boolean z2) {
        Object objC = C();
        if ((objC instanceof Boolean) && z2 == ((Boolean) objC).booleanValue()) {
            return false;
        }
        f0(Boolean.valueOf(z2));
        return true;
    }

    public final void h0() {
        if (!this.f1979q) {
            C0114d.w("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f1979q = false;
        if (!(!this.f1963O)) {
            C0114d.w("useNode() called while inserting");
            throw null;
        }
        I0 i2 = this.f1954F;
        Object objI = i2.i(i2.f1805i);
        C0160b c0160b = this.f1960L;
        c0160b.g();
        c0160b.f2070h.f1883h.add(objI);
        if (this.f1986x && (objI instanceof InterfaceC0128k)) {
            c0160b.f();
            C0159a c0159a = c0160b.f2064b;
            c0159a.getClass();
            if (objI instanceof InterfaceC0128k) {
                c0159a.f2063i.Y(K.F.f2054c);
            }
        }
    }

    public final boolean i(Object obj) {
        if (C() == obj) {
            return false;
        }
        f0(obj);
        return true;
    }

    public final void i0() {
        if (!this.f1979q) {
            return;
        }
        C0114d.w("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final void j() {
        this.f1972i = null;
        this.f1973j = 0;
        this.f1974k = 0;
        this.f1964P = 0;
        this.f1979q = false;
        C0160b c0160b = this.f1960L;
        c0160b.f2065c = false;
        c0160b.f2066d.f1858b = 0;
        c0160b.f2068f = 0;
        this.D.f1883h.clear();
        this.f1977n = null;
        this.f1978o = null;
    }

    public final int k(int i2, int i3, int i4, int i5) {
        int iOrdinal;
        Object objB;
        if (i2 == i4) {
            return i5;
        }
        I0 i6 = this.f1954F;
        boolean zL = C0114d.l(i6.f1798b, i2);
        int[] iArr = i6.f1798b;
        if (zL) {
            Object objJ = i6.j(iArr, i2);
            if (objJ != null) {
                iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iOrdinal = 0;
            }
        } else {
            int iHashCode = iArr[i2 * 5];
            if (iHashCode == 207 && (objB = i6.b(iArr, i2)) != null && !objB.equals(C0132m.a)) {
                iHashCode = objB.hashCode();
            }
            iOrdinal = iHashCode;
        }
        if (iOrdinal == 126665345) {
            return iOrdinal;
        }
        int iP = C0114d.p(this.f1954F.f1798b, i2);
        if (iP != i4) {
            i5 = k(iP, D(iP), i4, i5);
        }
        if (C0114d.l(this.f1954F.f1798b, i2)) {
            i3 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i5, 3) ^ iOrdinal, 3) ^ i3;
    }

    public final Object l(AbstractC0146t0 abstractC0146t0) {
        return C0114d.N(n(), abstractC0146t0);
    }

    public final void m(E1.a aVar) {
        if (!this.f1979q) {
            C0114d.w("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f1979q = false;
        if (!this.f1963O) {
            C0114d.w("createNode() can only be called when inserting");
            throw null;
        }
        Q q2 = this.f1976m;
        int i2 = q2.a[q2.f1858b - 1];
        L0 l2 = this.f1956H;
        C0112c c0112cB = l2.b(l2.f1844v);
        this.f1974k++;
        C0161c c0161c = this.f1962N;
        K.q qVar = K.q.f2090d;
        K.H h2 = c0161c.f2075i;
        h2.Z(qVar);
        p031l0.c.Q(h2, 0, aVar);
        p031l0.c.P(h2, 0, i2);
        p031l0.c.Q(h2, 1, c0112cB);
        if (!(h2.f2062o == K.H.S(h2, 1) && h2.p == K.H.S(h2, 2))) {
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 1; i3 < i5; i5 = 1) {
                if ((h2.f2062o & (i5 << i3)) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(qVar.b(i3));
                    i4++;
                }
                i3++;
            }
            String string = sb.toString();
            StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 2; i6 < i8; i8 = 2) {
                if (((1 << i6) & h2.p) != 0) {
                    if (i4 > 0) {
                        sbK.append(", ");
                    }
                    sbK.append(qVar.c(i6));
                    i7++;
                }
                i6++;
            }
            String string2 = sbK.toString();
            F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(qVar);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.p(sb2, i4, " int arguments (", string, ") and ");
            B.j.r(sb2, i7, " object arguments (", string2, ").");
            throw null;
        }
        K.q qVar2 = K.q.f2091e;
        K.H h3 = c0161c.f2076j;
        h3.Z(qVar2);
        p031l0.c.P(h3, 0, i2);
        p031l0.c.Q(h3, 0, c0112cB);
        if (h3.f2062o == K.H.S(h3, 1) && h3.p == K.H.S(h3, 1)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i9 < i11; i11 = 1) {
            if ((h3.f2062o & (i11 << i9)) != 0) {
                if (i10 > 0) {
                    sb3.append(", ");
                }
                sb3.append(qVar2.b(i9));
                i10++;
            }
            i9++;
        }
        String string3 = sb3.toString();
        StringBuilder sbK2 = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
        int i12 = 0;
        for (int i13 = 0; i13 < 1; i13++) {
            if (((1 << i13) & h3.p) != 0) {
                if (i10 > 0) {
                    sbK2.append(", ");
                }
                sbK2.append(qVar2.c(i13));
                i12++;
            }
        }
        String string4 = sbK2.toString();
        F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(qVar2);
        sb4.append(". Not all arguments were provided. Missing ");
        B.j.p(sb4, i10, " int arguments (", string3, ") and ");
        B.j.r(sb4, i12, " object arguments (", string4, ").");
        throw null;
    }

    public final InterfaceC0142r0 n() {
        InterfaceC0142r0 interfaceC0142r0;
        InterfaceC0142r0 interfaceC0142r1;
        Object obj;
        Object obj2;
        InterfaceC0142r0 interfaceC0142r2 = this.f1958J;
        if (interfaceC0142r2 != null) {
            return interfaceC0142r2;
        }
        int iP = this.f1954F.f1805i;
        boolean z2 = this.f1963O;
        C0123h0 c0123h0 = C0114d.f1902c;
        if (z2 && this.f1957I) {
            int iZ = this.f1956H.f1844v;
            while (iZ > 0) {
                L0 l2 = this.f1956H;
                if (l2.f1825b[l2.p(iZ) * 5] == 202) {
                    L0 l3 = this.f1956H;
                    int iP2 = l3.p(iZ);
                    if (C0114d.l(l3.f1825b, iP2)) {
                        Object[] objArr = l3.f1826c;
                        int[] iArr = l3.f1825b;
                        int i2 = iP2 * 5;
                        obj = objArr[C0114d.y(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
                    } else {
                        obj = null;
                    }
                    if (F1.j.a(obj, c0123h0)) {
                        L0 l4 = this.f1956H;
                        int iP3 = l4.p(iZ);
                        if (C0114d.k(l4.f1825b, iP3)) {
                            Object[] objArr2 = l4.f1826c;
                            int[] iArr2 = l4.f1825b;
                            obj2 = objArr2[C0114d.y(iArr2[(iP3 * 5) + 1] >> 29) + l4.f(iArr2, iP3)];
                        } else {
                            obj2 = C0132m.a;
                        }
                        F1.j.c(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        InterfaceC0142r0 interfaceC0142r3 = (InterfaceC0142r0) obj2;
                        this.f1958J = interfaceC0142r3;
                        return interfaceC0142r3;
                    }
                }
                L0 l5 = this.f1956H;
                iZ = l5.z(l5.f1825b, iZ);
            }
        }
        if (this.f1954F.f1799c > 0) {
            while (iP > 0) {
                I0 i3 = this.f1954F;
                int[] iArr3 = i3.f1798b;
                if (iArr3[iP * 5] == 202 && F1.j.a(i3.j(iArr3, iP), c0123h0)) {
                    A.F f2 = this.f1983u;
                    if (f2 == null || (interfaceC0142r1 = (InterfaceC0142r0) ((SparseArray) f2.f23i).get(iP)) == null) {
                        I0 i4 = this.f1954F;
                        Object objB = i4.b(i4.f1798b, iP);
                        F1.j.c(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC0142r0 = (InterfaceC0142r0) objB;
                    } else {
                        interfaceC0142r0 = interfaceC0142r1;
                    }
                    this.f1958J = interfaceC0142r0;
                    return interfaceC0142r0;
                }
                iP = C0114d.p(this.f1954F.f1798b, iP);
            }
        }
        InterfaceC0142r0 interfaceC0142r4 = this.f1982t;
        this.f1958J = interfaceC0142r4;
        return interfaceC0142r4;
    }

    public final void o(boolean z2) {
        if (!(this.f1974k == 0)) {
            C0114d.w("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.f1963O) {
            return;
        }
        if (!z2) {
            O();
            return;
        }
        I0 i2 = this.f1954F;
        int i3 = i2.f1803g;
        int i4 = i2.f1804h;
        C0160b c0160b = this.f1960L;
        c0160b.getClass();
        c0160b.h(false);
        C0159a c0159a = c0160b.f2064b;
        c0159a.getClass();
        c0159a.f2063i.Y(K.i.f2082c);
        C0114d.q(this.f1980r, i3, i4);
        this.f1954F.m();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0095 A[Catch: all -> 0x0082, LOOP:0: B:9:0x0030->B:29:0x0095, LOOP_END, TryCatch #1 {all -> 0x0082, blocks: (B:5:0x0010, B:9:0x0030, B:11:0x0043, B:13:0x004f, B:15:0x0059, B:17:0x0070, B:20:0x0079, B:25:0x0089, B:29:0x0095, B:30:0x009b, B:53:0x0101, B:58:0x011c, B:59:0x012e, B:31:0x00a6, B:34:0x00b1, B:37:0x00b8, B:51:0x00f6, B:56:0x0114, B:57:0x011b), top: B:65:0x0010, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x009b A[EDGE_INSN: B:68:0x009b->B:30:0x009b BREAK  A[LOOP:0: B:9:0x0030->B:29:0x0095], SYNTHETIC] */
    public final void p(A.F f2, R.a aVar) {
        int i2;
        if (!(!this.E)) {
            C0114d.w("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f1951A = T.n.k().d();
            this.f1983u = null;
            p021i.y yVar = (p021i.y) f2.f23i;
            Object[] objArr = yVar.f4961b;
            Object[] objArr2 = yVar.f4962c;
            long[] jArr = yVar.a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.f1980r;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j2 = jArr[i3];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j2 & 255) < 128) {
                                int i7 = (i3 << 3) + i6;
                                Object obj = objArr[i7];
                                Object obj2 = objArr2[i7];
                                F1.j.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C0112c c0112c = ((C0152w0) obj).f2028c;
                                if (c0112c != null) {
                                    int i8 = c0112c.a;
                                    C0152w0 c0152w0 = (C0152w0) obj;
                                    if (obj2 == Z.f1891l) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new S(c0152w0, i8, obj2));
                                }
                                i2 = 8;
                            } else {
                                i2 = i4;
                            }
                            j2 >>= i2;
                            i6++;
                            i4 = i2;
                        }
                        if (i5 != i4) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
            p053t1.q.e0(arrayList, C0114d.f1905f);
            this.f1973j = 0;
            this.E = true;
            try {
                Z();
                Object objC = C();
                if (objC != aVar && aVar != null) {
                    f0(aVar);
                }
                C0138p c0138p = this.f1953C;
                L.d dVarC = C0114d.C();
                try {
                    dVarC.b(c0138p);
                    C0123h0 c0123h0 = C0114d.a;
                    if (aVar != null) {
                        S(200, c0123h0);
                        C0114d.I(this, aVar);
                        r(false);
                    } else if (!this.f1984v || objC == null || objC.equals(C0132m.a)) {
                        N();
                    } else {
                        S(200, c0123h0);
                        F1.x.d(2, objC);
                        C0114d.I(this, (E1.e) objC);
                        r(false);
                    }
                    dVarC.n(dVarC.f2163j - 1);
                    v();
                    this.E = false;
                    arrayList.clear();
                    C0114d.R(this.f1956H.f1845w);
                    x();
                    Trace.endSection();
                } catch (Throwable th) {
                    dVarC.n(dVarC.f2163j - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.E = false;
                arrayList.clear();
                a();
                C0114d.R(this.f1956H.f1845w);
                x();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void q(int i2, int i3) {
        if (i2 <= 0 || i2 == i3) {
            return;
        }
        q(C0114d.p(this.f1954F.f1798b, i2), i3);
        if (C0114d.m(this.f1954F.f1798b, i2)) {
            Object objI = this.f1954F.i(i2);
            C0160b c0160b = this.f1960L;
            c0160b.g();
            c0160b.f2070h.f1883h.add(objI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:238:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:240:0x05f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:246:0x0614  */
    /* JADX WARN: Code duplicated, block: B:248:0x0620 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0622  */
    /* JADX WARN: Code duplicated, block: B:290:0x0739  */
    /* JADX WARN: Code duplicated, block: B:436:0x0605 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x062e A[SYNTHETIC] */
    public final void r(boolean z2) {
        int iHashCode;
        Q q2;
        ArrayList arrayList;
        C0160b c0160b;
        int i2;
        r rVar;
        int i3;
        String str;
        int i4;
        C0161c c0161c;
        r rVar2;
        K.r rVar3;
        K.H h2;
        int i5;
        int i6;
        int iS;
        int i7;
        StringBuilder sb;
        int i8;
        int i9;
        StringBuilder sbK;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Q q4;
        U u2;
        LinkedHashSet linkedHashSet;
        C0141q0 c0141q0;
        ArrayList arrayList2;
        C0160b c0160b2;
        List list;
        ArrayList arrayList3;
        int i15;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        Object obj;
        Object obj2;
        int iHashCode2;
        r rVar4 = this;
        Q q5 = rVar4.f1976m;
        int i16 = q5.a[q5.f1858b - 2] - 1;
        boolean z3 = rVar4.f1963O;
        Z z4 = C0132m.a;
        if (z3) {
            L0 l2 = rVar4.f1956H;
            int i17 = l2.f1844v;
            int i18 = l2.f1825b[l2.p(i17) * 5];
            L0 l3 = rVar4.f1956H;
            int iP = l3.p(i17);
            if (C0114d.l(l3.f1825b, iP)) {
                Object[] objArr5 = l3.f1826c;
                int[] iArr = l3.f1825b;
                int i19 = iP * 5;
                obj = objArr5[C0114d.y(iArr[i19 + 1] >> 30) + iArr[i19 + 4]];
            } else {
                obj = null;
            }
            L0 l4 = rVar4.f1956H;
            int iP2 = l4.p(i17);
            if (C0114d.k(l4.f1825b, iP2)) {
                Object[] objArr6 = l4.f1826c;
                int[] iArr2 = l4.f1825b;
                obj2 = objArr6[C0114d.y(iArr2[(iP2 * 5) + 1] >> 29) + l4.f(iArr2, iP2)];
            } else {
                obj2 = z4;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(rVar4.f1964P, 3);
            } else if (obj2 == null || i18 != 207 || obj2.equals(z4)) {
                iHashCode2 = Integer.rotateRight(i16 ^ rVar4.f1964P, 3) ^ Integer.hashCode(i18);
            } else {
                rVar4.f1964P = Integer.rotateRight(Integer.rotateRight(i16 ^ rVar4.f1964P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            rVar4.f1964P = Integer.rotateRight(iHashCode2, 3);
        } else {
            I0 i20 = rVar4.f1954F;
            int i21 = i20.f1805i;
            int[] iArr3 = i20.f1798b;
            int i22 = iArr3[i21 * 5];
            Object objJ = i20.j(iArr3, i21);
            I0 i23 = rVar4.f1954F;
            Object objB = i23.b(i23.f1798b, i21);
            if (objJ != null) {
                iHashCode = Integer.hashCode(objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateRight(rVar4.f1964P, 3);
            } else if (objB == null || i22 != 207 || objB.equals(z4)) {
                iHashCode = Integer.rotateRight(i16 ^ rVar4.f1964P, 3) ^ Integer.hashCode(i22);
            } else {
                rVar4.f1964P = Integer.rotateRight(Integer.rotateRight(i16 ^ rVar4.f1964P, 3) ^ Integer.hashCode(objB.hashCode()), 3);
            }
            rVar4.f1964P = Integer.rotateRight(iHashCode, 3);
        }
        int i24 = rVar4.f1974k;
        C0141q0 c0141q1 = rVar4.f1972i;
        ArrayList arrayList4 = rVar4.f1980r;
        C0160b c0160b3 = rVar4.f1960L;
        if (c0141q1 != null) {
            List list2 = c0141q1.a;
            if (list2.size() > 0) {
                ArrayList arrayList5 = c0141q1.f1948d;
                HashSet hashSet = new HashSet(arrayList5.size());
                int size = arrayList5.size();
                for (int i25 = 0; i25 < size; i25++) {
                    hashSet.add(arrayList5.get(i25));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList5.size();
                int size3 = list2.size();
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                while (i28 < size3) {
                    U u3 = (U) list2.get(i28);
                    boolean zContains = hashSet.contains(u3);
                    hashSet = hashSet;
                    p021i.q qVar = c0141q1.f1949e;
                    size3 = size3;
                    int i29 = c0141q1.f1946b;
                    if (zContains) {
                        q4 = q5;
                        if (!linkedHashSet2.contains(u3)) {
                            if (i27 < size2) {
                                U u4 = (U) arrayList5.get(i27);
                                if (u4 != u3) {
                                    N n2 = (N) qVar.f(u4.f1875c);
                                    int i30 = n2 != null ? n2.f1848b : -1;
                                    linkedHashSet2.add(u4);
                                    if (i30 != i26) {
                                        linkedHashSet = linkedHashSet2;
                                        N n3 = (N) qVar.f(u4.f1875c);
                                        int i31 = n3 != null ? n3.f1849c : u4.f1876d;
                                        c0141q0 = c0141q1;
                                        int i32 = i30 + i29;
                                        int i33 = i29 + i26;
                                        if (i31 > 0) {
                                            arrayList3 = arrayList5;
                                            int i34 = c0160b3.f2074l;
                                            if (i34 > 0) {
                                                i15 = size2;
                                                arrayList2 = arrayList4;
                                                if (c0160b3.f2072j == i32 - i34 && c0160b3.f2073k == i33 - i34) {
                                                    c0160b3.f2074l = i34 + i31;
                                                }
                                            } else {
                                                arrayList2 = arrayList4;
                                                i15 = size2;
                                            }
                                            c0160b3.g();
                                            c0160b3.f2072j = i32;
                                            c0160b3.f2073k = i33;
                                            c0160b3.f2074l = i31;
                                        } else {
                                            arrayList2 = arrayList4;
                                            arrayList3 = arrayList5;
                                            i15 = size2;
                                            c0160b3.getClass();
                                        }
                                        char c2 = 7;
                                        if (i30 <= i26) {
                                            u2 = u4;
                                            c0160b2 = c0160b3;
                                            list = list2;
                                            if (i26 > i30) {
                                                Object[] objArr7 = qVar.f4928c;
                                                long[] jArr5 = qVar.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i35 = 0;
                                                    while (true) {
                                                        long j2 = jArr5[i35];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i36 = 8 - ((~(i35 - length)) >>> 31);
                                                            int i37 = 0;
                                                            while (i37 < i36) {
                                                                if ((j2 & 255) < 128) {
                                                                    N n4 = (N) objArr7[(i35 << 3) + i37];
                                                                    objArr2 = objArr7;
                                                                    int i38 = n4.f1848b;
                                                                    jArr2 = jArr5;
                                                                    if (i30 <= i38 && i38 < i30 + i31) {
                                                                        n4.f1848b = (i38 - i30) + i26;
                                                                    } else if (i30 + 1 <= i38 && i38 < i26) {
                                                                        n4.f1848b = i38 - i31;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr7;
                                                                    jArr2 = jArr5;
                                                                }
                                                                j2 >>= 8;
                                                                i37++;
                                                                objArr7 = objArr2;
                                                                jArr5 = jArr2;
                                                            }
                                                            objArr = objArr7;
                                                            jArr = jArr5;
                                                            if (i36 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr7;
                                                            jArr = jArr5;
                                                        }
                                                        if (i35 == length) {
                                                            break;
                                                        }
                                                        i35++;
                                                        objArr7 = objArr;
                                                        jArr5 = jArr;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr8 = qVar.f4928c;
                                            long[] jArr6 = qVar.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                c0160b2 = c0160b3;
                                                list = list2;
                                                int i39 = 0;
                                                while (true) {
                                                    long j3 = jArr6[i39];
                                                    u2 = u4;
                                                    if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i40 = 8 - ((~(i39 - length2)) >>> 31);
                                                        int i41 = 0;
                                                        while (i41 < i40) {
                                                            if ((j3 & 255) < 128) {
                                                                N n5 = (N) objArr8[(i39 << 3) + i41];
                                                                objArr4 = objArr8;
                                                                int i42 = n5.f1848b;
                                                                jArr4 = jArr6;
                                                                if (i30 <= i42 && i42 < i30 + i31) {
                                                                    n5.f1848b = (i42 - i30) + i26;
                                                                } else if (i26 <= i42 && i42 < i30) {
                                                                    n5.f1848b = i42 + i31;
                                                                }
                                                            } else {
                                                                objArr4 = objArr8;
                                                                jArr4 = jArr6;
                                                            }
                                                            j3 >>= 8;
                                                            i41++;
                                                            objArr8 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr8;
                                                        jArr3 = jArr6;
                                                        if (i40 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr8;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i39 == length2) {
                                                        break;
                                                    }
                                                    i39++;
                                                    u4 = u2;
                                                    objArr8 = objArr3;
                                                    jArr6 = jArr3;
                                                    c2 = 7;
                                                }
                                            } else {
                                                u2 = u4;
                                                c0160b2 = c0160b3;
                                                list = list2;
                                            }
                                        }
                                    } else {
                                        u2 = u4;
                                        linkedHashSet = linkedHashSet2;
                                        c0141q0 = c0141q1;
                                        arrayList2 = arrayList4;
                                        c0160b2 = c0160b3;
                                        list = list2;
                                        arrayList3 = arrayList5;
                                        i15 = size2;
                                    }
                                } else {
                                    u2 = u4;
                                    linkedHashSet = linkedHashSet2;
                                    c0141q0 = c0141q1;
                                    arrayList2 = arrayList4;
                                    c0160b2 = c0160b3;
                                    list = list2;
                                    arrayList3 = arrayList5;
                                    i15 = size2;
                                    i28++;
                                }
                                i27++;
                                U u5 = u2;
                                N n6 = (N) qVar.f(u5.f1875c);
                                i26 += n6 != null ? n6.f1849c : u5.f1876d;
                                rVar4 = this;
                                q5 = q4;
                                linkedHashSet2 = linkedHashSet;
                                c0141q1 = c0141q0;
                                arrayList5 = arrayList3;
                                size2 = i15;
                                arrayList4 = arrayList2;
                                c0160b3 = c0160b2;
                                list2 = list;
                            } else {
                                rVar4 = this;
                                q5 = q4;
                            }
                        }
                    } else {
                        q4 = q5;
                        N n7 = (N) qVar.f(u3.f1875c);
                        c0160b3.i((n7 != null ? n7.f1848b : -1) + i29, u3.f1876d);
                        int i43 = u3.f1875c;
                        c0141q1.a(i43, 0);
                        c0160b3.f2068f = (i43 - c0160b3.a.f1954F.f1803g) + c0160b3.f2068f;
                        rVar4.f1954F.k(i43);
                        H();
                        rVar4.f1954F.l();
                        C0114d.q(arrayList4, i43, C0114d.j(rVar4.f1954F.f1798b, i43) + i43);
                    }
                    i28++;
                    q5 = q4;
                }
                q2 = q5;
                arrayList = arrayList4;
                C0160b c0160b4 = c0160b3;
                c0160b4.g();
                if (list2.size() > 0) {
                    rVar4 = this;
                    I0 i44 = rVar4.f1954F;
                    c0160b = c0160b4;
                    c0160b.f2068f = (i44.f1804h - c0160b.a.f1954F.f1803g) + c0160b.f2068f;
                    i44.m();
                } else {
                    rVar4 = this;
                    c0160b = c0160b4;
                }
            } else {
                q2 = q5;
                arrayList = arrayList4;
                c0160b = c0160b3;
            }
        } else {
            q2 = q5;
            arrayList = arrayList4;
            c0160b = c0160b3;
        }
        int i45 = rVar4.f1973j;
        while (true) {
            I0 i46 = rVar4.f1954F;
            if (i46.f1807k > 0 || (i14 = i46.f1803g) == i46.f1804h) {
                break;
            }
            int i47 = i24;
            r rVar5 = rVar4;
            H();
            c0160b.i(i45, rVar5.f1954F.l());
            ArrayList arrayList6 = arrayList;
            C0114d.q(arrayList6, i14, rVar5.f1954F.f1803g);
            rVar4 = rVar5;
            i24 = i47;
            arrayList = arrayList6;
        }
        boolean z5 = rVar4.f1963O;
        String str2 = " object arguments (";
        if (z5) {
            if (z2) {
                C0161c c0161c2 = rVar4.f1962N;
                K.H h3 = c0161c2.f2076j;
                if (!h3.W()) {
                    C0114d.w("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw null;
                }
                if (h3.V()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                K.G[] gArr = h3.f2056i;
                int i48 = h3.f2057j - 1;
                h3.f2057j = i48;
                K.G g2 = gArr[i48];
                F1.j.b(g2);
                h3.f2056i[h3.f2057j] = null;
                K.H h4 = c0161c2.f2075i;
                h4.Z(g2);
                int i49 = h3.f2061n;
                int i50 = h4.f2061n;
                int i51 = 0;
                while (true) {
                    i12 = g2.f2055b;
                    if (i51 >= i12) {
                        break;
                    }
                    i50--;
                    i49--;
                    Object[] objArr9 = h4.f2060m;
                    String str3 = str2;
                    Object[] objArr10 = h3.f2060m;
                    objArr9[i50] = objArr10[i49];
                    objArr10[i49] = null;
                    i51++;
                    str2 = str3;
                }
                str = str2;
                int i52 = h3.f2059l;
                int i53 = h4.f2059l;
                int i54 = 0;
                while (true) {
                    i13 = g2.a;
                    if (i54 >= i13) {
                        break;
                    }
                    i53--;
                    i52--;
                    int[] iArr4 = h4.f2058k;
                    K.H h5 = h4;
                    int[] iArr5 = h3.f2058k;
                    iArr4[i53] = iArr5[i52];
                    iArr5[i52] = 0;
                    i54++;
                    h4 = h5;
                }
                h3.f2061n -= i12;
                h3.f2059l -= i13;
                i24 = 1;
            } else {
                str = " object arguments (";
            }
            I0 i55 = rVar4.f1954F;
            int i56 = i55.f1807k;
            if (i56 <= 0) {
                C0114d.U("Unbalanced begin/end empty");
                throw null;
            }
            i55.f1807k = i56 - 1;
            L0 l5 = rVar4.f1956H;
            int i57 = l5.f1844v;
            l5.i();
            if (rVar4.f1954F.f1807k > 0) {
                rVar2 = rVar4;
            } else {
                int i58 = (-2) - i57;
                rVar4.f1956H.j();
                rVar4.f1956H.e(true);
                C0112c c0112c = rVar4.f1961M;
                if (rVar4.f1962N.f2075i.V()) {
                    J0 j4 = rVar4.f1955G;
                    c0160b.f();
                    c0160b.h(false);
                    I0 i59 = c0160b.a.f1954F;
                    if (i59.f1799c > 0) {
                        int i60 = i59.f1805i;
                        Q q6 = c0160b.f2066d;
                        int i61 = q6.f1858b;
                        i4 = i24;
                        if ((i61 > 0 ? q6.a[i61 - 1] : -2) != i60) {
                            if (!c0160b.f2065c && c0160b.f2067e) {
                                c0160b.h(false);
                                C0159a c0159a = c0160b.f2064b;
                                c0159a.getClass();
                                c0159a.f2063i.Y(K.p.f2089c);
                                c0160b.f2065c = true;
                            }
                            if (i60 > 0) {
                                C0112c c0112cA = i59.a(i60);
                                q6.b(i60);
                                c0160b.h(false);
                                C0159a c0159a2 = c0160b.f2064b;
                                c0159a2.getClass();
                                K.o oVar = K.o.f2088c;
                                K.H h6 = c0159a2.f2063i;
                                h6.Z(oVar);
                                p031l0.c.Q(h6, 0, c0112cA);
                                int i62 = h6.f2062o;
                                int i63 = oVar.a;
                                int iS2 = K.H.S(h6, i63);
                                int i64 = oVar.f2055b;
                                if (i62 != iS2 || h6.p != K.H.S(h6, i64)) {
                                    int i65 = 1;
                                    StringBuilder sb2 = new StringBuilder();
                                    int i66 = 0;
                                    int i67 = 0;
                                    while (i66 < i63) {
                                        if ((h6.f2062o & (i65 << i66)) != 0) {
                                            if (i67 > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(oVar.b(i66));
                                            i67++;
                                        }
                                        i66++;
                                        i65 = 1;
                                    }
                                    String string = sb2.toString();
                                    StringBuilder sbK2 = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                                    int i68 = 0;
                                    for (int i69 = 0; i69 < i64; i69++) {
                                        if ((h6.p & (1 << i69)) != 0) {
                                            if (i67 > 0) {
                                                sbK2.append(", ");
                                            }
                                            sbK2.append(oVar.c(i69));
                                            i68++;
                                        }
                                    }
                                    String string2 = sbK2.toString();
                                    F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                    sb3.append(oVar);
                                    sb3.append(". Not all arguments were provided. Missing ");
                                    B.j.p(sb3, i67, " int arguments (", string, ") and ");
                                    B.j.r(sb3, i68, str, string2, ").");
                                    throw null;
                                }
                                c0160b.f2065c = true;
                            }
                        }
                        String str4 = str;
                        c0160b.g();
                        C0159a c0159a3 = c0160b.f2064b;
                        c0159a3.getClass();
                        rVar3 = K.r.f2095c;
                        h2 = c0159a3.f2063i;
                        h2.Z(rVar3);
                        p031l0.c.Q(h2, 0, c0112c);
                        p031l0.c.Q(h2, 1, j4);
                        i5 = h2.f2062o;
                        i6 = rVar3.a;
                        iS = K.H.S(h2, i6);
                        i7 = rVar3.f2055b;
                        if (i5 == iS || h2.p != K.H.S(h2, i7)) {
                            sb = new StringBuilder();
                            i9 = 0;
                            for (i8 = 0; i8 < i6; i8++) {
                                if (((1 << i8) & h2.f2062o) == 0) {
                                    if (i9 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(rVar3.b(i8));
                                    i9++;
                                }
                            }
                            String string3 = sb.toString();
                            sbK = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
                            i10 = 0;
                            i11 = 0;
                            while (i10 < i7) {
                                int i70 = i7;
                                if (((1 << i10) & h2.p) == 0) {
                                    if (i9 > 0) {
                                        sbK.append(", ");
                                    }
                                    sbK.append(rVar3.c(i10));
                                    i11++;
                                }
                                i10++;
                                i7 = i70;
                            }
                            String string4 = sbK.toString();
                            F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(rVar3);
                            sb4.append(". Not all arguments were provided. Missing ");
                            B.j.p(sb4, i9, " int arguments (", string3, ") and ");
                            B.j.r(sb4, i11, str4, string4, ").");
                            throw null;
                        }
                        rVar2 = rVar4;
                    } else {
                        i4 = i24;
                    }
                    String str5 = str;
                    c0160b.g();
                    C0159a c0159a4 = c0160b.f2064b;
                    c0159a4.getClass();
                    rVar3 = K.r.f2095c;
                    h2 = c0159a4.f2063i;
                    h2.Z(rVar3);
                    p031l0.c.Q(h2, 0, c0112c);
                    p031l0.c.Q(h2, 1, j4);
                    i5 = h2.f2062o;
                    i6 = rVar3.a;
                    iS = K.H.S(h2, i6);
                    i7 = rVar3.f2055b;
                    if (i5 == iS) {
                    }
                    sb = new StringBuilder();
                    i9 = 0;
                    while (i8 < i6) {
                        if (((1 << i8) & h2.f2062o) == 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(rVar3.b(i8));
                            i9++;
                        }
                    }
                    String string5 = sb.toString();
                    sbK = B.j.k(string5, "StringBuilder().apply(builderAction).toString()");
                    i10 = 0;
                    i11 = 0;
                    while (i10 < i7) {
                        int i71 = i7;
                        if (((1 << i10) & h2.p) == 0) {
                            if (i9 > 0) {
                                sbK.append(", ");
                            }
                            sbK.append(rVar3.c(i10));
                            i11++;
                        }
                        i10++;
                        i7 = i71;
                    }
                    String string6 = sbK.toString();
                    F1.j.d(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(rVar3);
                    sb5.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb5, i9, " int arguments (", string5, ") and ");
                    B.j.r(sb5, i11, str5, string6, ").");
                    throw null;
                }
                i4 = i24;
                i58 = i58;
                String str6 = str;
                J0 j5 = rVar4.f1955G;
                C0161c c0161c3 = rVar4.f1962N;
                c0160b.f();
                c0160b.h(false);
                I0 i72 = c0160b.a.f1954F;
                if (i72.f1799c > 0) {
                    int i73 = i72.f1805i;
                    Q q7 = c0160b.f2066d;
                    int i74 = q7.f1858b;
                    c0161c = c0161c3;
                    if ((i74 > 0 ? q7.a[i74 - 1] : -2) != i73) {
                        if (!c0160b.f2065c && c0160b.f2067e) {
                            c0160b.h(false);
                            C0159a c0159a5 = c0160b.f2064b;
                            c0159a5.getClass();
                            c0159a5.f2063i.Y(K.p.f2089c);
                            c0160b.f2065c = true;
                        }
                        if (i73 > 0) {
                            C0112c c0112cA2 = i72.a(i73);
                            q7.b(i73);
                            c0160b.h(false);
                            C0159a c0159a6 = c0160b.f2064b;
                            c0159a6.getClass();
                            K.o oVar2 = K.o.f2088c;
                            K.H h7 = c0159a6.f2063i;
                            h7.Z(oVar2);
                            p031l0.c.Q(h7, 0, c0112cA2);
                            int i75 = h7.f2062o;
                            int i76 = oVar2.a;
                            int iS3 = K.H.S(h7, i76);
                            int i77 = oVar2.f2055b;
                            if (i75 != iS3 || h7.p != K.H.S(h7, i77)) {
                                int i78 = 1;
                                StringBuilder sb6 = new StringBuilder();
                                int i79 = 0;
                                int i80 = 0;
                                while (i79 < i76) {
                                    if (((i78 << i79) & h7.f2062o) != 0) {
                                        if (i80 > 0) {
                                            sb6.append(", ");
                                        }
                                        sb6.append(oVar2.b(i79));
                                        i80++;
                                    }
                                    i79++;
                                    i78 = 1;
                                }
                                String string7 = sb6.toString();
                                StringBuilder sbK3 = B.j.k(string7, "StringBuilder().apply(builderAction).toString()");
                                int i81 = 0;
                                int i82 = 0;
                                while (i81 < i77) {
                                    int i83 = i77;
                                    if (((1 << i81) & h7.p) != 0) {
                                        if (i80 > 0) {
                                            sbK3.append(", ");
                                        }
                                        sbK3.append(oVar2.c(i81));
                                        i82++;
                                    }
                                    i81++;
                                    i77 = i83;
                                }
                                String string8 = sbK3.toString();
                                F1.j.d(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb7 = new StringBuilder("Error while pushing ");
                                sb7.append(oVar2);
                                sb7.append(". Not all arguments were provided. Missing ");
                                B.j.p(sb7, i80, " int arguments (", string7, ") and ");
                                B.j.r(sb7, i82, str6, string8, ").");
                                throw null;
                            }
                            c0160b.f2065c = true;
                        }
                    }
                } else {
                    c0161c = c0161c3;
                }
                c0160b.g();
                C0159a c0159a7 = c0160b.f2064b;
                c0159a7.getClass();
                K.s sVar = K.s.f2096c;
                K.H h8 = c0159a7.f2063i;
                h8.Z(sVar);
                p031l0.c.Q(h8, 0, c0112c);
                p031l0.c.Q(h8, 1, j5);
                p031l0.c.Q(h8, 2, c0161c);
                int i84 = h8.f2062o;
                int i85 = sVar.a;
                int iS4 = K.H.S(h8, i85);
                int i86 = sVar.f2055b;
                if (i84 != iS4 || h8.p != K.H.S(h8, i86)) {
                    StringBuilder sb8 = new StringBuilder();
                    int i87 = 0;
                    for (int i88 = 0; i88 < i85; i88++) {
                        if (((1 << i88) & h8.f2062o) != 0) {
                            if (i87 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(sVar.b(i88));
                            i87++;
                        }
                    }
                    String string9 = sb8.toString();
                    StringBuilder sbK4 = B.j.k(string9, "StringBuilder().apply(builderAction).toString()");
                    int i89 = 0;
                    int i90 = 0;
                    while (i89 < i86) {
                        int i91 = i86;
                        if (((1 << i89) & h8.p) != 0) {
                            if (i87 > 0) {
                                sbK4.append(", ");
                            }
                            sbK4.append(sVar.c(i89));
                            i90++;
                        }
                        i89++;
                        i86 = i91;
                    }
                    String string10 = sbK4.toString();
                    F1.j.d(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb9 = new StringBuilder("Error while pushing ");
                    sb9.append(sVar);
                    sb9.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb9, i87, " int arguments (", string9, ") and ");
                    B.j.r(sb9, i90, str6, string10, ").");
                    throw null;
                }
                rVar2 = this;
                rVar2.f1962N = new C0161c();
                rVar2.f1963O = false;
                if (rVar2.f1966c.f1814i == 0) {
                    i24 = i4;
                } else {
                    int i92 = i58;
                    rVar2.b0(i92, 0);
                    i24 = i4;
                    rVar2.c0(i92, i24);
                }
            }
            i3 = i24;
            rVar = rVar2;
        } else {
            r rVar6 = rVar4;
            z5 = z5;
            if (z2) {
                c0160b.e();
            }
            I0 i93 = rVar6.f1954F;
            int i94 = i93.f1809m - i93.f1808l;
            if (i94 <= 0) {
                i2 = i24;
            } else if (i94 > 0) {
                c0160b.h(false);
                I0 i95 = c0160b.a.f1954F;
                if (i95.f1799c > 0) {
                    int i96 = i95.f1805i;
                    Q q8 = c0160b.f2066d;
                    int i97 = q8.f1858b;
                    i2 = i24;
                    if ((i97 > 0 ? q8.a[i97 - 1] : -2) != i96) {
                        if (!c0160b.f2065c && c0160b.f2067e) {
                            c0160b.h(false);
                            C0159a c0159a8 = c0160b.f2064b;
                            c0159a8.getClass();
                            c0159a8.f2063i.Y(K.p.f2089c);
                            c0160b.f2065c = true;
                        }
                        if (i96 > 0) {
                            C0112c c0112cA3 = i95.a(i96);
                            q8.b(i96);
                            c0160b.h(false);
                            C0159a c0159a9 = c0160b.f2064b;
                            c0159a9.getClass();
                            K.o oVar3 = K.o.f2088c;
                            K.H h9 = c0159a9.f2063i;
                            h9.Z(oVar3);
                            p031l0.c.Q(h9, 0, c0112cA3);
                            int i98 = h9.f2062o;
                            int i99 = oVar3.a;
                            int iS5 = K.H.S(h9, i99);
                            int i100 = oVar3.f2055b;
                            if (i98 != iS5 || h9.p != K.H.S(h9, i100)) {
                                int i101 = 1;
                                StringBuilder sb10 = new StringBuilder();
                                int i102 = 0;
                                int i103 = 0;
                                while (i102 < i99) {
                                    if (((i101 << i102) & h9.f2062o) != 0) {
                                        if (i103 > 0) {
                                            sb10.append(", ");
                                        }
                                        sb10.append(oVar3.b(i102));
                                        i103++;
                                    }
                                    i102++;
                                    i101 = 1;
                                }
                                String string11 = sb10.toString();
                                StringBuilder sbK5 = B.j.k(string11, "StringBuilder().apply(builderAction).toString()");
                                int i104 = 0;
                                int i105 = 0;
                                while (i104 < i100) {
                                    int i106 = i100;
                                    if (((1 << i104) & h9.p) != 0) {
                                        if (i103 > 0) {
                                            sbK5.append(", ");
                                        }
                                        sbK5.append(oVar3.c(i104));
                                        i105++;
                                    }
                                    i104++;
                                    i100 = i106;
                                }
                                String string12 = sbK5.toString();
                                F1.j.d(string12, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb11 = new StringBuilder("Error while pushing ");
                                sb11.append(oVar3);
                                sb11.append(". Not all arguments were provided. Missing ");
                                B.j.p(sb11, i103, " int arguments (", string11, ") and ");
                                B.j.r(sb11, i105, " object arguments (", string12, ").");
                                throw null;
                            }
                            c0160b.f2065c = true;
                        }
                    }
                } else {
                    i2 = i24;
                }
                C0159a c0159a10 = c0160b.f2064b;
                c0159a10.getClass();
                K.B b2 = K.B.f2050c;
                K.H h10 = c0159a10.f2063i;
                h10.Z(b2);
                p031l0.c.P(h10, 0, i94);
                int i107 = h10.f2062o;
                int i108 = b2.a;
                int iS6 = K.H.S(h10, i108);
                int i109 = b2.f2055b;
                if (i107 != iS6 || h10.p != K.H.S(h10, i109)) {
                    StringBuilder sb12 = new StringBuilder();
                    int i110 = 0;
                    for (int i111 = 0; i111 < i108; i111++) {
                        if (((1 << i111) & h10.f2062o) != 0) {
                            if (i110 > 0) {
                                sb12.append(", ");
                            }
                            sb12.append(b2.b(i111));
                            i110++;
                        }
                    }
                    String string13 = sb12.toString();
                    StringBuilder sbK6 = B.j.k(string13, "StringBuilder().apply(builderAction).toString()");
                    int i112 = 0;
                    int i113 = 0;
                    while (i112 < i109) {
                        int i114 = i109;
                        if (((1 << i112) & h10.p) != 0) {
                            if (i110 > 0) {
                                sbK6.append(", ");
                            }
                            sbK6.append(b2.c(i112));
                            i113++;
                        }
                        i112++;
                        i109 = i114;
                    }
                    String string14 = sbK6.toString();
                    F1.j.d(string14, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb13 = new StringBuilder("Error while pushing ");
                    sb13.append(b2);
                    sb13.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb13, i110, " int arguments (", string13, ") and ");
                    B.j.r(sb13, i113, " object arguments (", string14, ").");
                    throw null;
                }
            } else {
                i2 = i24;
                c0160b.getClass();
            }
            int i115 = c0160b.a.f1954F.f1805i;
            Q q9 = c0160b.f2066d;
            int i116 = q9.f1858b;
            if ((i116 > 0 ? q9.a[i116 - 1] : -1) > i115) {
                C0114d.w("Missed recording an endGroup");
                throw null;
            }
            if ((i116 > 0 ? q9.a[i116 - 1] : -1) == i115) {
                c0160b.h(false);
                q9.a();
                C0159a c0159a11 = c0160b.f2064b;
                c0159a11.getClass();
                c0159a11.f2063i.Y(K.m.f2086c);
            }
            rVar = this;
            int i117 = rVar.f1954F.f1805i;
            i3 = i2;
            if (i3 != rVar.g0(i117)) {
                rVar.c0(i117, i3);
            }
            if (z2) {
                i3 = 1;
            }
            rVar.f1954F.d();
            c0160b.g();
        }
        ArrayList arrayList7 = rVar.f1971h.f1883h;
        C0141q0 c0141q2 = (C0141q0) arrayList7.remove(arrayList7.size() - 1);
        if (c0141q2 != null && !z5) {
            c0141q2.f1947c++;
        }
        rVar.f1972i = c0141q2;
        rVar.f1973j = q2.a() + i3;
        rVar.f1975l = q2.a();
        rVar.f1974k = q2.a() + i3;
    }

    public final void s() {
        r(false);
        C0152w0 c0152w0Y = y();
        if (c0152w0Y != null) {
            int i2 = c0152w0Y.a;
            if ((i2 & 1) != 0) {
                c0152w0Y.a = i2 | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[LOOP:0: B:19:0x0042->B:31:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[EDGE_INSN: B:32:0x0089->B:33:0x008a BREAK  A[LOOP:0: B:19:0x0042->B:31:0x0085]] */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0089 A[SYNTHETIC] */
    public final C0152w0 t() {
        C0152w0 c0152w0;
        C0152w0 c0152w1;
        C0112c c0112cA;
        C0150v0 c0150v0;
        V0 v2 = this.D;
        if (!v2.f1883h.isEmpty()) {
            ArrayList arrayList = v2.f1883h;
            c0152w0 = (C0152w0) arrayList.remove(arrayList.size() - 1);
        } else {
            c0152w0 = null;
        }
        if (c0152w0 != null) {
            c0152w0.a &= -9;
        }
        if (c0152w0 != null) {
            int i2 = this.f1951A;
            p021i.v vVar = c0152w0.f2031f;
            if (vVar == null || (c0152w0.a & 16) != 0) {
                c0150v0 = null;
                break;
            }
            Object[] objArr = vVar.f4950b;
            int[] iArr = vVar.f4951c;
            long[] jArr = vVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                c0150v0 = null;
                break;
            }
            int i3 = 0;
            loop0: while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            if (iArr[i6] != i2) {
                                c0150v0 = new C0150v0(i2, 0, c0152w0, vVar);
                                break loop0;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 == 8) {
                        if (i3 == length) {
                            i3++;
                        }
                    }
                    c0150v0 = null;
                    break;
                }
                if (i3 == length) {
                    c0150v0 = null;
                    break;
                }
                i3++;
            }
            if (c0150v0 != null) {
                C0159a c0159a = this.f1960L.f2064b;
                c0159a.getClass();
                K.l lVar = K.l.f2085c;
                K.H h2 = c0159a.f2063i;
                h2.Z(lVar);
                p031l0.c.Q(h2, 0, c0150v0);
                p031l0.c.Q(h2, 1, this.f1970g);
                int i7 = h2.f2062o;
                int i8 = lVar.a;
                int iS = K.H.S(h2, i8);
                int i9 = lVar.f2055b;
                if (i7 != iS || h2.p != K.H.S(h2, i9)) {
                    StringBuilder sb = new StringBuilder();
                    int i10 = 0;
                    for (int i11 = 0; i11 < i8; i11++) {
                        if ((h2.f2062o & (1 << i11)) != 0) {
                            if (i10 > 0) {
                                sb.append(", ");
                            }
                            sb.append(lVar.b(i11));
                            i10++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                    int i12 = 0;
                    for (int i13 = 0; i13 < i9; i13++) {
                        if ((h2.p & (1 << i13)) != 0) {
                            if (i10 > 0) {
                                sbK.append(", ");
                            }
                            sbK.append(lVar.c(i13));
                            i12++;
                        }
                    }
                    String string2 = sbK.toString();
                    F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(lVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb2, i10, " int arguments (", string, ") and ");
                    B.j.r(sb2, i12, " object arguments (", string2, ").");
                    throw null;
                }
            }
        }
        if (c0152w0 != null) {
            int i14 = c0152w0.a;
            if ((i14 & 16) == 0 && ((i14 & 1) != 0 || this.p)) {
                if (c0152w0.f2028c == null) {
                    if (this.f1963O) {
                        L0 l2 = this.f1956H;
                        c0112cA = l2.b(l2.f1844v);
                    } else {
                        I0 i15 = this.f1954F;
                        c0112cA = i15.a(i15.f1805i);
                    }
                    c0152w0.f2028c = c0112cA;
                }
                c0152w0.a &= -5;
                c0152w1 = c0152w0;
            } else {
                c0152w1 = null;
            }
        } else {
            c0152w1 = null;
        }
        r(false);
        return c0152w1;
    }

    public final void u() {
        if (this.f1986x && this.f1954F.f1805i == this.f1987y) {
            this.f1987y = -1;
            this.f1986x = false;
        }
        r(false);
    }

    public final void v() {
        r(false);
        this.f1965b.b();
        r(false);
        C0160b c0160b = this.f1960L;
        if (c0160b.f2065c) {
            c0160b.h(false);
            c0160b.h(false);
            C0159a c0159a = c0160b.f2064b;
            c0159a.getClass();
            c0159a.f2063i.Y(K.m.f2086c);
            c0160b.f2065c = false;
        }
        c0160b.f();
        if (!(c0160b.f2066d.f1858b == 0)) {
            C0114d.w("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f1971h.f1883h.isEmpty()) {
            C0114d.w("Start/end imbalance");
            throw null;
        }
        j();
        this.f1954F.c();
        this.f1984v = this.f1985w.a() != 0;
    }

    public final void w(boolean z2, C0141q0 c0141q0) {
        this.f1971h.f1883h.add(this.f1972i);
        this.f1972i = c0141q0;
        int i2 = this.f1974k;
        Q q2 = this.f1976m;
        q2.b(i2);
        q2.b(this.f1975l);
        q2.b(this.f1973j);
        if (z2) {
            this.f1973j = 0;
        }
        this.f1974k = 0;
        this.f1975l = 0;
    }

    public final void x() {
        J0 j2 = new J0();
        if (this.f1952B) {
            j2.b();
        }
        if (this.f1965b.c()) {
            j2.f1821q = new p021i.q();
        }
        this.f1955G = j2;
        L0 l0D = j2.d();
        l0D.e(true);
        this.f1956H = l0D;
    }

    public final C0152w0 y() {
        if (this.f1988z == 0) {
            V0 v2 = this.D;
            if (!v2.f1883h.isEmpty()) {
                ArrayList arrayList = v2.f1883h;
                return (C0152w0) arrayList.get(arrayList.size() - 1);
            }
        }
        return null;
    }

    public final boolean z() {
        C0152w0 c0152w0Y;
        return (A() && !this.f1984v && ((c0152w0Y = y()) == null || (c0152w0Y.a & 4) == 0)) ? false : true;
    }
}
