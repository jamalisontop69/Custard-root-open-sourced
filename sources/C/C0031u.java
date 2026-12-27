package C;

/* JADX INFO: renamed from: C.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0031u extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0026o f427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f428j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0031u(C0026o c0026o, int i2) {
        super(0);
        this.f427i = c0026o;
        this.f428j = i2;
    }

    @Override // E1.a
    public final Object b() {
        return Integer.valueOf(((C0.H) this.f427i.f410e).e(this.f428j));
    }
}
