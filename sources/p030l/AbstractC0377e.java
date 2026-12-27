package p030l;

import C.C0034x;
import E1.c;
import F1.j;
import F1.u;
import J.C0111b0;
import J.C0114d;
import J.C0132m;
import J.Z;
import J.r;
import S0.C0206c;
import S0.h;
import V.b;
import V.p;
import java.util.concurrent.CancellationException;
import p050s1.m;
import p055u0.C0615s0;
import p062w1.d;
import p062w1.i;
import p065x1.a;

/* JADX INFO: renamed from: l.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0377e {
    public static final C0387o a = new C0387o(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0388p f5222b = new C0388p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0389q f5223c = new C0389q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f5224d = new r(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0387o f5225e = new C0387o(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0388p f5226f = new C0388p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0389q f5227g = new C0389q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f5228h = new r(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C0376d a(float f2) {
        return new C0376d(Float.valueOf(f2), p0.a, Float.valueOf(0.01f), 8);
    }

    public static C0386n b(float f2, int i2) {
        if ((i2 & 2) != 0) {
            f2 = 0.0f;
        }
        return new C0386n(p0.a, Float.valueOf(0.0f), new C0387o(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [F1.u] */
    /* JADX WARN: Type inference failed for: r19v1, types: [l.n] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [F1.u] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [F1.u] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [l.n] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [l.n] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final Object c(C0386n c0386n, InterfaceC0381i interfaceC0381i, long j2, c cVar, d dVar) {
        X x2;
        ?? r4;
        ?? r9;
        ?? r2;
        C0384l c0384l;
        C0384l c0384l2;
        c cVar2;
        Object objA;
        u uVar;
        Object objA2;
        C0386n c0386n2 = c0386n;
        InterfaceC0381i interfaceC0381i2 = interfaceC0381i;
        if (dVar instanceof X) {
            x2 = (X) dVar;
            int i2 = x2.p;
            r4 = -2147483648;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x2.p = i2 - Integer.MIN_VALUE;
            } else {
                x2 = new X(dVar);
            }
        } else {
            x2 = new X(dVar);
        }
        X x3 = x2;
        Object obj = x3.f5152o;
        a aVar = a.f7495h;
        ?? r3 = x3.p;
        C0615s0 c0615s0 = C0615s0.f7331h;
        try {
            if (r3 == 0) {
                h.R(obj);
                Object objD = interfaceC0381i2.d(0L);
                AbstractC0390s abstractC0390sE = interfaceC0381i2.e(0L);
                u uVar2 = new u();
                i iVar = x3.f7855i;
                if (j2 == Long.MIN_VALUE) {
                    try {
                        j.b(iVar);
                        Z z2 = new Z(uVar2, objD, interfaceC0381i, abstractC0390sE, c0386n, j(iVar), cVar);
                        x3.f5148k = c0386n2;
                        x3.f5149l = interfaceC0381i2;
                        cVar2 = cVar;
                        x3.f5150m = cVar2;
                        x3.f5151n = uVar2;
                        x3.p = 1;
                        if (interfaceC0381i.a()) {
                            AbstractC0382j.b(x3.v().n(c0615s0));
                            objA = C0114d.G(x3.v()).A(z2, x3);
                        } else {
                            C0111b0 c0111b0 = new C0111b0(6, z2);
                            j.b(iVar);
                            objA = C0114d.G(iVar).A(c0111b0, x3);
                        }
                        if (objA == aVar) {
                            return aVar;
                        }
                        r4 = c0386n2;
                        r3 = uVar2;
                    } catch (CancellationException e2) {
                        e = e2;
                        r2 = uVar2;
                        r9 = c0386n2;
                        c0384l = (C0384l) r2.f805h;
                        if (c0384l != null) {
                            c0384l.f5276i.setValue(Boolean.FALSE);
                        }
                        c0384l2 = (C0384l) r2.f805h;
                        if (c0384l2 != null) {
                            r9.f5283m = false;
                        }
                        throw e;
                    }
                } else {
                    cVar2 = cVar;
                    try {
                        uVar = uVar2;
                        try {
                            C0384l c0384l3 = new C0384l(objD, interfaceC0381i.g(), abstractC0390sE, j2, interfaceC0381i.b(), j2, new Y(1, c0386n2));
                            j.b(iVar);
                            i(c0384l3, j2, j(iVar), interfaceC0381i, c0386n, cVar);
                            uVar.f805h = c0384l3;
                            r4 = c0386n2;
                            r3 = uVar;
                        } catch (CancellationException e3) {
                            e = e3;
                            r2 = uVar;
                            r9 = c0386n2;
                            c0384l = (C0384l) r2.f805h;
                            if (c0384l != null) {
                                c0384l.f5276i.setValue(Boolean.FALSE);
                            }
                            c0384l2 = (C0384l) r2.f805h;
                            if (c0384l2 != null && c0384l2.f5274g == r9.f5281k) {
                                r9.f5283m = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e4) {
                        e = e4;
                        uVar = uVar2;
                    }
                }
            } else if (r3 == 1) {
                u uVar3 = x3.f5151n;
                c cVar3 = x3.f5150m;
                InterfaceC0381i interfaceC0381i3 = x3.f5149l;
                C0386n c0386n3 = x3.f5148k;
                h.R(obj);
                cVar2 = cVar3;
                interfaceC0381i2 = interfaceC0381i3;
                r3 = uVar3;
                r4 = c0386n3;
            } else {
                if (r3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u uVar4 = x3.f5151n;
                c cVar4 = x3.f5150m;
                InterfaceC0381i interfaceC0381i4 = x3.f5149l;
                C0386n c0386n4 = x3.f5148k;
                h.R(obj);
                cVar2 = cVar4;
                interfaceC0381i2 = interfaceC0381i4;
                r3 = uVar4;
                r4 = c0386n4;
            }
            do {
                i iVar2 = x3.f7855i;
                Object obj2 = r3.f805h;
                j.b(obj2);
                if (!((Boolean) ((C0384l) obj2).f5276i.getValue()).booleanValue()) {
                    return m.a;
                }
                j.b(iVar2);
                a0 a0Var = new a0(r3, j(iVar2), interfaceC0381i2, r4, cVar2);
                x3.f5148k = r4;
                x3.f5149l = interfaceC0381i2;
                x3.f5150m = cVar2;
                x3.f5151n = r3;
                x3.p = 2;
                if (interfaceC0381i2.a()) {
                    AbstractC0382j.b(x3.v().n(c0615s0));
                    objA2 = C0114d.G(x3.v()).A(a0Var, x3);
                } else {
                    C0111b0 c0111b1 = new C0111b0(6, a0Var);
                    j.b(iVar2);
                    objA2 = C0114d.G(iVar2).A(c0111b1, x3);
                }
            } while (objA2 != aVar);
            return aVar;
        } catch (CancellationException e5) {
            e = e5;
            r9 = r4;
            r2 = r3;
        }
    }

    public static final H d(K k2, float f2, G g2, r rVar) {
        return f(k2, Float.valueOf(0.0f), Float.valueOf(f2), p0.a, g2, "FloatAnimation", rVar, 33208, 0);
    }

    public static Object e(C0386n c0386n, Float f2, U u2, boolean z2, c cVar, d dVar, int i2) {
        if ((i2 & 2) != 0) {
            u2 = l(0.0f, null, 7);
        }
        U u3 = u2;
        if ((i2 & 8) != 0) {
            cVar = b0.f5182j;
        }
        Object objC = c(c0386n, new c0(u3, c0386n.f5278h, c0386n.f5279i.getValue(), f2, c0386n.f5280j), z2 ? c0386n.f5281k : Long.MIN_VALUE, cVar, dVar);
        return objC == a.f7495h ? objC : m.a;
    }

    public static final H f(K k2, Number number, Number number2, o0 o0Var, G g2, String str, r rVar, int i2, int i3) {
        Object objK = rVar.K();
        Z z2 = C0132m.a;
        if (objK == z2) {
            objK = new H(k2, number, number2, o0Var, g2);
            rVar.e0(objK);
        }
        H h2 = (H) objK;
        boolean z3 = true;
        boolean z4 = ((((i2 & 112) ^ 48) > 32 && rVar.i(number)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && rVar.i(number2)) || (i2 & 384) == 256);
        if ((((57344 & i2) ^ 24576) <= 16384 || !rVar.i(g2)) && (i2 & 24576) != 16384) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object objK2 = rVar.K();
        if (z5 || objK2 == z2) {
            objK2 = new C0206c(number, h2, number2, g2, 1);
            rVar.e0(objK2);
        }
        C0114d.g((E1.a) objK2, rVar);
        boolean zI = rVar.i(k2);
        Object objK3 = rVar.K();
        if (zI || objK3 == z2) {
            objK3 = new C0034x(k2, 19, h2);
            rVar.e0(objK3);
        }
        C0114d.c(h2, (c) objK3, rVar);
        return h2;
    }

    public static final AbstractC0390s g(AbstractC0390s abstractC0390s) {
        AbstractC0390s abstractC0390sC = abstractC0390s.c();
        int iB = abstractC0390sC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            abstractC0390sC.e(abstractC0390s.a(i2), i2);
        }
        return abstractC0390sC;
    }

    public static C0386n h(C0386n c0386n, float f2) {
        float f3 = ((C0387o) c0386n.f5280j).a;
        return new C0386n(c0386n.f5278h, Float.valueOf(f2), new C0387o(f3), c0386n.f5281k, c0386n.f5282l, c0386n.f5283m);
    }

    public static final void i(C0384l c0384l, long j2, float f2, InterfaceC0381i interfaceC0381i, C0386n c0386n, c cVar) {
        long jF = f2 == 0.0f ? interfaceC0381i.f() : (long) ((j2 - c0384l.f5270c) / f2);
        c0384l.f5274g = j2;
        c0384l.f5272e.setValue(interfaceC0381i.d(jF));
        c0384l.f5273f = interfaceC0381i.e(jF);
        if (interfaceC0381i.c(jF)) {
            c0384l.f5275h = c0384l.f5274g;
            c0384l.f5276i.setValue(Boolean.FALSE);
        }
        n(c0384l, c0386n);
        cVar.k(c0384l);
    }

    public static final float j(i iVar) {
        p pVar = (p) iVar.n(b.f3034v);
        float fE = pVar != null ? pVar.e() : 1.0f;
        if (fE >= 0.0f) {
            return fE;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static G k(InterfaceC0397z interfaceC0397z) {
        return new G(interfaceC0397z, 1, 0);
    }

    public static U l(float f2, Object obj, int i2) {
        if ((i2 & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new U(1.0f, f2, obj);
    }

    public static n0 m(int i2, int i3, A a2, int i4) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            a2 = B.a;
        }
        return new n0(i2, i3, a2);
    }

    public static final void n(C0384l c0384l, C0386n c0386n) {
        c0386n.f5279i.setValue(c0384l.f5272e.getValue());
        AbstractC0390s abstractC0390s = c0386n.f5280j;
        AbstractC0390s abstractC0390s2 = c0384l.f5273f;
        int iB = abstractC0390s.b();
        for (int i2 = 0; i2 < iB; i2++) {
            abstractC0390s.e(abstractC0390s2.a(i2), i2);
        }
        c0386n.f5282l = c0384l.f5275h;
        c0386n.f5281k = c0384l.f5274g;
        c0386n.f5283m = ((Boolean) c0384l.f5276i.getValue()).booleanValue();
    }
}
