package G;

/* JADX INFO: renamed from: G.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0092s {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1235e;

    public C0092s(float f2, float f3, float f4, float f5, float f6) {
        this.a = f2;
        this.f1232b = f3;
        this.f1233c = f4;
        this.f1234d = f5;
        this.f1235e = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0092s)) {
            return false;
        }
        C0092s c0092s = (C0092s) obj;
        return O0.e.a(this.a, c0092s.a) && O0.e.a(this.f1232b, c0092s.f1232b) && O0.e.a(this.f1233c, c0092s.f1233c) && O0.e.a(this.f1234d, c0092s.f1234d) && O0.e.a(this.f1235e, c0092s.f1235e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f1235e) + B.j.a(this.f1234d, B.j.a(this.f1233c, B.j.a(this.f1232b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }
}
