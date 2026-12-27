package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class l extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4790c;

    public l(float f2) {
        super(3, false, false);
        this.f4790c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f4790c, ((l) obj).f4790c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4790c);
    }

    public final String toString() {
        return j.h(new StringBuilder("HorizontalTo(x="), this.f4790c, ')');
    }
}
