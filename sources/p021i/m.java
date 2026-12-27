package p021i;

import F1.j;
import java.util.Arrays;
import p024j.a;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ boolean f4915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ long[] f4916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object[] f4917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ int f4918k;

    public m(int i2) {
        if (i2 == 0) {
            this.f4916i = a.f4985b;
            this.f4917j = a.f4986c;
            return;
        }
        int i3 = i2 * 8;
        for (int i4 = 4; i4 < 32; i4++) {
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
        }
        int i6 = i3 / 8;
        this.f4916i = new long[i6];
        this.f4917j = new Object[i6];
    }

    public final long a(int i2) {
        if (!(i2 >= 0 && i2 < this.f4918k)) {
            a.c("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        if (this.f4915h) {
            int i3 = this.f4918k;
            long[] jArr = this.f4916i;
            Object[] objArr = this.f4917j;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != n.a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f4915h = false;
            this.f4918k = i4;
        }
        return this.f4916i[i2];
    }

    public final void b(long j2, Object obj) {
        int iB = a.b(this.f4916i, this.f4918k, j2);
        if (iB >= 0) {
            this.f4917j[iB] = obj;
            return;
        }
        int i2 = ~iB;
        int i3 = this.f4918k;
        Object obj2 = n.a;
        if (i2 < i3) {
            Object[] objArr = this.f4917j;
            if (objArr[i2] == obj2) {
                this.f4916i[i2] = j2;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f4915h) {
            long[] jArr = this.f4916i;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.f4917j;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f4915h = false;
                this.f4918k = i4;
                i2 = ~a.b(this.f4916i, i4, j2);
            }
        }
        int i6 = this.f4918k;
        if (i6 >= this.f4916i.length) {
            int i7 = (i6 + 1) * 8;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f4916i, i10);
            j.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f4916i = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4917j, i10);
            j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f4917j = objArrCopyOf;
        }
        int i11 = this.f4918k - i2;
        if (i11 != 0) {
            long[] jArr2 = this.f4916i;
            int i12 = i2 + 1;
            j.e(jArr2, "<this>");
            System.arraycopy(jArr2, i2, jArr2, i12, i11);
            Object[] objArr3 = this.f4917j;
            k.W(objArr3, objArr3, i12, i2, this.f4918k);
        }
        this.f4916i[i2] = j2;
        this.f4917j[i2] = obj;
        this.f4918k++;
    }

    public final int c() {
        if (this.f4915h) {
            int i2 = this.f4918k;
            long[] jArr = this.f4916i;
            Object[] objArr = this.f4917j;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != n.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f4915h = false;
            this.f4918k = i3;
        }
        return this.f4918k;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        j.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        m mVar = (m) objClone;
        mVar.f4916i = (long[]) this.f4916i.clone();
        mVar.f4917j = (Object[]) this.f4917j.clone();
        return mVar;
    }

    public final Object d(int i2) {
        if (!(i2 >= 0 && i2 < this.f4918k)) {
            a.c("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        if (this.f4915h) {
            int i3 = this.f4918k;
            long[] jArr = this.f4916i;
            Object[] objArr = this.f4917j;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != n.a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f4915h = false;
            this.f4918k = i4;
        }
        return this.f4917j[i2];
    }

    public final String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4918k * 28);
        sb.append('{');
        int i2 = this.f4918k;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(a(i3));
            sb.append('=');
            Object objD = d(i3);
            if (objD != sb) {
                sb.append(objD);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        j.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
