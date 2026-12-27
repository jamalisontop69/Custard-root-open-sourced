package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class t extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4818c;

    public t(float f2) {
        super(3, false, false);
        this.f4818c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Float.compare(this.f4818c, ((t) obj).f4818c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4818c);
    }

    public final String toString() {
        return j.h(new StringBuilder("RelativeHorizontalTo(dx="), this.f4818c, ')');
    }
}
