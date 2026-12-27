package Y1;

/* JADX INFO: renamed from: Y1.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0251n0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3735i;

    public /* synthetic */ C0251n0(String str, int i2) {
        this.f3734h = i2;
        this.f3735i = str;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3734h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    C0.K k2 = ((G.M0) rVar.l(G.N0.a)).f940l;
                    G.G0.b(this.f3735i, androidx.compose.foundation.layout.c.h(V.l.f3043b, 16, 12), F.f3358b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar, 432, 0, 65528);
                }
                break;
            default:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    G.G0.b("This boot already ran the root flow (boot_id " + L1.i.q0(this.f3735i, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                }
                break;
        }
        return p050s1.m.a;
    }
}
