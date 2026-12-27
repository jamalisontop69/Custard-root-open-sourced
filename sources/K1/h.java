package K1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, p062w1.d, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p062w1.d f2143j;

    public final RuntimeException a() {
        int i2 = this.f2141h;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f2141h);
    }

    public final void b(Object obj, p062w1.d dVar) {
        this.f2142i = obj;
        this.f2141h = 3;
        this.f2143j = dVar;
        F1.j.e(dVar, "frame");
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        S0.h.R(obj);
        this.f2141h = 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2;
        while (true) {
            i2 = this.f2141h;
            if (i2 != 0) {
                break;
            }
            this.f2141h = 5;
            p062w1.d dVar = this.f2143j;
            F1.j.b(dVar);
            this.f2143j = null;
            dVar.d(p050s1.m.a);
        }
        if (i2 == 1) {
            F1.j.b(null);
            throw null;
        }
        if (i2 == 2 || i2 == 3) {
            return true;
        }
        if (i2 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f2141h;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i2 == 2) {
            this.f2141h = 1;
            F1.j.b(null);
            throw null;
        }
        if (i2 != 3) {
            throw a();
        }
        this.f2141h = 0;
        Object obj = this.f2142i;
        this.f2142i = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p062w1.d
    public final p062w1.i v() {
        return p062w1.j.f7487h;
    }
}
