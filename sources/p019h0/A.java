package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class A extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4658c;

    public A(float f2) {
        super(3, false, false);
        this.f4658c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && Float.compare(this.f4658c, ((A) obj).f4658c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4658c);
    }

    public final String toString() {
        return j.h(new StringBuilder("VerticalTo(y="), this.f4658c, ')');
    }
}
