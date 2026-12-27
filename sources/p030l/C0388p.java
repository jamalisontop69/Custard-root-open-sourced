package p030l;

/* JADX INFO: renamed from: l.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0388p extends AbstractC0390s {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5287b;

    public C0388p(float f2, float f3) {
        this.a = f2;
        this.f5287b = f3;
    }

    @Override // p030l.AbstractC0390s
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        if (i2 != 1) {
            return 0.0f;
        }
        return this.f5287b;
    }

    @Override // p030l.AbstractC0390s
    public final int b() {
        return 2;
    }

    @Override // p030l.AbstractC0390s
    public final AbstractC0390s c() {
        return new C0388p(0.0f, 0.0f);
    }

    @Override // p030l.AbstractC0390s
    public final void d() {
        this.a = 0.0f;
        this.f5287b = 0.0f;
    }

    @Override // p030l.AbstractC0390s
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.a = f2;
        } else {
            if (i2 != 1) {
                return;
            }
            this.f5287b = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0388p) {
            C0388p c0388p = (C0388p) obj;
            if (c0388p.a == this.a && c0388p.f5287b == this.f5287b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5287b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.f5287b;
    }
}
