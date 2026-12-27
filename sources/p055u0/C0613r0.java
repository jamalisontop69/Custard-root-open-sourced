package p055u0;

import E1.a;
import E1.e;
import I0.n;
import K1.j;
import O0.h;
import O0.k;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RenderNode;
import android.os.Build;
import p003b0.d;
import p006c0.AbstractC0301c;
import p006c0.B;
import p006c0.C;
import p006c0.C0305g;
import p006c0.C0307i;
import p006c0.C0316s;
import p006c0.D;
import p006c0.E;
import p006c0.F;
import p006c0.G;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p006c0.K;
import p006c0.S;
import p006c0.y;
import p013f0.b;
import p013f0.c;
import p052t0.e0;
import p053t1.C0554a;

/* JADX INFO: renamed from: u0.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0613r0 implements e0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f7312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y f7313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0618u f7314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f7315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f7316l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7318n;
    public float[] p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7320q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7324u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public F f7326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0307i f7327x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0305g f7328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7329z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7317m = j.d(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f7319o = B.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public O0.b f7321r = H1.a.a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public k f7322s = k.f2388h;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p010e0.b f7323t = new p010e0.b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f7325v = S.f4429b;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0554a f7311A = new C0554a(this, 7);

    public C0613r0(b bVar, y yVar, C0618u c0618u, e eVar, a aVar) {
        this.f7312h = bVar;
        this.f7313i = yVar;
        this.f7314j = c0618u;
        this.f7315k = eVar;
        this.f7316l = aVar;
    }

    @Override // p052t0.e0
    public final void a(K k2) {
        a aVar;
        int i2;
        a aVar2;
        int i3 = k2.f4392h | this.f7324u;
        this.f7322s = k2.f4390A;
        this.f7321r = k2.f4409z;
        int i4 = i3 & 4096;
        if (i4 != 0) {
            this.f7325v = k2.f4404u;
        }
        if ((i3 & 1) != 0) {
            b bVar = this.f7312h;
            float f2 = k2.f4393i;
            c cVar = bVar.a;
            if (cVar.f4618i != f2) {
                cVar.n(f2);
            }
        }
        if ((i3 & 2) != 0) {
            b bVar2 = this.f7312h;
            float f3 = k2.f4394j;
            c cVar2 = bVar2.a;
            if (cVar2.f4619j != f3) {
                cVar2.o(f3);
            }
        }
        if ((i3 & 4) != 0) {
            this.f7312h.f(k2.f4395k);
        }
        if ((i3 & 8) != 0) {
            b bVar3 = this.f7312h;
            float f4 = k2.f4396l;
            c cVar3 = bVar3.a;
            if (cVar3.f4620k != f4) {
                cVar3.p(f4);
            }
        }
        if ((i3 & 16) != 0) {
            b bVar4 = this.f7312h;
            float f5 = k2.f4397m;
            c cVar4 = bVar4.a;
            if (cVar4.f4621l != f5) {
                cVar4.q(f5);
            }
        }
        boolean z2 = false;
        if ((i3 & 32) != 0) {
            b bVar5 = this.f7312h;
            float f6 = k2.f4398n;
            c cVar5 = bVar5.a;
            if (cVar5.f4622m != f6) {
                cVar5.f4622m = f6;
                cVar5.f4612c.setElevation(f6);
                cVar5.g(cVar5.f4628t || f6 > 0.0f);
                bVar5.f4597f = true;
                bVar5.a();
            }
            if (k2.f4398n > 0.0f && !this.f7329z && (aVar2 = this.f7316l) != null) {
                aVar2.b();
            }
        }
        if ((i3 & 64) != 0) {
            b bVar6 = this.f7312h;
            long j2 = k2.f4399o;
            c cVar6 = bVar6.a;
            if (!C0316s.c(j2, cVar6.f4623n)) {
                cVar6.f4623n = j2;
                cVar6.f4612c.setAmbientShadowColor(I.B(j2));
            }
        }
        if ((i3 & 128) != 0) {
            b bVar7 = this.f7312h;
            long j3 = k2.p;
            c cVar7 = bVar7.a;
            if (!C0316s.c(j3, cVar7.f4624o)) {
                cVar7.f4624o = j3;
                cVar7.f4612c.setSpotShadowColor(I.B(j3));
            }
        }
        if ((i3 & 1024) != 0) {
            b bVar8 = this.f7312h;
            float f7 = k2.f4402s;
            c cVar8 = bVar8.a;
            if (cVar8.f4626r != f7) {
                cVar8.m(f7);
            }
        }
        if ((i3 & 256) != 0) {
            b bVar9 = this.f7312h;
            float f8 = k2.f4400q;
            c cVar9 = bVar9.a;
            if (cVar9.p != f8) {
                cVar9.k(f8);
            }
        }
        if ((i3 & 512) != 0) {
            b bVar10 = this.f7312h;
            float f9 = k2.f4401r;
            c cVar10 = bVar10.a;
            if (cVar10.f4625q != f9) {
                cVar10.l(f9);
            }
        }
        if ((i3 & 2048) != 0) {
            b bVar11 = this.f7312h;
            float f10 = k2.f4403t;
            c cVar11 = bVar11.a;
            if (cVar11.f4627s != f10) {
                cVar11.f(f10);
            }
        }
        if (i4 != 0) {
            if (S.a(this.f7325v, S.f4429b)) {
                b bVar12 = this.f7312h;
                if (!p003b0.c.b(bVar12.f4610t, 9205357640488583168L)) {
                    bVar12.f4610t = 9205357640488583168L;
                    bVar12.a.h(9205357640488583168L);
                }
            } else {
                b bVar13 = this.f7312h;
                long jV = S1.b.v(S.b(this.f7325v) * ((int) (this.f7317m >> 32)), S.c(this.f7325v) * ((int) (this.f7317m & 4294967295L)));
                if (!p003b0.c.b(bVar13.f4610t, jV)) {
                    bVar13.f4610t = jV;
                    bVar13.a.h(jV);
                }
            }
        }
        if ((i3 & 16384) != 0) {
            b bVar14 = this.f7312h;
            boolean z3 = k2.f4406w;
            c cVar12 = bVar14.a;
            if (cVar12.f4628t != z3) {
                cVar12.g(z3);
                bVar14.f4597f = true;
                bVar14.a();
            }
        }
        if ((131072 & i3) != 0) {
            c cVar13 = this.f7312h.a;
            cVar13.getClass();
            if (!F1.j.a(null, null)) {
                cVar13.j();
            }
        }
        if ((32768 & i3) != 0) {
            b bVar15 = this.f7312h;
            int i5 = k2.f4407x;
            if (I.o(i5, 0)) {
                i2 = 0;
            } else if (I.o(i5, 1)) {
                i2 = 1;
            } else {
                i2 = 2;
                if (!I.o(i5, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            c cVar14 = bVar15.a;
            if (!S1.b.E(cVar14.f4631w, i2)) {
                cVar14.f4631w = i2;
                boolean zE = S1.b.E(i2, 1);
                RenderNode renderNode = cVar14.f4612c;
                if (zE || (!I.n(cVar14.f4617h, 3))) {
                    c.b(renderNode, 1);
                } else {
                    c.b(renderNode, cVar14.f4631w);
                }
            }
        }
        if (!F1.j.a(this.f7326w, k2.f4391B)) {
            F f11 = k2.f4391B;
            this.f7326w = f11;
            if (f11 != null) {
                b bVar16 = this.f7312h;
                if (f11 instanceof D) {
                    d dVar = ((D) f11).a;
                    bVar16.g(S1.b.v(dVar.a, dVar.f4366b), S1.b.y(dVar.d(), dVar.c()), 0.0f);
                } else if (f11 instanceof C) {
                    bVar16.f4601j = null;
                    bVar16.f4599h = 9205357640488583168L;
                    bVar16.f4598g = 0L;
                    bVar16.f4600i = 0.0f;
                    bVar16.f4597f = true;
                    bVar16.f4604m = false;
                    bVar16.f4602k = ((C) f11).a;
                    bVar16.a();
                } else if (f11 instanceof E) {
                    E e2 = (E) f11;
                    C0307i c0307i = e2.f4385b;
                    if (c0307i != null) {
                        bVar16.f4601j = null;
                        bVar16.f4599h = 9205357640488583168L;
                        bVar16.f4598g = 0L;
                        bVar16.f4600i = 0.0f;
                        bVar16.f4597f = true;
                        bVar16.f4604m = false;
                        bVar16.f4602k = c0307i;
                        bVar16.a();
                    } else {
                        p003b0.e eVar = e2.a;
                        bVar16.g(S1.b.v(eVar.a, eVar.f4369b), S1.b.y(eVar.b(), eVar.a()), p003b0.a.b(eVar.f4375h));
                    }
                }
                if ((f11 instanceof C) && Build.VERSION.SDK_INT < 33 && (aVar = this.f7316l) != null) {
                    aVar.b();
                }
            }
            z2 = true;
        }
        this.f7324u = k2.f4392h;
        if (i3 != 0 || z2) {
            j1.a.a(this.f7314j);
        }
    }

    @Override // p052t0.e0
    public final void b(p003b0.b bVar, boolean z2) {
        if (!z2) {
            B.c(n(), bVar);
            return;
        }
        float[] fArrM = m();
        if (fArrM != null) {
            B.c(fArrM, bVar);
            return;
        }
        bVar.a = 0.0f;
        bVar.f4362b = 0.0f;
        bVar.f4363c = 0.0f;
        bVar.f4364d = 0.0f;
    }

    @Override // p052t0.e0
    public final void c(float[] fArr) {
        float[] fArrM = m();
        if (fArrM != null) {
            B.g(fArr, fArrM);
        }
    }

    @Override // p052t0.e0
    public final void d(float[] fArr) {
        B.g(fArr, n());
    }

    @Override // p052t0.e0
    public final void e(e eVar, a aVar) {
        y yVar = this.f7313i;
        if (yVar == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle".toString());
        }
        if (!this.f7312h.f4607q) {
            throw new IllegalArgumentException("layer should have been released before reuse".toString());
        }
        this.f7312h = yVar.b();
        this.f7318n = false;
        this.f7315k = eVar;
        this.f7316l = aVar;
        int i2 = S.f4430c;
        this.f7325v = S.f4429b;
        this.f7329z = false;
        this.f7317m = j.d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f7326w = null;
        this.f7324u = 0;
    }

    @Override // p052t0.e0
    public final boolean f(long j2) {
        float fD = p003b0.c.d(j2);
        float fE = p003b0.c.e(j2);
        if (this.f7312h.a.d()) {
            return M.s(this.f7312h.c(), fD, fE, null, null);
        }
        return true;
    }

    @Override // p052t0.e0
    public final void g() {
        this.f7315k = null;
        this.f7316l = null;
        this.f7318n = true;
        boolean z2 = this.f7320q;
        C0618u c0618u = this.f7314j;
        if (z2) {
            this.f7320q = false;
            c0618u.v(this, false);
        }
        y yVar = this.f7313i;
        if (yVar != null) {
            yVar.a(this.f7312h);
            c0618u.D(this);
        }
    }

    @Override // p052t0.e0
    public final long h(long j2, boolean z2) {
        if (!z2) {
            return B.b(j2, n());
        }
        float[] fArrM = m();
        if (fArrM != null) {
            return B.b(j2, fArrM);
        }
        return 9187343241974906880L;
    }

    @Override // p052t0.e0
    public final void i(long j2) {
        b bVar = this.f7312h;
        if (!h.a(bVar.f4608r, j2)) {
            bVar.f4608r = j2;
            long j3 = bVar.f4609s;
            bVar.a.i((int) (j2 >> 32), (int) (j2 & 4294967295L), j3);
        }
        j1.a.a(this.f7314j);
    }

    @Override // p052t0.e0
    public final void invalidate() {
        if (this.f7320q || this.f7318n) {
            return;
        }
        C0618u c0618u = this.f7314j;
        c0618u.invalidate();
        if (true != this.f7320q) {
            this.f7320q = true;
            c0618u.v(this, true);
        }
    }

    @Override // p052t0.e0
    public final void j() {
        if (this.f7320q) {
            if (!S.a(this.f7325v, S.f4429b) && !O0.j.a(this.f7312h.f4609s, this.f7317m)) {
                b bVar = this.f7312h;
                long jV = S1.b.v(S.b(this.f7325v) * ((int) (this.f7317m >> 32)), S.c(this.f7325v) * ((int) (this.f7317m & 4294967295L)));
                if (!p003b0.c.b(bVar.f4610t, jV)) {
                    bVar.f4610t = jV;
                    bVar.a.h(jV);
                }
            }
            b bVar2 = this.f7312h;
            O0.b bVar3 = this.f7321r;
            k kVar = this.f7322s;
            long j2 = this.f7317m;
            boolean zA = O0.j.a(bVar2.f4609s, j2);
            c cVar = bVar2.a;
            if (!zA) {
                bVar2.f4609s = j2;
                long j3 = bVar2.f4608r;
                cVar.i((int) (j3 >> 32), (int) (4294967295L & j3), j2);
                if (bVar2.f4599h == 9205357640488583168L) {
                    bVar2.f4597f = true;
                    bVar2.a();
                }
            }
            bVar2.f4593b = bVar3;
            bVar2.f4594c = kVar;
            bVar2.f4595d = this.f7311A;
            cVar.getClass();
            bVar2.e();
            if (this.f7320q) {
                this.f7320q = false;
                this.f7314j.v(this, false);
            }
        }
    }

    @Override // p052t0.e0
    public final void k(InterfaceC0315q interfaceC0315q, b bVar) {
        boolean z2;
        Canvas canvasA = AbstractC0301c.a(interfaceC0315q);
        if (!canvasA.isHardwareAccelerated()) {
            b bVar2 = this.f7312h;
            long j2 = bVar2.f4608r;
            float f2 = (int) (j2 >> 32);
            float f3 = (int) (j2 & 4294967295L);
            long j3 = this.f7317m;
            float f4 = f2 + ((int) (j3 >> 32));
            float f5 = f3 + ((int) (4294967295L & j3));
            if (bVar2.a.f4616g < 1.0f) {
                C0305g c0305gG = this.f7328y;
                if (c0305gG == null) {
                    c0305gG = I.g();
                    this.f7328y = c0305gG;
                }
                c0305gG.c(this.f7312h.a.f4616g);
                canvasA.saveLayer(f2, f3, f4, f5, c0305gG.a);
            } else {
                interfaceC0315q.k();
            }
            interfaceC0315q.q(f2, f3);
            interfaceC0315q.h(n());
            b bVar3 = this.f7312h;
            c cVar = bVar3.a;
            if (cVar.f4628t && cVar.f4628t) {
                F fC = bVar3.c();
                if (fC instanceof D) {
                    InterfaceC0315q.e(interfaceC0315q, ((D) fC).a);
                } else if (fC instanceof E) {
                    C0307i c0307iH = this.f7327x;
                    if (c0307iH == null) {
                        c0307iH = I.h();
                        this.f7327x = c0307iH;
                    }
                    c0307iH.e();
                    G.b(c0307iH, ((E) fC).a);
                    interfaceC0315q.g(c0307iH, 1);
                } else if (fC instanceof C) {
                    interfaceC0315q.g(((C) fC).a, 1);
                }
            }
            e eVar = this.f7315k;
            if (eVar != null) {
                eVar.i(interfaceC0315q, null);
            }
            interfaceC0315q.c();
            return;
        }
        j();
        this.f7329z = this.f7312h.a.f4622m > 0.0f;
        p010e0.b bVar4 = this.f7323t;
        n nVar = bVar4.f4586i;
        nVar.m(interfaceC0315q);
        nVar.f1704b = bVar;
        b bVar5 = this.f7312h;
        InterfaceC0315q interfaceC0315qD = bVar4.B().d();
        b bVar6 = (b) bVar4.B().f1704b;
        if (bVar5.f4607q) {
            return;
        }
        c cVar2 = bVar5.a;
        if (!cVar2.f4612c.hasDisplayList()) {
            try {
                bVar5.e();
            } catch (Throwable unused) {
            }
        }
        bVar5.a();
        boolean z3 = cVar2.f4622m > 0.0f;
        if (z3) {
            interfaceC0315qD.i();
        }
        Canvas canvasA2 = AbstractC0301c.a(interfaceC0315qD);
        boolean z4 = !canvasA2.isHardwareAccelerated();
        if (z4) {
            canvasA2.save();
            long j4 = bVar5.f4608r;
            float f6 = (int) (j4 >> 32);
            float f7 = (int) (j4 & 4294967295L);
            long j5 = bVar5.f4609s;
            float f8 = f6 + ((int) (j5 >> 32));
            float f9 = f7 + ((int) (4294967295L & j5));
            float f10 = cVar2.f4616g;
            cVar2.getClass();
            int i2 = cVar2.f4617h;
            if (f10 < 1.0f || !I.n(i2, 3) || S1.b.E(cVar2.f4631w, 1)) {
                C0305g c0305gG2 = bVar5.f4605n;
                if (c0305gG2 == null) {
                    c0305gG2 = I.g();
                    bVar5.f4605n = c0305gG2;
                }
                c0305gG2.c(f10);
                c0305gG2.d(i2);
                c0305gG2.f(null);
                canvasA2.saveLayer(f6, f7, f8, f9, c0305gG2.a);
            } else {
                canvasA2.save();
            }
            canvasA2.translate(f6, f7);
            Matrix matrix = cVar2.f4614e;
            if (matrix == null) {
                matrix = new Matrix();
                cVar2.f4614e = matrix;
            }
            cVar2.f4612c.getMatrix(matrix);
            canvasA2.concat(matrix);
        }
        boolean z5 = bVar5.f4604m || (z4 && cVar2.f4628t);
        if (z5) {
            interfaceC0315qD.k();
            F fC2 = bVar5.c();
            if (fC2 instanceof D) {
                InterfaceC0315q.e(interfaceC0315qD, fC2.a());
            } else if (fC2 instanceof E) {
                C0307i c0307iH2 = bVar5.f4603l;
                if (c0307iH2 != null) {
                    c0307iH2.a.rewind();
                } else {
                    c0307iH2 = I.h();
                    bVar5.f4603l = c0307iH2;
                }
                G.b(c0307iH2, ((E) fC2).a);
                interfaceC0315qD.g(c0307iH2, 1);
            } else if (fC2 instanceof C) {
                interfaceC0315qD.g(((C) fC2).a, 1);
            }
        }
        if (bVar6 != null) {
            F.F f11 = bVar6.p;
            if (!f11.a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            p021i.B b2 = (p021i.B) f11.f681d;
            if (b2 != null) {
                b2.a(bVar5);
            } else if (((b) f11.f679b) != null) {
                int i3 = p021i.G.a;
                p021i.B b3 = new p021i.B();
                b bVar7 = (b) f11.f679b;
                F1.j.b(bVar7);
                b3.a(bVar7);
                b3.a(bVar5);
                f11.f681d = b3;
                f11.f679b = null;
            } else {
                f11.f679b = bVar5;
            }
            p021i.B b4 = (p021i.B) f11.f682e;
            if (b4 != null) {
                z2 = !b4.j(bVar5);
            } else if (((b) f11.f680c) != bVar5) {
                z2 = true;
            } else {
                f11.f680c = null;
                z2 = false;
            }
            if (z2) {
                bVar5.f4606o++;
            }
        }
        AbstractC0301c.a(interfaceC0315qD).drawRenderNode(cVar2.f4612c);
        if (z5) {
            interfaceC0315qD.c();
        }
        if (z3) {
            interfaceC0315qD.o();
        }
        if (z4) {
            canvasA2.restore();
        }
    }

    @Override // p052t0.e0
    public final void l(long j2) {
        if (O0.j.a(j2, this.f7317m)) {
            return;
        }
        this.f7317m = j2;
        if (this.f7320q || this.f7318n) {
            return;
        }
        C0618u c0618u = this.f7314j;
        c0618u.invalidate();
        if (true != this.f7320q) {
            this.f7320q = true;
            c0618u.v(this, true);
        }
    }

    public final float[] m() {
        float[] fArrN = n();
        float[] fArrA = this.p;
        if (fArrA == null) {
            fArrA = B.a();
            this.p = fArrA;
        }
        if (M.q(fArrN, fArrA)) {
            return fArrA;
        }
        return null;
    }

    public final float[] n() {
        b bVar = this.f7312h;
        long jG = S1.b.I(bVar.f4610t) ? S1.b.G(j.S(this.f7317m)) : bVar.f4610t;
        float[] fArr = this.f7319o;
        B.d(fArr);
        float[] fArrA = B.a();
        B.h(fArrA, -p003b0.c.d(jG), -p003b0.c.e(jG), 0.0f);
        B.g(fArr, fArrA);
        float[] fArrA2 = B.a();
        c cVar = bVar.a;
        B.h(fArrA2, cVar.f4620k, cVar.f4621l, 0.0f);
        double d2 = (((double) cVar.p) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f2 = fArrA2[1];
        float f3 = fArrA2[2];
        float f4 = fArrA2[5];
        float f5 = fArrA2[6];
        float f6 = fArrA2[9];
        float f7 = fArrA2[10];
        float f8 = fArrA2[13];
        float f9 = fArrA2[14];
        fArrA2[1] = (f2 * fCos) - (f3 * fSin);
        fArrA2[2] = (f3 * fCos) + (f2 * fSin);
        fArrA2[5] = (f4 * fCos) - (f5 * fSin);
        fArrA2[6] = (f5 * fCos) + (f4 * fSin);
        fArrA2[9] = (f6 * fCos) - (f7 * fSin);
        fArrA2[10] = (f7 * fCos) + (f6 * fSin);
        fArrA2[13] = (f8 * fCos) - (f9 * fSin);
        fArrA2[14] = (f9 * fCos) + (f8 * fSin);
        double d3 = (((double) cVar.f4625q) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(d3);
        float fSin2 = (float) Math.sin(d3);
        float f10 = fArrA2[0];
        float f11 = fArrA2[2];
        float f12 = fArrA2[4];
        float f13 = fArrA2[6];
        float f14 = fArrA2[8];
        float f15 = fArrA2[10];
        float f16 = fArrA2[12];
        float f17 = fArrA2[14];
        fArrA2[0] = (f11 * fSin2) + (f10 * fCos2);
        fArrA2[2] = (f11 * fCos2) + ((-f10) * fSin2);
        fArrA2[4] = (f13 * fSin2) + (f12 * fCos2);
        fArrA2[6] = (f13 * fCos2) + ((-f12) * fSin2);
        fArrA2[8] = (f15 * fSin2) + (f14 * fCos2);
        fArrA2[10] = (f15 * fCos2) + ((-f14) * fSin2);
        fArrA2[12] = (f17 * fSin2) + (f16 * fCos2);
        fArrA2[14] = (f17 * fCos2) + ((-f16) * fSin2);
        B.e(fArrA2, cVar.f4626r);
        B.f(fArrA2, cVar.f4618i, cVar.f4619j, 1.0f);
        B.g(fArr, fArrA2);
        float[] fArrA3 = B.a();
        B.h(fArrA3, p003b0.c.d(jG), p003b0.c.e(jG), 0.0f);
        B.g(fArr, fArrA3);
        return fArr;
    }
}
