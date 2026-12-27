package C0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N0.o f585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N0.g f587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N0.p f590i;

    public u(int i2, int i3, long j2, N0.o oVar, w wVar, N0.g gVar, int i4, int i5, N0.p pVar) {
        this.a = i2;
        this.f583b = i3;
        this.f584c = j2;
        this.f585d = oVar;
        this.f586e = wVar;
        this.f587f = gVar;
        this.f588g = i4;
        this.f589h = i5;
        this.f590i = pVar;
        if (O0.m.a(j2, O0.m.f2392c) || O0.m.c(j2) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + O0.m.c(j2) + ')').toString());
    }

    public final u a(u uVar) {
        if (uVar == null) {
            return this;
        }
        return v.a(this, uVar.a, uVar.f583b, uVar.f584c, uVar.f585d, uVar.f586e, uVar.f587f, uVar.f588g, uVar.f589h, uVar.f590i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return N0.i.a(this.a, uVar.a) && N0.k.a(this.f583b, uVar.f583b) && O0.m.a(this.f584c, uVar.f584c) && F1.j.a(this.f585d, uVar.f585d) && F1.j.a(this.f586e, uVar.f586e) && F1.j.a(this.f587f, uVar.f587f) && this.f588g == uVar.f588g && N0.d.a(this.f589h, uVar.f589h) && F1.j.a(this.f590i, uVar.f590i);
    }

    public final int hashCode() {
        int iA = AbstractC0382j.a(this.f583b, Integer.hashCode(this.a) * 31, 31);
        O0.n[] nVarArr = O0.m.f2391b;
        int iB = B.j.b(iA, 31, this.f584c);
        N0.o oVar = this.f585d;
        int iHashCode = (iB + (oVar != null ? oVar.hashCode() : 0)) * 31;
        w wVar = this.f586e;
        int iHashCode2 = (iHashCode + (wVar != null ? wVar.hashCode() : 0)) * 31;
        N0.g gVar = this.f587f;
        int iA2 = AbstractC0382j.a(this.f589h, AbstractC0382j.a(this.f588g, (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31), 31);
        N0.p pVar = this.f590i;
        return iA2 + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) N0.i.b(this.a)) + ", textDirection=" + ((Object) N0.k.b(this.f583b)) + ", lineHeight=" + ((Object) O0.m.d(this.f584c)) + ", textIndent=" + this.f585d + ", platformStyle=" + this.f586e + ", lineHeightStyle=" + this.f587f + ", lineBreak=" + ((Object) N0.e.a(this.f588g)) + ", hyphens=" + ((Object) N0.d.b(this.f589h)) + ", textMotion=" + this.f590i + ')';
    }
}
