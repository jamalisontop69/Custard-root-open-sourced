package Y1;

import J.C0132m;
import J.InterfaceC0119f0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends F1.k implements E1.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3398i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f3399j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V.o f3400k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f3403n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(List list, SharedPreferences sharedPreferences, Context context, V.o oVar, InterfaceC0119f0 interfaceC0119f0) {
        super(4);
        this.f3399j = list;
        this.f3401l = sharedPreferences;
        this.f3402m = context;
        this.f3400k = oVar;
        this.f3403n = interfaceC0119f0;
    }

    @Override // E1.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        V.o oVarB;
        float fW;
        int i3;
        switch (this.f3398i) {
            case 0:
                p051t.h hVar = (p051t.h) obj;
                int iIntValue = ((Number) obj2).intValue();
                J.r rVar = (J.r) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = (rVar.g(hVar) ? 4 : 2) | iIntValue2;
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= rVar.e(iIntValue) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && rVar.A()) {
                    rVar.P();
                } else {
                    C0272y0 c0272y0 = (C0272y0) this.f3399j.get(iIntValue);
                    rVar.U(-1736470300);
                    if (c0272y0.f3876c == EnumC0270x0.f3859q) {
                        FillElement fillElement = androidx.compose.foundation.layout.d.a;
                        androidx.compose.foundation.layout.b bVar = (androidx.compose.foundation.layout.b) this.f3401l;
                        long j2 = bVar.f4067b;
                        if (O0.a.c(j2)) {
                            fW = bVar.a.W(O0.a.g(j2));
                        } else {
                            fW = Float.POSITIVE_INFINITY;
                        }
                        O0.e eVar = new O0.e((fW - M0.f3426b) - M0.f3427c);
                        O0.e eVar2 = new O0.e(200);
                        if (eVar.compareTo(eVar2) < 0) {
                            eVar = eVar2;
                        }
                        oVarB = androidx.compose.foundation.layout.d.b(fillElement, eVar.f2383h);
                    } else {
                        oVarB = this.f3400k;
                    }
                    M0.b(c0272y0, (V1.H) this.f3402m, (E1.c) this.f3403n, oVarB, rVar, 0);
                    rVar.r(false);
                }
                break;
            default:
                p051t.h hVar2 = (p051t.h) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                J.r rVar2 = (J.r) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i3 = (rVar2.g(hVar2) ? 4 : 2) | iIntValue4;
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= rVar2.e(iIntValue3) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && rVar2.A()) {
                    rVar2.P();
                } else {
                    V1.I i4 = (V1.I) this.f3399j.get(iIntValue3);
                    rVar2.U(-1446555192);
                    rVar2.U(1893007236);
                    Object objK = rVar2.K();
                    if (objK == C0132m.a) {
                        objK = new C0227b0((InterfaceC0119f0) this.f3403n, 4);
                        rVar2.e0(objK);
                    }
                    rVar2.r(false);
                    A1.d(i4, (SharedPreferences) this.f3401l, (Context) this.f3402m, this.f3400k, (E1.e) objK, rVar2, 24576);
                    rVar2.r(false);
                }
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(List list, androidx.compose.foundation.layout.b bVar, V.o oVar, V1.H h2, E1.c cVar) {
        super(4);
        this.f3399j = list;
        this.f3401l = bVar;
        this.f3400k = oVar;
        this.f3402m = h2;
        this.f3403n = cVar;
    }
}
