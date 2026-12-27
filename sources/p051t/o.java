package p051t;

import K1.j;
import O0.k;
import androidx.compose.foundation.lazy.layout.a;
import java.util.List;
import p046r0.P;
import p054u.C;

/* JADX INFO: loaded from: classes.dex */
public final class o implements C {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f6576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f6577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f6579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f6580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6585o = Integer.MIN_VALUE;
    public final long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6586q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6587r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6588s;

    public o(int i2, Object obj, boolean z2, int i3, int i4, boolean z3, k kVar, int i5, int i6, List list, long j2, Object obj2, a aVar, long j3, int i7, int i8) {
        this.a = i2;
        this.f6572b = obj;
        this.f6573c = z2;
        this.f6574d = i3;
        this.f6575e = z3;
        this.f6576f = kVar;
        this.f6577g = list;
        this.f6578h = j2;
        this.f6579i = obj2;
        this.f6580j = aVar;
        this.f6581k = i7;
        this.f6582l = i8;
        int size = list.size();
        int iMax = 0;
        for (int i9 = 0; i9 < size; i9++) {
            P p = (P) list.get(i9);
            iMax = Math.max(iMax, this.f6573c ? p.f6275i : p.f6274h);
        }
        this.f6583m = iMax;
        int i10 = iMax + i4;
        this.f6584n = i10 >= 0 ? i10 : 0;
        this.p = this.f6573c ? j.d(this.f6574d, iMax) : j.d(iMax, this.f6574d);
        this.f6586q = 0L;
        this.f6587r = -1;
        this.f6588s = -1;
    }

    @Override // p054u.C
    public final int a() {
        return this.f6582l;
    }

    @Override // p054u.C
    public final int b() {
        return this.f6577g.size();
    }

    @Override // p054u.C
    public final Object c(int i2) {
        return ((P) this.f6577g.get(i2)).N();
    }

    @Override // p054u.C
    public final int d() {
        return this.f6584n;
    }

    @Override // p054u.C
    public final long e(int i2) {
        return this.f6586q;
    }

    @Override // p054u.C
    public final int f() {
        return this.f6581k;
    }

    public final void g(int i2, int i3, int i4, int i5) {
        h(i2, i3, i4, i5, -1, -1);
    }

    @Override // p054u.C
    public final int getIndex() {
        return this.a;
    }

    @Override // p054u.C
    public final Object getKey() {
        return this.f6572b;
    }

    public final void h(int i2, int i3, int i4, int i5, int i6, int i7) {
        boolean z2 = this.f6573c;
        this.f6585o = z2 ? i5 : i4;
        if (!z2) {
            i4 = i5;
        }
        if (z2) {
            if (this.f6576f == k.f2389i) {
                i3 = (i4 - i3) - this.f6574d;
            }
        }
        this.f6586q = z2 ? H1.a.b(i3, i2) : H1.a.b(i2, i3);
        this.f6587r = i6;
        this.f6588s = i7;
    }
}
