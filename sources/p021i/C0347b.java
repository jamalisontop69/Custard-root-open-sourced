package p021i;

import G1.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: i.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0347b implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4902l;

    public C0347b(int i2) {
        this.f4898h = i2;
    }

    public final Object a(int i2) {
        switch (this.f4901k) {
            case 0:
                return ((C0351f) this.f4902l).e(i2);
            case 1:
                return ((C0351f) this.f4902l).h(i2);
            default:
                return ((C0352g) this.f4902l).f4913i[i2];
        }
    }

    public final void b(int i2) {
        switch (this.f4901k) {
            case 0:
                ((C0351f) this.f4902l).f(i2);
                break;
            case 1:
                ((C0351f) this.f4902l).f(i2);
                break;
            default:
                ((C0352g) this.f4902l).a(i2);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4899i < this.f4898h;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.f4899i);
        this.f4899i++;
        this.f4900j = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f4900j) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i2 = this.f4899i - 1;
        this.f4899i = i2;
        b(i2);
        this.f4898h--;
        this.f4900j = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0347b(C0352g c0352g) {
        this(c0352g.f4914j);
        this.f4901k = 2;
        this.f4902l = c0352g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0347b(C0351f c0351f, int i2) {
        this(c0351f.f4893j);
        this.f4901k = i2;
        switch (i2) {
            case 1:
                this.f4902l = c0351f;
                this(c0351f.f4893j);
                break;
            default:
                this.f4902l = c0351f;
                break;
        }
    }
}
