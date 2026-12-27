package S0;

/* JADX INFO: loaded from: classes.dex */
public final class C {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2758e;

    public C(boolean z2, boolean z3, boolean z4, int i2, boolean z5, boolean z6) {
        J.B b2 = o.a;
        int i3 = !z2 ? 262152 : 262144;
        i3 = i2 == 2 ? i3 | 8192 : i3;
        i3 = z6 ? i3 : i3 | 512;
        boolean z7 = i2 == 1;
        this.a = i3;
        this.f2755b = z7;
        this.f2756c = z3;
        this.f2757d = z4;
        this.f2758e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return this.a == c2.a && this.f2755b == c2.f2755b && this.f2756c == c2.f2756c && this.f2757d == c2.f2757d && this.f2758e == c2.f2758e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + B.j.d(B.j.d(B.j.d(B.j.d(this.a * 31, 31, this.f2755b), 31, this.f2756c), 31, this.f2757d), 31, this.f2758e);
    }
}
