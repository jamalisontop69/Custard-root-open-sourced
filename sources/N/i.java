package N;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f2311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f2313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2314m;

    public i(g gVar, int i2) {
        super(i2, gVar.a());
        this.f2311j = gVar;
        this.f2312k = gVar.e();
        this.f2314m = -1;
        b();
    }

    public final void a() {
        if (this.f2312k != this.f2311j.e()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // N.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.f2290h;
        g gVar = this.f2311j;
        gVar.add(i2, obj);
        this.f2290h++;
        this.f2291i = gVar.a();
        this.f2312k = gVar.e();
        this.f2314m = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        g gVar = this.f2311j;
        Object[] objArr = gVar.f2306m;
        if (objArr == null) {
            this.f2313l = null;
            return;
        }
        int i2 = (gVar.f2308o - 1) & (-32);
        int i3 = this.f2290h;
        if (i3 > i2) {
            i3 = i2;
        }
        int i4 = (gVar.f2304k / 5) + 1;
        k kVar = this.f2313l;
        if (kVar == null) {
            this.f2313l = new k(objArr, i3, i2, i4);
            return;
        }
        kVar.f2290h = i3;
        kVar.f2291i = i2;
        kVar.f2317j = i4;
        if (kVar.f2318k.length < i4) {
            kVar.f2318k = new Object[i4];
        }
        kVar.f2318k[0] = objArr;
        ?? r2 = i3 == i2 ? 1 : 0;
        kVar.f2319l = r2;
        kVar.b(i3 - r2, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2290h;
        this.f2314m = i2;
        k kVar = this.f2313l;
        g gVar = this.f2311j;
        if (kVar == null) {
            Object[] objArr = gVar.f2307n;
            this.f2290h = i2 + 1;
            return objArr[i2];
        }
        if (kVar.hasNext()) {
            this.f2290h++;
            return kVar.next();
        }
        Object[] objArr2 = gVar.f2307n;
        int i3 = this.f2290h;
        this.f2290h = i3 + 1;
        return objArr2[i3 - kVar.f2291i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2290h;
        this.f2314m = i2 - 1;
        k kVar = this.f2313l;
        g gVar = this.f2311j;
        if (kVar == null) {
            Object[] objArr = gVar.f2307n;
            int i3 = i2 - 1;
            this.f2290h = i3;
            return objArr[i3];
        }
        int i4 = kVar.f2291i;
        if (i2 <= i4) {
            this.f2290h = i2 - 1;
            return kVar.previous();
        }
        Object[] objArr2 = gVar.f2307n;
        int i5 = i2 - 1;
        this.f2290h = i5;
        return objArr2[i5 - i4];
    }

    @Override // N.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f2314m;
        if (i2 == -1) {
            throw new IllegalStateException();
        }
        g gVar = this.f2311j;
        gVar.b(i2);
        int i3 = this.f2314m;
        if (i3 < this.f2290h) {
            this.f2290h = i3;
        }
        this.f2291i = gVar.a();
        this.f2312k = gVar.e();
        this.f2314m = -1;
        b();
    }

    @Override // N.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f2314m;
        if (i2 == -1) {
            throw new IllegalStateException();
        }
        g gVar = this.f2311j;
        gVar.set(i2, obj);
        this.f2312k = gVar.e();
        b();
    }
}
