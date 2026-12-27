package N;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object[] f2309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f2310k;

    public h(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        super(i2, i3);
        this.f2309j = objArr2;
        int i5 = (i3 - 1) & (-32);
        this.f2310k = new k(objArr, i2 > i5 ? i5 : i2, i5, i4);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        k kVar = this.f2310k;
        if (kVar.hasNext()) {
            this.f2290h++;
            return kVar.next();
        }
        int i2 = this.f2290h;
        this.f2290h = i2 + 1;
        return this.f2309j[i2 - kVar.f2291i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2290h;
        k kVar = this.f2310k;
        int i3 = kVar.f2291i;
        if (i2 <= i3) {
            this.f2290h = i2 - 1;
            return kVar.previous();
        }
        int i4 = i2 - 1;
        this.f2290h = i4;
        return this.f2309j[i4 - i3];
    }
}
