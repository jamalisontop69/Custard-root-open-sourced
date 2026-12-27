package T;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class u implements ListIterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f2928l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(p052t0.r rVar, int i2, int i3) {
        this(rVar, (i3 & 1) != 0 ? 0 : i2, 0, rVar.f6869k);
        this.f2924h = 1;
    }

    public void a() {
        if (((AbstractList) ((p056u1.a) this.f2928l).f7440l).modCount != this.f2927k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f2924h) {
            case 0:
                c();
                int i2 = this.f2925i + 1;
                q qVar = (q) this.f2928l;
                qVar.add(i2, obj);
                this.f2926j = -1;
                this.f2925i++;
                this.f2927k = qVar.e();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                a();
                int i3 = this.f2925i;
                this.f2925i = i3 + 1;
                p056u1.a aVar = (p056u1.a) this.f2928l;
                aVar.add(i3, obj);
                this.f2926j = -1;
                this.f2927k = ((AbstractList) aVar).modCount;
                return;
            default:
                b();
                int i4 = this.f2925i;
                this.f2925i = i4 + 1;
                p056u1.b bVar = (p056u1.b) this.f2928l;
                bVar.add(i4, obj);
                this.f2926j = -1;
                this.f2927k = ((AbstractList) bVar).modCount;
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((p056u1.b) this.f2928l)).modCount != this.f2927k) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (((q) this.f2928l).e() != this.f2927k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2924h) {
            case 0:
                return this.f2925i < ((q) this.f2928l).size() - 1;
            case 1:
                return this.f2925i < this.f2927k;
            case 2:
                return this.f2925i < ((p056u1.a) this.f2928l).f7438j;
            default:
                return this.f2925i < ((p056u1.b) this.f2928l).f7443i;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f2924h) {
            case 0:
                return this.f2925i >= 0;
            case 1:
                return this.f2925i > this.f2926j;
            case 2:
                return this.f2925i > 0;
            default:
                return this.f2925i > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f2924h) {
            case 0:
                c();
                int i2 = this.f2925i + 1;
                this.f2926j = i2;
                q qVar = (q) this.f2928l;
                r.a(i2, qVar.size());
                Object obj = qVar.get(i2);
                this.f2925i = i2;
                return obj;
            case 1:
                Object[] objArr = ((p052t0.r) this.f2928l).f6866h;
                int i3 = this.f2925i;
                this.f2925i = i3 + 1;
                Object obj2 = objArr[i3];
                F1.j.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (V.n) obj2;
            case 2:
                a();
                int i4 = this.f2925i;
                p056u1.a aVar = (p056u1.a) this.f2928l;
                if (i4 >= aVar.f7438j) {
                    throw new NoSuchElementException();
                }
                this.f2925i = i4 + 1;
                this.f2926j = i4;
                return aVar.f7436h[aVar.f7437i + i4];
            default:
                b();
                int i5 = this.f2925i;
                p056u1.b bVar = (p056u1.b) this.f2928l;
                if (i5 >= bVar.f7443i) {
                    throw new NoSuchElementException();
                }
                this.f2925i = i5 + 1;
                this.f2926j = i5;
                return bVar.f7442h[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f2924h) {
            case 0:
                return this.f2925i + 1;
            case 1:
                return this.f2925i - this.f2926j;
            case 2:
                return this.f2925i;
            default:
                return this.f2925i;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f2924h) {
            case 0:
                c();
                int i2 = this.f2925i;
                q qVar = (q) this.f2928l;
                r.a(i2, qVar.size());
                int i3 = this.f2925i;
                this.f2926j = i3;
                Object obj = qVar.get(i3);
                this.f2925i--;
                return obj;
            case 1:
                Object[] objArr = ((p052t0.r) this.f2928l).f6866h;
                int i4 = this.f2925i - 1;
                this.f2925i = i4;
                Object obj2 = objArr[i4];
                F1.j.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (V.n) obj2;
            case 2:
                a();
                int i5 = this.f2925i;
                if (i5 <= 0) {
                    throw new NoSuchElementException();
                }
                int i6 = i5 - 1;
                this.f2925i = i6;
                this.f2926j = i6;
                p056u1.a aVar = (p056u1.a) this.f2928l;
                return aVar.f7436h[aVar.f7437i + i6];
            default:
                b();
                int i7 = this.f2925i;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f2925i = i8;
                this.f2926j = i8;
                return ((p056u1.b) this.f2928l).f7442h[i8];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f2924h) {
            case 0:
                return this.f2925i;
            case 1:
                return (this.f2925i - this.f2926j) - 1;
            case 2:
                return this.f2925i - 1;
            default:
                return this.f2925i - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f2924h) {
            case 0:
                c();
                int i2 = this.f2925i;
                q qVar = (q) this.f2928l;
                qVar.remove(i2);
                this.f2925i--;
                this.f2926j = -1;
                this.f2927k = qVar.e();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                a();
                int i3 = this.f2926j;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                p056u1.a aVar = (p056u1.a) this.f2928l;
                aVar.b(i3);
                this.f2925i = this.f2926j;
                this.f2926j = -1;
                this.f2927k = ((AbstractList) aVar).modCount;
                return;
            default:
                b();
                int i4 = this.f2926j;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                p056u1.b bVar = (p056u1.b) this.f2928l;
                bVar.b(i4);
                this.f2925i = this.f2926j;
                this.f2926j = -1;
                this.f2927k = ((AbstractList) bVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f2924h) {
            case 0:
                c();
                int i2 = this.f2926j;
                if (i2 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
                }
                q qVar = (q) this.f2928l;
                qVar.set(i2, obj);
                this.f2927k = qVar.e();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                a();
                int i3 = this.f2926j;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((p056u1.a) this.f2928l).set(i3, obj);
                return;
            default:
                b();
                int i4 = this.f2926j;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((p056u1.b) this.f2928l).set(i4, obj);
                return;
        }
    }

    public u(p052t0.r rVar, int i2, int i3, int i4) {
        this.f2924h = 1;
        this.f2928l = rVar;
        this.f2925i = i2;
        this.f2926j = i3;
        this.f2927k = i4;
    }

    public u(p056u1.b bVar, int i2) {
        this.f2924h = 3;
        F1.j.e(bVar, "list");
        this.f2928l = bVar;
        this.f2925i = i2;
        this.f2926j = -1;
        this.f2927k = ((AbstractList) bVar).modCount;
    }

    public u(q qVar, int i2) {
        this.f2924h = 0;
        this.f2928l = qVar;
        this.f2925i = i2 - 1;
        this.f2926j = -1;
        this.f2927k = qVar.e();
    }

    public u(p056u1.a aVar, int i2) {
        this.f2924h = 2;
        F1.j.e(aVar, "list");
        this.f2928l = aVar;
        this.f2925i = i2;
        this.f2926j = -1;
        this.f2927k = ((AbstractList) aVar).modCount;
    }
}
