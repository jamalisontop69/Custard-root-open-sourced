package J;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends T.x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1847c;

    public M0(float f2) {
        this.f1847c = f2;
    }

    @Override // T.x
    public final void a(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f1847c = ((M0) xVar).f1847c;
    }

    @Override // T.x
    public final T.x b() {
        return new M0(this.f1847c);
    }
}
