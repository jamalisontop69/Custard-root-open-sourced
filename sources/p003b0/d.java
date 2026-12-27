package p003b0;

import B.j;
import S0.h;
import S1.b;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f4365e = new d(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4368d;

    public d(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.f4366b = f3;
        this.f4367c = f4;
        this.f4368d = f5;
    }

    public final boolean a(long j2) {
        return c.d(j2) >= this.a && c.d(j2) < this.f4367c && c.e(j2) >= this.f4366b && c.e(j2) < this.f4368d;
    }

    public final long b() {
        return b.v((d() / 2.0f) + this.a, (c() / 2.0f) + this.f4366b);
    }

    public final float c() {
        return this.f4368d - this.f4366b;
    }

    public final float d() {
        return this.f4367c - this.a;
    }

    public final d e(d dVar) {
        return new d(Math.max(this.a, dVar.a), Math.max(this.f4366b, dVar.f4366b), Math.min(this.f4367c, dVar.f4367c), Math.min(this.f4368d, dVar.f4368d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.a, dVar.a) == 0 && Float.compare(this.f4366b, dVar.f4366b) == 0 && Float.compare(this.f4367c, dVar.f4367c) == 0 && Float.compare(this.f4368d, dVar.f4368d) == 0;
    }

    public final boolean f() {
        return this.a >= this.f4367c || this.f4366b >= this.f4368d;
    }

    public final boolean g(d dVar) {
        return this.f4367c > dVar.a && dVar.f4367c > this.a && this.f4368d > dVar.f4366b && dVar.f4368d > this.f4366b;
    }

    public final d h(float f2, float f3) {
        return new d(this.a + f2, this.f4366b + f3, this.f4367c + f2, this.f4368d + f3);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4368d) + j.a(this.f4367c, j.a(this.f4366b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final d i(long j2) {
        return new d(c.d(j2) + this.a, c.e(j2) + this.f4366b, c.d(j2) + this.f4367c, c.e(j2) + this.f4368d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + h.S(this.a) + ", " + h.S(this.f4366b) + ", " + h.S(this.f4367c) + ", " + h.S(this.f4368d) + ')';
    }
}
