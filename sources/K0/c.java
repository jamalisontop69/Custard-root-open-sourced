package K0;

import G.G0;
import H0.r;
import H0.t;
import I0.n;
import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import V.o;
import Y1.F;
import Y1.V;
import Y1.e1;
import android.graphics.Typeface;
import java.util.List;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.C0484g;
import p045r.N;
import p045r.O;
import p050s1.m;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends F1.k implements E1.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f2105j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, int i2) {
        super(4);
        this.f2104i = i2;
        this.f2105j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    @Override // E1.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        long j2;
        switch (this.f2104i) {
            case 0:
                int i3 = ((H0.j) obj3).a;
                d dVar = (d) this.f2105j;
                t tVarB = ((H0.f) dVar.f2109e).b((r) obj, (H0.l) obj2, i3, ((H0.k) obj4).a);
                if (tVarB instanceof t) {
                    Object obj5 = tVarB.f1447h;
                    F1.j.c(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj5;
                }
                n nVar = new n(tVarB, dVar.f2114j);
                dVar.f2114j = nVar;
                Object obj6 = nVar.f1705c;
                F1.j.c(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj6;
            case 1:
                p048s.c cVar = (p048s.c) obj;
                int iIntValue = ((Number) obj2).intValue();
                J.r rVar = (J.r) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = (rVar.g(cVar) ? 4 : 2) | iIntValue2;
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= rVar.e(iIntValue) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && rVar.A()) {
                    rVar.P();
                } else {
                    V v2 = (V) ((List) this.f2105j).get(iIntValue);
                    rVar.U(-540819104);
                    String str = v2.f3502b;
                    int iHashCode = str.hashCode();
                    if (iHashCode != 2524) {
                        if (iHashCode != 68933) {
                            if (iHashCode != 2142353) {
                                if (iHashCode == 2656902 && str.equals("WARN")) {
                                    j2 = F.f3359c;
                                } else {
                                    j2 = F.f3360d;
                                }
                            } else if (str.equals("EXEC")) {
                                j2 = ((C0316s) e1.f3605m.getValue()).a;
                            } else {
                                j2 = F.f3360d;
                            }
                        } else if (str.equals("ERR")) {
                            j2 = F.f3358b;
                        } else {
                            j2 = F.f3360d;
                        }
                    } else if (str.equals("OK")) {
                        j2 = F.a;
                    } else {
                        j2 = F.f3360d;
                    }
                    C0484g c0484gG = AbstractC0488k.g(6);
                    V.l lVar = V.l.f3043b;
                    O oA = N.a(c0484gG, V.b.f3029q, rVar, 6);
                    int i4 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    o oVarD = V.a.d(rVar, lVar);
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
                    C0114d.T(C0537i.f6848e, rVar, oA);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar, i4, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    H0.n nVar2 = r.f1442c;
                    G0.b(v2.a, null, e1.f(), p031l0.c.D(12), null, null, nVar2, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 3072, 0, 130994);
                    G0.b("[" + v2.f3502b + "]", null, j2, p031l0.c.D(12), null, H0.l.f1435k, nVar2, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 199680, 0, 130962);
                    G0.b(v2.f3503c, null, e1.e(), p031l0.c.D(12), null, null, nVar2, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 3072, 0, 130994);
                    rVar.r(true);
                    rVar.r(false);
                }
                return m.a;
            default:
                p051t.h hVar = (p051t.h) obj;
                ((Number) obj2).intValue();
                J.r rVar2 = (J.r) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= rVar2.g(hVar) ? 4 : 2;
                }
                if ((iIntValue3 & 131) == 130 && rVar2.A()) {
                    rVar2.P();
                } else {
                    ((E1.f) this.f2105j).g(hVar, rVar2, Integer.valueOf(iIntValue3 & 14));
                }
                return m.a;
        }
    }
}
