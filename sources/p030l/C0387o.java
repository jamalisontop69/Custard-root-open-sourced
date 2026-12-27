package p030l;

/* JADX INFO: renamed from: l.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0387o extends AbstractC0390s {
    public float a;

    public C0387o(float f2) {
        this.a = f2;
    }

    @Override // p030l.AbstractC0390s
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // p030l.AbstractC0390s
    public final int b() {
        return 1;
    }

    @Override // p030l.AbstractC0390s
    public final AbstractC0390s c() {
        return new C0387o(0.0f);
    }

    @Override // p030l.AbstractC0390s
    public final void d() {
        this.a = 0.0f;
    }

    @Override // p030l.AbstractC0390s
    public final void e(float f2, int i2) {
        if (i2 == 0) {
            this.a = f2;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0387o) && ((C0387o) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
