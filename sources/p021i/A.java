package p021i;

import F1.j;
import G1.e;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class A extends F implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B f4885i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b2) {
        super(b2);
        this.f4885i = b2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f4885i.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        j.e(collection, "elements");
        B b2 = this.f4885i;
        b2.getClass();
        int i2 = b2.f4888d;
        for (Object obj : collection) {
            b2.f4886b[b2.d(obj)] = obj;
        }
        return i2 != b2.f4888d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f4885i.b();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new K1.e(this.f4885i);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f4885i.j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        j.e(collection, "elements");
        B b2 = this.f4885i;
        int i2 = b2.f4888d;
        Iterator it = collection.iterator();
        while (true) {
            int i3 = 1;
            int i4 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                b2.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i5 = iHashCode * (-862048943);
            int i6 = i5 ^ (i5 << 16);
            int i7 = i6 & 127;
            int i8 = b2.f4887c;
            int i9 = (i6 >>> 7) & i8;
            while (true) {
                long[] jArr = b2.a;
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                long j2 = ((jArr[i10 + i3] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
                long j3 = (((long) i7) * 72340172838076673L) ^ j2;
                for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i9) & i8;
                    if (j.a(b2.f4886b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                }
                if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i4 += 8;
                i9 = (i9 + i4) & i8;
                i3 = 1;
            }
            if (iNumberOfTrailingZeros >= 0) {
                b2.k(iNumberOfTrailingZeros);
            }
        }
        return i2 != b2.f4888d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        j.e(collection, "elements");
        B b2 = this.f4885i;
        long[] jArr = b2.a;
        int length = jArr.length - 2;
        boolean z2 = false;
        if (length >= 0) {
            int i2 = 0;
            boolean z3 = false;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!collection.contains(b2.f4886b[i5])) {
                                b2.k(i5);
                                z3 = true;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        return z3;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    z2 = z3;
                }
            }
        }
        return z2;
    }
}
