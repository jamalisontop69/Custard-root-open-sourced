package p052t0;

import A.z;
import E1.c;
import F1.j;
import L.d;
import V.n;
import p006c0.C0305g;
import p006c0.C0316s;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p013f0.b;
import p046r0.C0516n;
import p046r0.H;
import p046r0.P;
import p055u0.C0618u;

/* JADX INFO: renamed from: t0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0547t extends Z {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final C0305g f6873U;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final n0 f6874S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public N f6875T;

    static {
        C0305g c0305gG = I.g();
        int i2 = C0316s.f4450h;
        c0305gG.e(C0316s.f4446d);
        c0305gG.k(1.0f);
        c0305gG.l(1);
        f6873U = c0305gG;
    }

    public C0547t(D d2) {
        super(d2);
        n0 n0Var = new n0();
        n0Var.f3047k = 0;
        this.f6874S = n0Var;
        n0Var.f3051o = this;
        this.f6875T = d2.f6653j != null ? new C0546s(this) : null;
    }

    @Override // p052t0.Z
    public final void L0() {
        if (this.f6875T == null) {
            this.f6875T = new C0546s(this);
        }
    }

    @Override // p052t0.Z
    public final N O0() {
        return this.f6875T;
    }

    @Override // p052t0.Z
    public final n Q0() {
        return this.f6874S;
    }

    @Override // p046r0.G
    public final int R(int i2) {
        z zVarS = this.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.g((Z) d2.D.f1998d, d2.n(), i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        z zVarS = this.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.f((Z) d2.D.f1998d, d2.n(), i2);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    @Override // p052t0.Z
    public final void V0(C0532d c0532d, long j2, r rVar, boolean z2, boolean z3) {
        boolean z4;
        D d2 = this.f6803s;
        boolean z5 = false;
        if (c0532d.e(d2)) {
            if (o1(j2)) {
                z4 = z3;
            } else {
                if (z2) {
                    float fH0 = H0(j2, P0());
                    if (!Float.isInfinite(fH0) && !Float.isNaN(fH0)) {
                        z4 = false;
                    }
                }
                z4 = z3;
            }
            z5 = true;
        } else {
            z4 = z3;
        }
        if (z5) {
            int i2 = rVar.f6868j;
            d dVarV = d2.v();
            int i3 = dVarV.f2163j;
            if (i3 > 0) {
                Object[] objArr = dVarV.f2161h;
                int i4 = i3 - 1;
                do {
                    D d3 = (D) objArr[i4];
                    if (d3.F()) {
                        c0532d.b(d3, j2, rVar, z2, z4);
                        long jA = rVar.a();
                        if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (jA & 4294967295L)) != 0) {
                            if (!rVar.f6870l) {
                                break;
                            }
                            rVar.f6868j = rVar.f6869k - 1;
                            i4--;
                        } else {
                            i4--;
                        }
                    } else {
                        i4--;
                    }
                } while (i4 >= 0);
            }
            rVar.f6868j = i2;
        }
    }

    @Override // p046r0.P
    public final void c0(long j2, float f2, c cVar) {
        if (this.f6804t) {
            N nO0 = O0();
            j.b(nO0);
            e1(nO0.f6750t, f2, cVar, null);
        } else {
            e1(j2, f2, cVar, null);
        }
        if (this.f6745n) {
            return;
        }
        b1();
        this.f6803s.E.f6739r.x0();
    }

    @Override // p052t0.Z
    public final void c1(InterfaceC0315q interfaceC0315q, b bVar) {
        D d2 = this.f6803s;
        f0 f0VarA = G.a(d2);
        d dVarV = d2.v();
        int i2 = dVarV.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarV.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (d3.F()) {
                    d3.j(interfaceC0315q, bVar);
                }
                i3++;
            } while (i3 < i2);
        }
        if (((C0618u) f0VarA).getShowLayoutBounds()) {
            J0(interfaceC0315q, f6873U);
        }
    }

    @Override // p052t0.Z
    public final void d1(long j2, float f2, b bVar) {
        if (this.f6804t) {
            N nO0 = O0();
            j.b(nO0);
            e1(nO0.f6750t, f2, null, bVar);
        } else {
            e1(j2, f2, null, bVar);
        }
        if (this.f6745n) {
            return;
        }
        b1();
        this.f6803s.E.f6739r.x0();
    }

    @Override // p046r0.G
    public final P e(long j2) {
        g0(j2);
        D d2 = this.f6803s;
        d dVarW = d2.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                ((D) objArr[i3]).E.f6739r.f6715r = 3;
                i3++;
            } while (i3 < i2);
        }
        g1(d2.f6665w.d(this, d2.n(), j2));
        a1();
        return this;
    }

    @Override // p046r0.G
    public final int f(int i2) {
        z zVarS = this.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.a((Z) d2.D.f1998d, d2.n(), i2);
    }

    @Override // p052t0.M
    public final int i0(C0516n c0516n) {
        N n2 = this.f6875T;
        if (n2 != null) {
            return n2.i0(c0516n);
        }
        J j2 = this.f6803s.E.f6739r;
        K k2 = j2.f6710N;
        int i2 = k2.f6725c;
        E e2 = j2.f6699A;
        if (i2 == 1) {
            e2.f6673f = true;
            if (e2.f6669b) {
                k2.f6727e = true;
                k2.f6728f = true;
            }
        } else {
            e2.f6674g = true;
        }
        j2.F().f6746o = true;
        j2.t();
        j2.F().f6746o = false;
        Integer num = (Integer) e2.f6676i.get(c0516n);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p046r0.G
    public final int s(int i2) {
        z zVarS = this.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.c((Z) d2.D.f1998d, d2.n(), i2);
    }
}
