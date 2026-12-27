package p053t1;

import B.j;
import F1.a;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a implements ListIterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f6900k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i2) {
        super(eVar, 1);
        this.f6900k = eVar;
        int iA = eVar.a();
        if (i2 < 0 || i2 > iA) {
            throw new IndexOutOfBoundsException(j.g("index: ", i2, ", size: ", iA));
        }
        this.f786i = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f786i > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f786i;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f786i - 1;
        this.f786i = i2;
        return this.f6900k.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f786i - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
