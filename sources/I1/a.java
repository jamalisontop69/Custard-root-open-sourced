package I1;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1719b;

    public a(float f2, float f3) {
        this.a = f2;
        this.f1719b = f3;
    }

    public static boolean b(Float f2, Float f3) {
        return f2.floatValue() <= f3.floatValue();
    }

    public final boolean a() {
        return this.a > this.f1719b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!a() || !((a) obj).a()) {
                a aVar = (a) obj;
                if (this.a != aVar.a || this.f1719b != aVar.f1719b) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return Float.hashCode(this.f1719b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return this.a + ".." + this.f1719b;
    }
}
