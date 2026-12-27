package G;

/* JADX INFO: renamed from: G.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0082k0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1164j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0082k0(long j2, int i2) {
        super(1);
        this.f1163i = j2;
        this.f1164j = i2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p010e0.d dVar = (p010e0.d) obj;
        float fMin = Math.min(dVar.t0(AbstractC0072f0.f1112c), p003b0.f.b(dVar.c()));
        float fB = (p003b0.f.b(dVar.c()) - fMin) / 2;
        boolean zQ = p006c0.I.q(this.f1164j, 1);
        long j2 = this.f1163i;
        if (zQ) {
            float f2 = fMin / 2.0f;
            dVar.S(j2, f2, (120 & 4) != 0 ? dVar.P() : S1.b.v((p003b0.f.d(dVar.c()) - f2) - fB, p003b0.f.b(dVar.c()) / 2.0f), 1.0f, p010e0.g.a, null, 3);
        } else {
            p010e0.d.j0(dVar, j2, S1.b.v((p003b0.f.d(dVar.c()) - fMin) - fB, (p003b0.f.b(dVar.c()) - fMin) / 2.0f), S1.b.y(fMin, fMin), 120);
        }
        return p050s1.m.a;
    }
}
