package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class q extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4804d;

    public q(float f2, float f3) {
        super(1, false, true);
        this.f4803c = f2;
        this.f4804d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f4803c, qVar.f4803c) == 0 && Float.compare(this.f4804d, qVar.f4804d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4804d) + (Float.hashCode(this.f4803c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f4803c);
        sb.append(", y=");
        return j.h(sb, this.f4804d, ')');
    }
}
