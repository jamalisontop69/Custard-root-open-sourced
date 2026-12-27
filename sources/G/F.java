package G;

/* JADX INFO: loaded from: classes.dex */
public final class F extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f866j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(float f2, long j2) {
        super(1);
        this.f865i = f2;
        this.f866j = j2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p010e0.d dVar = (p010e0.d) obj;
        float f2 = this.f865i;
        float f3 = 2;
        dVar.K(this.f866j, S1.b.v(0.0f, dVar.t0(f2) / f3), S1.b.v(p003b0.f.d(dVar.c()), dVar.t0(f2) / f3), dVar.t0(f2), (480 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
        return p050s1.m.a;
    }
}
