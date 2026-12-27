package L1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f2186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ CharSequence f2187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2188k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, String str, int i2) {
        super(0);
        this.f2186i = hVar;
        this.f2187j = str;
        this.f2188k = i2;
    }

    @Override // E1.a
    public final Object b() {
        return this.f2186i.a((String) this.f2187j, this.f2188k);
    }
}
