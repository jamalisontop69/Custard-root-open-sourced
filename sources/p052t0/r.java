package p052t0;

import F1.i;
import F1.j;
import G1.a;
import T.u;
import V.n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p053t1.m;

/* JADX INFO: loaded from: classes.dex */
public final class r implements List, a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6869k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f6866h = new Object[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f6867i = new long[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6868j = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6870l = true;

    public final long a() {
        long jA = AbstractC0534f.a(Float.POSITIVE_INFINITY, false);
        int i2 = this.f6868j + 1;
        int iZ = m.Z(this);
        if (i2 <= iZ) {
            while (true) {
                long j2 = this.f6867i[i2];
                if (AbstractC0534f.h(j2, jA) < 0) {
                    jA = j2;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i2 != iZ) {
                    i2++;
                }
            }
        }
        return jA;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(n nVar, float f2, boolean z2, E1.a aVar) {
        int i2 = this.f6868j;
        int i3 = i2 + 1;
        this.f6868j = i3;
        Object[] objArr = this.f6866h;
        if (i3 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f6866h = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f6867i, length);
            j.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f6867i = jArrCopyOf;
        }
        Object[] objArr2 = this.f6866h;
        int i4 = this.f6868j;
        objArr2[i4] = nVar;
        this.f6867i[i4] = AbstractC0534f.a(f2, z2);
        c();
        aVar.b();
        this.f6868j = i2;
    }

    public final void c() {
        int i2 = this.f6868j + 1;
        int iZ = m.Z(this);
        if (i2 <= iZ) {
            while (true) {
                this.f6866h[i2] = null;
                if (i2 == iZ) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.f6869k = this.f6868j + 1;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f6868j = -1;
        c();
        this.f6870l = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof n) && indexOf((n) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((n) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object obj = this.f6866h[i2];
        j.c(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (n) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof n)) {
            return -1;
        }
        n nVar = (n) obj;
        int iZ = m.Z(this);
        if (iZ < 0) {
            return -1;
        }
        int i2 = 0;
        while (!j.a(this.f6866h[i2], nVar)) {
            if (i2 == iZ) {
                return -1;
            }
            i2++;
        }
        return i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6869k == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new u(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof n)) {
            return -1;
        }
        n nVar = (n) obj;
        for (int iZ = m.Z(this); -1 < iZ; iZ--) {
            if (j.a(this.f6866h[iZ], nVar)) {
                return iZ;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new u(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6869k;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return new C0545q(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return i.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new u(this, i2, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return i.b(this, objArr);
    }
}
