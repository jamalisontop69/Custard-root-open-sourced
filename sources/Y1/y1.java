package Y1;

import C0.C0037a;
import J.C0132m;
import J.InterfaceC0119f0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import java.util.ArrayList;
import java.util.List;
import p027k.C0359e;
import p027k.C0366l;
import p045r.AbstractC0488k;
import p045r.C0479b;
import p045r.C0484g;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements E1.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.b f3878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.c f3879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f3881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f3882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3883m;

    public y1(androidx.compose.foundation.layout.b bVar, E1.c cVar, E1.c cVar2, SharedPreferences sharedPreferences, Context context, InterfaceC0119f0 interfaceC0119f0) {
        this.f3878h = bVar;
        this.f3879i = cVar;
        this.f3880j = cVar2;
        this.f3881k = sharedPreferences;
        this.f3882l = context;
        this.f3883m = interfaceC0119f0;
    }

    @Override // E1.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        List list;
        p050s1.f fVar = (p050s1.f) obj2;
        J.r rVar = (J.r) obj3;
        ((Number) obj4).intValue();
        F1.j.e((C0366l) obj, "$this$AnimatedContent");
        F1.j.e(fVar, "nav");
        V1.J j2 = (V1.J) fVar.f6499h;
        V1.L l2 = (V1.L) fVar.f6500i;
        final int i2 = j2 == null ? 1 : l2 == null ? 2 : 3;
        final List list2 = V1.N.a;
        List list3 = p053t1.t.f6911h;
        if (j2 == null || (list = j2.f3093d) == null) {
            list = list3;
        }
        if (i2 == 3) {
            List list4 = V1.N.f3102b;
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : list4) {
                V1.I i3 = (V1.I) obj5;
                String str = i3.f3085d;
                F1.j.b(j2);
                if (F1.j.a(str, j2.a)) {
                    F1.j.b(l2);
                    if (F1.j.a(i3.f3086e, l2.a)) {
                        arrayList.add(obj5);
                    }
                }
            }
            list3 = arrayList;
        }
        int i4 = Float.compare(this.f3878h.b(), (float) 540) >= 0 ? 2 : 1;
        final V.o oVarD = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.d.a, i2 == 3 ? 116 : 100, 0.0f, 2);
        p051t.a aVar = new p051t.a(i4);
        C0479b c0479b = AbstractC0488k.a;
        float f2 = A1.a;
        C0484g c0484gG = AbstractC0488k.g(f2);
        C0484g c0484gG2 = AbstractC0488k.g(f2);
        float f3 = 16;
        p045r.J j3 = new p045r.J(f3, A1.f3321b, f3, A1.f3322c);
        FillElement fillElement = androidx.compose.foundation.layout.d.f4069c;
        rVar.U(300398949);
        boolean zE = rVar.e(i2) | rVar.i(list2) | rVar.e(i4) | rVar.g(oVarD) | rVar.g(this.f3879i) | rVar.i(list) | rVar.g(this.f3880j) | rVar.i(list3) | rVar.i(this.f3881k) | rVar.i(this.f3882l);
        Object objK = rVar.K();
        if (zE || objK == C0132m.a) {
            final E1.c cVar = this.f3880j;
            final SharedPreferences sharedPreferences = this.f3881k;
            final E1.c cVar2 = this.f3879i;
            final Context context = this.f3882l;
            final InterfaceC0119f0 interfaceC0119f0 = this.f3883m;
            final List list5 = list;
            final List list6 = list3;
            final int i5 = i4;
            objK = new E1.c() { // from class: Y1.x1
                @Override // E1.c
                public final Object k(Object obj6) {
                    p051t.f fVar2 = (p051t.f) obj6;
                    F1.j.e(fVar2, "$this$LazyVerticalGrid");
                    int i6 = i2;
                    if (i6 == 1) {
                        fVar2.f6517b.a(1, new p051t.e(new C0359e("systemux-banner", 1), new C0037a(new V1.C(24), 10), new C0359e(null, 2), new R.a(-34608120, new K0.c(O.a, 2), true)));
                        fVar2.f6518c = true;
                    }
                    int i7 = i5;
                    V.o oVar = oVarD;
                    if (i6 == 1) {
                        V1.C c2 = new V1.C(25);
                        List list7 = list2;
                        fVar2.Y(list7.size(), new G0(c2, list7, 4), new H0(new D0(list7, i7, 3), list7, 4), new C.P(9, list7), new R.a(699646206, new F0(list7, oVar, cVar2, 3), true));
                    } else if (i6 != 2) {
                        V1.C c3 = new V1.C(27);
                        List list8 = list6;
                        D0 d2 = new D0(list8, i7, 5);
                        fVar2.Y(list8.size(), new G0(c3, list8, 3), new H0(d2, list8, 3), new C.P(8, list8), new R.a(699646206, new I0(list8, sharedPreferences, context, oVar, interfaceC0119f0), true));
                    } else {
                        V1.C c4 = new V1.C(26);
                        List list9 = list5;
                        fVar2.Y(list9.size(), new G0(c4, list9, 5), new H0(new D0(list9, i7, 4), list9, 5), new C.P(10, list9), new R.a(699646206, new F0(list9, oVar, cVar, 2), true));
                    }
                    return p050s1.m.a;
                }
            };
            rVar.e0(objK);
        }
        rVar.r(false);
        S1.b.s(aVar, fillElement, null, j3, false, c0484gG2, c0484gG, null, false, (E1.c) objK, rVar, 1769520);
        return p050s1.m.a;
    }
}
