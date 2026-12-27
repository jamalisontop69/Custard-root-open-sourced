package T;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class y implements ListIterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ F1.s f2931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f2932i;

    public y(F1.s sVar, z zVar) {
        this.f2931h = sVar;
        this.f2932i = zVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2931h.f803h < this.f2932i.f2936k - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2931h.f803h >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        F1.s sVar = this.f2931h;
        int i2 = sVar.f803h + 1;
        z zVar = this.f2932i;
        r.a(i2, zVar.f2936k);
        sVar.f803h = i2;
        return zVar.get(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2931h.f803h + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        F1.s sVar = this.f2931h;
        int i2 = sVar.f803h;
        z zVar = this.f2932i;
        r.a(i2, zVar.f2936k);
        sVar.f803h = i2 - 1;
        return zVar.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2931h.f803h;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }
}
