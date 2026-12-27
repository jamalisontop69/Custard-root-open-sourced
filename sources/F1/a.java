package F1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f787j;

    public /* synthetic */ a(Object obj, int i2) {
        this.f785h = i2;
        this.f787j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f785h) {
            case 0:
                return this.f786i < ((Object[]) this.f787j).length;
            default:
                return this.f786i < ((p053t1.e) this.f787j).a();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f785h) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f787j;
                    int i2 = this.f786i;
                    this.f786i = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f786i--;
                    throw new NoSuchElementException(e2.getMessage());
                }
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.f786i;
                this.f786i = i3 + 1;
                return ((p053t1.e) this.f787j).get(i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f785h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
