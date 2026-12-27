package p030l;

import F1.j;
import O.m;
import java.util.Arrays;
import p021i.p;
import p021i.q;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC0397z {
    public final m a;

    public M(m mVar) {
        this.a = mVar;
    }

    @Override // p030l.InterfaceC0397z, p030l.InterfaceC0385m
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final v0 a(o0 o0Var) {
        int[] iArr;
        Object[] objArr;
        int i2;
        m mVar = this.a;
        p pVar = new p(((q) mVar.f2368b).f4930e + 2);
        q qVar = (q) mVar.f2368b;
        q qVar2 = new q(qVar.f4930e);
        int[] iArr2 = qVar.f4927b;
        Object[] objArr2 = qVar.f4928c;
        long[] jArr = qVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j2) < 128) {
                            int i7 = (i3 << 3) + i6;
                            int i8 = iArr2[i7];
                            L l2 = (L) objArr2[i7];
                            pVar.a(i8);
                            qVar2.i(i8, new u0((AbstractC0390s) o0Var.a.k(l2.a), l2.f5125b, l2.f5126c));
                            i2 = 8;
                        } else {
                            i2 = i4;
                        }
                        j2 >>= i2;
                        i6++;
                        i4 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i5 != i4) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!qVar.b(0)) {
            int i9 = pVar.f4926b;
            if (i9 < 0) {
                throw new IndexOutOfBoundsException("Index 0 must be in 0.." + pVar.f4926b);
            }
            pVar.b(i9 + 1);
            int[] iArr3 = pVar.a;
            int i10 = pVar.f4926b;
            if (i10 != 0) {
                k.V(iArr3, iArr3, 1, 0, i10);
            }
            iArr3[0] = 0;
            pVar.f4926b++;
        }
        if (!qVar.b(mVar.a)) {
            pVar.a(mVar.a);
        }
        int i11 = pVar.f4926b;
        if (i11 != 0) {
            int[] iArr4 = pVar.a;
            j.e(iArr4, "<this>");
            Arrays.sort(iArr4, 0, i11);
        }
        return new v0(pVar, qVar2, mVar.a, B.f5101b);
    }
}
