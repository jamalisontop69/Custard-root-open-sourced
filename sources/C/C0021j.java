package C;

import J.C0132m;

/* JADX INFO: renamed from: C.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0021j extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.a f400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f401j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0021j(E1.a aVar, boolean z2) {
        super(3);
        this.f400i = aVar;
        this.f401j = z2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        V.o oVar = (V.o) obj;
        J.r rVar = (J.r) obj2;
        ((Number) obj3).intValue();
        rVar.U(-196777734);
        long j2 = ((h0) rVar.l(i0.a)).a;
        boolean zF = rVar.f(j2);
        E1.a aVar = this.f400i;
        boolean zG = zF | rVar.g(aVar);
        boolean z2 = this.f401j;
        boolean zH = zG | rVar.h(z2);
        Object objK = rVar.K();
        if (zH || objK == C0132m.a) {
            objK = new C0020i(j2, aVar, z2);
            rVar.e0(objK);
        }
        V.o oVarB = androidx.compose.ui.draw.a.b(oVar, (E1.c) objK);
        rVar.r(false);
        return oVarB;
    }
}
