package J;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class I0 {
    public final J0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f1800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Q f1806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1810n;

    public I0(J0 j2) {
        this.a = j2;
        this.f1798b = j2.f1813h;
        int i2 = j2.f1814i;
        this.f1799c = i2;
        this.f1800d = j2.f1815j;
        this.f1801e = j2.f1816k;
        this.f1804h = i2;
        this.f1805i = -1;
        this.f1806j = new Q();
    }

    public final C0112c a(int i2) {
        ArrayList arrayList = this.a.f1820o;
        int iS = C0114d.S(arrayList, i2, this.f1799c);
        if (iS >= 0) {
            return (C0112c) arrayList.get(iS);
        }
        C0112c c0112c = new C0112c(i2);
        arrayList.add(-(iS + 1), c0112c);
        return c0112c;
    }

    public final Object b(int[] iArr, int i2) {
        int iY;
        if (!C0114d.k(iArr, i2)) {
            return C0132m.a;
        }
        int i3 = i2 * 5;
        if (i3 >= iArr.length) {
            iY = iArr.length;
        } else {
            iY = C0114d.y(iArr[i3 + 1] >> 29) + iArr[i3 + 4];
        }
        return this.f1800d[iY];
    }

    public final void c() {
        int i2;
        this.f1802f = true;
        J0 j2 = this.a;
        j2.getClass();
        if (this.a != j2 || (i2 = j2.f1817l) <= 0) {
            C0114d.w("Unexpected reader close()");
            throw null;
        }
        j2.f1817l = i2 - 1;
    }

    public final void d() {
        if (this.f1807k == 0) {
            if (!(this.f1803g == this.f1804h)) {
                C0114d.w("endGroup() not called at the end of a group");
                throw null;
            }
            int i2 = this.f1805i;
            int[] iArr = this.f1798b;
            int iP = C0114d.p(iArr, i2);
            this.f1805i = iP;
            int i3 = this.f1799c;
            this.f1804h = iP < 0 ? i3 : C0114d.j(iArr, iP) + iP;
            int iA = this.f1806j.a();
            if (iA < 0) {
                this.f1808l = 0;
                this.f1809m = 0;
            } else {
                this.f1808l = iA;
                this.f1809m = iP >= i3 - 1 ? this.f1801e : C0114d.i(iArr, iP + 1);
            }
        }
    }

    public final Object e() {
        int i2 = this.f1803g;
        if (i2 < this.f1804h) {
            return b(this.f1798b, i2);
        }
        return 0;
    }

    public final int f() {
        int i2 = this.f1803g;
        if (i2 >= this.f1804h) {
            return 0;
        }
        return this.f1798b[i2 * 5];
    }

    public final Object g(int i2, int i3) {
        int[] iArr = this.f1798b;
        int iR = C0114d.r(iArr, i2);
        int i4 = i2 + 1;
        int i5 = iR + i3;
        return i5 < (i4 < this.f1799c ? iArr[(i4 * 5) + 4] : this.f1801e) ? this.f1800d[i5] : C0132m.a;
    }

    public final Object h() {
        int i2;
        if (this.f1807k > 0 || (i2 = this.f1808l) >= this.f1809m) {
            this.f1810n = false;
            return C0132m.a;
        }
        this.f1810n = true;
        this.f1808l = i2 + 1;
        return this.f1800d[i2];
    }

    public final Object i(int i2) {
        int[] iArr = this.f1798b;
        if (!C0114d.m(iArr, i2)) {
            return null;
        }
        if (!C0114d.m(iArr, i2)) {
            return C0132m.a;
        }
        return this.f1800d[iArr[(i2 * 5) + 4]];
    }

    public final Object j(int[] iArr, int i2) {
        if (!C0114d.l(iArr, i2)) {
            return null;
        }
        int i3 = i2 * 5;
        return this.f1800d[C0114d.y(iArr[i3 + 1] >> 30) + iArr[i3 + 4]];
    }

    public final void k(int i2) {
        if (!(this.f1807k == 0)) {
            C0114d.w("Cannot reposition while in an empty region");
            throw null;
        }
        this.f1803g = i2;
        int[] iArr = this.f1798b;
        int i3 = this.f1799c;
        int iP = i2 < i3 ? C0114d.p(iArr, i2) : -1;
        this.f1805i = iP;
        if (iP < 0) {
            this.f1804h = i3;
        } else {
            this.f1804h = C0114d.j(iArr, iP) + iP;
        }
        this.f1808l = 0;
        this.f1809m = 0;
    }

    public final int l() {
        if (!(this.f1807k == 0)) {
            C0114d.w("Cannot skip while in an empty region");
            throw null;
        }
        int i2 = this.f1803g;
        int[] iArr = this.f1798b;
        int iO = C0114d.m(iArr, i2) ? 1 : C0114d.o(iArr, this.f1803g);
        int i3 = this.f1803g;
        this.f1803g = C0114d.j(iArr, i3) + i3;
        return iO;
    }

    public final void m() {
        if (!(this.f1807k == 0)) {
            C0114d.w("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f1803g = this.f1804h;
        this.f1808l = 0;
        this.f1809m = 0;
    }

    public final void n() {
        if (this.f1807k <= 0) {
            int i2 = this.f1805i;
            int i3 = this.f1803g;
            int[] iArr = this.f1798b;
            if (!(C0114d.p(iArr, i3) == i2)) {
                C0114d.U("Invalid slot table detected");
                throw null;
            }
            int i4 = this.f1808l;
            int i5 = this.f1809m;
            Q q2 = this.f1806j;
            if (i4 == 0 && i5 == 0) {
                q2.b(-1);
            } else {
                q2.b(i4);
            }
            this.f1805i = i3;
            this.f1804h = C0114d.j(iArr, i3) + i3;
            int i6 = i3 + 1;
            this.f1803g = i6;
            this.f1808l = C0114d.r(iArr, i3);
            this.f1809m = i3 >= this.f1799c - 1 ? this.f1801e : C0114d.i(iArr, i6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f1803g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.f1805i);
        sb.append(", end=");
        return B.j.i(sb, this.f1804h, ')');
    }
}
