package p010e0;

import A.F;
import F1.j;
import I0.n;
import M1.C0183q;
import O0.c;
import O0.k;
import android.graphics.Paint;
import p003b0.a;
import p003b0.f;
import p006c0.AbstractC0313o;
import p006c0.C0304f;
import p006c0.C0305g;
import p006c0.C0310l;
import p006c0.C0316s;
import p006c0.G;
import p006c0.I;
import p006c0.InterfaceC0315q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f4585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f4586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0305g f4587j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0305g f4588k;

    public b() {
        c cVar = c.a;
        k kVar = k.f2388h;
        f fVar = new f();
        a aVar = new a();
        aVar.a = cVar;
        aVar.f4582b = kVar;
        aVar.f4583c = fVar;
        aVar.f4584d = 0L;
        this.f4585h = aVar;
        n nVar = new n();
        nVar.f1705c = this;
        nVar.a = new F(nVar, 16);
        this.f4586i = nVar;
    }

    public static C0305g a(b bVar, long j2, e eVar, float f2, C0310l c0310l, int i2) {
        C0305g c0305gD = bVar.d(eVar);
        if (f2 != 1.0f) {
            j2 = C0316s.b(C0316s.d(j2) * f2, j2);
        }
        if (!C0316s.c(I.c(c0305gD.a.getColor()), j2)) {
            c0305gD.e(j2);
        }
        if (c0305gD.f4435c != null) {
            c0305gD.h(null);
        }
        if (!j.a(c0305gD.f4436d, c0310l)) {
            c0305gD.f(c0310l);
        }
        if (!I.n(c0305gD.f4434b, i2)) {
            c0305gD.d(i2);
        }
        if (!I.p(c0305gD.a.isFilterBitmap() ? 1 : 0, 1)) {
            c0305gD.g(1);
        }
        return c0305gD;
    }

    @Override // p010e0.d
    public final n B() {
        return this.f4586i;
    }

    @Override // O0.b
    public final float E() {
        return this.f4585h.a.E();
    }

    @Override // p010e0.d
    public final void I(AbstractC0313o abstractC0313o, long j2, long j3, float f2, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.s(p003b0.c.d(j2), p003b0.c.e(j2), f.d(j3) + p003b0.c.d(j2), f.b(j3) + p003b0.c.e(j2), b(abstractC0313o, eVar, f2, c0310l, i2, 1));
    }

    @Override // p010e0.d
    public final void J(AbstractC0313o abstractC0313o, long j2, long j3, long j4, float f2, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.t(p003b0.c.d(j2), p003b0.c.e(j2), f.d(j3) + p003b0.c.d(j2), f.b(j3) + p003b0.c.e(j2), a.b(j4), a.c(j4), b(abstractC0313o, eVar, f2, c0310l, i2, 1));
    }

    @Override // p010e0.d
    public final void K(long j2, long j3, long j4, float f2, int i2, float f3, C0310l c0310l, int i3) {
        InterfaceC0315q interfaceC0315q = this.f4585h.f4583c;
        C0305g c0305gG = this.f4588k;
        if (c0305gG == null) {
            c0305gG = I.g();
            c0305gG.l(1);
            this.f4588k = c0305gG;
        }
        C0305g c0305g = c0305gG;
        long jB = f3 == 1.0f ? j2 : C0316s.b(C0316s.d(j2) * f3, j2);
        if (!C0316s.c(I.c(c0305g.a.getColor()), jB)) {
            c0305g.e(jB);
        }
        if (c0305g.f4435c != null) {
            c0305g.h(null);
        }
        if (!j.a(c0305g.f4436d, c0310l)) {
            c0305g.f(c0310l);
        }
        if (!I.n(c0305g.f4434b, i3)) {
            c0305g.d(i3);
        }
        Paint paint = c0305g.a;
        if (paint.getStrokeWidth() != f2) {
            c0305g.k(f2);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            c0305g.a.setStrokeMiter(4.0f);
        }
        if (!I.q(c0305g.a(), i2)) {
            c0305g.i(i2);
        }
        if (!I.r(c0305g.b(), 0)) {
            c0305g.j(0);
        }
        if (!j.a(null, null)) {
            c0305g.a.setPathEffect(null);
        }
        if (!I.p(paint.isFilterBitmap() ? 1 : 0, 1)) {
            c0305g.g(1);
        }
        interfaceC0315q.a(j3, j4, c0305g);
    }

    @Override // p010e0.d
    public final void S(long j2, float f2, long j3, float f3, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.d(f2, j3, a(this, j2, eVar, f3, c0310l, i2));
    }

    @Override // p010e0.d
    public final void U(G g2, AbstractC0313o abstractC0313o, float f2, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.m(g2, b(abstractC0313o, eVar, f2, c0310l, i2, 1));
    }

    public final C0305g b(AbstractC0313o abstractC0313o, e eVar, float f2, C0310l c0310l, int i2, int i3) {
        C0305g c0305gD = d(eVar);
        if (abstractC0313o != null) {
            abstractC0313o.a(f2, c(), c0305gD);
        } else {
            if (c0305gD.f4435c != null) {
                c0305gD.h(null);
            }
            long jC = I.c(c0305gD.a.getColor());
            long j2 = C0316s.f4444b;
            if (!C0316s.c(jC, j2)) {
                c0305gD.e(j2);
            }
            if (c0305gD.a.getAlpha() / 255.0f != f2) {
                c0305gD.c(f2);
            }
        }
        if (!j.a(c0305gD.f4436d, c0310l)) {
            c0305gD.f(c0310l);
        }
        if (!I.n(c0305gD.f4434b, i2)) {
            c0305gD.d(i2);
        }
        if (!I.p(c0305gD.a.isFilterBitmap() ? 1 : 0, i3)) {
            c0305gD.g(i3);
        }
        return c0305gD;
    }

    public final C0305g d(e eVar) {
        if (j.a(eVar, g.a)) {
            C0305g c0305g = this.f4587j;
            if (c0305g != null) {
                return c0305g;
            }
            C0305g c0305gG = I.g();
            c0305gG.l(0);
            this.f4587j = c0305gG;
            return c0305gG;
        }
        if (!(eVar instanceof h)) {
            throw new C0183q();
        }
        C0305g c0305gG2 = this.f4588k;
        if (c0305gG2 == null) {
            c0305gG2 = I.g();
            c0305gG2.l(1);
            this.f4588k = c0305gG2;
        }
        Paint paint = c0305gG2.a;
        float strokeWidth = paint.getStrokeWidth();
        h hVar = (h) eVar;
        float f2 = hVar.a;
        if (strokeWidth != f2) {
            c0305gG2.k(f2);
        }
        int iA = c0305gG2.a();
        int i2 = hVar.f4590c;
        if (!I.q(iA, i2)) {
            c0305gG2.i(i2);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f3 = hVar.f4589b;
        if (strokeMiter != f3) {
            c0305gG2.a.setStrokeMiter(f3);
        }
        int iB = c0305gG2.b();
        int i3 = hVar.f4591d;
        if (!I.r(iB, i3)) {
            c0305gG2.j(i3);
        }
        if (!j.a(null, null)) {
            c0305gG2.a.setPathEffect(null);
        }
        return c0305gG2;
    }

    @Override // O0.b
    public final float g() {
        return this.f4585h.a.g();
    }

    @Override // p010e0.d
    public final k getLayoutDirection() {
        return this.f4585h.f4582b;
    }

    @Override // p010e0.d
    public final void p(G g2, long j2, float f2, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.m(g2, a(this, j2, eVar, f2, c0310l, i2));
    }

    @Override // p010e0.d
    public final void r0(long j2, long j3, long j4, float f2, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.s(p003b0.c.d(j3), p003b0.c.e(j3), f.d(j4) + p003b0.c.d(j3), f.b(j4) + p003b0.c.e(j3), a(this, j2, eVar, f2, c0310l, i2));
    }

    @Override // p010e0.d
    public final void u(C0304f c0304f, long j2, long j3, long j4, long j5, float f2, e eVar, C0310l c0310l, int i2, int i3) {
        this.f4585h.f4583c.f(c0304f, j2, j3, j4, j5, b(null, eVar, f2, c0310l, i2, i3));
    }

    @Override // p010e0.d
    public final void u0(long j2, float f2, float f3, long j3, long j4, float f4, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.n(p003b0.c.d(j3), p003b0.c.e(j3), f.d(j4) + p003b0.c.d(j3), f.b(j4) + p003b0.c.e(j3), f2, f3, a(this, j2, eVar, f4, c0310l, i2));
    }

    @Override // p010e0.d
    public final void v0(long j2, long j3, long j4, long j5, e eVar, float f2, C0310l c0310l, int i2) {
        this.f4585h.f4583c.t(p003b0.c.d(j3), p003b0.c.e(j3), f.d(j4) + p003b0.c.d(j3), f.b(j4) + p003b0.c.e(j3), a.b(j5), a.c(j5), a(this, j2, eVar, f2, c0310l, i2));
    }

    @Override // p010e0.d
    public final void y(C0304f c0304f, long j2, float f2, e eVar, C0310l c0310l, int i2) {
        this.f4585h.f4583c.b(c0304f, j2, b(null, eVar, f2, c0310l, i2, 1));
    }
}
