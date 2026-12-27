package p063x;

import O0.b;
import p003b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {
    public final float a;

    public c(float f2) {
        this.a = f2;
        if (f2 < 0.0f || f2 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p063x.a
    public final float a(long j2, b bVar) {
        return (this.a / 100.0f) * f.c(j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.a, ((c) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
