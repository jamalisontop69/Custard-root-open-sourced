package Y1;

import J.C0132m;

/* JADX INFO: loaded from: classes.dex */
public final class K0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ EnumC0268w0 f3410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0266v0 f3411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.c f3413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V1.H f3414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.c f3415m;

    public K0(EnumC0268w0 enumC0268w0, C0266v0 c0266v0, E1.c cVar, E1.c cVar2, V1.H h2, E1.c cVar3) {
        this.f3410h = enumC0268w0;
        this.f3411i = c0266v0;
        this.f3412j = cVar;
        this.f3413k = cVar2;
        this.f3414l = h2;
        this.f3415m = cVar3;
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
            p050s1.f fVar = new p050s1.f(this.f3410h, this.f3411i);
            rVar.U(-636853051);
            Object objK = rVar.K();
            if (objK == C0132m.a) {
                objK = new V1.C(7);
                rVar.e0(objK);
            }
            rVar.r(false);
            S1.b.h(fVar, null, (E1.c) objK, null, "settings", null, R.f.b(208333126, new J0(bVar, this.f3412j, this.f3413k, this.f3414l, this.f3415m), rVar), rVar, 1597824);
        }
        return p050s1.m.a;
    }
}
