package Y1;

import J.C0132m;
import J.InterfaceC0119f0;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V1.J f3894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V1.L f3895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.c f3897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f3898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3900n;

    public z1(V1.J j2, V1.L l2, E1.c cVar, E1.c cVar2, SharedPreferences sharedPreferences, Context context, InterfaceC0119f0 interfaceC0119f0) {
        this.f3894h = j2;
        this.f3895i = l2;
        this.f3896j = cVar;
        this.f3897k = cVar2;
        this.f3898l = sharedPreferences;
        this.f3899m = context;
        this.f3900n = interfaceC0119f0;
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
            p050s1.f fVar = new p050s1.f(this.f3894h, this.f3895i);
            rVar.U(-1326581588);
            Object objK = rVar.K();
            if (objK == C0132m.a) {
                objK = new V1.C(19);
                rVar.e0(objK);
            }
            rVar.r(false);
            S1.b.h(fVar, null, (E1.c) objK, null, "tweaks", null, R.f.b(-1433676702, new y1(bVar, this.f3896j, this.f3897k, this.f3898l, this.f3899m, this.f3900n), rVar), rVar, 1597824);
        }
        return p050s1.m.a;
    }
}
