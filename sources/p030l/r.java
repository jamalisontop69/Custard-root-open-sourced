package p030l;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC0390s {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5300d;

    public r(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.f5298b = f3;
        this.f5299c = f4;
        this.f5300d = f5;
    }

    @Override // p030l.AbstractC0390s
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.f5298b;
        }
        if (i2 == 2) {
            return this.f5299c;
        }
        if (i2 != 3) {
            return 0.0f;
        }
        return this.f5300d;
    }

    @Override // p030l.AbstractC0390s
    public final int b() {
        return 4;
    }

    @Override // p030l.AbstractC0390s
    public final AbstractC0390s c() {
        return new r(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p030l.AbstractC0390s
    public final void d() {
        this.a = 0.0f;
        this.f5298b = 0.0f;
        this.f5299c = 0.0f;
        this.f5300d = 0.0f;
    }

    @Override // p030l.AbstractC0390s
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.a = f2;
            return;
        }
        if (i2 == 1) {
            this.f5298b = f2;
        } else if (i2 == 2) {
            this.f5299c = f2;
        } else {
            if (i2 != 3) {
                return;
            }
            this.f5300d = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (rVar.a == this.a && rVar.f5298b == this.f5298b && rVar.f5299c == this.f5299c && rVar.f5300d == this.f5300d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5300d) + j.a(this.f5299c, j.a(this.f5298b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.a + ", v2 = " + this.f5298b + ", v3 = " + this.f5299c + ", v4 = " + this.f5300d;
    }
}
