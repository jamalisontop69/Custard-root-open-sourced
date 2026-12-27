package p016g0;

import K1.j;
import O0.h;
import p003b0.f;
import p006c0.C0304f;
import p006c0.C0310l;
import p006c0.I;
import p010e0.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0304f f4633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0310l f4639k;

    public a(C0304f c0304f) {
        int i2;
        int i3;
        long jD = j.d(c0304f.a.getWidth(), c0304f.a.getHeight());
        this.f4633e = c0304f;
        this.f4634f = 0L;
        this.f4635g = jD;
        this.f4636h = 1;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i2 = (int) (jD >> 32)) < 0 || (i3 = (int) (4294967295L & jD)) < 0 || i2 > c0304f.a.getWidth() || i3 > c0304f.a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.f4637i = jD;
        this.f4638j = 1.0f;
    }

    @Override // p016g0.b
    public final void a(float f2) {
        this.f4638j = f2;
    }

    @Override // p016g0.b
    public final void b(C0310l c0310l) {
        this.f4639k = c0310l;
    }

    @Override // p016g0.b
    public final long d() {
        return j.S(this.f4637i);
    }

    @Override // p016g0.b
    public final void e(d dVar) {
        long jD = j.d(Math.round(f.d(dVar.c())), Math.round(f.b(dVar.c())));
        float f2 = this.f4638j;
        C0310l c0310l = this.f4639k;
        d.G(dVar, this.f4633e, this.f4634f, this.f4635g, jD, f2, c0310l, this.f4636h, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return F1.j.a(this.f4633e, aVar.f4633e) && h.a(this.f4634f, aVar.f4634f) && O0.j.a(this.f4635g, aVar.f4635g) && I.p(this.f4636h, aVar.f4636h);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4636h) + B.j.b(B.j.b(this.f4633e.hashCode() * 31, 31, this.f4634f), 31, this.f4635g);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f4633e);
        sb.append(", srcOffset=");
        sb.append((Object) h.d(this.f4634f));
        sb.append(", srcSize=");
        sb.append((Object) O0.j.b(this.f4635g));
        sb.append(", filterQuality=");
        int i2 = this.f4636h;
        if (I.p(i2, 0)) {
            str = "None";
        } else if (I.p(i2, 1)) {
            str = "Low";
        } else if (I.p(i2, 2)) {
            str = "Medium";
        } else {
            str = I.p(i2, 3) ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
