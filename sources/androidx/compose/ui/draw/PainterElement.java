package androidx.compose.ui.draw;

import F1.j;
import V.c;
import V.n;
import Z.i;
import p003b0.f;
import p006c0.C0310l;
import p016g0.b;
import p046r0.K;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class PainterElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f4154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f4155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0310l f4157g;

    public PainterElement(b bVar, boolean z2, c cVar, K k2, float f2, C0310l c0310l) {
        this.f4152b = bVar;
        this.f4153c = z2;
        this.f4154d = cVar;
        this.f4155e = k2;
        this.f4156f = f2;
        this.f4157g = c0310l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return j.a(this.f4152b, painterElement.f4152b) && this.f4153c == painterElement.f4153c && j.a(this.f4154d, painterElement.f4154d) && j.a(this.f4155e, painterElement.f4155e) && Float.compare(this.f4156f, painterElement.f4156f) == 0 && j.a(this.f4157g, painterElement.f4157g);
    }

    public final int hashCode() {
        int iA = B.j.a(this.f4156f, (this.f4155e.hashCode() + ((this.f4154d.hashCode() + B.j.d(this.f4152b.hashCode() * 31, 31, this.f4153c)) * 31)) * 31, 31);
        C0310l c0310l = this.f4157g;
        return iA + (c0310l == null ? 0 : c0310l.hashCode());
    }

    @Override // p052t0.Q
    public final n j() {
        i iVar = new i();
        iVar.f3911u = this.f4152b;
        iVar.f3912v = this.f4153c;
        iVar.f3913w = this.f4154d;
        iVar.f3914x = this.f4155e;
        iVar.f3915y = this.f4156f;
        iVar.f3916z = this.f4157g;
        return iVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        i iVar = (i) nVar;
        boolean z2 = iVar.f3912v;
        b bVar = this.f4152b;
        boolean z3 = this.f4153c;
        boolean z4 = z2 != z3 || (z3 && !f.a(iVar.f3911u.d(), bVar.d()));
        iVar.f3911u = bVar;
        iVar.f3912v = z3;
        iVar.f3913w = this.f4154d;
        iVar.f3914x = this.f4155e;
        iVar.f3915y = this.f4156f;
        iVar.f3916z = this.f4157g;
        if (z4) {
            AbstractC0534f.n(iVar);
        }
        AbstractC0534f.m(iVar);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f4152b + ", sizeToIntrinsics=" + this.f4153c + ", alignment=" + this.f4154d + ", contentScale=" + this.f4155e + ", alpha=" + this.f4156f + ", colorFilter=" + this.f4157g + ')';
    }
}
