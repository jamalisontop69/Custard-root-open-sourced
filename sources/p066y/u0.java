package p066y;

import E1.a;
import F1.j;
import I0.G;
import J.H;
import p030l.AbstractC0382j;
import p046r0.I;
import p046r0.InterfaceC0521t;
import p046r0.J;
import p046r0.P;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements InterfaceC0521t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f7823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f7825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7826e;

    public u0(p0 p0Var, int i2, G g2, a aVar) {
        this.f7823b = p0Var;
        this.f7824c = i2;
        this.f7825d = g2;
        this.f7826e = aVar;
    }

    @Override // p046r0.InterfaceC0521t
    public final I d(J j2, p046r0.G g2, long j3) {
        P pE = g2.e(O0.a.a(j3, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(pE.f6275i, O0.a.g(j3));
        return j2.x(pE.f6274h, iMin, u.f6912h, new H(j2, this, pE, iMin, 5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return j.a(this.f7823b, u0Var.f7823b) && this.f7824c == u0Var.f7824c && j.a(this.f7825d, u0Var.f7825d) && j.a(this.f7826e, u0Var.f7826e);
    }

    public final int hashCode() {
        return this.f7826e.hashCode() + ((this.f7825d.hashCode() + AbstractC0382j.a(this.f7824c, this.f7823b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f7823b + ", cursorOffset=" + this.f7824c + ", transformedText=" + this.f7825d + ", textLayoutResultProvider=" + this.f7826e + ')';
    }
}
