package V1;

import G.G0;

/* JADX INFO: renamed from: V1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0211c implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0211c f3104i = new C0211c(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0211c f3105j = new C0211c(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3106h;

    public /* synthetic */ C0211c(int i2) {
        this.f3106h = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3106h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    G0.b("quick jump", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 6, 0, 131070);
                }
                break;
            default:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    G0.b("filter screens and tools", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 6, 0, 131070);
                }
                break;
        }
        return p050s1.m.a;
    }
}
