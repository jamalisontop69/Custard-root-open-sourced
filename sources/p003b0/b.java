package p003b0;

import S0.h;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4364d;

    public final void a(float f2, float f3, float f4, float f5) {
        this.a = Math.max(f2, this.a);
        this.f4362b = Math.max(f3, this.f4362b);
        this.f4363c = Math.min(f4, this.f4363c);
        this.f4364d = Math.min(f5, this.f4364d);
    }

    public final boolean b() {
        return this.a >= this.f4363c || this.f4362b >= this.f4364d;
    }

    public final String toString() {
        return "MutableRect(" + h.S(this.a) + ", " + h.S(this.f4362b) + ", " + h.S(this.f4363c) + ", " + h.S(this.f4364d) + ')';
    }
}
