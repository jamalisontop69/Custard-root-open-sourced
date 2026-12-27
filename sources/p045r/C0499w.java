package p045r;

import F1.j;
import O0.a;
import V.e;
import java.util.List;
import p031l0.c;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p053t1.u;

/* JADX INFO: renamed from: r.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0499w implements H, L {
    public final InterfaceC0485h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f6246b;

    public C0499w(InterfaceC0485h interfaceC0485h, e eVar) {
        this.a = interfaceC0485h;
        this.f6246b = eVar;
    }

    @Override // p046r0.H
    public final int a(InterfaceC0517o interfaceC0517o, List list, int i2) {
        int iQ = interfaceC0517o.q(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            G g2 = (G) list.get(i4);
            float fD = AbstractC0480c.d(AbstractC0480c.c(g2));
            int iF = g2.f(i2);
            if (fD == 0.0f) {
                i3 += iF;
            } else if (fD > 0.0f) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iF / fD));
            }
        }
        return ((list.size() - 1) * iQ) + Math.round(iMax * f2) + i3;
    }

    @Override // p045r.L
    public final void b(int i2, int[] iArr, int[] iArr2, J j2) {
        this.a.b(j2, i2, iArr, iArr2);
    }

    @Override // p046r0.H
    public final int c(InterfaceC0517o interfaceC0517o, List list, int i2) {
        int iQ = interfaceC0517o.q(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iQ, i2);
        int size = list.size();
        int iMax = 0;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            G g2 = (G) list.get(i3);
            float fD = AbstractC0480c.d(AbstractC0480c.c(g2));
            if (fD == 0.0f) {
                int iMin2 = Math.min(g2.f(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g2.s(iMin2));
            } else if (fD > 0.0f) {
                f2 += fD;
            }
        }
        int iRound = f2 == 0.0f ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f2);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            G g3 = (G) list.get(i4);
            float fD2 = AbstractC0480c.d(AbstractC0480c.c(g3));
            if (fD2 > 0.0f) {
                iMax = Math.max(iMax, g3.s(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        return AbstractC0480c.e(this, a.i(j3), a.j(j3), a.g(j3), a.h(j3), j2.q(this.a.a()), j2, list, new P[list.size()], list.size());
    }

    @Override // p045r.L
    public final int e(P p) {
        return p.f6274h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0499w)) {
            return false;
        }
        C0499w c0499w = (C0499w) obj;
        return j.a(this.a, c0499w.a) && j.a(this.f6246b, c0499w.f6246b);
    }

    @Override // p046r0.H
    public final int f(InterfaceC0517o interfaceC0517o, List list, int i2) {
        int iQ = interfaceC0517o.q(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            G g2 = (G) list.get(i4);
            float fD = AbstractC0480c.d(AbstractC0480c.c(g2));
            int iV = g2.V(i2);
            if (fD == 0.0f) {
                i3 += iV;
            } else if (fD > 0.0f) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iV / fD));
            }
        }
        return ((list.size() - 1) * iQ) + Math.round(iMax * f2) + i3;
    }

    @Override // p046r0.H
    public final int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
        int iQ = interfaceC0517o.q(this.a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iQ, i2);
        int size = list.size();
        int iMax = 0;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            G g2 = (G) list.get(i3);
            float fD = AbstractC0480c.d(AbstractC0480c.c(g2));
            if (fD == 0.0f) {
                int iMin2 = Math.min(g2.f(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g2.R(iMin2));
            } else if (fD > 0.0f) {
                f2 += fD;
            }
        }
        int iRound = f2 == 0.0f ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f2);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            G g3 = (G) list.get(i4);
            float fD2 = AbstractC0480c.d(AbstractC0480c.c(g3));
            if (fD2 > 0.0f) {
                iMax = Math.max(iMax, g3.R(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p045r.L
    public final I h(P[] pArr, J j2, int[] iArr, int i2, int i3) {
        return j2.x(i3, i2, u.f6912h, new C0498v(pArr, this, i3, j2, iArr));
    }

    public final int hashCode() {
        return this.f6246b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // p045r.L
    public final int i(P p) {
        return p.f6275i;
    }

    @Override // p045r.L
    public final long j(int i2, int i3, int i4, boolean z2) {
        if (!z2) {
            return c.a(0, i4, i2, i3);
        }
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int iH = c.h(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return c.a(Math.min(iH, 0), i4 != Integer.MAX_VALUE ? Math.min(iH, i4) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.f6246b + ')';
    }
}
