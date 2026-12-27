package p006c0;

import B.j;
import p003b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M f4411d = new M();
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4413c;

    public M(long j2, long j3, float f2) {
        this.a = j2;
        this.f4412b = j3;
        this.f4413c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m2 = (M) obj;
        return C0316s.c(this.a, m2.a) && c.b(this.f4412b, m2.f4412b) && this.f4413c == m2.f4413c;
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Float.hashCode(this.f4413c) + j.b(Long.hashCode(this.a) * 31, 31, this.f4412b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        j.n(this.a, sb, ", offset=");
        sb.append((Object) c.j(this.f4412b));
        sb.append(", blurRadius=");
        return j.h(sb, this.f4413c, ')');
    }

    public /* synthetic */ M() {
        this(I.d(4278190080L), 0L, 0.0f);
    }
}
