package J;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: J.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0141q0 {
    public final List a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p021i.q f1949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p050s1.j f1950f;

    public C0141q0(ArrayList arrayList, int i2) {
        this.a = arrayList;
        this.f1946b = i2;
        if (!(i2 >= 0)) {
            C0114d.U("Invalid start index");
            throw null;
        }
        this.f1948d = new ArrayList();
        p021i.q qVar = new p021i.q();
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            U u2 = (U) this.a.get(i4);
            int i5 = u2.f1875c;
            int i6 = u2.f1876d;
            qVar.i(i5, new N(i4, i3, i6));
            i3 += i6;
        }
        this.f1949e = qVar;
        this.f1950f = S1.b.K(new A.y(this, 10));
    }

    public final boolean a(int i2, int i3) {
        int i4;
        p021i.q qVar = this.f1949e;
        N n2 = (N) qVar.f(i2);
        if (n2 == null) {
            return false;
        }
        int i5 = n2.f1848b;
        int i6 = i3 - n2.f1849c;
        n2.f1849c = i3;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = qVar.f4928c;
        long[] jArr = qVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j2 = jArr[i7];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j2) < 128) {
                        N n3 = (N) objArr[(i7 << 3) + i9];
                        if (n3.f1848b >= i5 && !n3.equals(n2) && (i4 = n3.f1848b + i6) >= 0) {
                            n3.f1848b = i4;
                        }
                    }
                    j2 >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
