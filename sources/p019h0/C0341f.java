package p019h0;

import F1.j;
import H0.a;
import O0.e;
import p006c0.C0316s;
import p006c0.I;
import p030l.AbstractC0382j;

/* JADX INFO: renamed from: h0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0341f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f4744k = new a(17, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f4745l;
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f4750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4754j;

    public C0341f(String str, float f2, float f3, float f4, float f5, F f6, long j2, int i2, boolean z2) {
        int i3;
        synchronized (f4744k) {
            i3 = f4745l;
            f4745l = i3 + 1;
        }
        this.a = str;
        this.f4746b = f2;
        this.f4747c = f3;
        this.f4748d = f4;
        this.f4749e = f5;
        this.f4750f = f6;
        this.f4751g = j2;
        this.f4752h = i2;
        this.f4753i = z2;
        this.f4754j = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0341f)) {
            return false;
        }
        C0341f c0341f = (C0341f) obj;
        return j.a(this.a, c0341f.a) && e.a(this.f4746b, c0341f.f4746b) && e.a(this.f4747c, c0341f.f4747c) && this.f4748d == c0341f.f4748d && this.f4749e == c0341f.f4749e && j.a(this.f4750f, c0341f.f4750f) && C0316s.c(this.f4751g, c0341f.f4751g) && I.n(this.f4752h, c0341f.f4752h) && this.f4753i == c0341f.f4753i;
    }

    public final int hashCode() {
        int iHashCode = (this.f4750f.hashCode() + B.j.a(this.f4749e, B.j.a(this.f4748d, B.j.a(this.f4747c, B.j.a(this.f4746b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i2 = C0316s.f4450h;
        return Boolean.hashCode(this.f4753i) + AbstractC0382j.a(this.f4752h, B.j.b(iHashCode, 31, this.f4751g), 31);
    }
}
