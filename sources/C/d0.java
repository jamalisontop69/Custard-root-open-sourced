package C;

import C0.C0043g;
import J.C0149v;
import J.C0151w;
import J.InterfaceC0119f0;
import J.W0;
import M1.C0183q;
import android.view.KeyEvent;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.j0;
import p052t0.m0;
import p052t0.n0;
import p055u0.C0618u;
import p055u0.F0;
import p055u0.H0;
import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f370k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(Object obj, int i2, Object obj2) {
        super(0);
        this.f368i = i2;
        this.f369j = obj;
        this.f370k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    /* JADX WARN: Code duplicated, block: B:138:0x02de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x02e0 A[LOOP:3: B:129:0x02ab->B:139:0x02e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [L.d] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [L.d] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v18 */
    @Override // E1.a
    public final Object b() {
        long j2;
        r0 r0VarD;
        p066y.T t2;
        p066y.a0 a0Var;
        C0043g c0043g;
        p066y.a0 a0Var2;
        p046r0.O placementScope;
        A0.m mVar;
        p052t0.D d2;
        C0043g c0043g2 = null;
        p050s1.m mVar2 = p050s1.m.a;
        Object obj = this.f370k;
        Object obj2 = this.f369j;
        switch (this.f368i) {
            case 0:
                long j3 = ((O0.j) ((InterfaceC0119f0) obj).getValue()).a;
                Y y2 = (Y) obj2;
                p003b0.c cVarI = y2.i();
                long jV = 9205357640488583168L;
                if (cVarI != null) {
                    p066y.T t3 = y2.f327d;
                    if (t3 != null && (a0Var2 = t3.a) != null) {
                        c0043g2 = a0Var2.a;
                    }
                    if (c0043g2 != null && c0043g2.a.length() != 0) {
                        p066y.G g2 = (p066y.G) y2.p.getValue();
                        int i2 = g2 == null ? -1 : b0.a[g2.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1 || i2 == 2) {
                                long j4 = y2.l().f1717b;
                                int i3 = C0.J.f524c;
                                j2 = j4 >> 32;
                            } else {
                                if (i2 != 3) {
                                    throw new C0183q();
                                }
                                long j5 = y2.l().f1717b;
                                int i4 = C0.J.f524c;
                                j2 = j5 & 4294967295L;
                            }
                            int i5 = (int) j2;
                            p066y.T t4 = y2.f327d;
                            if (t4 != null && (r0VarD = t4.d()) != null && (t2 = y2.f327d) != null && (a0Var = t2.a) != null && (c0043g = a0Var.a) != null) {
                                int iT = K1.j.t(y2.f325b.a(i5), 0, c0043g.a.length());
                                float fD = p003b0.c.d(r0VarD.d(cVarI.a));
                                C0.H h2 = r0VarD.a;
                                int iE = h2.e(iT);
                                float f2 = h2.f(iE);
                                float fG = h2.g(iE);
                                float fS = K1.j.s(fD, Math.min(f2, fG), Math.max(f2, fG));
                                if (O0.j.a(j3, 0L) || Math.abs(fD - fS) <= ((int) (j3 >> 32)) / 2) {
                                    C0.o oVar = h2.f515b;
                                    float fD2 = oVar.d(iE);
                                    jV = S1.b.v(fS, ((oVar.b(iE) - fD2) / 2) + fD2);
                                }
                            }
                        }
                    }
                }
                return new p003b0.c(jV);
            case 1:
                p021i.B b2 = (p021i.B) obj2;
                Object[] objArr = b2.f4886b;
                long[] jArr = b2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j6 = jArr[i6];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((255 & j6) < 128) {
                                    ((C0151w) obj).A(objArr[(i6 << 3) + i8]);
                                }
                                j6 >>= 8;
                            }
                            if (i7 == 8) {
                                if (i6 != length) {
                                    i6++;
                                }
                            }
                        } else if (i6 != length) {
                            i6++;
                        }
                    }
                }
                return mVar2;
            case 2:
                ((Z.b) obj2).f3903w.k((Z.c) obj);
                return mVar2;
            case 3:
                ((F1.u) obj2).f805h = ((p000a0.t) obj).I0();
                return mVar2;
            case 4:
                ((O1.g) obj2).y(obj);
                return mVar2;
            case 5:
                ((F1.u) obj2).f805h = AbstractC0534f.i((p033m.J) obj, p046r0.N.a);
                return mVar2;
            case 6:
                p051t.f fVar = (p051t.f) ((W0) obj2).getValue();
                p051t.x xVar = (p051t.x) obj;
                return new p051t.g(xVar, fVar, new C0023l((I1.d) xVar.f6617b.f6448f.getValue(), fVar));
            case 7:
                C0149v c0149v = ((p052t0.D) obj2).D;
                if ((((V.n) c0149v.f2000f).f3047k & 8) != 0) {
                    for (V.n nVar = (n0) c0149v.f1999e; nVar != null; nVar = nVar.f3048l) {
                        if ((nVar.f3046j & 8) != 0) {
                            ?? F2 = nVar;
                            ?? dVar = 0;
                            while (F2 != 0) {
                                if (F2 instanceof m0) {
                                    m0 m0Var = (m0) F2;
                                    F1.u uVar = (F1.u) obj;
                                    if (m0Var.w()) {
                                        A0.i iVar = new A0.i();
                                        uVar.f805h = iVar;
                                        iVar.f127j = true;
                                    }
                                    if (m0Var.A()) {
                                        ((A0.i) uVar.f805h).f126i = true;
                                    }
                                    m0Var.o((A0.i) uVar.f805h);
                                } else if ((F2.f3046j & 8) != 0 && (F2 instanceof AbstractC0541m)) {
                                    V.n nVar2 = ((AbstractC0541m) F2).f6854v;
                                    int i9 = 0;
                                    F2 = F2;
                                    dVar = dVar;
                                    while (nVar2 != null) {
                                        if ((nVar2.f3046j & 8) != 0) {
                                            i9++;
                                            dVar = dVar;
                                            if (i9 == 1) {
                                                F2 = nVar2;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new V.n[16]);
                                                }
                                                if (F2 != 0) {
                                                    dVar.b(F2);
                                                    F2 = 0;
                                                }
                                                dVar.b(nVar2);
                                            }
                                        }
                                        nVar2 = nVar2.f3049m;
                                        F2 = F2;
                                        dVar = dVar;
                                    }
                                    if (i9 == 1) {
                                    }
                                }
                                F2 = AbstractC0534f.f(dVar);
                            }
                        }
                    }
                }
                return mVar2;
            case 8:
                p052t0.K k2 = (p052t0.K) obj2;
                p052t0.Z z2 = k2.a().f6806v;
                if (z2 == null || (placementScope = z2.p) == null) {
                    placementScope = ((C0618u) p052t0.G.a(k2.a)).getPlacementScope();
                }
                p052t0.J j7 = (p052t0.J) obj;
                E1.c cVar = j7.f6704H;
                p013f0.b bVar = j7.f6705I;
                if (bVar != null) {
                    p052t0.Z zA = k2.a();
                    long j8 = j7.f6706J;
                    float f3 = j7.f6707K;
                    placementScope.getClass();
                    p046r0.O.a(placementScope, zA);
                    zA.d1(O0.h.c(j8, zA.f6278l), f3, bVar);
                } else if (cVar == null) {
                    p052t0.Z zA2 = k2.a();
                    long j9 = j7.f6706J;
                    float f4 = j7.f6707K;
                    placementScope.getClass();
                    p046r0.O.a(placementScope, zA2);
                    zA2.c0(O0.h.c(j9, zA2.f6278l), f4, null);
                } else {
                    p052t0.Z zA3 = k2.a();
                    long j10 = j7.f6706J;
                    float f5 = j7.f6707K;
                    placementScope.getClass();
                    p046r0.O.a(placementScope, zA3);
                    zA3.c0(O0.h.c(j10, zA3.f6278l), f5, cVar);
                }
                return mVar2;
            case 9:
                E1.c cVarB = ((j0) obj2).f6851h.b();
                if (cVarB != null) {
                    p052t0.M m2 = (p052t0.M) obj;
                    m2.getClass();
                    cVarB.k(new p052t0.L(m2));
                }
                return mVar2;
            case 10:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj));
            case 11:
                C0618u c0618u = (C0618u) obj2;
                R0.k kVar = (R0.k) obj;
                c0618u.getAndroidViewsHandler$ui_release().removeViewInLayout(kVar);
                F1.x.c(c0618u.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(c0618u.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(kVar));
                kVar.setImportantForAccessibility(0);
                return mVar2;
            case 12:
                F0 f6 = (F0) obj2;
                A0.g gVar = f6.f7085l;
                A0.g gVar2 = f6.f7086m;
                Float f7 = f6.f7083j;
                Float f8 = f6.f7084k;
                float fFloatValue = (gVar == null || f7 == null) ? 0.0f : ((Number) gVar.a.b()).floatValue() - f7.floatValue();
                float fFloatValue2 = (gVar2 == null || f8 == null) ? 0.0f : ((Number) gVar2.a.b()).floatValue() - f8.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    p055u0.G g3 = (p055u0.G) obj;
                    int iX = g3.x(f6.f7081h);
                    H0 h3 = (H0) g3.m().f(g3.f7109n);
                    if (h3 != null) {
                        try {
                            p009d1.h hVar = g3.f7110o;
                            if (hVar != null) {
                                hVar.a.setBoundsInScreen(g3.d(h3));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    g3.f7099d.invalidate();
                    H0 h4 = (H0) g3.m().f(iX);
                    if (h4 != null && (mVar = h4.a) != null && (d2 = mVar.f132c) != null) {
                        if (gVar != null) {
                            g3.f7111q.i(iX, gVar);
                        }
                        if (gVar2 != null) {
                            g3.f7112r.i(iX, gVar2);
                        }
                        g3.t(d2);
                    }
                }
                if (gVar != null) {
                    f6.f7083j = (Float) gVar.a.b();
                }
                if (gVar2 != null) {
                    f6.f7084k = (Float) gVar2.a.b();
                }
                return mVar2;
            case 13:
                p003b0.d dVar2 = (p003b0.d) obj2;
                if (dVar2 != null) {
                    return dVar2;
                }
                p046r0.r rVar = (p046r0.r) obj;
                if (!rVar.M()) {
                    rVar = null;
                }
                if (rVar != null) {
                    return S0.h.g(0L, K1.j.S(rVar.i()));
                }
                return null;
            case 14:
                I0.z zVar = (I0.z) obj2;
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) obj;
                if (!C0.J.a(zVar.f1717b, ((I0.z) interfaceC0119f0.getValue()).f1717b)) {
                    interfaceC0119f0.setValue(zVar);
                } else if (!F1.j.a(zVar.f1718c, ((I0.z) interfaceC0119f0.getValue()).f1718c)) {
                    interfaceC0119f0.setValue(zVar);
                }
                return mVar2;
            default:
                ((p066y.T) obj2).f7569u.k(new I0.l(((I0.m) obj).f1702e));
                return Boolean.TRUE;
        }
    }
}
