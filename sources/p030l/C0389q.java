package p030l;

import B.j;

/* JADX INFO: renamed from: l.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0389q extends AbstractC0390s {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5297c;

    public C0389q(float f2, float f3, float f4) {
        this.a = f2;
        this.f5296b = f3;
        this.f5297c = f4;
    }

    @Override // p030l.AbstractC0390s
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.f5296b;
        }
        if (i2 != 2) {
            return 0.0f;
        }
        return this.f5297c;
    }

    @Override // p030l.AbstractC0390s
    public final int b() {
        return 3;
    }

    @Override // p030l.AbstractC0390s
    public final AbstractC0390s c() {
        return new C0389q(0.0f, 0.0f, 0.0f);
    }

    @Override // p030l.AbstractC0390s
    public final void d() {
        this.a = 0.0f;
        this.f5296b = 0.0f;
        this.f5297c = 0.0f;
    }

    @Override // p030l.AbstractC0390s
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.a = f2;
        } else if (i2 == 1) {
            this.f5296b = f2;
        } else {
            if (i2 != 2) {
                return;
            }
            this.f5297c = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0389q) {
            C0389q c0389q = (C0389q) obj;
            if (c0389q.a == this.a && c0389q.f5296b == this.f5296b && c0389q.f5297c == this.f5297c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5297c) + j.a(this.f5296b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.a + ", v2 = " + this.f5296b + ", v3 = " + this.f5297c;
    }
}
