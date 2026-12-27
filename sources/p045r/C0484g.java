package p045r;

import E1.e;
import F1.j;
import O0.b;
import O0.k;

/* JADX INFO: renamed from: r.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0484g implements InterfaceC0483f, InterfaceC0485h {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f6204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6205d;

    public C0484g(float f2, boolean z2, e eVar) {
        this.a = f2;
        this.f6203b = z2;
        this.f6204c = eVar;
        this.f6205d = f2;
    }

    @Override // p045r.InterfaceC0483f, p045r.InterfaceC0485h
    public final float a() {
        return this.f6205d;
    }

    @Override // p045r.InterfaceC0485h
    public final void b(b bVar, int i2, int[] iArr, int[] iArr2) {
        c(bVar, i2, iArr, k.f2388h, iArr2);
    }

    @Override // p045r.InterfaceC0483f
    public final void c(b bVar, int i2, int[] iArr, k kVar, int[] iArr2) {
        int i3;
        int i4;
        if (iArr.length == 0) {
            return;
        }
        int iQ = bVar.q(this.a);
        boolean z2 = this.f6203b && kVar == k.f2389i;
        C0479b c0479b = AbstractC0488k.a;
        if (z2) {
            int length = iArr.length - 1;
            i3 = 0;
            i4 = 0;
            while (-1 < length) {
                int i5 = iArr[length];
                int iMin = Math.min(i3, i2 - i5);
                iArr2[length] = iMin;
                int iMin2 = Math.min(iQ, (i2 - iMin) - i5);
                int i6 = iArr2[length] + i5 + iMin2;
                length--;
                i4 = iMin2;
                i3 = i6;
            }
        } else {
            int length2 = iArr.length;
            int i7 = 0;
            i3 = 0;
            i4 = 0;
            int i8 = 0;
            while (i7 < length2) {
                int i9 = iArr[i7];
                int iMin3 = Math.min(i3, i2 - i9);
                iArr2[i8] = iMin3;
                int iMin4 = Math.min(iQ, (i2 - iMin3) - i9);
                int i10 = iArr2[i8] + i9 + iMin4;
                i7++;
                i8++;
                i4 = iMin4;
                i3 = i10;
            }
        }
        int i11 = i3 - i4;
        e eVar = this.f6204c;
        if (eVar == null || i11 >= i2) {
            return;
        }
        int iIntValue = ((Number) eVar.i(Integer.valueOf(i2 - i11), kVar)).intValue();
        int length3 = iArr2.length;
        for (int i12 = 0; i12 < length3; i12++) {
            iArr2[i12] = iArr2[i12] + iIntValue;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0484g)) {
            return false;
        }
        C0484g c0484g = (C0484g) obj;
        return O0.e.a(this.a, c0484g.a) && this.f6203b == c0484g.f6203b && j.a(this.f6204c, c0484g.f6204c);
    }

    public final int hashCode() {
        int iD = B.j.d(Float.hashCode(this.a) * 31, 31, this.f6203b);
        e eVar = this.f6204c;
        return iD + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6203b ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) O0.e.b(this.a));
        sb.append(", ");
        sb.append(this.f6204c);
        sb.append(')');
        return sb.toString();
    }
}
