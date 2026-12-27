package p019h0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class p extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4802f;

    public p(float f2, float f3, float f4, float f5) {
        super(2, true, false);
        this.f4799c = f2;
        this.f4800d = f3;
        this.f4801e = f4;
        this.f4802f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f4799c, pVar.f4799c) == 0 && Float.compare(this.f4800d, pVar.f4800d) == 0 && Float.compare(this.f4801e, pVar.f4801e) == 0 && Float.compare(this.f4802f, pVar.f4802f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4802f) + j.a(this.f4801e, j.a(this.f4800d, Float.hashCode(this.f4799c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f4799c);
        sb.append(", y1=");
        sb.append(this.f4800d);
        sb.append(", x2=");
        sb.append(this.f4801e);
        sb.append(", y2=");
        return j.h(sb, this.f4802f, ')');
    }
}
