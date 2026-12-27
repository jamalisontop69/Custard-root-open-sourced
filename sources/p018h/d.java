package p018h;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4652i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f4653j;

    public d(f fVar) {
        this.f4653j = fVar;
    }

    @Override // p018h.e
    public final void a(c cVar) {
        c cVar2 = this.f4651h;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f4650k;
            this.f4651h = cVar3;
            this.f4652i = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4652i) {
            return this.f4653j.f4654h != null;
        }
        c cVar = this.f4651h;
        return (cVar == null || cVar.f4649j == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4652i) {
            this.f4652i = false;
            this.f4651h = this.f4653j.f4654h;
        } else {
            c cVar = this.f4651h;
            this.f4651h = cVar != null ? cVar.f4649j : null;
        }
        return this.f4651h;
    }
}
