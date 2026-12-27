package N;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f2318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2319l;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public k(Object[] objArr, int i2, int i3, int i4) {
        super(i2, i3);
        this.f2317j = i4;
        Object[] objArr2 = new Object[i4];
        this.f2318k = objArr2;
        ?? r5 = i2 == i3 ? 1 : 0;
        this.f2319l = r5;
        objArr2[0] = objArr;
        b(i2 - r5, 1);
    }

    public final Object a() {
        int i2 = this.f2290h & 31;
        Object obj = this.f2318k[this.f2317j - 1];
        F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i2];
    }

    public final void b(int i2, int i3) {
        int i4 = (this.f2317j - i3) * 5;
        while (i3 < this.f2317j) {
            Object[] objArr = this.f2318k;
            Object obj = objArr[i3 - 1];
            F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i3] = ((Object[]) obj)[K1.j.H(i2, i4)];
            i4 -= 5;
            i3++;
        }
    }

    public final void c(int i2) {
        int i3 = 0;
        while (K1.j.H(this.f2290h, i3) == i2) {
            i3 += 5;
        }
        if (i3 > 0) {
            b(this.f2290h, ((this.f2317j - 1) - (i3 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i2 = this.f2290h + 1;
        this.f2290h = i2;
        if (i2 == this.f2291i) {
            this.f2319l = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f2290h--;
        if (this.f2319l) {
            this.f2319l = false;
            return a();
        }
        c(31);
        return a();
    }
}
