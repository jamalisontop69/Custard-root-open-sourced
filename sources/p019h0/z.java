package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class z extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4833c;

    public z(float f2) {
        super(3, false, false);
        this.f4833c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Float.compare(this.f4833c, ((z) obj).f4833c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4833c);
    }

    public final String toString() {
        return j.h(new StringBuilder("RelativeVerticalTo(dy="), this.f4833c, ')');
    }
}
