package p027k;

import B.h;
import E1.a;
import K1.j;
import O0.k;
import R0.f;
import V.b;
import V.g;
import V.n;
import p030l.d0;
import p030l.e0;
import p030l.k0;
import p031l0.c;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class G extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public a f5005A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public y f5006B;
    public g D;
    public final F E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final F f5008F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public k0 f5009u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e0 f5012x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public H f5013y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public I f5014z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public e0 f5010v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e0 f5011w = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f5007C = v.a;

    public G(k0 k0Var, e0 e0Var, H h2, I i2, a aVar, y yVar) {
        this.f5009u = k0Var;
        this.f5012x = e0Var;
        this.f5013y = h2;
        this.f5014z = i2;
        this.f5005A = aVar;
        this.f5006B = yVar;
        c.b(0, 0, 15);
        this.E = new F(this, 1);
        this.f5008F = new F(this, 2);
    }

    @Override // V.n
    public final void A0() {
        this.f5007C = v.a;
    }

    public final V.c I0() {
        if (this.f5009u.f().b(x.f5088h, x.f5089i)) {
            this.f5013y.a.getClass();
            this.f5014z.a.getClass();
            return null;
        }
        this.f5014z.a.getClass();
        this.f5013y.a.getClass();
        return null;
    }

    @Override // p052t0.InterfaceC0550w
    public final int b(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return g2.V(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, p046r0.G g2, long j3) {
        d0 d0VarA;
        long j4;
        long jA;
        Object obj = null;
        if (this.f5009u.c() == this.f5009u.f5261d.getValue()) {
            this.D = null;
        } else if (this.D == null) {
            I0();
            this.D = b.f3021h;
        }
        boolean zY = j2.Y();
        u uVar = u.f6912h;
        if (zY) {
            P pE = g2.e(j3);
            long jD = j.d(pE.f6274h, pE.f6275i);
            this.f5007C = jD;
            return j2.x((int) (jD >> 32), (int) (jD & 4294967295L), uVar, new h(pE, 4));
        }
        if (!((Boolean) this.f5005A.b()).booleanValue()) {
            P pE2 = g2.e(j3);
            return j2.x(pE2.f6274h, pE2.f6275i, uVar, new h(pE2, 5));
        }
        y yVar = this.f5006B;
        e0 e0Var = yVar.a;
        H h2 = yVar.f5094d;
        I i2 = yVar.f5095e;
        d0 d0VarA2 = e0Var != null ? e0Var.a(new z(h2, i2, 0), new z(h2, i2, 1)) : null;
        e0 e0Var2 = yVar.f5092b;
        d0 d0VarA3 = e0Var2 != null ? e0Var2.a(new z(h2, i2, 2), new z(h2, i2, 3)) : null;
        if (yVar.f5093c.c() == x.f5088h) {
            h2.a.getClass();
            i2.a.getClass();
        } else {
            i2.a.getClass();
            h2.a.getClass();
        }
        e0 e0Var3 = yVar.f5096f;
        f fVar = new f(d0VarA2, d0VarA3, e0Var3 != null ? e0Var3.a(C0357c.f5032n, new f(obj, h2, i2, 8)) : null, 7);
        P pE3 = g2.e(j3);
        long jD2 = j.d(pE3.f6274h, pE3.f6275i);
        long j5 = O0.j.a(this.f5007C, v.a) ^ true ? this.f5007C : jD2;
        e0 e0Var4 = this.f5010v;
        if (e0Var4 != null) {
            d0VarA = e0Var4.a(this.E, new E(this, j5, 0));
        } else {
            d0VarA = null;
        }
        if (d0VarA != null) {
            jD2 = ((O0.j) d0VarA.getValue()).a;
        }
        long jK = c.k(j3, jD2);
        e0 e0Var5 = this.f5011w;
        long j6 = e0Var5 != null ? ((O0.h) e0Var5.a(C0357c.f5033o, new F(this, j5)).getValue()).a : 0L;
        e0 e0Var6 = this.f5012x;
        if (e0Var6 != null) {
            j4 = ((O0.h) e0Var6.a(this.f5008F, new E(this, j5, 1)).getValue()).a;
        } else {
            j4 = 0;
        }
        g gVar = this.D;
        if (gVar != null) {
            jA = gVar.a(j5, jK, k.f2388h);
        } else {
            jA = 0;
        }
        return j2.x((int) (jK >> 32), (int) (4294967295L & jK), uVar, new D(pE3, O0.h.c(jA, j4), j6, fVar, 0));
    }

    @Override // p052t0.InterfaceC0550w
    public final int e(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return g2.f(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int h(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return g2.s(i2);
    }

    @Override // p052t0.InterfaceC0550w
    public final int i(InterfaceC0517o interfaceC0517o, p046r0.G g2, int i2) {
        return g2.R(i2);
    }
}
