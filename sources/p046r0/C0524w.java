package p046r0;

import E1.c;
import E1.e;
import L.a;
import L.d;
import O0.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p052t0.D;
import p052t0.J;
import p053t1.t;

/* JADX INFO: renamed from: r0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0524w implements Z, J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0526y f6321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f6322i;

    public C0524w(D d2) {
        this.f6322i = d2;
        this.f6321h = d2.f6258o;
    }

    @Override // O0.b
    public final float E() {
        return this.f6321h.f6331j;
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f6321h.H(f2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f6321h.W(i2);
    }

    @Override // p046r0.InterfaceC0517o
    public final boolean Y() {
        return this.f6321h.Y();
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f6321h.Z(j2);
    }

    @Override // O0.b
    public final float b0(float f2) {
        return f2 / this.f6321h.g();
    }

    @Override // p046r0.J
    public final I d0(int i2, int i3, Map map, c cVar) {
        return this.f6321h.d0(i2, i3, map, cVar);
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f6321h.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f6321h.f6330i;
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6321h.f6329h;
    }

    @Override // p046r0.Z
    public final List h0(Object obj, e eVar) {
        D d2 = this.f6322i;
        D d3 = (D) d2.f6257n.get(obj);
        List listN = d3 != null ? d3.n() : null;
        if (listN != null) {
            return listN;
        }
        d dVar = d2.f6262t;
        int i2 = dVar.f2163j;
        int i3 = d2.f6255l;
        if (i2 < i3) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString());
        }
        if (i2 == i3) {
            dVar.b(obj);
        } else {
            Object[] objArr = dVar.f2161h;
            Object obj2 = objArr[i3];
            objArr[i3] = obj;
        }
        d2.f6255l++;
        HashMap map = d2.f6259q;
        if (!map.containsKey(obj)) {
            d2.f6261s.put(obj, d2.g(obj, eVar));
            D d4 = d2.f6251h;
            if (d4.E.f6725c == 3) {
                d4.P(true);
            } else {
                D.Q(d4, true, 6);
            }
        }
        D d5 = (D) map.get(obj);
        if (d5 == null) {
            return t.f6911h;
        }
        List listI0 = d5.E.f6739r.i0();
        a aVar = (a) listI0;
        int i4 = aVar.f2155h.f2163j;
        for (int i5 = 0; i5 < i4; i5++) {
            ((J) aVar.get(i5)).f6710N.f6724b = true;
        }
        return listI0;
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f6321h.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f6321h.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f6321h.o0(j2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f6321h.q(f2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f6321h.g() * f2;
    }

    @Override // p046r0.J
    public final I x(int i2, int i3, Map map, c cVar) {
        return this.f6321h.d0(i2, i3, map, cVar);
    }
}
