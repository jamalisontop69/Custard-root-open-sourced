package p046r0;

/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public final b0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f6287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f6288c = new X(this, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X f6289d = new X(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f6290e = new X(this, 1);

    public Y(b0 b0Var) {
        this.a = b0Var;
    }

    public final D a() {
        D d2 = this.f6287b;
        if (d2 != null) {
            return d2;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }
}
