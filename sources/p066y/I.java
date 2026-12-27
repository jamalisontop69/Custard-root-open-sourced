package p066y;

import C0.D;
import C0.K;
import E1.f;
import F1.k;
import H0.e;
import J.C0132m;
import J.W0;
import J.Z;
import J.r;
import K1.j;
import O0.b;
import V.l;
import V.o;
import androidx.compose.foundation.layout.d;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public final class I extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f7528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f7529k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(int i2, int i3, K k2) {
        super(3);
        this.f7527i = i2;
        this.f7528j = i3;
        this.f7529k = k2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(408240218);
        int i2 = this.f7527i;
        int i3 = this.f7528j;
        O.s(i2, i3);
        l lVar = l.f3043b;
        if (i2 == 1 && i3 == Integer.MAX_VALUE) {
            rVar.r(false);
            return lVar;
        }
        b bVar = (b) rVar.l(AbstractC0596i0.f7264f);
        e eVar = (e) rVar.l(AbstractC0596i0.f7267i);
        O0.k kVar = (O0.k) rVar.l(AbstractC0596i0.f7270l);
        K k2 = this.f7529k;
        boolean zG = rVar.g(k2) | rVar.g(kVar);
        Object objK = rVar.K();
        Z z2 = C0132m.a;
        if (zG || objK == z2) {
            objK = j.Q(k2, kVar);
            rVar.e0(objK);
        }
        K k3 = (K) objK;
        boolean zG2 = rVar.g(eVar) | rVar.g(k3);
        Object objK2 = rVar.K();
        if (zG2 || objK2 == z2) {
            D d2 = k3.a;
            H0.r rVar2 = d2.f492f;
            H0.l lVar2 = d2.f489c;
            if (lVar2 == null) {
                lVar2 = H0.l.f1434j;
            }
            H0.j jVar = d2.f490d;
            int i4 = jVar != null ? jVar.a : 0;
            H0.k kVar2 = d2.f491e;
            objK2 = ((H0.f) eVar).b(rVar2, lVar2, i4, kVar2 != null ? kVar2.a : 1);
            rVar.e0(objK2);
        }
        W0 w2 = (W0) objK2;
        boolean zG3 = rVar.g(w2.getValue()) | rVar.g(bVar) | rVar.g(eVar) | rVar.g(k2) | rVar.g(kVar);
        Object objK3 = rVar.K();
        if (zG3 || objK3 == z2) {
            objK3 = Integer.valueOf((int) (e0.a(k3, bVar, eVar, e0.a, 1) & 4294967295L));
            rVar.e0(objK3);
        }
        int iIntValue = ((Number) objK3).intValue();
        boolean zG4 = rVar.g(k2) | rVar.g(bVar) | rVar.g(eVar) | rVar.g(kVar) | rVar.g(w2.getValue());
        Object objK4 = rVar.K();
        if (zG4 || objK4 == z2) {
            StringBuilder sb = new StringBuilder();
            String str = e0.a;
            sb.append(str);
            sb.append('\n');
            sb.append(str);
            objK4 = Integer.valueOf((int) (e0.a(k3, bVar, eVar, sb.toString(), 2) & 4294967295L));
            rVar.e0(objK4);
        }
        int iIntValue2 = ((Number) objK4).intValue() - iIntValue;
        Integer numValueOf = i2 == 1 ? null : Integer.valueOf(((i2 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i3 != Integer.MAX_VALUE ? Integer.valueOf(((i3 - 1) * iIntValue2) + iIntValue) : null;
        o oVarC = d.c(lVar, numValueOf != null ? bVar.W(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? bVar.W(numValueOf2.intValue()) : Float.NaN);
        rVar.r(false);
        return oVarC;
    }
}
