package p006c0;

/* JADX INFO: loaded from: classes.dex */
public final class P extends AbstractC0313o {
    public final long a;

    public P(long j2) {
        this.a = j2;
    }

    @Override // p006c0.AbstractC0313o
    public final void a(float f2, long j2, C0305g c0305g) {
        c0305g.c(1.0f);
        long jB = this.a;
        if (f2 != 1.0f) {
            jB = C0316s.b(C0316s.d(jB) * f2, jB);
        }
        c0305g.e(jB);
        if (c0305g.f4435c != null) {
            c0305g.h(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof P) {
            return C0316s.c(this.a, ((P) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C0316s.i(this.a)) + ')';
    }
}
