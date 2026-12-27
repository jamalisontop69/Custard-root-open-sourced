package L1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2174h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public I1.d f2177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f2179m;

    public b(c cVar) {
        this.f2179m = cVar;
        int iT = K1.j.t(cVar.f2180b, 0, cVar.a.length());
        this.f2175i = iT;
        this.f2176j = iT;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void a() {
        p050s1.f fVar;
        int i2 = this.f2176j;
        if (i2 < 0) {
            this.f2174h = 0;
            this.f2177k = null;
            return;
        }
        c cVar = this.f2179m;
        int i3 = cVar.f2181c;
        if (i3 > 0) {
            int i4 = this.f2178l + 1;
            this.f2178l = i4;
            if (i4 >= i3) {
                this.f2177k = new I1.d(this.f2175i, i.c0(cVar.a), 1);
                this.f2176j = -1;
            } else if (i2 > cVar.a.length() && (fVar = (p050s1.f) cVar.f2182d.i(cVar.a, Integer.valueOf(this.f2176j))) != null) {
                int iIntValue = ((Number) fVar.f6499h).intValue();
                int iIntValue2 = ((Number) fVar.f6500i).intValue();
                this.f2177k = K1.j.T(this.f2175i, iIntValue);
                int i5 = iIntValue + iIntValue2;
                this.f2175i = i5;
                this.f2176j = i5 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f2177k = new I1.d(this.f2175i, i.c0(cVar.a), 1);
                this.f2176j = -1;
            }
        } else if (i2 > cVar.a.length()) {
            this.f2177k = new I1.d(this.f2175i, i.c0(cVar.a), 1);
            this.f2176j = -1;
        } else {
            int iIntValue3 = ((Number) fVar.f6499h).intValue();
            int iIntValue4 = ((Number) fVar.f6500i).intValue();
            this.f2177k = K1.j.T(this.f2175i, iIntValue3);
            int i6 = iIntValue3 + iIntValue4;
            this.f2175i = i6;
            this.f2176j = i6 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f2174h = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2174h == -1) {
            a();
        }
        return this.f2174h == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2174h == -1) {
            a();
        }
        if (this.f2174h == 0) {
            throw new NoSuchElementException();
        }
        I1.d dVar = this.f2177k;
        F1.j.c(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f2177k = null;
        this.f2174h = -1;
        return dVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
