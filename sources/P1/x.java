package P1;

import M1.AbstractC0167a;
import M1.EnumC0191z;
import M1.j0;
import M1.p0;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final R1.t a = new R1.t("NO_VALUE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R1.t f2530b = new R1.t("NONE", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R1.t f2531c = new R1.t("PENDING", 0);

    public static w a(int i2, int i3, O1.a aVar, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(B.j.f("replay cannot be negative, but was ", i2).toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(B.j.f("extraBufferCapacity cannot be negative, but was ", i3).toString());
        }
        if (i2 <= 0 && i3 <= 0 && aVar != O1.a.f2393h) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i5 = i3 + i2;
        if (i5 < 0) {
            i5 = Integer.MAX_VALUE;
        }
        return new w(i2, i5, aVar);
    }

    public static final void b(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static final InterfaceC0196e c(InterfaceC0196e interfaceC0196e) {
        if (interfaceC0196e instanceof I) {
            return interfaceC0196e;
        }
        C0200i c0200i = C0200i.f2483i;
        C0199h c0199h = C0199h.f2482i;
        if (interfaceC0196e instanceof C0195d) {
            C0195d c0195d = (C0195d) interfaceC0196e;
            if (c0195d.f2475i == c0200i && c0195d.f2476j == c0199h) {
                return interfaceC0196e;
            }
        }
        return new C0195d(interfaceC0196e);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0054, B:28:0x0069, B:30:0x0071, B:20:0x0047, B:23:0x004e), top: B:47:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(P1.InterfaceC0197f r7, O1.o r8, boolean r9, p062w1.d r10) {
        /*
            boolean r0 = r10 instanceof P1.C0198g
            if (r0 == 0) goto L13
            r0 = r10
            P1.g r0 = (P1.C0198g) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            P1.g r0 = new P1.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2481o
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.p
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f2480n
            O1.b r7 = r0.f2479m
            O1.q r8 = r0.f2478l
            P1.f r2 = r0.f2477k
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L54
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f2480n
            O1.b r7 = r0.f2479m
            O1.q r8 = r0.f2478l
            P1.f r2 = r0.f2477k
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L35
            goto L69
        L4b:
            S0.h.R(r10)
            O1.g r10 = r8.f2432k     // Catch: java.lang.Throwable -> L35
            O1.b r10 = r10.iterator()     // Catch: java.lang.Throwable -> L35
        L54:
            r0.f2477k = r7     // Catch: java.lang.Throwable -> L35
            r0.f2478l = r8     // Catch: java.lang.Throwable -> L35
            r0.f2479m = r10     // Catch: java.lang.Throwable -> L35
            r0.f2480n = r9     // Catch: java.lang.Throwable -> L35
            r0.p = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L65
            return r1
        L65:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L86
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.f2477k = r2     // Catch: java.lang.Throwable -> L35
            r0.f2478l = r8     // Catch: java.lang.Throwable -> L35
            r0.f2479m = r7     // Catch: java.lang.Throwable -> L35
            r0.f2480n = r9     // Catch: java.lang.Throwable -> L35
            r0.p = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L86:
            if (r9 == 0) goto L8b
            r8.a(r3)
        L8b:
            s1.m r7 = p050s1.m.a
            return r7
        L8e:
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r9 == 0) goto La8
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L99
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L99:
            if (r3 != 0) goto La5
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La5:
            r8.a(r3)
        La8:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.x.d(P1.f, O1.o, boolean, w1.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0069, please report this as an issue */
    public static final Object e(InterfaceC0196e interfaceC0196e, E1.e eVar, p062w1.d dVar) {
        n nVar;
        E1.e eVar2;
        F1.u uVar;
        Q1.a e2;
        C.K k2;
        if (dVar instanceof n) {
            nVar = (n) dVar;
            int i2 = nVar.f2502o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.f2502o = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new n(dVar);
            }
        } else {
            nVar = new n(dVar);
        }
        Object obj = nVar.f2501n;
        Object obj2 = p065x1.a.f7495h;
        int i3 = nVar.f2502o;
        Object obj3 = Q1.c.f2542b;
        if (i3 == 0) {
            S0.h.R(obj);
            F1.u uVar2 = new F1.u();
            uVar2.f805h = obj3;
            C.K k3 = new C.K(eVar, 4, uVar2);
            try {
                nVar.f2498k = eVar;
                nVar.f2499l = uVar2;
                nVar.f2500m = k3;
                nVar.f2502o = 1;
                if (interfaceC0196e.g(k3, nVar) != obj2) {
                    eVar2 = eVar;
                    uVar = uVar2;
                    obj2 = uVar.f805h;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
                    }
                }
            } catch (Q1.a e3) {
                eVar2 = eVar;
                uVar = uVar2;
                e2 = e3;
                k2 = k3;
                if (e2.f2537h != k2) {
                    throw e2;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2 = nVar.f2500m;
            uVar = nVar.f2499l;
            eVar2 = nVar.f2498k;
            try {
                S0.h.R(obj);
            } catch (Q1.a e4) {
                e2 = e4;
                if (e2.f2537h != k2) {
                    throw e2;
                }
            }
            obj2 = uVar.f805h;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar2);
            }
        }
        return obj2;
    }

    public static final t f(A.F f2, R1.d dVar, H h2, Float f3) {
        O1.g.f2428d.getClass();
        O1.f fVar = O1.f.a;
        A.z zVar = new A.z(f2, 7, p062w1.j.f7487h);
        K k2 = new K(f3);
        EnumC0191z enumC0191z = h2.equals(A.a) ? EnumC0191z.f2285h : EnumC0191z.f2288k;
        q qVar = new q(h2, (InterfaceC0196e) zVar.f88i, k2, f3, null);
        p062w1.i iVarG = M1.A.g(dVar.z(), (p062w1.i) zVar.f89j, true);
        T1.e eVar = M1.G.a;
        if (iVarG != eVar && iVarG.n(p062w1.e.f7485h) == null) {
            iVarG = iVarG.j(eVar);
        }
        AbstractC0167a j0Var = enumC0191z == EnumC0191z.f2286i ? new j0(iVarG, qVar) : new p0(iVarG, true);
        j0Var.j0(enumC0191z, j0Var, qVar);
        return new t(k2);
    }
}
