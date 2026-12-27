package F;

/* JADX INFO: renamed from: F.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0060h {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f710d;

    public C0060h(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.f708b = f3;
        this.f709c = f4;
        this.f710d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0060h)) {
            return false;
        }
        C0060h c0060h = (C0060h) obj;
        return this.a == c0060h.a && this.f708b == c0060h.f708b && this.f709c == c0060h.f709c && this.f710d == c0060h.f710d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f710d) + B.j.a(this.f709c, B.j.a(this.f708b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.a);
        sb.append(", focusedAlpha=");
        sb.append(this.f708b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f709c);
        sb.append(", pressedAlpha=");
        return B.j.h(sb, this.f710d, ')');
    }
}
