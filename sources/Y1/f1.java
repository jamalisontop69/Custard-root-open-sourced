package Y1;

import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3629k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f3630l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f3631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f3632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f3633o;

    public f1(String str, String str2, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.a = str;
        this.f3620b = str2;
        this.f3621c = j2;
        this.f3622d = j3;
        this.f3623e = j4;
        this.f3624f = j5;
        this.f3625g = j6;
        this.f3626h = j7;
        this.f3627i = j8;
        this.f3628j = j9;
        this.f3629k = j10;
        this.f3630l = j11;
        this.f3631m = j12;
        this.f3632n = j13;
        this.f3633o = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return F1.j.a(this.a, f1Var.a) && F1.j.a(this.f3620b, f1Var.f3620b) && C0316s.c(this.f3621c, f1Var.f3621c) && C0316s.c(this.f3622d, f1Var.f3622d) && C0316s.c(this.f3623e, f1Var.f3623e) && C0316s.c(this.f3624f, f1Var.f3624f) && C0316s.c(this.f3625g, f1Var.f3625g) && C0316s.c(this.f3626h, f1Var.f3626h) && C0316s.c(this.f3627i, f1Var.f3627i) && C0316s.c(this.f3628j, f1Var.f3628j) && C0316s.c(this.f3629k, f1Var.f3629k) && C0316s.c(this.f3630l, f1Var.f3630l) && C0316s.c(this.f3631m, f1Var.f3631m) && C0316s.c(this.f3632n, f1Var.f3632n) && C0316s.c(this.f3633o, f1Var.f3633o);
    }

    public final int hashCode() {
        int iC = B.j.c(this.a.hashCode() * 31, 31, this.f3620b);
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f3633o) + B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(B.j.b(iC, 31, this.f3621c), 31, this.f3622d), 31, this.f3623e), 31, this.f3624f), 31, this.f3625g), 31, this.f3626h), 31, this.f3627i), 31, this.f3628j), 31, this.f3629k), 31, this.f3630l), 31, this.f3631m), 31, this.f3632n);
    }

    public final String toString() {
        return "TiraPalette(id=" + this.a + ", label=" + this.f3620b + ", background=" + C0316s.i(this.f3621c) + ", cocoa=" + C0316s.i(this.f3622d) + ", card=" + C0316s.i(this.f3623e) + ", cardHigh=" + C0316s.i(this.f3624f) + ", outline=" + C0316s.i(this.f3625g) + ", primary=" + C0316s.i(this.f3626h) + ", primaryDim=" + C0316s.i(this.f3627i) + ", primarySoft=" + C0316s.i(this.f3628j) + ", onPrimary=" + C0316s.i(this.f3629k) + ", amber=" + C0316s.i(this.f3630l) + ", blue=" + C0316s.i(this.f3631m) + ", red=" + C0316s.i(this.f3632n) + ", textDim=" + C0316s.i(this.f3633o) + ")";
    }
}
