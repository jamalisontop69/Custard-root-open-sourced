package T;

import C.C0023l;
import J.C0118f;
import J.a1;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final I0.n a = new I0.n(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f2890b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static l f2891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f2892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f2893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0023l f2894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static List f2895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static List f2896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReference f2897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f2898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0118f f2899k;

    static {
        l lVar = l.f2882l;
        f2891c = lVar;
        f2892d = 2;
        j jVar = new j();
        jVar.f2873c = new int[16];
        jVar.f2874d = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        jVar.f2875e = iArr;
        f2893e = jVar;
        C0023l c0023l = new C0023l();
        c0023l.f403i = new int[16];
        c0023l.f404j = new a1[16];
        f2894f = c0023l;
        p053t1.t tVar = p053t1.t.f6911h;
        f2895g = tVar;
        f2896h = tVar;
        int i4 = f2892d;
        f2892d = i4 + 1;
        C0208b c0208b = new C0208b(i4, lVar);
        f2891c = f2891c.e(c0208b.f2868b);
        AtomicReference atomicReference = new AtomicReference(c0208b);
        f2897i = atomicReference;
        f2898j = (g) atomicReference.get();
        f2899k = new C0118f(0);
    }

    public static final void a() {
        f(m.f2887j);
    }

    public static final E1.c b(E1.c cVar, E1.c cVar2) {
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C0207a(cVar, cVar2, 2);
    }

    public static final HashMap c(c cVar, c cVar2, l lVar) {
        long[] jArr;
        int i2;
        l lVar2;
        long[] jArr2;
        p021i.B bW = cVar2.w();
        int iD = cVar.d();
        if (bW != null) {
            l lVarD = cVar2.e().e(cVar2.d()).d(cVar2.f2859j);
            Object[] objArr = bW.f4886b;
            long[] jArr3 = bW.a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i3 = 0;
            HashMap map = null;
            while (true) {
                long j2 = jArr3[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j2) < 128) {
                            v vVar = (v) objArr[(i3 << 3) + i6];
                            x xVarA = vVar.a();
                            x xVarS = s(xVarA, iD, lVar);
                            if (xVarS == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                x xVarS2 = s(xVarA, iD, lVarD);
                                if (xVarS2 != null && !xVarS.equals(xVarS2)) {
                                    x xVarS3 = s(xVarA, cVar2.d(), cVar2.e());
                                    if (xVarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    x xVarD = vVar.d(xVarS2, xVarS, xVarS3);
                                    if (xVarD != null) {
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(xVarS, xVarD);
                                        map = map;
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr3;
                        }
                        j2 >>= 8;
                        i6++;
                        i4 = 8;
                        jArr3 = jArr2;
                        iD = iD;
                        lVarD = lVarD;
                    }
                    jArr = jArr3;
                    i2 = iD;
                    lVar2 = lVarD;
                    if (i5 == i4) {
                    }
                    return map;
                }
                jArr = jArr3;
                i2 = iD;
                lVar2 = lVarD;
                if (i3 == length) {
                    return map;
                }
                i3++;
                jArr3 = jArr;
                iD = i2;
                lVarD = lVar2;
            }
        }
        return null;
    }

    public static final void d(g gVar) {
        int i2;
        if (f2891c.c(gVar.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(gVar.d());
        sb.append(", disposed=");
        sb.append(gVar.f2869c);
        sb.append(", applied=");
        c cVar = gVar instanceof c ? (c) gVar : null;
        sb.append(cVar != null ? Boolean.valueOf(cVar.f2862m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f2890b) {
            j jVar = f2893e;
            i2 = jVar.a > 0 ? ((int[]) jVar.f2873c)[0] : -1;
        }
        sb.append(i2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final l e(l lVar, int i2, int i3) {
        while (i2 < i3) {
            lVar = lVar.e(i2);
            i2++;
        }
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    public static final Object f(E1.c cVar) {
        Object obj;
        p021i.B b2;
        Object objV;
        g gVar = f2898j;
        F1.j.c(gVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f2890b) {
            try {
                obj = f2897i.get();
                b2 = ((C0208b) obj).f2857h;
                if (b2 != null) {
                    f2899k.addAndGet(1);
                }
                objV = v((g) obj, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b2 != null) {
            try {
                List list = f2895g;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((E1.e) list.get(i2)).i(new L.f(b2), obj);
                }
                f2899k.addAndGet(-1);
            } catch (Throwable th2) {
                f2899k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (f2890b) {
            g();
            if (b2 != null) {
                Object[] objArr = b2.f4886b;
                long[] jArr = b2.a;
                int length = jArr.length - 2;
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
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((v) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        C0023l c0023l = f2894f;
        int i2 = c0023l.f402h;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            a1 a1Var = ((a1[]) c0023l.f404j)[i3];
            Object obj = a1Var != null ? a1Var.get() : null;
            if (obj != null && !(!p((v) obj))) {
                if (i4 != i3) {
                    ((a1[]) c0023l.f404j)[i4] = a1Var;
                    int[] iArr = (int[]) c0023l.f403i;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((a1[]) c0023l.f404j)[i5] = null;
            ((int[]) c0023l.f403i)[i5] = 0;
        }
        if (i4 != i2) {
            c0023l.f402h = i4;
        }
    }

    public static final g h(g gVar, E1.c cVar, boolean z2) {
        boolean z3 = gVar instanceof c;
        if (z3 || gVar == null) {
            return new A(z3 ? (c) gVar : null, cVar, null, false, z2);
        }
        return new B(gVar, cVar, z2);
    }

    public static final x i(x xVar) {
        x xVarS;
        g gVarK = k();
        x xVarS2 = s(xVar, gVarK.d(), gVarK.e());
        if (xVarS2 != null) {
            return xVarS2;
        }
        synchronized (f2890b) {
            g gVarK2 = k();
            xVarS = s(xVar, gVarK2.d(), gVarK2.e());
        }
        if (xVarS != null) {
            return xVarS;
        }
        r();
        throw null;
    }

    public static final x j(x xVar, g gVar) {
        x xVarS = s(xVar, gVar.d(), gVar.e());
        if (xVarS != null) {
            return xVarS;
        }
        r();
        throw null;
    }

    public static final g k() {
        g gVar = (g) a.c();
        return gVar == null ? (g) f2897i.get() : gVar;
    }

    public static final E1.c l(E1.c cVar, E1.c cVar2, boolean z2) {
        if (!z2) {
            cVar2 = null;
        }
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C0207a(cVar, cVar2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054 A[EDGE_INSN: B:31:0x0054->B:33:0x0059 BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0056]] */
    /* JADX WARN: Code duplicated, block: B:40:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final T.x m(T.x r12, T.v r13) {
        /*
            T.x r0 = r13.a()
            int r1 = T.n.f2892d
            T.j r2 = T.n.f2893e
            int r3 = r2.a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f2873c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L59
            int r6 = r0.a
            if (r6 != 0) goto L1f
        L1d:
            r3 = r0
            goto L59
        L1f:
            if (r6 == 0) goto L56
            if (r6 > r1) goto L56
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L37
            if (r6 >= r11) goto L37
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
        L35:
            r6 = r2
            goto L47
        L37:
            if (r6 < r11) goto L46
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L46
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
            goto L35
        L46:
            r6 = r4
        L47:
            if (r6 != 0) goto L56
            if (r5 != 0) goto L4d
            r5 = r0
            goto L56
        L4d:
            int r1 = r0.a
            int r2 = r5.a
            if (r1 >= r2) goto L54
            goto L1d
        L54:
            r3 = r5
            goto L59
        L56:
            T.x r0 = r0.f2930b
            goto L17
        L59:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L61
            r3.a = r0
            goto L70
        L61:
            T.x r3 = r12.b()
            r3.a = r0
            T.x r12 = r13.a()
            r3.f2930b = r12
            r13.b(r3)
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: T.n.m(T.x, T.v):T.x");
    }

    public static final void n(g gVar, v vVar) {
        gVar.s(gVar.h() + 1);
        E1.c cVarI = gVar.i();
        if (cVarI != null) {
            cVarI.k(vVar);
        }
    }

    public static final x o(x xVar, v vVar, g gVar, x xVar2) {
        x xVarM;
        if (gVar.g()) {
            gVar.n(vVar);
        }
        int iD = gVar.d();
        if (xVar2.a == iD) {
            return xVar2;
        }
        synchronized (f2890b) {
            xVarM = m(xVar, vVar);
        }
        xVarM.a = iD;
        if (xVar2.a != 1) {
            gVar.n(vVar);
        }
        return xVarM;
    }

    public static final boolean p(v vVar) {
        x xVar;
        int i2 = f2892d;
        j jVar = f2893e;
        if (jVar.a > 0) {
            i2 = ((int[]) jVar.f2873c)[0];
        }
        x xVar2 = null;
        x xVarA = null;
        int i3 = 0;
        for (x xVarA2 = vVar.a(); xVarA2 != null; xVarA2 = xVarA2.f2930b) {
            int i4 = xVarA2.a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (xVar2 == null) {
                    i3++;
                    xVar2 = xVarA2;
                } else {
                    if (i4 < xVar2.a) {
                        xVar = xVar2;
                        xVar2 = xVarA2;
                    } else {
                        xVar = xVarA2;
                    }
                    if (xVarA == null) {
                        xVarA = vVar.a();
                        x xVar3 = xVarA;
                        while (true) {
                            if (xVarA == null) {
                                xVarA = xVar3;
                                break;
                            }
                            int i5 = xVarA.a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (xVar3.a < i5) {
                                xVar3 = xVarA;
                            }
                            xVarA = xVarA.f2930b;
                        }
                    }
                    xVar2.a = 0;
                    xVar2.a(xVarA);
                    xVar2 = xVar;
                }
            }
        }
        return i3 > 1;
    }

    public static final void q(v vVar) {
        if (p(vVar)) {
            C0023l c0023l = f2894f;
            int i2 = c0023l.f402h;
            int iIdentityHashCode = System.identityHashCode(vVar);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = c0023l.f402h - 1;
                int i5 = 0;
                while (true) {
                    if (i5 <= i4) {
                        int i6 = (i5 + i4) >>> 1;
                        int i7 = ((int[]) c0023l.f403i)[i6];
                        if (i7 >= iIdentityHashCode) {
                            if (i7 <= iIdentityHashCode) {
                                a1 a1Var = ((a1[]) c0023l.f404j)[i6];
                                if (vVar != (a1Var != null ? a1Var.get() : null)) {
                                    int i8 = i6 - 1;
                                    while (true) {
                                        if (-1 >= i8 || ((int[]) c0023l.f403i)[i8] != iIdentityHashCode) {
                                            int i9 = c0023l.f402h;
                                            i8 = i6 + 1;
                                            while (true) {
                                                if (i8 >= i9) {
                                                    i8 = -(c0023l.f402h + 1);
                                                    break;
                                                } else {
                                                    if (((int[]) c0023l.f403i)[i8] != iIdentityHashCode) {
                                                        i8 = -(i8 + 1);
                                                        break;
                                                    }
                                                    a1 a1Var2 = ((a1[]) c0023l.f404j)[i8];
                                                    if ((a1Var2 != null ? a1Var2.get() : null) == vVar) {
                                                        break;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        } else {
                                            a1 a1Var3 = ((a1[]) c0023l.f404j)[i8];
                                            if ((a1Var3 != null ? a1Var3.get() : null) == vVar) {
                                                break;
                                            } else {
                                                i8--;
                                            }
                                        }
                                    }
                                    i3 = i8;
                                    break;
                                }
                                i3 = i6;
                                break;
                            }
                            i4 = i6 - 1;
                        } else {
                            i5 = i6 + 1;
                        }
                    } else {
                        i3 = -(i5 + 1);
                        break;
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            a1[] a1VarArr = (a1[]) c0023l.f404j;
            int length = a1VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                a1[] a1VarArr2 = new a1[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                p053t1.k.W(a1VarArr, a1VarArr2, i12, i10, i2);
                p053t1.k.Y((a1[]) c0023l.f404j, a1VarArr2, 0, i10, 6);
                p053t1.k.V((int[]) c0023l.f403i, iArr, i12, i10, i2);
                p053t1.k.X((int[]) c0023l.f403i, iArr, 0, i10, 6);
                c0023l.f404j = a1VarArr2;
                c0023l.f403i = iArr;
            } else {
                int i13 = i10 + 1;
                p053t1.k.W(a1VarArr, a1VarArr, i13, i10, i2);
                int[] iArr2 = (int[]) c0023l.f403i;
                p053t1.k.V(iArr2, iArr2, i13, i10, i2);
            }
            ((a1[]) c0023l.f404j)[i10] = new a1(vVar);
            ((int[]) c0023l.f403i)[i10] = iIdentityHashCode;
            c0023l.f402h++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final x s(x xVar, int i2, l lVar) {
        x xVar2 = null;
        while (xVar != null) {
            int i3 = xVar.a;
            if (i3 != 0 && i3 <= i2 && !lVar.c(i3) && (xVar2 == null || xVar2.a < xVar.a)) {
                xVar2 = xVar;
            }
            xVar = xVar.f2930b;
        }
        if (xVar2 != null) {
            return xVar2;
        }
        return null;
    }

    public static final x t(x xVar, v vVar) {
        x xVarS;
        g gVarK = k();
        E1.c cVarF = gVarK.f();
        if (cVarF != null) {
            cVarF.k(vVar);
        }
        x xVarS2 = s(xVar, gVarK.d(), gVarK.e());
        if (xVarS2 != null) {
            return xVarS2;
        }
        synchronized (f2890b) {
            g gVarK2 = k();
            x xVarA = vVar.a();
            F1.j.c(xVarA, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            xVarS = s(xVarA, gVarK2.d(), gVarK2.e());
            if (xVarS == null) {
                r();
                throw null;
            }
        }
        return xVarS;
    }

    public static final void u(int i2) {
        int i3;
        j jVar = f2893e;
        int i4 = ((int[]) jVar.f2875e)[i2];
        jVar.b(i4, jVar.a - 1);
        jVar.a--;
        int[] iArr = (int[]) jVar.f2873c;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            jVar.b(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = (int[]) jVar.f2873c;
        int i8 = jVar.a >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < jVar.a && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                jVar.b(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                jVar.b(i10, i4);
                i4 = i10;
            }
        }
        ((int[]) jVar.f2875e)[i2] = jVar.f2872b;
        jVar.f2872b = i2;
    }

    public static final Object v(g gVar, E1.c cVar) {
        Object objK = cVar.k(f2891c.b(gVar.d()));
        synchronized (f2890b) {
            int i2 = f2892d;
            f2892d = i2 + 1;
            l lVarB = f2891c.b(gVar.d());
            f2891c = lVarB;
            f2897i.set(new C0208b(i2, lVarB));
            gVar.c();
            f2891c = f2891c.e(i2);
        }
        return objK;
    }

    public static final x w(x xVar, v vVar, g gVar) {
        x xVarS;
        if (gVar.g()) {
            gVar.n(vVar);
        }
        int iD = gVar.d();
        x xVarS2 = s(xVar, iD, gVar.e());
        if (xVarS2 == null) {
            r();
            throw null;
        }
        if (xVarS2.a == gVar.d()) {
            return xVarS2;
        }
        synchronized (f2890b) {
            xVarS = s(vVar.a(), iD, gVar.e());
            if (xVarS == null) {
                r();
                throw null;
            }
            if (xVarS.a != iD) {
                x xVarM = m(xVarS, vVar);
                xVarM.a(xVarS);
                xVarM.a = gVar.d();
                xVarS = xVarM;
            }
        }
        if (xVarS2.a != 1) {
            gVar.n(vVar);
        }
        return xVarS;
    }
}
