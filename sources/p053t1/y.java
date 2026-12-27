package p053t1;

import G1.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f6915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ z f6918l;

    public y(z zVar) {
        this.f6918l = zVar;
        this.f6916j = zVar.a();
        this.f6917k = zVar.f6921j;
    }

    public final boolean a() {
        this.f6914h = 3;
        int i2 = this.f6916j;
        if (i2 == 0) {
            this.f6914h = 2;
        } else {
            z zVar = this.f6918l;
            Object[] objArr = zVar.f6919h;
            int i3 = this.f6917k;
            this.f6915i = objArr[i3];
            this.f6914h = 1;
            this.f6917k = (i3 + 1) % zVar.f6920i;
            this.f6916j = i2 - 1;
        }
        return this.f6914h == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f6914h;
        if (i2 == 0) {
            return a();
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f6914h;
        if (i2 == 1) {
            this.f6914h = 0;
            return this.f6915i;
        }
        if (i2 == 2 || !a()) {
            throw new NoSuchElementException();
        }
        this.f6914h = 0;
        return this.f6915i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
