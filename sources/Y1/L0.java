package Y1;

import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import androidx.compose.foundation.BorderModifierNodeElement;
import java.util.List;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class L0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V1.H f3416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.c f3417i;

    public L0(V1.H h2, E1.c cVar) {
        this.f3416h = h2;
        this.f3417i = cVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        androidx.compose.foundation.layout.b bVar = (androidx.compose.foundation.layout.b) obj;
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e(bVar, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar.g(bVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            int i2 = 3;
            int i3 = Float.compare(bVar.b(), (float) 280) >= 0 ? 3 : 2;
            float f2 = 8;
            C0484g c0484gG = AbstractC0488k.g(f2);
            V.l lVar = V.l.f3043b;
            int i4 = 6;
            C0499w c0499wA = AbstractC0497u.a(c0484gG, V.b.f3031s, rVar, 6);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, lVar);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            boolean z2 = rVar.a instanceof InterfaceC0116e;
            if (!z2) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, c0499wA);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            rVar.U(-716605395);
            for (List<f1> list : p053t1.l.h0(e1.a, i3)) {
                C0484g c0484gG2 = AbstractC0488k.g(f2);
                V.f fVar = V.b.f3029q;
                p045r.O oA = p045r.N.a(c0484gG2, fVar, rVar, i4);
                int i6 = rVar.f1964P;
                InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
                V.o oVarD2 = V.a.d(rVar, lVar);
                InterfaceC0538j.f6850e.getClass();
                C0542n c0542n2 = C0537i.f6845b;
                if (!z2) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n2);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, oA);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N2);
                C0536h c0536h2 = C0537i.f6849f;
                if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i6))) {
                    B.j.m(i6, rVar, i6, c0536h2);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD2);
                rVar.U(-2087255704);
                for (f1 f1Var : list) {
                    String str = f1Var.a;
                    V1.H h2 = this.f3416h;
                    boolean zA = F1.j.a(str, h2.f3081g);
                    V.e eVar = V.b.f3032t;
                    C0484g c0484gG3 = AbstractC0488k.g(i4);
                    float f3 = 14;
                    V.o oVarR = S1.a.r(p045r.P.a(1.0f), p063x.e.a(f3));
                    A0.f fVar2 = new A0.f(i2);
                    rVar.U(-1975571485);
                    E1.c cVar = this.f3417i;
                    boolean zG = rVar.g(cVar) | rVar.g(h2) | rVar.g(f1Var);
                    Object objK = rVar.K();
                    if (zG || objK == C0132m.a) {
                        objK = new C0238h(cVar, h2, f1Var, 1);
                        rVar.e0(objK);
                    }
                    rVar.r(false);
                    V.o oVarB = p057v.k.b(oVarR, zA, fVar2, (E1.a) objK);
                    rVar.U(-2087232978);
                    long j2 = f1Var.f3626h;
                    long jB = zA ? C0316s.b(0.12f, j2) : ((C0096w) rVar.l(AbstractC0098y.a)).f1271I;
                    rVar.r(false);
                    V.o oVarA = androidx.compose.foundation.a.a(oVarB, jB, p063x.e.a(f3));
                    float f4 = 1;
                    rVar.U(-2087221820);
                    long jB2 = zA ? j2 : C0316s.b(0.5f, ((C0096w) rVar.l(AbstractC0098y.a)).f1266B);
                    rVar.r(false);
                    V.o oVarI = androidx.compose.foundation.layout.c.i(oVarA.g(new BorderModifierNodeElement(f4, new p006c0.P(jB2), p063x.e.a(f3))), 0.0f, 12, 1);
                    C0499w c0499wA2 = AbstractC0497u.a(c0484gG3, eVar, rVar, 54);
                    int i7 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N3 = rVar.n();
                    V.o oVarD3 = V.a.d(rVar, oVarI);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n3 = C0537i.f6845b;
                    if (!z2) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n3);
                    } else {
                        rVar.h0();
                    }
                    C0536h c0536h3 = C0537i.f6848e;
                    C0114d.T(c0536h3, rVar, c0499wA2);
                    C0536h c0536h4 = C0537i.f6847d;
                    C0114d.T(c0536h4, rVar, interfaceC0142r0N3);
                    C0536h c0536h5 = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i7))) {
                        B.j.m(i7, rVar, i7, c0536h5);
                    }
                    C0536h c0536h6 = C0537i.f6846c;
                    C0114d.T(c0536h6, rVar, oVarD3);
                    p045r.O oA2 = p045r.N.a(AbstractC0488k.g(4), fVar, rVar, 6);
                    int i8 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N4 = rVar.n();
                    V.f fVar3 = fVar;
                    V.o oVarD4 = V.a.d(rVar, lVar);
                    if (!z2) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    boolean z3 = z2;
                    if (rVar.f1963O) {
                        rVar.m(c0542n3);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h3, rVar, oA2);
                    C0114d.T(c0536h4, rVar, interfaceC0142r0N4);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i8))) {
                        B.j.m(i8, rVar, i8, c0536h5);
                    }
                    C0114d.T(c0536h6, rVar, oVarD4);
                    V.o oVarG = androidx.compose.foundation.layout.d.g(lVar, f3);
                    float f5 = 50;
                    p063x.c cVar2 = new p063x.c(f5);
                    V.o oVarR2 = S1.a.r(oVarG, new p063x.d(cVar2, cVar2, cVar2, cVar2));
                    H0.a aVar = p006c0.I.a;
                    AbstractC0492o.a(androidx.compose.foundation.a.a(oVarR2, j2, aVar), rVar, 0);
                    V.o oVarG2 = androidx.compose.foundation.layout.d.g(lVar, f3);
                    p063x.c cVar3 = new p063x.c(f5);
                    AbstractC0492o.a(androidx.compose.foundation.a.a(S1.a.r(oVarG2, new p063x.d(cVar3, cVar3, cVar3, cVar3)), f1Var.f3624f, aVar), rVar, 0);
                    V.o oVarG3 = androidx.compose.foundation.layout.d.g(lVar, f3);
                    p063x.c cVar4 = new p063x.c(f5);
                    AbstractC0492o.a(androidx.compose.foundation.a.a(S1.a.r(oVarG3, new p063x.d(cVar4, cVar4, cVar4, cVar4)), f1Var.f3621c, aVar), rVar, 0);
                    rVar.r(true);
                    String str2 = f1Var.f3620b;
                    if (zA) {
                        str2 = "✓ " + str2;
                    }
                    String str3 = str2;
                    C0.K k2 = ((G.M0) rVar.l(G.N0.a)).f943o;
                    rVar.U(1058055889);
                    long j3 = zA ? j2 : ((C0096w) rVar.l(AbstractC0098y.a)).f1294s;
                    rVar.r(false);
                    J.r rVar2 = rVar;
                    G.G0.b(str3, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar2, 0, 0, 65530);
                    rVar2.r(true);
                    rVar = rVar2;
                    f2 = f2;
                    fVar = fVar3;
                    z2 = z3;
                    i4 = 6;
                    lVar = lVar;
                    i2 = 3;
                    this = this;
                }
                J.r rVar3 = rVar;
                rVar3.r(false);
                rVar3.r(true);
                rVar = rVar3;
                f2 = f2;
                z2 = z2;
                i4 = i4;
                lVar = lVar;
                i2 = i2;
            }
            J.r rVar4 = rVar;
            rVar4.r(false);
            rVar4.r(true);
        }
        return p050s1.m.a;
    }
}
