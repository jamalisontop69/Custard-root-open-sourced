package p045r;

import F1.j;
import O0.a;
import V.f;
import java.io.Serializable;
import java.util.List;
import p031l0.c;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class O implements H, L {
    public final InterfaceC0483f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f6159b;

    public O(InterfaceC0483f interfaceC0483f, f fVar) {
        this.a = interfaceC0483f;
        this.f6159b = fVar;
    }

    @Override // p046r0.H
    public final int a(InterfaceC0517o interfaceC0517o, List list, int i2) {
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
                int iMin2 = Math.min(g2.R(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g2.f(iMin2));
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
                iMax = Math.max(iMax, g3.f(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p045r.L
    public final void b(int i2, int[] iArr, int[] iArr2, J j2) {
        this.a.c(j2, i2, iArr, j2.getLayoutDirection(), iArr2);
    }

    @Override // p046r0.H
    public final int c(InterfaceC0517o interfaceC0517o, List list, int i2) {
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
            int iS = g2.s(i2);
            if (fD == 0.0f) {
                i3 += iS;
            } else if (fD > 0.0f) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iS / fD));
            }
        }
        return ((list.size() - 1) * iQ) + Math.round(iMax * f2) + i3;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        return AbstractC0480c.e(this, a.j(j3), a.i(j3), a.h(j3), a.g(j3), j2.q(this.a.a()), j2, list, new P[list.size()], list.size());
    }

    @Override // p045r.L
    public final int e(P p) {
        return p.f6275i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o2 = (O) obj;
        return j.a(this.a, o2.a) && j.a(this.f6159b, o2.f6159b);
    }

    @Override // p046r0.H
    public final int f(InterfaceC0517o interfaceC0517o, List list, int i2) {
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
                int iMin2 = Math.min(g2.R(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, g2.V(iMin2));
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
                iMax = Math.max(iMax, g3.V(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p046r0.H
    public final int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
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
            int iR = g2.R(i2);
            if (fD == 0.0f) {
                i3 += iR;
            } else if (fD > 0.0f) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iR / fD));
            }
        }
        return ((list.size() - 1) * iQ) + Math.round(iMax * f2) + i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p045r.L
    public final I h(P[] pArr, J j2, int[] iArr, int i2, int i3) {
        return j2.x(i2, i3, u.f6912h, new J.H((Object) pArr, (Object) this, i3, (Serializable) iArr, 3));
    }

    public final int hashCode() {
        return this.f6159b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // p045r.L
    public final int i(P p) {
        return p.f6274h;
    }

    @Override // p045r.L
    public final long j(int i2, int i3, int i4, boolean z2) {
        if (!z2) {
            return c.a(i2, i3, 0, i4);
        }
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int iH = c.h(iMin2 == Integer.MAX_VALUE ? iMin : iMin2);
        return c.a(iMin, iMin2, Math.min(iH, 0), i4 != Integer.MAX_VALUE ? Math.min(iH, i4) : Integer.MAX_VALUE);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.f6159b + ')';
    }
}
