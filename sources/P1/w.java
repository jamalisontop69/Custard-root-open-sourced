package P1;

import M1.C0171e;
import M1.C0173g;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class w extends Q1.b implements r, InterfaceC0196e, Q1.p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final O1.a f2525n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object[] f2526o;
    public long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f2527q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2529s;

    public w(int i2, int i3, O1.a aVar) {
        this.f2523l = i2;
        this.f2524m = i3;
        this.f2525n = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a0, B:43:0x00a1, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a0, B:43:0x00a1, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [P1.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [Q1.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [P1.w] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [P1.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [Q1.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [P1.y] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [P1.y] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00af -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0093
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void m(P1.w r8, P1.InterfaceC0197f r9, p062w1.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof P1.v
            if (r0 == 0) goto L13
            r0 = r10
            P1.v r0 = (P1.v) r0
            int r1 = r0.f2522q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2522q = r1
            goto L18
        L13:
            P1.v r0 = new P1.v
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f2521o
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f2522q
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            M1.Y r8 = r0.f2520n
            P1.y r9 = r0.f2519m
            P1.f r2 = r0.f2518l
            P1.w r5 = r0.f2517k
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L77
        L38:
            r8 = move-exception
            goto Lb5
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            M1.Y r8 = r0.f2520n
            P1.y r9 = r0.f2519m
            P1.f r2 = r0.f2518l
            P1.w r5 = r0.f2517k
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L38
            goto L7a
        L4f:
            P1.y r9 = r0.f2519m
            P1.f r8 = r0.f2518l
            P1.w r2 = r0.f2517k
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb5
        L5e:
            S0.h.R(r10)
            Q1.d r10 = r8.b()
            P1.y r10 = (P1.y) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            w1.i r2 = r0.f7855i     // Catch: java.lang.Throwable -> Lb2
            F1.j.b(r2)     // Catch: java.lang.Throwable -> Lb2
            M1.v r5 = M1.C0187v.f2280i     // Catch: java.lang.Throwable -> Lb2
            w1.g r2 = r2.n(r5)     // Catch: java.lang.Throwable -> Lb2
            M1.Y r2 = (M1.Y) r2     // Catch: java.lang.Throwable -> Lb2
        L77:
            r5 = r8
            r8 = r2
            r2 = r10
        L7a:
            java.lang.Object r10 = r5.u(r9)     // Catch: java.lang.Throwable -> L38
            R1.t r6 = P1.x.a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L93
            r0.f2517k = r5     // Catch: java.lang.Throwable -> L38
            r0.f2518l = r2     // Catch: java.lang.Throwable -> L38
            r0.f2519m = r9     // Catch: java.lang.Throwable -> L38
            r0.f2520n = r8     // Catch: java.lang.Throwable -> L38
            r0.f2522q = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.j(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L7a
            return
        L93:
            if (r8 == 0) goto La1
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.i()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La1:
            r0.f2517k = r5     // Catch: java.lang.Throwable -> L38
            r0.f2518l = r2     // Catch: java.lang.Throwable -> L38
            r0.f2519m = r9     // Catch: java.lang.Throwable -> L38
            r0.f2520n = r8     // Catch: java.lang.Throwable -> L38
            r0.f2522q = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb2:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb5:
            r5.h(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.w.m(P1.w, P1.f, w1.d):void");
    }

    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        p062w1.d[] dVarArrP;
        u uVar;
        if (e(obj)) {
            return p050s1.m.a;
        }
        C0173g c0173g = new C0173g(1, p056u1.c.e(dVar));
        c0173g.s();
        p062w1.d[] dVarArrP2 = Q1.c.a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    c0173g.d(p050s1.m.a);
                    dVarArrP = p(dVarArrP2);
                    uVar = null;
                } else {
                    u uVar2 = new u(this, ((long) (this.f2528r + this.f2529s)) + q(), obj, c0173g);
                    o(uVar2);
                    this.f2529s++;
                    if (this.f2524m == 0) {
                        dVarArrP2 = p(dVarArrP2);
                    }
                    dVarArrP = dVarArrP2;
                    uVar = uVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (uVar != null) {
            c0173g.x(new C0171e(uVar, 1));
        }
        for (p062w1.d dVar2 : dVarArrP) {
            if (dVar2 != null) {
                dVar2.d(p050s1.m.a);
            }
        }
        Object objQ = c0173g.q();
        p065x1.a aVar = p065x1.a.f7495h;
        if (objQ != aVar) {
            objQ = p050s1.m.a;
        }
        return objQ == aVar ? objQ : p050s1.m.a;
    }

    @Override // P1.r
    public final void c() {
        synchronized (this) {
            v(q() + ((long) this.f2528r), this.f2527q, q() + ((long) this.f2528r), q() + ((long) this.f2528r) + ((long) this.f2529s));
        }
    }

    @Override // Q1.b
    public final Q1.d d() {
        y yVar = new y();
        yVar.a = -1L;
        return yVar;
    }

    @Override // P1.r
    public final boolean e(Object obj) {
        int i2;
        boolean z2;
        p062w1.d[] dVarArrP = Q1.c.a;
        synchronized (this) {
            if (s(obj)) {
                dVarArrP = p(dVarArrP);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        for (p062w1.d dVar : dVarArrP) {
            if (dVar != null) {
                dVar.d(p050s1.m.a);
            }
        }
        return z2;
    }

    @Override // Q1.b
    public final Q1.d[] f() {
        return new y[2];
    }

    @Override // P1.InterfaceC0196e
    public final Object g(InterfaceC0197f interfaceC0197f, p062w1.d dVar) throws Throwable {
        m(this, interfaceC0197f, dVar);
        return p065x1.a.f7495h;
    }

    public final Object j(y yVar, v vVar) {
        C0173g c0173g = new C0173g(1, p056u1.c.e(vVar));
        c0173g.s();
        synchronized (this) {
            if (t(yVar) < 0) {
                yVar.f2532b = c0173g;
            } else {
                c0173g.d(p050s1.m.a);
            }
        }
        Object objQ = c0173g.q();
        return objQ == p065x1.a.f7495h ? objQ : p050s1.m.a;
    }

    @Override // Q1.p
    public final InterfaceC0196e k(p062w1.i iVar, int i2, O1.a aVar) {
        return ((i2 == 0 || i2 == -3) && aVar == O1.a.f2393h) ? this : new Q1.i(this, iVar, i2, aVar);
    }

    public final void l() {
        if (this.f2524m != 0 || this.f2529s > 1) {
            Object[] objArr = this.f2526o;
            F1.j.b(objArr);
            while (this.f2529s > 0) {
                long jQ = q();
                int i2 = this.f2528r;
                int i3 = this.f2529s;
                if (objArr[((int) ((jQ + ((long) (i2 + i3))) - 1)) & (objArr.length - 1)] != x.a) {
                    return;
                }
                this.f2529s = i3 - 1;
                x.b(objArr, q() + ((long) (this.f2528r + this.f2529s)), null);
            }
        }
    }

    public final void n() {
        Q1.d[] dVarArr;
        Object[] objArr = this.f2526o;
        F1.j.b(objArr);
        x.b(objArr, q(), null);
        this.f2528r--;
        long jQ = q() + 1;
        if (this.p < jQ) {
            this.p = jQ;
        }
        if (this.f2527q < jQ) {
            if (this.f2539i != 0 && (dVarArr = this.f2538h) != null) {
                for (Q1.d dVar : dVarArr) {
                    if (dVar != null) {
                        y yVar = (y) dVar;
                        long j2 = yVar.a;
                        if (j2 >= 0 && j2 < jQ) {
                            yVar.a = jQ;
                        }
                    }
                }
            }
            this.f2527q = jQ;
        }
    }

    public final void o(Object obj) {
        int i2 = this.f2528r + this.f2529s;
        Object[] objArrR = this.f2526o;
        if (objArrR == null) {
            objArrR = r(null, 0, 2);
        } else if (i2 >= objArrR.length) {
            objArrR = r(objArrR, i2, objArrR.length * 2);
        }
        x.b(objArrR, q() + ((long) i2), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [w1.d[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final p062w1.d[] p(p062w1.d[] dVarArr) {
        Q1.d[] dVarArr2;
        y yVar;
        C0173g c0173g;
        int length = dVarArr.length;
        if (this.f2539i != 0 && (dVarArr2 = this.f2538h) != null) {
            int length2 = dVarArr2.length;
            int i2 = 0;
            dVarArr = dVarArr;
            while (i2 < length2) {
                Q1.d dVar = dVarArr2[i2];
                if (dVar != null && (c0173g = (yVar = (y) dVar).f2532b) != null && t(yVar) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        F1.j.d(objArrCopyOf, "copyOf(...)");
                        dVarArr = objArrCopyOf;
                    }
                    ((p062w1.d[]) dVarArr)[length] = c0173g;
                    yVar.f2532b = null;
                    length++;
                }
                i2++;
                dVarArr = dVarArr;
            }
        }
        return (p062w1.d[]) dVarArr;
    }

    public final long q() {
        return Math.min(this.f2527q, this.p);
    }

    public final Object[] r(Object[] objArr, int i2, int i3) {
        if (i3 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i3];
        this.f2526o = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jQ = q();
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = ((long) i4) + jQ;
            x.b(objArr2, j2, objArr[((int) j2) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean s(Object obj) {
        int i2 = this.f2539i;
        int i3 = this.f2523l;
        if (i2 == 0) {
            if (i3 != 0) {
                o(obj);
                int i4 = this.f2528r + 1;
                this.f2528r = i4;
                if (i4 > i3) {
                    n();
                }
                this.f2527q = q() + ((long) this.f2528r);
            }
            return true;
        }
        int i5 = this.f2528r;
        int i6 = this.f2524m;
        if (i5 >= i6 && this.f2527q <= this.p) {
            int iOrdinal = this.f2525n.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 2) {
                return true;
            }
        }
        o(obj);
        int i7 = this.f2528r + 1;
        this.f2528r = i7;
        if (i7 > i6) {
            n();
        }
        long jQ = q() + ((long) this.f2528r);
        long j2 = this.p;
        if (((int) (jQ - j2)) > i3) {
            v(1 + j2, this.f2527q, q() + ((long) this.f2528r), q() + ((long) this.f2528r) + ((long) this.f2529s));
        }
        return true;
    }

    public final long t(y yVar) {
        long j2 = yVar.a;
        if (j2 < q() + ((long) this.f2528r)) {
            return j2;
        }
        if (this.f2524m <= 0 && j2 <= q() && this.f2529s != 0) {
            return j2;
        }
        return -1L;
    }

    public final Object u(y yVar) {
        Object obj;
        p062w1.d[] dVarArrW = Q1.c.a;
        synchronized (this) {
            try {
                long jT = t(yVar);
                if (jT < 0) {
                    obj = x.a;
                } else {
                    long j2 = yVar.a;
                    Object[] objArr = this.f2526o;
                    F1.j.b(objArr);
                    Object obj2 = objArr[((int) jT) & (objArr.length - 1)];
                    if (obj2 instanceof u) {
                        obj2 = ((u) obj2).f2515j;
                    }
                    yVar.a = jT + 1;
                    Object obj3 = obj2;
                    dVarArrW = w(j2);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p062w1.d dVar : dVarArrW) {
            if (dVar != null) {
                dVar.d(p050s1.m.a);
            }
        }
        return obj;
    }

    public final void v(long j2, long j3, long j4, long j5) {
        long jMin = Math.min(j3, j2);
        for (long jQ = q(); jQ < jMin; jQ++) {
            Object[] objArr = this.f2526o;
            F1.j.b(objArr);
            x.b(objArr, jQ, null);
        }
        this.p = j2;
        this.f2527q = j3;
        this.f2528r = (int) (j4 - jMin);
        this.f2529s = (int) (j5 - j4);
    }

    public final p062w1.d[] w(long j2) {
        long j3;
        long j4;
        p062w1.d[] dVarArr;
        long j5;
        Q1.d[] dVarArr2;
        long j6 = this.f2527q;
        p062w1.d[] dVarArr3 = Q1.c.a;
        if (j2 > j6) {
            return dVarArr3;
        }
        long jQ = q();
        long j7 = ((long) this.f2528r) + jQ;
        int i2 = this.f2524m;
        if (i2 == 0 && this.f2529s > 0) {
            j7++;
        }
        if (this.f2539i != 0 && (dVarArr2 = this.f2538h) != null) {
            for (Q1.d dVar : dVarArr2) {
                if (dVar != null) {
                    long j8 = ((y) dVar).a;
                    if (j8 >= 0 && j8 < j7) {
                        j7 = j8;
                    }
                }
            }
        }
        if (j7 <= this.f2527q) {
            return dVarArr3;
        }
        long jQ2 = q() + ((long) this.f2528r);
        int iMin = this.f2539i > 0 ? Math.min(this.f2529s, i2 - ((int) (jQ2 - j7))) : this.f2529s;
        long j9 = ((long) this.f2529s) + jQ2;
        R1.t tVar = x.a;
        if (iMin > 0) {
            p062w1.d[] dVarArr4 = new p062w1.d[iMin];
            Object[] objArr = this.f2526o;
            F1.j.b(objArr);
            long j10 = jQ2;
            int i3 = 0;
            while (true) {
                if (jQ2 >= j9) {
                    j3 = j7;
                    j4 = j9;
                    break;
                }
                j3 = j7;
                Object obj = objArr[((int) jQ2) & (objArr.length - 1)];
                if (obj != tVar) {
                    F1.j.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    u uVar = (u) obj;
                    int i4 = i3 + 1;
                    j4 = j9;
                    dVarArr4[i3] = uVar.f2516k;
                    x.b(objArr, jQ2, tVar);
                    x.b(objArr, j10, uVar.f2515j);
                    j5 = 1;
                    j10++;
                    if (i4 >= iMin) {
                        break;
                    }
                    i3 = i4;
                } else {
                    j4 = j9;
                    j5 = 1;
                }
                jQ2 += j5;
                j7 = j3;
                j9 = j4;
            }
            dVarArr = dVarArr4;
            jQ2 = j10;
        } else {
            j3 = j7;
            j4 = j9;
            dVarArr = dVarArr3;
        }
        int i5 = (int) (jQ2 - jQ);
        long j11 = this.f2539i == 0 ? jQ2 : j3;
        long jMax = Math.max(this.p, jQ2 - ((long) Math.min(this.f2523l, i5)));
        if (i2 == 0 && jMax < j4) {
            Object[] objArr2 = this.f2526o;
            F1.j.b(objArr2);
            if (F1.j.a(objArr2[((int) jMax) & (objArr2.length - 1)], tVar)) {
                jQ2++;
                jMax++;
            }
        }
        v(jMax, j11, jQ2, j4);
        l();
        return (dVarArr.length == 0) ^ true ? p(dVarArr) : dVarArr;
    }
}
