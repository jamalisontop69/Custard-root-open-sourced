package N;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2294j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2295k;

    public d(Object[] objArr, int i2, int i3) {
        super(i2, i3);
        this.f2295k = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f2294j) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.f2290h;
                this.f2290h = i2 + 1;
                return ((Object[]) this.f2295k)[i2];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f2290h++;
                return this.f2295k;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f2294j) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.f2290h - 1;
                this.f2290h = i2;
                return ((Object[]) this.f2295k)[i2];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f2290h--;
                return this.f2295k;
        }
    }

    public d(Object obj, int i2) {
        super(i2, 1);
        this.f2295k = obj;
    }
}
