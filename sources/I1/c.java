package I1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1726k;

    public c(int i2, int i3, int i4) {
        this.f1723h = i4;
        this.f1724i = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z2 = true;
        }
        this.f1725j = z2;
        this.f1726k = z2 ? i2 : i3;
    }

    public final int a() {
        int i2 = this.f1726k;
        if (i2 != this.f1724i) {
            this.f1726k = this.f1723h + i2;
        } else {
            if (!this.f1725j) {
                throw new NoSuchElementException();
            }
            this.f1725j = false;
        }
        return i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1725j;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
