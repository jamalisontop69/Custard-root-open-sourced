package p052t0;

import F1.j;
import I0.n;
import O0.k;
import android.graphics.Paint;
import p006c0.AbstractC0313o;
import p006c0.C0304f;
import p006c0.C0305g;
import p006c0.C0310l;
import p006c0.G;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p010e0.b;
import p010e0.d;
import p010e0.e;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class F implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f6678h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC0543o f6679i;

    @Override // p010e0.d
    public final n B() {
        return this.f6678h.f4586i;
    }

    @Override // O0.b
    public final float E() {
        return this.f6678h.E();
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f6678h.H(f2);
    }

    @Override // p010e0.d
    public final void I(AbstractC0313o abstractC0313o, long j2, long j3, float f2, e eVar, C0310l c0310l, int i2) {
        this.f6678h.I(abstractC0313o, j2, j3, f2, eVar, c0310l, i2);
    }

    @Override // p010e0.d
    public final void J(AbstractC0313o abstractC0313o, long j2, long j3, long j4, float f2, e eVar, C0310l c0310l, int i2) {
        this.f6678h.J(abstractC0313o, j2, j3, j4, f2, eVar, c0310l, i2);
    }

    @Override // p010e0.d
    public final void K(long j2, long j3, long j4, float f2, int i2, float f3, C0310l c0310l, int i3) {
        this.f6678h.K(j2, j3, j4, f2, i2, f3, c0310l, i3);
    }

    @Override // p010e0.d
    public final long P() {
        return this.f6678h.P();
    }

    @Override // p010e0.d
    public final void S(long j2, float f2, long j3, float f3, e eVar, C0310l c0310l, int i2) {
        this.f6678h.S(j2, f2, j3, f3, eVar, c0310l, i2);
    }

    @Override // p010e0.d
    public final void U(G g2, AbstractC0313o abstractC0313o, float f2, e eVar, C0310l c0310l, int i2) {
        this.f6678h.U(g2, abstractC0313o, f2, eVar, c0310l, i2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f6678h.W(i2);
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f6678h.Z(j2);
    }

    public final void a() {
        b bVar = this.f6678h;
        InterfaceC0315q interfaceC0315qD = bVar.f4586i.d();
        InterfaceC0540l interfaceC0540l = this.f6679i;
        j.b(interfaceC0540l);
        V.n nVar = (V.n) interfaceC0540l;
        V.n nVarF = nVar.f3044h.f3049m;
        if (nVarF != null && (nVarF.f3047k & 4) != 0) {
            while (true) {
                if (nVarF != null) {
                    int i2 = nVarF.f3046j;
                    if ((i2 & 2) == 0) {
                        if ((i2 & 4) != 0) {
                            break;
                        } else {
                            nVarF = nVarF.f3049m;
                        }
                    }
                }
                nVarF = null;
                break;
            }
        } else {
            nVarF = null;
            break;
        }
        if (nVarF == null) {
            Z zR = AbstractC0534f.r(interfaceC0540l, 4);
            if (zR.Q0() == nVar.f3044h) {
                zR = zR.f6805u;
                j.b(zR);
            }
            zR.c1(interfaceC0315qD, (p013f0.b) bVar.f4586i.f1704b);
            return;
        }
        L.d dVar = null;
        while (nVarF != null) {
            if (nVarF instanceof InterfaceC0543o) {
                InterfaceC0543o interfaceC0543o = (InterfaceC0543o) nVarF;
                p013f0.b bVar2 = (p013f0.b) bVar.f4586i.f1704b;
                Z zR2 = AbstractC0534f.r(interfaceC0543o, 4);
                long jS = K1.j.S(zR2.f6276j);
                D d2 = zR2.f6803s;
                d2.getClass();
                ((C0618u) G.a(d2)).getSharedDrawScope().b(interfaceC0315qD, jS, zR2, interfaceC0543o, bVar2);
            } else if ((nVarF.f3046j & 4) != 0 && (nVarF instanceof AbstractC0541m)) {
                int i3 = 0;
                for (V.n nVar2 = ((AbstractC0541m) nVarF).f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
                    if ((nVar2.f3046j & 4) != 0) {
                        i3++;
                        if (i3 == 1) {
                            nVarF = nVar2;
                        } else {
                            if (dVar == null) {
                                dVar = new L.d(new V.n[16]);
                            }
                            if (nVarF != null) {
                                dVar.b(nVarF);
                                nVarF = null;
                            }
                            dVar.b(nVar2);
                        }
                    }
                }
                if (i3 == 1) {
                }
            }
            nVarF = AbstractC0534f.f(dVar);
        }
    }

    public final void b(InterfaceC0315q interfaceC0315q, long j2, Z z2, InterfaceC0543o interfaceC0543o, p013f0.b bVar) {
        InterfaceC0543o interfaceC0543o2 = this.f6679i;
        this.f6679i = interfaceC0543o;
        k kVar = z2.f6803s.f6668z;
        b bVar2 = this.f6678h;
        O0.b bVarF = bVar2.f4586i.f();
        n nVar = bVar2.f4586i;
        k kVarG = nVar.g();
        InterfaceC0315q interfaceC0315qD = nVar.d();
        long jH = nVar.h();
        p013f0.b bVar3 = (p013f0.b) nVar.f1704b;
        nVar.n(z2);
        nVar.o(kVar);
        nVar.m(interfaceC0315q);
        nVar.p(j2);
        nVar.f1704b = bVar;
        interfaceC0315q.k();
        try {
            interfaceC0543o.f(this);
            interfaceC0315q.c();
            nVar.n(bVarF);
            nVar.o(kVarG);
            nVar.m(interfaceC0315qD);
            nVar.p(jH);
            nVar.f1704b = bVar3;
            this.f6679i = interfaceC0543o2;
        } catch (Throwable th) {
            interfaceC0315q.c();
            nVar.n(bVarF);
            nVar.o(kVarG);
            nVar.m(interfaceC0315qD);
            nVar.p(jH);
            nVar.f1704b = bVar3;
            throw th;
        }
    }

    @Override // O0.b
    public final float b0(float f2) {
        return f2 / this.f6678h.g();
    }

    @Override // p010e0.d
    public final long c() {
        return this.f6678h.c();
    }

    public final void d(AbstractC0313o abstractC0313o, long j2, long j3, float f2, int i2, float f3, C0310l c0310l, int i3) {
        b bVar = this.f6678h;
        InterfaceC0315q interfaceC0315q = bVar.f4585h.f4583c;
        C0305g c0305gG = bVar.f4588k;
        if (c0305gG == null) {
            c0305gG = I.g();
            c0305gG.l(1);
            bVar.f4588k = c0305gG;
        }
        if (abstractC0313o != null) {
            abstractC0313o.a(f3, bVar.c(), c0305gG);
        } else if (c0305gG.a.getAlpha() / 255.0f != f3) {
            c0305gG.c(f3);
        }
        if (!j.a(c0305gG.f4436d, c0310l)) {
            c0305gG.f(c0310l);
        }
        if (!I.n(c0305gG.f4434b, i3)) {
            c0305gG.d(i3);
        }
        Paint paint = c0305gG.a;
        if (paint.getStrokeWidth() != f2) {
            c0305gG.k(f2);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            c0305gG.a.setStrokeMiter(4.0f);
        }
        if (!I.q(c0305gG.a(), i2)) {
            c0305gG.i(i2);
        }
        if (!I.r(c0305gG.b(), 0)) {
            c0305gG.j(0);
        }
        if (!j.a(null, null)) {
            c0305gG.a.setPathEffect(null);
        }
        if (!I.p(paint.isFilterBitmap() ? 1 : 0, 1)) {
            c0305gG.g(1);
        }
        interfaceC0315q.a(j2, j3, c0305gG);
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f6678h.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f6678h.g();
    }

    @Override // p010e0.d
    public final k getLayoutDirection() {
        return this.f6678h.f4585h.f4582b;
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f6678h.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f6678h.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f6678h.o0(j2);
    }

    @Override // p010e0.d
    public final void p(G g2, long j2, float f2, e eVar, C0310l c0310l, int i2) {
        this.f6678h.p(g2, j2, f2, eVar, c0310l, i2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f6678h.q(f2);
    }

    @Override // p010e0.d
    public final void r0(long j2, long j3, long j4, float f2, e eVar, C0310l c0310l, int i2) {
        this.f6678h.r0(j2, j3, j4, f2, eVar, c0310l, i2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f6678h.g() * f2;
    }

    @Override // p010e0.d
    public final void u(C0304f c0304f, long j2, long j3, long j4, long j5, float f2, e eVar, C0310l c0310l, int i2, int i3) {
        this.f6678h.u(c0304f, j2, j3, j4, j5, f2, eVar, c0310l, i2, i3);
    }

    @Override // p010e0.d
    public final void u0(long j2, float f2, float f3, long j3, long j4, float f4, e eVar, C0310l c0310l, int i2) {
        this.f6678h.u0(j2, f2, f3, j3, j4, f4, eVar, c0310l, i2);
    }

    @Override // p010e0.d
    public final void v0(long j2, long j3, long j4, long j5, e eVar, float f2, C0310l c0310l, int i2) {
        this.f6678h.v0(j2, j3, j4, j5, eVar, f2, c0310l, i2);
    }

    @Override // p010e0.d
    public final void y(C0304f c0304f, long j2, float f2, e eVar, C0310l c0310l, int i2) {
        this.f6678h.y(c0304f, j2, f2, eVar, c0310l, i2);
    }
}
