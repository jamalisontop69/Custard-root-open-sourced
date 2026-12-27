package J;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends T.x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1857c;

    public P0(Object obj) {
        this.f1857c = obj;
    }

    @Override // T.x
    public final void a(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f1857c = ((P0) xVar).f1857c;
    }

    @Override // T.x
    public final T.x b() {
        return new P0(this.f1857c);
    }
}
