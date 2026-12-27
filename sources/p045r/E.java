package p045r;

import F1.j;
import G.O;
import J.C0114d;
import J.C0135n0;
import J.Z;
import V.m;
import p031l0.c;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0521t;
import p046r0.J;
import p046r0.P;
import p049s0.e;
import p049s0.f;
import p049s0.g;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0521t, e, m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f6138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0135n0 f6139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f6140d;

    public E(V v2) {
        this.f6138b = v2;
        Z z2 = Z.f1892m;
        this.f6139c = C0114d.M(v2, z2);
        this.f6140d = C0114d.M(v2, z2);
    }

    @Override // p046r0.InterfaceC0521t
    public final I d(J j2, G g2, long j3) {
        C0135n0 c0135n0 = this.f6139c;
        int iD = ((V) c0135n0.getValue()).d(j2, j2.getLayoutDirection());
        int iA = ((V) c0135n0.getValue()).a(j2);
        int iB = ((V) c0135n0.getValue()).b(j2, j2.getLayoutDirection()) + iD;
        int iC = ((V) c0135n0.getValue()).c(j2) + iA;
        P pE = g2.e(c.K(-iB, -iC, j3));
        return j2.x(c.n(j3, pE.f6274h + iB), c.m(j3, pE.f6275i + iC), u.f6912h, new O(pE, iD, iA, 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof E) {
            return j.a(((E) obj).f6138b, this.f6138b);
        }
        return false;
    }

    @Override // p049s0.e
    public final g getKey() {
        return Y.a;
    }

    @Override // p049s0.e
    public final Object getValue() {
        return (V) this.f6140d.getValue();
    }

    public final int hashCode() {
        return this.f6138b.hashCode();
    }

    public final void j(f fVar) {
        V v2 = (V) fVar.a(Y.a);
        V v3 = this.f6138b;
        this.f6139c.setValue(new C0502z(v3, v2));
        this.f6140d.setValue(new S(v2, v3));
    }
}
