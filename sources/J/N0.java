package J;

/* JADX INFO: loaded from: classes.dex */
public final class N0 extends T.x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1850c;

    public N0(int i2) {
        this.f1850c = i2;
    }

    @Override // T.x
    public final void a(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f1850c = ((N0) xVar).f1850c;
    }

    @Override // T.x
    public final T.x b() {
        return new N0(this.f1850c);
    }
}
