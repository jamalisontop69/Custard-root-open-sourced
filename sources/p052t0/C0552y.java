package p052t0;

import B.j;
import E1.c;
import V.n;
import p006c0.C0305g;
import p006c0.C0316s;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p013f0.b;
import p046r0.C0507e;
import p046r0.C0516n;
import p046r0.P;
import p055u0.C0618u;

/* JADX INFO: renamed from: t0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0552y extends Z {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final C0305g f6885V;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public InterfaceC0550w f6886S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public N f6887T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C0507e f6888U;

    static {
        C0305g c0305gG = I.g();
        int i2 = C0316s.f4450h;
        c0305gG.e(C0316s.f4447e);
        c0305gG.k(1.0f);
        c0305gG.l(1);
        f6885V = c0305gG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0552y(D d2, InterfaceC0550w interfaceC0550w) {
        super(d2);
        this.f6886S = interfaceC0550w;
        this.f6887T = d2.f6653j != null ? new C0551x(this) : null;
        if ((((n) interfaceC0550w).f3044h.f3046j & 512) == 0) {
            this.f6888U = null;
        } else {
            j.q(interfaceC0550w);
            throw null;
        }
    }

    @Override // p052t0.Z
    public final void L0() {
        if (this.f6887T == null) {
            this.f6887T = new C0551x(this);
        }
    }

    @Override // p052t0.Z
    public final N O0() {
        return this.f6887T;
    }

    @Override // p052t0.Z
    public final n Q0() {
        return ((n) this.f6886S).f3044h;
    }

    @Override // p046r0.G
    public final int R(int i2) {
        if (this.f6888U != null) {
            F1.j.b(this.f6805u);
            throw null;
        }
        InterfaceC0550w interfaceC0550w = this.f6886S;
        Z z2 = this.f6805u;
        F1.j.b(z2);
        return interfaceC0550w.i(this, z2, i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        if (this.f6888U != null) {
            F1.j.b(this.f6805u);
            throw null;
        }
        InterfaceC0550w interfaceC0550w = this.f6886S;
        Z z2 = this.f6805u;
        F1.j.b(z2);
        return interfaceC0550w.b(this, z2, i2);
    }

    @Override // p046r0.P
    public final void c0(long j2, float f2, c cVar) {
        if (this.f6804t) {
            N nO0 = O0();
            F1.j.b(nO0);
            e1(nO0.f6750t, f2, cVar, null);
        } else {
            e1(j2, f2, cVar, null);
        }
        p1();
    }

    @Override // p052t0.Z
    public final void c1(InterfaceC0315q interfaceC0315q, b bVar) {
        Z z2 = this.f6805u;
        F1.j.b(z2);
        z2.I0(interfaceC0315q, bVar);
        if (((C0618u) G.a(this.f6803s)).getShowLayoutBounds()) {
            J0(interfaceC0315q, f6885V);
        }
    }

    @Override // p052t0.Z
    public final void d1(long j2, float f2, b bVar) {
        if (this.f6804t) {
            N nO0 = O0();
            F1.j.b(nO0);
            e1(nO0.f6750t, f2, null, bVar);
        } else {
            e1(j2, f2, null, bVar);
        }
        p1();
    }

    @Override // p046r0.G
    public final P e(long j2) {
        g0(j2);
        C0507e c0507e = this.f6888U;
        if (c0507e == null) {
            InterfaceC0550w interfaceC0550w = this.f6886S;
            Z z2 = this.f6805u;
            F1.j.b(z2);
            g1(interfaceC0550w.d(this, z2, j2));
            a1();
            return this;
        }
        N n2 = c0507e.f6299h.f6887T;
        F1.j.b(n2);
        p046r0.I iZ0 = n2.z0();
        iZ0.d();
        iZ0.e();
        throw null;
    }

    @Override // p046r0.G
    public final int f(int i2) {
        if (this.f6888U != null) {
            F1.j.b(this.f6805u);
            throw null;
        }
        InterfaceC0550w interfaceC0550w = this.f6886S;
        Z z2 = this.f6805u;
        F1.j.b(z2);
        return interfaceC0550w.e(this, z2, i2);
    }

    @Override // p052t0.M
    public final int i0(C0516n c0516n) {
        N n2 = this.f6887T;
        if (n2 == null) {
            return AbstractC0534f.c(this, c0516n);
        }
        Integer num = (Integer) n2.f6754x.get(c0516n);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    public final void p1() {
        if (this.f6745n) {
            return;
        }
        b1();
        if (this.f6888U != null) {
            F1.j.b(this.f6887T);
            throw null;
        }
        z0().c();
        Z z2 = this.f6805u;
        F1.j.b(z2);
        z2.f6804t = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1(InterfaceC0550w interfaceC0550w) {
        if (!F1.j.a(interfaceC0550w, this.f6886S)) {
            if ((((n) interfaceC0550w).f3044h.f3046j & 512) != 0) {
                j.o(interfaceC0550w);
                C0507e c0507e = this.f6888U;
                if (c0507e != null) {
                    j.o(interfaceC0550w);
                } else {
                    j.o(interfaceC0550w);
                    c0507e = new C0507e(this);
                }
                this.f6888U = c0507e;
            } else {
                this.f6888U = null;
            }
        }
        this.f6886S = interfaceC0550w;
    }

    @Override // p046r0.G
    public final int s(int i2) {
        if (this.f6888U != null) {
            F1.j.b(this.f6805u);
            throw null;
        }
        InterfaceC0550w interfaceC0550w = this.f6886S;
        Z z2 = this.f6805u;
        F1.j.b(z2);
        return interfaceC0550w.h(this, z2, i2);
    }
}
