package p045r;

import B.j;
import O0.e;
import O0.k;

/* JADX INFO: loaded from: classes.dex */
public final class J {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6155d;

    public J(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.f6153b = f3;
        this.f6154c = f4;
        this.f6155d = f5;
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative".toString());
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative".toString());
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative".toString());
        }
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative".toString());
        }
    }

    public final float a(k kVar) {
        return kVar == k.f2388h ? this.a : this.f6154c;
    }

    public final float b(k kVar) {
        return kVar == k.f2388h ? this.f6154c : this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return e.a(this.a, j2.a) && e.a(this.f6153b, j2.f6153b) && e.a(this.f6154c, j2.f6154c) && e.a(this.f6155d, j2.f6155d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f6155d) + j.a(this.f6154c, j.a(this.f6153b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) e.b(this.a)) + ", top=" + ((Object) e.b(this.f6153b)) + ", end=" + ((Object) e.b(this.f6154c)) + ", bottom=" + ((Object) e.b(this.f6155d)) + ')';
    }
}
