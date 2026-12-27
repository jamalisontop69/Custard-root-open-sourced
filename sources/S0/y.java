package S0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F1.t f2819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ z f2820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O0.i f2821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f2822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f2823m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(F1.t tVar, z zVar, O0.i iVar, long j2, long j3) {
        super(0);
        this.f2819i = tVar;
        this.f2820j = zVar;
        this.f2821k = iVar;
        this.f2822l = j2;
        this.f2823m = j3;
    }

    @Override // E1.a
    public final Object b() {
        z zVar = this.f2820j;
        B positionProvider = zVar.getPositionProvider();
        O0.k parentLayoutDirection = zVar.getParentLayoutDirection();
        this.f2819i.f804h = positionProvider.a(this.f2821k, this.f2822l, parentLayoutDirection, this.f2823m);
        return p050s1.m.a;
    }
}
