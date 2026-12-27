package p066y;

import C0.G;
import C0.o;
import C0.q;
import E1.c;
import I0.t;
import I0.z;
import K1.j;
import O0.a;
import O0.b;
import O0.e;
import O0.k;
import T.g;
import T.r;
import java.util.LinkedHashMap;
import java.util.List;
import p046r0.AbstractC0505c;
import p046r0.H;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p050s1.f;
import p053t1.w;
import p053t1.x;

/* JADX INFO: renamed from: y.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0643n implements H {
    public final /* synthetic */ T a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f7720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f7721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f7722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f7723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7724f;

    public C0643n(T t2, c cVar, z zVar, t tVar, b bVar, int i2) {
        this.a = t2;
        this.f7720b = cVar;
        this.f7721c = zVar;
        this.f7722d = tVar;
        this.f7723e = bVar;
        this.f7724f = i2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028b  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x014a  */
    /* JADX WARN: Code duplicated, block: B:72:0x015c  */
    /* JADX WARN: Code duplicated, block: B:74:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x016c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0172  */
    /* JADX WARN: Code duplicated, block: B:78:0x0174  */
    /* JADX WARN: Code duplicated, block: B:82:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0285  */
    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        r0 r0Var;
        int iJ;
        int iH;
        int i2;
        q qVar;
        int iMin;
        int iMin2;
        int i3;
        C0.H h2;
        q qVar2;
        C0643n c0643n;
        T t2;
        T t3 = this.a;
        g gVarC = r.c();
        c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = r.d(gVarC);
        try {
            r0 r0VarD = t3.d();
            r.f(gVarC, gVarD, cVarF);
            C0.H h3 = r0VarD != null ? r0VarD.a : null;
            a0 a0Var = t3.a;
            k layoutDirection = j2.getLayoutDirection();
            int i4 = a0Var.f7618f;
            boolean z2 = a0Var.f7617e;
            int i5 = a0Var.f7615c;
            if (h3 != null) {
                o oVar = h3.f515b;
                if (oVar.a.b()) {
                    r0Var = r0VarD;
                    a0Var.a(layoutDirection);
                    iJ = a.j(j3);
                    iH = ((!z2 || p031l0.c.t(i4, 2)) && a.d(j3)) ? a.h(j3) : Integer.MAX_VALUE;
                    if (z2 && p031l0.c.t(i4, 2)) {
                        i2 = 1;
                    } else {
                        i2 = i5;
                    }
                    if (iJ != iH) {
                        qVar2 = a0Var.f7622j;
                        if (qVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = j.t(O.k(qVar2.c()), iJ, iH);
                    }
                    qVar = a0Var.f7622j;
                    if (qVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    int iG = a.g(j3);
                    iMin = Math.min(0, 262142);
                    if (iH == Integer.MAX_VALUE) {
                        iMin2 = Integer.MAX_VALUE;
                    } else {
                        iMin2 = Math.min(iH, 262142);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        i3 = iMin;
                    } else {
                        i3 = iMin2;
                    }
                    int iH2 = p031l0.c.h(i3);
                    o oVar2 = new o(qVar, p031l0.c.a(iMin, iMin2, Math.min(iH2, 0), iG != Integer.MAX_VALUE ? Math.min(iH2, iG) : Integer.MAX_VALUE), i2, p031l0.c.t(i4, 2));
                    h2 = new C0.H(new G(a0Var.a, a0Var.f7614b, a0Var.f7621i, a0Var.f7615c, a0Var.f7617e, a0Var.f7618f, a0Var.f7619g, layoutDirection, a0Var.f7620h, j3), oVar2, p031l0.c.k(j3, j.d(O.k(oVar2.f564d), O.k(oVar2.f565e))));
                } else {
                    G g2 = h3.a;
                    if (F1.j.a(g2.a, a0Var.a) && g2.f506b.c(a0Var.f7614b) && F1.j.a(g2.f507c, a0Var.f7621i) && g2.f508d == i5 && g2.f509e == z2 && p031l0.c.t(g2.f510f, i4) && F1.j.a(g2.f511g, a0Var.f7619g) && g2.f512h == layoutDirection && F1.j.a(g2.f513i, a0Var.f7620h)) {
                        int iJ2 = a.j(j3);
                        long j4 = g2.f514j;
                        if (iJ2 == a.j(j4) && (!(z2 || p031l0.c.t(i4, 2)) || (a.h(j3) == a.h(j4) && a.g(j3) == a.g(j4)))) {
                            t3 = t3;
                            h3 = h3;
                            r0Var = r0VarD;
                            h2 = new C0.H(new G(g2.a, a0Var.f7614b, g2.f507c, g2.f508d, g2.f509e, g2.f510f, g2.f511g, g2.f512h, g2.f513i, j3), oVar, p031l0.c.k(j3, j.d(O.k(oVar.f564d), O.k(oVar.f565e))));
                        } else {
                            r0Var = r0VarD;
                        }
                    } else {
                        r0Var = r0VarD;
                    }
                    a0Var.a(layoutDirection);
                    iJ = a.j(j3);
                    if (z2) {
                    }
                    if (z2) {
                        i2 = i5;
                    } else {
                        i2 = i5;
                    }
                    if (iJ != iH) {
                        qVar2 = a0Var.f7622j;
                        if (qVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = j.t(O.k(qVar2.c()), iJ, iH);
                    }
                    qVar = a0Var.f7622j;
                    if (qVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    int iG2 = a.g(j3);
                    iMin = Math.min(0, 262142);
                    if (iH == Integer.MAX_VALUE) {
                        iMin2 = Integer.MAX_VALUE;
                    } else {
                        iMin2 = Math.min(iH, 262142);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        i3 = iMin;
                    } else {
                        i3 = iMin2;
                    }
                    int iH3 = p031l0.c.h(i3);
                    o oVar3 = new o(qVar, p031l0.c.a(iMin, iMin2, Math.min(iH3, 0), iG2 != Integer.MAX_VALUE ? Math.min(iH3, iG2) : Integer.MAX_VALUE), i2, p031l0.c.t(i4, 2));
                    h2 = new C0.H(new G(a0Var.a, a0Var.f7614b, a0Var.f7621i, a0Var.f7615c, a0Var.f7617e, a0Var.f7618f, a0Var.f7619g, layoutDirection, a0Var.f7620h, j3), oVar3, p031l0.c.k(j3, j.d(O.k(oVar3.f564d), O.k(oVar3.f565e))));
                }
            } else {
                r0Var = r0VarD;
                a0Var.a(layoutDirection);
                iJ = a.j(j3);
                if (z2) {
                }
                if (z2) {
                    i2 = i5;
                } else {
                    i2 = i5;
                }
                if (iJ != iH) {
                    qVar2 = a0Var.f7622j;
                    if (qVar2 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iH = j.t(O.k(qVar2.c()), iJ, iH);
                }
                qVar = a0Var.f7622j;
                if (qVar == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                int iG3 = a.g(j3);
                iMin = Math.min(0, 262142);
                if (iH == Integer.MAX_VALUE) {
                    iMin2 = Integer.MAX_VALUE;
                } else {
                    iMin2 = Math.min(iH, 262142);
                }
                if (iMin2 == Integer.MAX_VALUE) {
                    i3 = iMin;
                } else {
                    i3 = iMin2;
                }
                int iH4 = p031l0.c.h(i3);
                o oVar4 = new o(qVar, p031l0.c.a(iMin, iMin2, Math.min(iH4, 0), iG3 != Integer.MAX_VALUE ? Math.min(iH4, iG3) : Integer.MAX_VALUE), i2, p031l0.c.t(i4, 2));
                h2 = new C0.H(new G(a0Var.a, a0Var.f7614b, a0Var.f7621i, a0Var.f7615c, a0Var.f7617e, a0Var.f7618f, a0Var.f7619g, layoutDirection, a0Var.f7620h, j3), oVar4, p031l0.c.k(j3, j.d(O.k(oVar4.f564d), O.k(oVar4.f565e))));
            }
            long j5 = h2.f516c;
            Integer numValueOf = Integer.valueOf((int) (j5 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j5 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (F1.j.a(h3, h2)) {
                c0643n = this;
                t2 = t3;
            } else {
                r0 r0Var2 = r0Var;
                r0 r0Var3 = new r0(h2, r0Var2 != null ? r0Var2.f7800c : null);
                t2 = t3;
                t2.f7558i.setValue(r0Var3);
                t2.p = false;
                c0643n = this;
                c0643n.f7720b.k(h2);
                O.q(t2, c0643n.f7721c, c0643n.f7722d);
            }
            t2.f7556g.setValue(new e(c0643n.f7723e.W(c0643n.f7724f == 1 ? O.k(h2.f515b.b(0)) : 0)));
            f[] fVarArr = {new f(AbstractC0505c.a, Integer.valueOf(Math.round(h2.f517d))), new f(AbstractC0505c.f6292b, Integer.valueOf(Math.round(h2.f518e)))};
            LinkedHashMap linkedHashMap = new LinkedHashMap(x.b0(2));
            w.c0(linkedHashMap, fVarArr);
            return j2.x(iIntValue, iIntValue2, linkedHashMap, C0634e.f7633k);
        } catch (Throwable th) {
            r.f(gVarC, gVarD, cVarF);
            throw th;
        }
    }

    @Override // p046r0.H
    public final int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
        T t2 = this.a;
        t2.a.a(interfaceC0517o.getLayoutDirection());
        q qVar = t2.a.f7622j;
        if (qVar != null) {
            return O.k(qVar.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
