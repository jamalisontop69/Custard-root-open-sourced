package p048s;

import O0.h;
import O0.k;
import V.e;
import V.f;
import androidx.compose.foundation.lazy.layout.a;
import java.util.List;
import p046r0.O;
import p046r0.P;
import p054u.C;

/* JADX INFO: loaded from: classes.dex */
public final class p implements C {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f6430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f6431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f6432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f6436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f6437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f6438l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6440n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6441o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6442q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f6443r;

    public p(int i2, List list, boolean z2, e eVar, f fVar, k kVar, boolean z3, int i3, int i4, int i5, long j2, Object obj, Object obj2, a aVar, long j3) {
        this.a = i2;
        this.f6428b = list;
        this.f6429c = z2;
        this.f6430d = eVar;
        this.f6431e = fVar;
        this.f6432f = kVar;
        this.f6433g = z3;
        this.f6434h = i5;
        this.f6435i = j2;
        this.f6436j = obj;
        this.f6437k = obj2;
        this.f6438l = aVar;
        int size = list.size();
        int i6 = 0;
        int iMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            P p = (P) list.get(i7);
            boolean z4 = this.f6429c;
            i6 += z4 ? p.f6275i : p.f6274h;
            iMax = Math.max(iMax, !z4 ? p.f6275i : p.f6274h);
        }
        this.f6440n = i6;
        int i8 = i6 + this.f6434h;
        this.f6441o = i8 >= 0 ? i8 : 0;
        this.p = iMax;
        this.f6443r = new int[this.f6428b.size() * 2];
    }

    @Override // p054u.C
    public final int a() {
        return 1;
    }

    @Override // p054u.C
    public final int b() {
        return this.f6428b.size();
    }

    @Override // p054u.C
    public final Object c(int i2) {
        return ((P) this.f6428b.get(i2)).N();
    }

    @Override // p054u.C
    public final int d() {
        return this.f6441o;
    }

    @Override // p054u.C
    public final long e(int i2) {
        int i3 = i2 * 2;
        int[] iArr = this.f6443r;
        return H1.a.b(iArr[i3], iArr[i3 + 1]);
    }

    @Override // p054u.C
    public final int f() {
        return 0;
    }

    public final void g(O o2) {
        if (this.f6442q == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first".toString());
        }
        List list = this.f6428b;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            P p = (P) list.get(i2);
            boolean z2 = this.f6429c;
            if (z2) {
                int i3 = p.f6275i;
            } else {
                int i4 = p.f6274h;
            }
            long jE = e(i2);
            this.f6438l.a(i2, this.f6436j);
            if (this.f6433g) {
                jE = H1.a.b(z2 ? (int) (jE >> 32) : (this.f6442q - ((int) (jE >> 32))) - (z2 ? p.f6275i : p.f6274h), z2 ? (this.f6442q - ((int) (jE & 4294967295L))) - (z2 ? p.f6275i : p.f6274h) : (int) (jE & 4294967295L));
            }
            long jC = h.c(jE, this.f6435i);
            if (z2) {
                O.j(o2, p, jC);
            } else {
                O.h(o2, p, jC);
            }
        }
    }

    @Override // p054u.C
    public final int getIndex() {
        return this.a;
    }

    @Override // p054u.C
    public final Object getKey() {
        return this.f6436j;
    }

    public final void h(int i2, int i3, int i4) {
        int i5;
        this.f6439m = i2;
        boolean z2 = this.f6429c;
        this.f6442q = z2 ? i4 : i3;
        List list = this.f6428b;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            P p = (P) list.get(i6);
            int i7 = i6 * 2;
            int[] iArr = this.f6443r;
            if (z2) {
                e eVar = this.f6430d;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true".toString());
                }
                iArr[i7] = eVar.a(p.f6274h, i3, this.f6432f);
                iArr[i7 + 1] = i2;
                i5 = p.f6275i;
            } else {
                iArr[i7] = i2;
                int i8 = i7 + 1;
                f fVar = this.f6431e;
                if (fVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false".toString());
                }
                iArr[i8] = fVar.a(p.f6275i, i4);
                i5 = p.f6274h;
            }
            i2 += i5;
        }
    }
}
