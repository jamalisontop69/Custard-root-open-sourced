package Q1;

/* JADX INFO: loaded from: classes.dex */
public final class x implements p062w1.d, p068y1.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p062w1.d f2587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p062w1.i f2588i;

    public x(p062w1.d dVar, p062w1.i iVar) {
        this.f2587h = dVar;
        this.f2588i = iVar;
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        this.f2587h.d(obj);
    }

    @Override // p068y1.d
    public final p068y1.d r() {
        p062w1.d dVar = this.f2587h;
        if (dVar instanceof p068y1.d) {
            return (p068y1.d) dVar;
        }
        return null;
    }

    @Override // p062w1.d
    public final p062w1.i v() {
        return this.f2588i;
    }
}
