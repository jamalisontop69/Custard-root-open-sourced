package G;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import J.W0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import konata.app.R;
import p039o.C0454m0;
import p039o.C0464s;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p046r0.C0523v;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p053t1.C0554a;
import p054u.C0575v;
import p054u.C0576w;
import p054u.InterfaceC0578y;

/* JADX INFO: renamed from: G.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0081k extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1162k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0081k(Object obj, int i2, Object obj2) {
        super(2);
        this.f1160i = i2;
        this.f1161j = obj;
        this.f1162k = obj2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1160i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    rVar.l(AndroidCompositionLocals_androidKt.a);
                    String string = ((Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b)).getResources().getString(R.string.m3c_dialog);
                    V.o oVarI = androidx.compose.foundation.layout.d.i((V.o) this.f1161j, AbstractC0085m.a, Float.NaN, AbstractC0085m.f1177b, Float.NaN);
                    V.l lVar = V.l.f3043b;
                    boolean zG = rVar.g(string);
                    Object objK = rVar.K();
                    if (zG || objK == C0132m.a) {
                        objK = new A0.k(string, 1);
                        rVar.e0(objK);
                    }
                    V.o oVarG = oVarI.g(A0.j.a(lVar, false, (E1.c) objK));
                    p046r0.H hE = AbstractC0492o.e(V.b.f3021h, true);
                    int i2 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, oVarG);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    if (!(rVar.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar, hE);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                        B.j.m(i2, rVar, i2, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    ((E1.e) this.f1162k).i(rVar, 0);
                    rVar.r(true);
                }
                return p050s1.m.a;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    V.o oVarF = androidx.compose.foundation.layout.c.f(androidx.compose.foundation.layout.d.a(V.l.f3043b, AbstractC0090p.f1217c, AbstractC0090p.f1218d), (p045r.J) this.f1161j);
                    p045r.O oA = p045r.N.a(AbstractC0488k.f6211d, V.b.f3030r, rVar2, 54);
                    int i3 = rVar2.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N2 = rVar2.n();
                    V.o oVarD2 = V.a.d(rVar2, oVarF);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n2 = C0537i.f6845b;
                    if (!(rVar2.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n2);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar2, oA);
                    C0114d.T(C0537i.f6847d, rVar2, interfaceC0142r0N2);
                    C0536h c0536h2 = C0537i.f6849f;
                    if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar2, i3, c0536h2);
                    }
                    C0114d.T(C0537i.f6846c, rVar2, oVarD2);
                    ((E1.f) this.f1162k).g(p045r.P.a, rVar2, 6);
                    rVar2.r(true);
                }
                return p050s1.m.a;
            case 2:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    G0.a(((M0) this.f1161j).f938j, (R.a) ((E1.e) this.f1162k), rVar3, 0);
                }
                return p050s1.m.a;
            case 3:
                J.r rVar4 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar4.A()) {
                    rVar4.P();
                } else {
                    V.o oVarA = A0.j.a(V.l.f3043b, false, S0.d.f2770m);
                    S0.z zVar = (S0.z) this.f1161j;
                    boolean zI = rVar4.i(zVar);
                    Object objK2 = rVar4.K();
                    if (zI || objK2 == C0132m.a) {
                        objK2 = new S0.l(zVar, 1);
                        rVar4.e0(objK2);
                    }
                    V.o oVarE = androidx.compose.ui.layout.a.e(oVarA, (E1.c) objK2);
                    float f2 = zVar.getCanCalculatePosition() ? 1.0f : 0.0f;
                    if (f2 != 1.0f) {
                        oVarE = androidx.compose.ui.graphics.a.b(oVarE, f2, 0.0f, null, true, 126971);
                    }
                    R.a aVarB = R.f.b(606497925, new S0.e((InterfaceC0119f0) ((W0) this.f1162k), 2), rVar4);
                    S0.g gVar = S0.g.f2781c;
                    int i4 = rVar4.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N3 = rVar4.n();
                    V.o oVarD3 = V.a.d(rVar4, oVarE);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n3 = C0537i.f6845b;
                    if (!(rVar4.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar4.Y();
                    if (rVar4.f1963O) {
                        rVar4.m(c0542n3);
                    } else {
                        rVar4.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar4, gVar);
                    C0114d.T(C0537i.f6847d, rVar4, interfaceC0142r0N3);
                    C0536h c0536h3 = C0537i.f6849f;
                    if (rVar4.f1963O || !F1.j.a(rVar4.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar4, i4, c0536h3);
                    }
                    C0114d.T(C0537i.f6846c, rVar4, oVarD3);
                    aVarB.i(rVar4, 6);
                    rVar4.r(true);
                }
                return p050s1.m.a;
            case 4:
                long j2 = ((p003b0.c) obj2).a;
                S1.a.n((p040o0.b) this.f1161j, (p037n0.s) obj);
                O1.g gVar2 = ((C0454m0) this.f1162k).f6013A;
                if (gVar2 != null) {
                    gVar2.y(new C0464s(j2));
                }
                return p050s1.m.a;
            case 5:
                J.r rVar5 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar5.A()) {
                    rVar5.P();
                } else {
                    ((E1.f) this.f1161j).g((androidx.compose.foundation.layout.b) this.f1162k, rVar5, 0);
                }
                return p050s1.m.a;
            case 6:
                p046r0.Z z2 = (p046r0.Z) obj;
                long j3 = ((O0.a) obj2).a;
                return ((p046r0.H) this.f1161j).d(z2, z2.h0(p050s1.m.a, new R.a(-1945019079, new C0081k((R.a) ((E1.f) this.f1162k), 5, new androidx.compose.foundation.layout.b(j3, z2)), true)), j3);
            case 7:
                J.r rVar6 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar6.A()) {
                    rVar6.P();
                } else {
                    Boolean bool = (Boolean) ((C0523v) this.f1161j).f6320f.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    rVar6.X(bool);
                    boolean zH = rVar6.h(zBooleanValue);
                    rVar6.U(-869707859);
                    if (zBooleanValue) {
                        ((E1.e) this.f1162k).i(rVar6, 0);
                    } else {
                        rVar6.o(zH);
                    }
                    rVar6.r(false);
                    rVar6.u();
                }
                return p050s1.m.a;
            case 8:
                J.r rVar7 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar7.A()) {
                    rVar7.P();
                } else {
                    C0576w c0576w = (C0576w) this.f1161j;
                    InterfaceC0578y interfaceC0578y = (InterfaceC0578y) c0576w.f7041b.b();
                    C0575v c0575v = (C0575v) this.f1162k;
                    int iC = c0575v.f7038c;
                    int iA = interfaceC0578y.a();
                    Object obj3 = c0575v.a;
                    if ((iC >= iA || !interfaceC0578y.b(iC).equals(obj3)) && (iC = interfaceC0578y.c(obj3)) != -1) {
                        c0575v.f7038c = iC;
                    }
                    int i5 = iC;
                    boolean z3 = i5 != -1;
                    rVar7.X(Boolean.valueOf(z3));
                    boolean zH2 = rVar7.h(z3);
                    rVar7.U(-869707859);
                    if (z3) {
                        rVar7.U(-2120139493);
                        S0.h.j(interfaceC0578y, c0576w.a, i5, c0575v.a, rVar7, 0);
                        rVar7.r(false);
                    } else {
                        rVar7.o(zH2);
                    }
                    rVar7.r(false);
                    rVar7.u();
                    boolean zI2 = rVar7.i(c0575v);
                    Object objK3 = rVar7.K();
                    if (zI2 || objK3 == C0132m.a) {
                        objK3 = new C0554a(c0575v, 2);
                        rVar7.e0(objK3);
                    }
                    C0114d.c(obj3, (E1.c) objK3, rVar7);
                }
                return p050s1.m.a;
            case 9:
                return (p046r0.I) ((E1.e) this.f1162k).i(new p054u.B((C0576w) this.f1161j, (p046r0.Z) obj), new O0.a(((O0.a) obj2).a));
            default:
                J.r rVar8 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar8.A()) {
                    rVar8.P();
                } else {
                    rVar8.U(-796080049);
                    S.h hVar = (S.h) p031l0.c.O(new Object[0], S.h.f2747d, S.i.f2750j, rVar8, 3072, 4);
                    hVar.f2749c = (S.k) rVar8.l(S.m.a);
                    rVar8.r(false);
                    p054u.T t2 = (p054u.T) this.f1161j;
                    t2.f6968b.setValue(hVar);
                    ((E1.f) this.f1162k).g(t2, rVar8, 0);
                }
                return p050s1.m.a;
        }
    }
}
