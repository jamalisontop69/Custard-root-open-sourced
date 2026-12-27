package p027k;

import F1.j;
import p030l.C;

/* JADX INFO: loaded from: classes.dex */
public final class J {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f5018b;

    public J(float f2, C c2) {
        this.a = f2;
        this.f5018b = c2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return Float.compare(this.a, j2.a) == 0 && j.a(this.f5018b, j2.f5018b);
    }

    public final int hashCode() {
        return this.f5018b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.a + ", animationSpec=" + this.f5018b + ')';
    }
}
