package p045r;

import F1.j;
import F1.s;
import O0.a;
import V.c;
import java.util.List;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.J;
import p046r0.P;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class r implements H {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6235b;

    public r(c cVar, boolean z2) {
        this.a = cVar;
        this.f6235b = z2;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        int iJ;
        int i2;
        P pE;
        boolean zIsEmpty = list.isEmpty();
        u uVar = u.f6912h;
        if (zIsEmpty) {
            return j2.x(a.j(j3), a.i(j3), uVar, C0490m.f6216k);
        }
        long jA = this.f6235b ? j3 : a.a(j3, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            G g2 = (G) list.get(0);
            Object objN = g2.N();
            C0489l c0489l = objN instanceof C0489l ? (C0489l) objN : null;
            if (c0489l != null ? c0489l.f6214v : false) {
                iJ = a.j(j3);
                i2 = a.i(j3);
                int iJ2 = a.j(j3);
                int i3 = a.i(j3);
                if (!(iJ2 >= 0 && i3 >= 0)) {
                    p031l0.c.R("width(" + iJ2 + ") and height(" + i3 + ") must be >= 0");
                    throw null;
                }
                pE = g2.e(p031l0.c.p(iJ2, iJ2, i3, i3));
            } else {
                pE = g2.e(jA);
                iJ = Math.max(a.j(j3), pE.f6274h);
                i2 = Math.max(a.i(j3), pE.f6275i);
            }
            int i4 = iJ;
            int i5 = i2;
            return j2.x(i4, i5, uVar, new C0493p(pE, g2, j2, i4, i5, this));
        }
        P[] pArr = new P[list.size()];
        s sVar = new s();
        sVar.f803h = a.j(j3);
        s sVar2 = new s();
        sVar2.f803h = a.i(j3);
        int size = list.size();
        boolean z2 = false;
        for (int i6 = 0; i6 < size; i6++) {
            G g3 = (G) list.get(i6);
            Object objN2 = g3.N();
            C0489l c0489l2 = objN2 instanceof C0489l ? (C0489l) objN2 : null;
            if (c0489l2 != null ? c0489l2.f6214v : false) {
                z2 = true;
            } else {
                P pE2 = g3.e(jA);
                pArr[i6] = pE2;
                sVar.f803h = Math.max(sVar.f803h, pE2.f6274h);
                sVar2.f803h = Math.max(sVar2.f803h, pE2.f6275i);
            }
        }
        if (z2) {
            int i7 = sVar.f803h;
            int i8 = i7 != Integer.MAX_VALUE ? i7 : 0;
            int i9 = sVar2.f803h;
            long jA2 = p031l0.c.a(i8, i7, i9 != Integer.MAX_VALUE ? i9 : 0, i9);
            int size2 = list.size();
            for (int i10 = 0; i10 < size2; i10++) {
                G g4 = (G) list.get(i10);
                Object objN3 = g4.N();
                C0489l c0489l3 = objN3 instanceof C0489l ? (C0489l) objN3 : null;
                if (c0489l3 != null ? c0489l3.f6214v : false) {
                    pArr[i10] = g4.e(jA2);
                }
            }
        }
        return j2.x(sVar.f803h, sVar2.f803h, uVar, new C0494q(pArr, list, j2, sVar, sVar2, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return j.a(this.a, rVar.a) && this.f6235b == rVar.f6235b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6235b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.f6235b + ')';
    }
}
