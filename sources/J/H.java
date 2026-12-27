package J;

import java.io.Serializable;
import p045r.C0501y;
import p046r0.InterfaceC0508f;

/* JADX INFO: loaded from: classes.dex */
public final class H extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1793m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(Object obj, Object obj2, int i2, Serializable serializable, int i3) {
        super(1);
        this.f1789i = i3;
        this.f1791k = obj;
        this.f1792l = obj2;
        this.f1790j = i2;
        this.f1793m = serializable;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f1789i) {
            case 0:
                if (obj == ((I) this.f1791k)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                }
                if (obj instanceof T.v) {
                    int i2 = ((R.b) this.f1792l).a - this.f1790j;
                    p021i.v vVar = (p021i.v) this.f1793m;
                    int iC = vVar.c(obj);
                    vVar.f(Math.min(i2, iC >= 0 ? vVar.f4951c[iC] : Integer.MAX_VALUE), obj);
                }
                return p050s1.m.a;
            case 1:
                InterfaceC0508f interfaceC0508f = (InterfaceC0508f) obj;
                boolean zI = p000a0.d.I((p000a0.t) this.f1791k, (p000a0.t) this.f1792l, this.f1790j, (R0.f) ((E1.c) this.f1793m));
                Boolean boolValueOf = Boolean.valueOf(zI);
                if (zI || !interfaceC0508f.a()) {
                    return boolValueOf;
                }
                return null;
            case 2:
                InterfaceC0508f interfaceC0508f2 = (InterfaceC0508f) obj;
                boolean zH = p000a0.d.H(this.f1790j, (R0.f) ((E1.c) this.f1793m), (p000a0.t) this.f1791k, (p003b0.d) this.f1792l);
                Boolean boolValueOf2 = Boolean.valueOf(zH);
                if (zH || !interfaceC0508f2.a()) {
                    return boolValueOf2;
                }
                return null;
            case 3:
                p046r0.O o2 = (p046r0.O) obj;
                p046r0.P[] pArr = (p046r0.P[]) this.f1791k;
                int length = pArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    p046r0.P p = pArr[i3];
                    int i5 = i4 + 1;
                    F1.j.b(p);
                    Object objN = p.N();
                    p045r.M m2 = objN instanceof p045r.M ? (p045r.M) objN : null;
                    p045r.O o3 = (p045r.O) this.f1792l;
                    o3.getClass();
                    C0501y c0501y = m2 != null ? m2.f6158c : null;
                    int i6 = this.f1790j;
                    p046r0.O.d(o2, p, ((int[]) this.f1793m)[i4], c0501y != null ? c0501y.a(i6 - p.f6275i, O0.k.f2388h) : o3.f6159b.a(0, i6 - p.f6275i));
                    i3++;
                    i4 = i5;
                }
                return p050s1.m.a;
            case 4:
                p046r0.O o4 = (p046r0.O) obj;
                p066y.J j2 = (p066y.J) this.f1792l;
                int i7 = j2.f7531c;
                p066y.r0 r0Var = (p066y.r0) j2.f7533e.b();
                C0.H h2 = r0Var != null ? r0Var.a : null;
                boolean z2 = ((p046r0.J) this.f1791k).getLayoutDirection() == O0.k.f2389i;
                p046r0.P p2 = (p046r0.P) this.f1793m;
                p003b0.d dVarH = p066y.O.h((p046r0.J) this.f1791k, i7, j2.f7532d, h2, z2, p2.f6274h);
                p039o.N n2 = p039o.N.f5873i;
                int i8 = p2.f6274h;
                p066y.p0 p0Var = j2.f7530b;
                p0Var.b(n2, dVarH, this.f1790j, i8);
                p046r0.O.f(o4, p2, Math.round(-p0Var.a.g()), 0);
                return p050s1.m.a;
            default:
                p046r0.O o5 = (p046r0.O) obj;
                p066y.u0 u0Var = (p066y.u0) this.f1792l;
                int i9 = u0Var.f7824c;
                p066y.r0 r0Var2 = (p066y.r0) u0Var.f7826e.b();
                C0.H h3 = r0Var2 != null ? r0Var2.a : null;
                p046r0.P p3 = (p046r0.P) this.f1793m;
                p003b0.d dVarH2 = p066y.O.h((p046r0.J) this.f1791k, i9, u0Var.f7825d, h3, false, p3.f6274h);
                p039o.N n3 = p039o.N.f5872h;
                int i10 = p3.f6275i;
                p066y.p0 p0Var2 = u0Var.f7823b;
                p0Var2.b(n3, dVarH2, this.f1790j, i10);
                p046r0.O.f(o5, p3, 0, Math.round(-p0Var2.a.g()));
                return p050s1.m.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(Object obj, Object obj2, Object obj3, int i2, int i3) {
        super(1);
        this.f1789i = i3;
        this.f1791k = obj;
        this.f1792l = obj2;
        this.f1793m = obj3;
        this.f1790j = i2;
    }
}
