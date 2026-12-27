package T;

/* JADX INFO: loaded from: classes.dex */
public final class p extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N.c f2900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2902e;

    public p(N.c cVar) {
        this.f2900c = cVar;
    }

    @Override // T.x
    public final void a(x xVar) {
        synchronized (r.a) {
            F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f2900c = ((p) xVar).f2900c;
            this.f2901d = ((p) xVar).f2901d;
            this.f2902e = ((p) xVar).f2902e;
        }
    }

    @Override // T.x
    public final x b() {
        return new p(this.f2900c);
    }
}
