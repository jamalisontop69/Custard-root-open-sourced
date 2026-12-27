package p003b0;

import B.j;
import S0.h;
import S1.b;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4375h;

    static {
        long j2 = a.a;
        b.m(a.b(j2), a.c(j2));
    }

    public e(float f2, float f3, float f4, float f5, long j2, long j3, long j4, long j5) {
        this.a = f2;
        this.f4369b = f3;
        this.f4370c = f4;
        this.f4371d = f5;
        this.f4372e = j2;
        this.f4373f = j3;
        this.f4374g = j4;
        this.f4375h = j5;
    }

    public final float a() {
        return this.f4371d - this.f4369b;
    }

    public final float b() {
        return this.f4370c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.a, eVar.a) == 0 && Float.compare(this.f4369b, eVar.f4369b) == 0 && Float.compare(this.f4370c, eVar.f4370c) == 0 && Float.compare(this.f4371d, eVar.f4371d) == 0 && a.a(this.f4372e, eVar.f4372e) && a.a(this.f4373f, eVar.f4373f) && a.a(this.f4374g, eVar.f4374g) && a.a(this.f4375h, eVar.f4375h);
    }

    public final int hashCode() {
        int iA = j.a(this.f4371d, j.a(this.f4370c, j.a(this.f4369b, Float.hashCode(this.a) * 31, 31), 31), 31);
        int i2 = a.f4361b;
        return Long.hashCode(this.f4375h) + j.b(j.b(j.b(iA, 31, this.f4372e), 31, this.f4373f), 31, this.f4374g);
    }

    public final String toString() {
        String str = h.S(this.a) + ", " + h.S(this.f4369b) + ", " + h.S(this.f4370c) + ", " + h.S(this.f4371d);
        long j2 = this.f4372e;
        long j3 = this.f4373f;
        boolean zA = a.a(j2, j3);
        long j4 = this.f4374g;
        long j5 = this.f4375h;
        if (!zA || !a.a(j3, j4) || !a.a(j4, j5)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.d(j2)) + ", topRight=" + ((Object) a.d(j3)) + ", bottomRight=" + ((Object) a.d(j4)) + ", bottomLeft=" + ((Object) a.d(j5)) + ')';
        }
        if (a.b(j2) == a.c(j2)) {
            return "RoundRect(rect=" + str + ", radius=" + h.S(a.b(j2)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + h.S(a.b(j2)) + ", y=" + h.S(a.c(j2)) + ')';
    }
}
