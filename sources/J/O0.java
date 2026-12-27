package J;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends T.x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1856c;

    public O0(long j2) {
        this.f1856c = j2;
    }

    @Override // T.x
    public final void a(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f1856c = ((O0) xVar).f1856c;
    }

    @Override // T.x
    public final T.x b() {
        return new O0(this.f1856c);
    }
}
