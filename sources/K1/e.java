package K1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p021i.B;
import p021i.z;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2138k;

    public e(Object obj, Map map) {
        this.f2135h = 1;
        this.f2136i = obj;
        this.f2138k = map;
    }

    public void a() {
        Object objK;
        int i2 = this.f2137j;
        f fVar = (f) this.f2138k;
        if (i2 == -2) {
            objK = ((E1.a) fVar.f2140c).b();
        } else {
            E1.c cVar = fVar.f2139b;
            Object obj = this.f2136i;
            F1.j.b(obj);
            objK = cVar.k(obj);
        }
        this.f2136i = objK;
        this.f2137j = objK == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2135h) {
            case 0:
                if (this.f2137j < 0) {
                    a();
                }
                return this.f2137j == 1;
            case 1:
                return this.f2137j < ((Map) this.f2138k).size();
            default:
                return ((h) this.f2136i).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2135h) {
            case 0:
                if (this.f2137j < 0) {
                    a();
                }
                if (this.f2137j == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f2136i;
                F1.j.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f2137j = -1;
                return obj;
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f2136i;
                this.f2137j++;
                Object obj3 = ((Map) this.f2138k).get(obj2);
                if (obj3 != null) {
                    this.f2136i = ((P.a) obj3).f2433b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
            default:
                return ((h) this.f2136i).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2135h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i2 = this.f2137j;
                if (i2 != -1) {
                    ((B) this.f2138k).k(i2);
                    this.f2137j = -1;
                    return;
                }
                return;
        }
    }

    public e(f fVar) {
        this.f2135h = 0;
        this.f2138k = fVar;
        this.f2137j = -2;
    }

    public e(B b2) {
        this.f2135h = 2;
        this.f2138k = b2;
        this.f2137j = -1;
        this.f2136i = j.K(new z(b2, this, null));
    }
}
