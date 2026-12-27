package androidx.compose.animation;

import F1.j;
import V.n;
import p027k.G;
import p027k.H;
import p027k.I;
import p027k.y;
import p030l.e0;
import p030l.k0;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f3984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f3985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f3986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I f3987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E1.a f3988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f3989g;

    public EnterExitTransitionElement(k0 k0Var, e0 e0Var, H h2, I i2, E1.a aVar, y yVar) {
        this.f3984b = k0Var;
        this.f3985c = e0Var;
        this.f3986d = h2;
        this.f3987e = i2;
        this.f3988f = aVar;
        this.f3989g = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return j.a(this.f3984b, enterExitTransitionElement.f3984b) && j.a(null, null) && j.a(null, null) && j.a(this.f3985c, enterExitTransitionElement.f3985c) && j.a(this.f3986d, enterExitTransitionElement.f3986d) && j.a(this.f3987e, enterExitTransitionElement.f3987e) && j.a(this.f3988f, enterExitTransitionElement.f3988f) && j.a(this.f3989g, enterExitTransitionElement.f3989g);
    }

    public final int hashCode() {
        int iHashCode = this.f3984b.hashCode() * 29791;
        e0 e0Var = this.f3985c;
        return this.f3989g.hashCode() + ((this.f3988f.hashCode() + ((this.f3987e.a.hashCode() + ((this.f3986d.a.hashCode() + ((iHashCode + (e0Var == null ? 0 : e0Var.hashCode())) * 31)) * 31)) * 31)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        H h2 = this.f3986d;
        I i2 = this.f3987e;
        return new G(this.f3984b, this.f3985c, h2, i2, this.f3988f, this.f3989g);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        G g2 = (G) nVar;
        g2.f5009u = this.f3984b;
        g2.f5010v = null;
        g2.f5011w = null;
        g2.f5012x = this.f3985c;
        g2.f5013y = this.f3986d;
        g2.f5014z = this.f3987e;
        g2.f5005A = this.f3988f;
        g2.f5006B = this.f3989g;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f3984b + ", sizeAnimation=null, offsetAnimation=null, slideAnimation=" + this.f3985c + ", enter=" + this.f3986d + ", exit=" + this.f3987e + ", isEnabled=" + this.f3988f + ", graphicsLayerBlock=" + this.f3989g + ')';
    }
}
