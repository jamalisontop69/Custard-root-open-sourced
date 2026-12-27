package p066y;

import E1.a;
import F1.j;
import I0.G;
import J.H;
import p030l.AbstractC0382j;
import p046r0.I;
import p046r0.InterfaceC0521t;
import p046r0.P;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0521t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0 f7530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f7532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7533e;

    public J(p0 p0Var, int i2, G g2, a aVar) {
        this.f7530b = p0Var;
        this.f7531c = i2;
        this.f7532d = g2;
        this.f7533e = aVar;
    }

    @Override // p046r0.InterfaceC0521t
    public final I d(p046r0.J j2, p046r0.G g2, long j3) {
        P pE = g2.e(g2.R(O0.a.g(j3)) < O0.a.h(j3) ? j3 : O0.a.a(j3, 0, Integer.MAX_VALUE, 0, 0, 13));
        int iMin = Math.min(pE.f6274h, O0.a.h(j3));
        return j2.x(iMin, pE.f6275i, u.f6912h, new H(j2, this, pE, iMin, 4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return j.a(this.f7530b, j2.f7530b) && this.f7531c == j2.f7531c && j.a(this.f7532d, j2.f7532d) && j.a(this.f7533e, j2.f7533e);
    }

    public final int hashCode() {
        return this.f7533e.hashCode() + ((this.f7532d.hashCode() + AbstractC0382j.a(this.f7531c, this.f7530b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f7530b + ", cursorOffset=" + this.f7531c + ", transformedText=" + this.f7532d + ", textLayoutResultProvider=" + this.f7533e + ')';
    }
}
