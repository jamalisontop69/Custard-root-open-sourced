package androidx.compose.foundation.gestures;

import V.n;
import p033m.h0;
import p037n0.F;
import p039o.C0437e;
import p039o.C0449k;
import p039o.C0453m;
import p039o.C0454m0;
import p039o.C0469u0;
import p039o.InterfaceC0435d;
import p039o.InterfaceC0456n0;
import p039o.N;
import p039o.X;
import p044q.j;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0456n0 f4034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f4035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f4036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0453m f4039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f4040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0435d f4041i;

    public ScrollableElement(h0 h0Var, InterfaceC0435d interfaceC0435d, C0453m c0453m, N n2, InterfaceC0456n0 interfaceC0456n0, j jVar, boolean z2, boolean z3) {
        this.f4034b = interfaceC0456n0;
        this.f4035c = n2;
        this.f4036d = h0Var;
        this.f4037e = z2;
        this.f4038f = z3;
        this.f4039g = c0453m;
        this.f4040h = jVar;
        this.f4041i = interfaceC0435d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return F1.j.a(this.f4034b, scrollableElement.f4034b) && this.f4035c == scrollableElement.f4035c && F1.j.a(this.f4036d, scrollableElement.f4036d) && this.f4037e == scrollableElement.f4037e && this.f4038f == scrollableElement.f4038f && F1.j.a(this.f4039g, scrollableElement.f4039g) && F1.j.a(this.f4040h, scrollableElement.f4040h) && F1.j.a(this.f4041i, scrollableElement.f4041i);
    }

    public final int hashCode() {
        int iHashCode = (this.f4035c.hashCode() + (this.f4034b.hashCode() * 31)) * 31;
        h0 h0Var = this.f4036d;
        int iD = B.j.d(B.j.d((iHashCode + (h0Var != null ? h0Var.hashCode() : 0)) * 31, 31, this.f4037e), 31, this.f4038f);
        C0453m c0453m = this.f4039g;
        int iHashCode2 = (iD + (c0453m != null ? c0453m.hashCode() : 0)) * 31;
        j jVar = this.f4040h;
        int iHashCode3 = (iHashCode2 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        InterfaceC0435d interfaceC0435d = this.f4041i;
        return iHashCode3 + (interfaceC0435d != null ? interfaceC0435d.hashCode() : 0);
    }

    @Override // p052t0.Q
    public final n j() {
        boolean z2 = this.f4037e;
        boolean z3 = this.f4038f;
        InterfaceC0456n0 interfaceC0456n0 = this.f4034b;
        return new C0454m0(this.f4036d, this.f4041i, this.f4039g, this.f4035c, interfaceC0456n0, this.f4040h, z2, z3);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        boolean z2;
        F f2;
        C0454m0 c0454m0 = (C0454m0) nVar;
        boolean z3 = c0454m0.f6028y;
        boolean z4 = this.f4037e;
        boolean z5 = true;
        boolean z6 = false;
        if (z3 != z4) {
            c0454m0.f6021K.f5955i = z4;
            c0454m0.f6018H.f5927u = z4;
            z2 = true;
        } else {
            z2 = false;
        }
        C0453m c0453m = this.f4039g;
        C0453m c0453m2 = c0453m == null ? c0454m0.f6019I : c0453m;
        C0469u0 c0469u0 = c0454m0.f6020J;
        InterfaceC0456n0 interfaceC0456n0 = c0469u0.a;
        InterfaceC0456n0 interfaceC0456n1 = this.f4034b;
        if (!F1.j.a(interfaceC0456n0, interfaceC0456n1)) {
            c0469u0.a = interfaceC0456n1;
            z6 = true;
        }
        h0 h0Var = this.f4036d;
        c0469u0.f6063b = h0Var;
        N n2 = c0469u0.f6065d;
        N n3 = this.f4035c;
        if (n2 != n3) {
            c0469u0.f6065d = n3;
            z6 = true;
        }
        boolean z7 = c0469u0.f6066e;
        boolean z8 = this.f4038f;
        if (z7 != z8) {
            c0469u0.f6066e = z8;
            z6 = true;
        }
        c0469u0.f6064c = c0453m2;
        c0469u0.f6067f = c0454m0.f6017G;
        C0449k c0449k = c0454m0.f6022L;
        c0449k.f5994u = n3;
        c0449k.f5996w = z8;
        c0449k.f5997x = this.f4041i;
        c0454m0.E = h0Var;
        c0454m0.f6016F = c0453m;
        X x2 = a.a;
        C0437e c0437e = C0437e.f5960k;
        N n4 = c0469u0.f6065d;
        N n5 = N.f5872h;
        if (n4 != n5) {
            n5 = N.f5873i;
        }
        c0454m0.f6027x = c0437e;
        if (c0454m0.f6028y != z4) {
            c0454m0.f6028y = z4;
            if (!z4) {
                c0454m0.O0();
                F f3 = c0454m0.D;
                if (f3 != null) {
                    c0454m0.J0(f3);
                }
                c0454m0.D = null;
            }
            z6 = true;
        }
        j jVar = c0454m0.f6029z;
        j jVar2 = this.f4040h;
        if (!F1.j.a(jVar, jVar2)) {
            c0454m0.O0();
            c0454m0.f6029z = jVar2;
        }
        if (c0454m0.f6026w != n5) {
            c0454m0.f6026w = n5;
        } else {
            z5 = z6;
        }
        if (z5 && (f2 = c0454m0.D) != null) {
            f2.K0();
        }
        if (z2) {
            c0454m0.f6024N = null;
            c0454m0.f6025O = null;
            AbstractC0534f.o(c0454m0);
        }
    }
}
