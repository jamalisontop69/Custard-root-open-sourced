package Y1;

import G.AbstractC0090p;
import G.AbstractC0098y;
import G.C0089o;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import M1.InterfaceC0190y;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import java.util.Iterator;
import java.util.List;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class T0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f3483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f3484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3487m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3488n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3489o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3490q;

    public /* synthetic */ T0(int i2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, InterfaceC0119f0 interfaceC0119f6, InterfaceC0190y interfaceC0190y, Context context) {
        this.f3482h = i2;
        this.f3483i = interfaceC0190y;
        this.f3484j = context;
        this.f3485k = interfaceC0119f0;
        this.f3486l = interfaceC0119f1;
        this.f3487m = interfaceC0119f2;
        this.f3488n = interfaceC0119f3;
        this.f3489o = interfaceC0119f4;
        this.p = interfaceC0119f5;
        this.f3490q = interfaceC0119f6;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i2;
        Context context = this.f3484j;
        InterfaceC0190y interfaceC0190y = this.f3483i;
        InterfaceC0119f0 interfaceC0119f0 = this.f3485k;
        J.Z z2 = C0132m.a;
        p050s1.m mVar = p050s1.m.a;
        switch (this.f3482h) {
            case 0:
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
                    if (Float.compare(bVar.b(), 470) >= 0) {
                        i2 = 5;
                    } else {
                        i2 = Float.compare(bVar.b(), (float) 280) >= 0 ? 3 : 2;
                    }
                    float f2 = 8;
                    C0484g c0484gG = AbstractC0488k.g(f2);
                    V.l lVar = V.l.f3043b;
                    C0499w c0499wA = AbstractC0497u.a(c0484gG, V.b.f3031s, rVar, 6);
                    int i3 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, lVar);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    boolean z3 = rVar.a instanceof InterfaceC0116e;
                    if (!z3) {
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
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar, i3, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    rVar.U(-391289831);
                    Iterator it = p053t1.l.h0(AbstractC0225a1.a, i2).iterator();
                    while (it.hasNext()) {
                        List list = (List) it.next();
                        FillElement fillElement = androidx.compose.foundation.layout.d.a;
                        p045r.O oA = p045r.N.a(AbstractC0488k.g(f2), V.b.f3029q, rVar, 6);
                        int i4 = rVar.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
                        V.o oVarD2 = V.a.d(rVar, fillElement);
                        InterfaceC0538j.f6850e.getClass();
                        C0542n c0542n2 = C0537i.f6845b;
                        if (!z3) {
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
                        if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                            B.j.m(i4, rVar, i4, c0536h2);
                        }
                        C0114d.T(C0537i.f6846c, rVar, oVarD2);
                        rVar.U(-1042475487);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            N0 n2 = (N0) it2.next();
                            InterfaceC0119f0 interfaceC0119f1 = this.f3485k;
                            boolean z4 = ((String) interfaceC0119f1.getValue()) == null;
                            V.o oVarA = p045r.P.a(1.0f);
                            rVar.U(1584929327);
                            InterfaceC0190y interfaceC0190y2 = this.f3483i;
                            boolean zI = rVar.i(interfaceC0190y2);
                            Context context2 = this.f3484j;
                            boolean zI2 = zI | rVar.i(context2) | rVar.g(n2);
                            Object objK = rVar.K();
                            if (zI2 || objK == z2) {
                                objK = new C0234f(n2, interfaceC0190y2, interfaceC0119f1, this.f3486l, this.f3487m, context2, this.f3488n, this.f3489o, this.p, this.f3490q);
                                rVar.e0(objK);
                            }
                            rVar.r(false);
                            AbstractC0225a1.b(n2, z4, oVarA, (E1.a) objK, rVar, 0);
                            it = it;
                            it2 = it2;
                            f2 = f2;
                            z3 = z3;
                        }
                        rVar.r(false);
                        rVar.r(true);
                        it = it;
                        f2 = f2;
                        z3 = z3;
                    }
                    rVar.r(false);
                    rVar.r(true);
                }
                return mVar;
            case 1:
                V.o oVar = (V.o) obj;
                J.r rVar2 = (J.r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                F1.j.e(oVar, "m");
                if ((6 & iIntValue2) == 0) {
                    iIntValue2 |= rVar2.g(oVar) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18 && rVar2.A()) {
                    rVar2.P();
                } else {
                    List list2 = AbstractC0225a1.a;
                    boolean z5 = ((String) interfaceC0119f0.getValue()) == null;
                    p063x.d dVar = p063x.e.a;
                    float f3 = 14;
                    float f4 = 8;
                    p045r.J j2 = new p045r.J(f3, f4, f3, f4);
                    rVar2.U(-391241099);
                    boolean zI3 = rVar2.i(context) | rVar2.i(interfaceC0190y);
                    Object objK2 = rVar2.K();
                    if (zI3 || objK2 == z2) {
                        objK2 = new U0(0, this.f3485k, this.f3486l, this.f3487m, this.f3488n, this.f3489o, this.p, this.f3490q, this.f3483i, this.f3484j);
                        rVar2.e0(objK2);
                    }
                    rVar2.r(false);
                    G.p0.e((E1.a) objK2, oVar, z5, dVar, null, null, null, j2, null, N.f3430c, rVar2, ((iIntValue2 << 3) & 112) | 817889280, 368);
                }
                return mVar;
            case 2:
                V.o oVar2 = (V.o) obj;
                J.r rVar3 = (J.r) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                F1.j.e(oVar2, "m");
                if ((6 & iIntValue3) == 0) {
                    iIntValue3 |= rVar3.g(oVar2) ? 4 : 2;
                }
                if ((iIntValue3 & 19) == 18 && rVar3.A()) {
                    rVar3.P();
                } else {
                    List list3 = AbstractC0225a1.a;
                    boolean z6 = ((String) interfaceC0119f0.getValue()) == null;
                    p063x.d dVar2 = p063x.e.a;
                    float f5 = 14;
                    float f6 = 8;
                    p045r.J j3 = new p045r.J(f5, f6, f5, f6);
                    p045r.J j4 = AbstractC0090p.a;
                    C0089o c0089oA = AbstractC0090p.a(((C0316s) e1.f3595c.getValue()).a, ((C0096w) rVar3.l(AbstractC0098y.a)).f1278b, 0L, 0L, rVar3, 12);
                    rVar3.U(-391201896);
                    boolean zI4 = rVar3.i(context) | rVar3.i(interfaceC0190y);
                    Object objK3 = rVar3.K();
                    if (zI4 || objK3 == z2) {
                        objK3 = new U0(1, this.f3485k, this.f3486l, this.f3487m, this.f3488n, this.f3489o, this.p, this.f3490q, this.f3483i, this.f3484j);
                        rVar3.e0(objK3);
                    }
                    rVar3.r(false);
                    G.p0.b((E1.a) objK3, oVar2, z6, dVar2, c0089oA, null, null, j3, null, N.f3431d, rVar3, ((iIntValue3 << 3) & 112) | 817889280, 352);
                }
                return mVar;
            case 3:
                V.o oVar3 = (V.o) obj;
                J.r rVar4 = (J.r) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                F1.j.e(oVar3, "m");
                if ((6 & iIntValue4) == 0) {
                    iIntValue4 |= rVar4.g(oVar3) ? 4 : 2;
                }
                if ((iIntValue4 & 19) == 18 && rVar4.A()) {
                    rVar4.P();
                    return mVar;
                }
                List list4 = AbstractC0225a1.a;
                boolean z7 = ((String) interfaceC0119f0.getValue()) == null;
                p063x.d dVar3 = p063x.e.a;
                float f7 = 14;
                float f8 = 8;
                p045r.J j5 = new p045r.J(f7, f8, f7, f8);
                rVar4.U(-391168043);
                boolean zI5 = rVar4.i(interfaceC0190y) | rVar4.i(context);
                Object objK4 = rVar4.K();
                if (zI5 || objK4 == z2) {
                    objK4 = new U0(this.f3486l, this.f3487m, this.f3488n, this.f3485k, this.f3489o, this.p, this.f3490q, this.f3483i, this.f3484j);
                    rVar4.e0(objK4);
                }
                rVar4.r(false);
                G.p0.e((E1.a) objK4, oVar3, z7, dVar3, null, null, null, j5, null, R.f.b(-784923196, new C0248m(this.f3486l, 2), rVar4), rVar4, ((iIntValue4 << 3) & 112) | 817889280, 368);
                return mVar;
            default:
                androidx.compose.foundation.layout.b bVar2 = (androidx.compose.foundation.layout.b) obj;
                J.r rVar5 = (J.r) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                F1.j.e(bVar2, "$this$BoxWithConstraints");
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= rVar5.g(bVar2) ? 4 : 2;
                }
                if ((iIntValue5 & 19) == 18 && rVar5.A()) {
                    rVar5.P();
                } else {
                    boolean z8 = Float.compare(bVar2.b(), (float) 520) < 0;
                    R.a aVarB = R.f.b(149206301, new T0(1, this.f3485k, this.f3486l, this.f3487m, this.f3488n, this.f3489o, this.p, this.f3490q, this.f3483i, this.f3484j), rVar5);
                    R.a aVarB2 = R.f.b(-384280822, new T0(2, this.f3485k, this.f3486l, this.f3487m, this.f3488n, this.f3489o, this.p, this.f3490q, this.f3483i, this.f3484j), rVar5);
                    R.a aVarB3 = R.f.b(-1924413998, new T0(3, this.f3485k, this.f3487m, this.f3488n, this.f3486l, this.f3489o, this.p, this.f3490q, this.f3483i, this.f3484j), rVar5);
                    if (z8) {
                        rVar5.U(1516510475);
                        FillElement fillElement2 = androidx.compose.foundation.layout.d.a;
                        C0499w c0499wA2 = AbstractC0497u.a(AbstractC0488k.g(8), V.b.f3031s, rVar5, 6);
                        int i5 = rVar5.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N3 = rVar5.n();
                        V.o oVarD3 = V.a.d(rVar5, fillElement2);
                        InterfaceC0538j.f6850e.getClass();
                        C0542n c0542n3 = C0537i.f6845b;
                        if (!(rVar5.a instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar5.Y();
                        if (rVar5.f1963O) {
                            rVar5.m(c0542n3);
                        } else {
                            rVar5.h0();
                        }
                        C0114d.T(C0537i.f6848e, rVar5, c0499wA2);
                        C0114d.T(C0537i.f6847d, rVar5, interfaceC0142r0N3);
                        C0536h c0536h3 = C0537i.f6849f;
                        if (rVar5.f1963O || !F1.j.a(rVar5.K(), Integer.valueOf(i5))) {
                            B.j.m(i5, rVar5, i5, c0536h3);
                        }
                        C0114d.T(C0537i.f6846c, rVar5, oVarD3);
                        aVarB.g(fillElement2, rVar5, 54);
                        aVarB2.g(fillElement2, rVar5, 54);
                        aVarB3.g(fillElement2, rVar5, 54);
                        rVar5.r(true);
                        rVar5.r(false);
                    } else {
                        rVar5.U(1516909848);
                        FillElement fillElement3 = androidx.compose.foundation.layout.d.a;
                        p045r.O oA2 = p045r.N.a(AbstractC0488k.g(8), V.b.f3029q, rVar5, 6);
                        int i6 = rVar5.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N4 = rVar5.n();
                        V.o oVarD4 = V.a.d(rVar5, fillElement3);
                        InterfaceC0538j.f6850e.getClass();
                        C0542n c0542n4 = C0537i.f6845b;
                        if (!(rVar5.a instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar5.Y();
                        if (rVar5.f1963O) {
                            rVar5.m(c0542n4);
                        } else {
                            rVar5.h0();
                        }
                        C0114d.T(C0537i.f6848e, rVar5, oA2);
                        C0114d.T(C0537i.f6847d, rVar5, interfaceC0142r0N4);
                        C0536h c0536h4 = C0537i.f6849f;
                        if (rVar5.f1963O || !F1.j.a(rVar5.K(), Integer.valueOf(i6))) {
                            B.j.m(i6, rVar5, i6, c0536h4);
                        }
                        C0114d.T(C0537i.f6846c, rVar5, oVarD4);
                        aVarB.g(p045r.P.a(1.0f), rVar5, 48);
                        aVarB2.g(p045r.P.a(1.0f), rVar5, 48);
                        aVarB3.g(p045r.P.a(1.0f), rVar5, 48);
                        rVar5.r(true);
                        rVar5.r(false);
                    }
                }
                return mVar;
        }
    }
}
