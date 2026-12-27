package p019h0;

import F1.j;
import java.util.List;
import p006c0.AbstractC0313o;
import p006c0.I;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class J extends H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f4691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC0313o f4693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f4694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AbstractC0313o f4695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f4696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f4697o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f4699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f4700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f4701t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f4702u;

    public J(String str, List list, int i2, AbstractC0313o abstractC0313o, float f2, AbstractC0313o abstractC0313o2, float f3, float f4, int i3, int i4, float f5, float f6, float f7, float f8) {
        this.f4690h = str;
        this.f4691i = list;
        this.f4692j = i2;
        this.f4693k = abstractC0313o;
        this.f4694l = f2;
        this.f4695m = abstractC0313o2;
        this.f4696n = f3;
        this.f4697o = f4;
        this.p = i3;
        this.f4698q = i4;
        this.f4699r = f5;
        this.f4700s = f6;
        this.f4701t = f7;
        this.f4702u = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j2 = (J) obj;
            return j.a(this.f4690h, j2.f4690h) && j.a(this.f4693k, j2.f4693k) && this.f4694l == j2.f4694l && j.a(this.f4695m, j2.f4695m) && this.f4696n == j2.f4696n && this.f4697o == j2.f4697o && I.q(this.p, j2.p) && I.r(this.f4698q, j2.f4698q) && this.f4699r == j2.f4699r && this.f4700s == j2.f4700s && this.f4701t == j2.f4701t && this.f4702u == j2.f4702u && this.f4692j == j2.f4692j && j.a(this.f4691i, j2.f4691i);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f4691i.hashCode() + (this.f4690h.hashCode() * 31)) * 31;
        AbstractC0313o abstractC0313o = this.f4693k;
        int iA = B.j.a(this.f4694l, (iHashCode + (abstractC0313o != null ? abstractC0313o.hashCode() : 0)) * 31, 31);
        AbstractC0313o abstractC0313o2 = this.f4695m;
        return Integer.hashCode(this.f4692j) + B.j.a(this.f4702u, B.j.a(this.f4701t, B.j.a(this.f4700s, B.j.a(this.f4699r, AbstractC0382j.a(this.f4698q, AbstractC0382j.a(this.p, B.j.a(this.f4697o, B.j.a(this.f4696n, (iA + (abstractC0313o2 != null ? abstractC0313o2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
