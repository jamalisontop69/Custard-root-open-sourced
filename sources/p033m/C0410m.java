package p033m;

import J.C0114d;
import J.C0135n0;
import J.Z;
import K1.j;
import S0.h;
import S1.b;
import V.l;
import V.o;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p003b0.c;
import p003b0.f;
import p006c0.I;
import p037n0.r;
import p037n0.z;
import p039o.C0465s0;
import p039o.C0469u0;
import p050s1.m;
import p062w1.d;
import p065x1.a;

/* JADX INFO: renamed from: m.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0410m implements h0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f5509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D f5510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0135n0 f5511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f5514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r f5515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f5516o;

    public C0410m(Context context, f0 f0Var) {
        D d2 = new D(context, I.B(f0Var.a));
        this.f5510i = d2;
        m mVar = m.a;
        this.f5511j = C0114d.M(mVar, Z.f1889j);
        this.f5512k = true;
        this.f5514m = 0L;
        this.f5516o = z.a(l.f3043b, mVar, new C0409l(this, null)).g(Build.VERSION.SDK_INT >= 31 ? new C(this, d2) : new C(this, d2, f0Var));
    }

    public final void a() {
        boolean zIsFinished;
        D d2 = this.f5510i;
        EdgeEffect edgeEffect = d2.f5385d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = d2.f5386e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = d2.f5387f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = d2.f5388g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    @Override // p033m.h0
    public final long b(long j2, int i2, A.I i3) {
        float fH;
        float fJ;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (f.e(this.f5514m)) {
            i3.getClass();
            C0469u0 c0469u0 = (C0469u0) i3.f37j;
            return new c(C0469u0.a(c0469u0, c0469u0.f6069h, j2, c0469u0.f6068g)).a;
        }
        boolean z6 = this.f5513l;
        boolean z7 = true;
        D d2 = this.f5510i;
        if (!z6) {
            if (D.g(d2.f5387f)) {
                i(0L);
            }
            if (D.g(d2.f5388g)) {
                j(0L);
            }
            if (D.g(d2.f5385d)) {
                k(0L);
            }
            if (D.g(d2.f5386e)) {
                h(0L);
            }
            this.f5513l = true;
        }
        if (c.e(j2) == 0.0f) {
            fH = 0.0f;
        } else if (D.g(d2.f5385d)) {
            fH = k(j2);
            if (!D.g(d2.f5385d)) {
                d2.e().onRelease();
            }
        } else if (D.g(d2.f5386e)) {
            fH = h(j2);
            if (!D.g(d2.f5386e)) {
                d2.b().onRelease();
            }
        } else {
            fH = 0.0f;
        }
        if (c.d(j2) == 0.0f) {
            fJ = 0.0f;
        } else if (D.g(d2.f5387f)) {
            fJ = i(j2);
            if (!D.g(d2.f5387f)) {
                d2.c().onRelease();
            }
        } else if (D.g(d2.f5388g)) {
            fJ = j(j2);
            if (!D.g(d2.f5388g)) {
                d2.d().onRelease();
            }
        } else {
            fJ = 0.0f;
        }
        long jV = b.v(fJ, fH);
        if (!c.b(jV, 0L)) {
            g();
        }
        long jG = c.g(j2, jV);
        i3.getClass();
        C0469u0 c0469u1 = (C0469u0) i3.f37j;
        long j3 = new c(C0469u0.a(c0469u1, c0469u1.f6069h, jG, c0469u1.f6068g)).a;
        long jG2 = c.g(jG, j3);
        if (i2 != 1) {
            z2 = false;
        } else {
            if (c.d(jG2) > 0.5f) {
                i(jG2);
            } else {
                if (c.d(jG2) < -0.5f) {
                    j(jG2);
                } else {
                    z4 = false;
                }
                if (c.e(jG2) > 0.5f) {
                    k(jG2);
                } else {
                    if (c.e(jG2) < -0.5f) {
                        h(jG2);
                    } else {
                        z5 = false;
                    }
                    if (!z4 || z5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                z5 = true;
                if (z4) {
                }
                z2 = true;
            }
            z4 = true;
            if (c.e(jG2) > 0.5f) {
                k(jG2);
            } else {
                if (c.e(jG2) < -0.5f) {
                    h(jG2);
                } else {
                    z5 = false;
                }
                if (z4) {
                }
                z2 = true;
            }
            z5 = true;
            if (z4) {
            }
            z2 = true;
        }
        if (!D.f(d2.f5387f) || c.d(j2) >= 0.0f) {
            z3 = false;
        } else {
            EdgeEffect edgeEffectC = d2.c();
            float fD = c.d(j2);
            if (edgeEffectC instanceof M) {
                M m2 = (M) edgeEffectC;
                float f2 = m2.f5412b + fD;
                m2.f5412b = f2;
                if (Math.abs(f2) > m2.a) {
                    m2.onRelease();
                }
            } else {
                edgeEffectC.onRelease();
            }
            z3 = !D.f(d2.f5387f);
        }
        if (D.f(d2.f5388g) && c.d(j2) > 0.0f) {
            EdgeEffect edgeEffectD = d2.d();
            float fD2 = c.d(j2);
            if (edgeEffectD instanceof M) {
                M m3 = (M) edgeEffectD;
                float f3 = m3.f5412b + fD2;
                m3.f5412b = f3;
                if (Math.abs(f3) > m3.a) {
                    m3.onRelease();
                }
            } else {
                edgeEffectD.onRelease();
            }
            z3 = z3 || !D.f(d2.f5388g);
        }
        if (D.f(d2.f5385d) && c.e(j2) < 0.0f) {
            EdgeEffect edgeEffectE = d2.e();
            float fE = c.e(j2);
            if (edgeEffectE instanceof M) {
                M m4 = (M) edgeEffectE;
                float f4 = m4.f5412b + fE;
                m4.f5412b = f4;
                if (Math.abs(f4) > m4.a) {
                    m4.onRelease();
                }
            } else {
                edgeEffectE.onRelease();
            }
            z3 = z3 || !D.f(d2.f5385d);
        }
        if (D.f(d2.f5386e) && c.e(j2) > 0.0f) {
            EdgeEffect edgeEffectB = d2.b();
            float fE2 = c.e(j2);
            if (edgeEffectB instanceof M) {
                M m5 = (M) edgeEffectB;
                float f5 = m5.f5412b + fE2;
                m5.f5412b = f5;
                if (Math.abs(f5) > m5.a) {
                    m5.onRelease();
                }
            } else {
                edgeEffectB.onRelease();
            }
            z3 = z3 || !D.f(d2.f5386e);
        }
        if (!z3 && !z2) {
            z7 = false;
        }
        if (z7) {
            g();
        }
        return c.h(jV, j3);
    }

    public final long c() {
        c cVar = this.f5509h;
        long jG = cVar != null ? cVar.a : b.G(this.f5514m);
        return b.v(c.d(jG) / f.d(this.f5514m), c.e(jG) / f.b(this.f5514m));
    }

    @Override // p033m.h0
    public final o d() {
        return this.f5516o;
    }

    @Override // p033m.h0
    public final boolean e() {
        D d2 = this.f5510i;
        EdgeEffect edgeEffect = d2.f5385d;
        C0411n c0411n = C0411n.a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = d2.f5386e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = d2.f5387f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = d2.f5388g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:111:0x0214  */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:83:0x019a  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c8  */
    @Override // p033m.h0
    public final Object f(long j2, C0465s0 c0465s0, d dVar) {
        C0407j c0407j;
        float fB;
        float fC;
        long jD;
        long jD2;
        float fB2;
        D d2;
        EdgeEffect edgeEffectD;
        int i2;
        EdgeEffect edgeEffectB;
        int i3;
        EdgeEffect edgeEffectE;
        int iO;
        EdgeEffect edgeEffectC;
        int iO2;
        C0410m c0410m = this;
        if (dVar instanceof C0407j) {
            c0407j = (C0407j) dVar;
            int i4 = c0407j.f5496o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0407j.f5496o = i4 - Integer.MIN_VALUE;
            } else {
                c0407j = new C0407j(c0410m, dVar);
            }
        } else {
            c0407j = new C0407j(c0410m, dVar);
        }
        Object objO = c0407j.f5494m;
        a aVar = a.f7495h;
        int i5 = c0407j.f5496o;
        m mVar = m.a;
        if (i5 != 0) {
            if (i5 == 1) {
                h.R(objO);
            }
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = c0407j.f5493l;
            C0410m c0410m2 = c0407j.f5492k;
            h.R(objO);
            c0410m = c0410m2;
            jD = j3;
            jD2 = O0.o.d(jD, ((O0.o) objO).a);
            c0410m.f5513l = false;
            fB2 = O0.o.b(jD2);
            d2 = c0410m.f5510i;
            if (fB2 > 0.0f) {
                edgeEffectC = d2.c();
                iO2 = H1.a.O(O0.o.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectC.isFinished()) {
                    edgeEffectC.onAbsorb(iO2);
                }
            } else if (O0.o.b(jD2) < 0.0f) {
                edgeEffectD = d2.d();
                i2 = -H1.a.O(O0.o.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD.isFinished()) {
                    edgeEffectD.onAbsorb(i2);
                }
            }
            if (O0.o.c(jD2) > 0.0f) {
                edgeEffectE = d2.e();
                iO = H1.a.O(O0.o.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectE.isFinished()) {
                    edgeEffectE.onAbsorb(iO);
                }
            } else if (O0.o.c(jD2) < 0.0f) {
                edgeEffectB = d2.b();
                i3 = -H1.a.O(O0.o.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB.isFinished()) {
                    edgeEffectB.onAbsorb(i3);
                }
            }
            if (jD2 != 0) {
                c0410m.g();
            }
            c0410m.a();
            return mVar;
        }
        h.R(objO);
        if (f.e(c0410m.f5514m)) {
            c0407j.f5496o = 1;
            c0465s0.getClass();
            C0465s0 c0465s1 = new C0465s0(c0465s0.f6058o, c0407j);
            c0465s1.f6057n = j2;
            return c0465s1.o(mVar) == aVar ? aVar : mVar;
        }
        float fB3 = O0.o.b(j2);
        D d3 = c0410m.f5510i;
        if (fB3 > 0.0f && D.g(d3.f5387f)) {
            EdgeEffect edgeEffectC2 = d3.c();
            int iO3 = H1.a.O(O0.o.b(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectC2.isFinished()) {
                edgeEffectC2.onAbsorb(iO3);
            }
            fB = O0.o.b(j2);
        } else if (O0.o.b(j2) >= 0.0f || !D.g(d3.f5388g)) {
            fB = 0.0f;
        } else {
            EdgeEffect edgeEffectD2 = d3.d();
            int i6 = -H1.a.O(O0.o.b(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD2.isFinished()) {
                edgeEffectD2.onAbsorb(i6);
            }
            fB = O0.o.b(j2);
        }
        if (O0.o.c(j2) > 0.0f && D.g(d3.f5385d)) {
            EdgeEffect edgeEffectE2 = d3.e();
            int iO4 = H1.a.O(O0.o.c(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectE2.isFinished()) {
                edgeEffectE2.onAbsorb(iO4);
            }
            fC = O0.o.c(j2);
        } else if (O0.o.c(j2) >= 0.0f || !D.g(d3.f5386e)) {
            fC = 0.0f;
        } else {
            EdgeEffect edgeEffectB2 = d3.b();
            int i7 = -H1.a.O(O0.o.c(j2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB2.isFinished()) {
                edgeEffectB2.onAbsorb(i7);
            }
            fC = O0.o.c(j2);
        }
        long jD3 = H1.a.d(fB, fC);
        if (jD3 != 0) {
            g();
        }
        jD = O0.o.d(j2, jD3);
        c0407j.f5492k = c0410m;
        c0407j.f5493l = jD;
        c0407j.f5496o = 2;
        c0465s0.getClass();
        C0465s0 c0465s2 = new C0465s0(c0465s0.f6058o, c0407j);
        c0465s2.f6057n = jD;
        objO = c0465s2.o(mVar);
        if (objO == aVar) {
            return aVar;
        }
        jD2 = O0.o.d(jD, ((O0.o) objO).a);
        c0410m.f5513l = false;
        fB2 = O0.o.b(jD2);
        d2 = c0410m.f5510i;
        if (fB2 > 0.0f) {
            edgeEffectC = d2.c();
            iO2 = H1.a.O(O0.o.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectC.onAbsorb(iO2);
            } else {
                edgeEffectC.onAbsorb(iO2);
            }
        } else if (O0.o.b(jD2) < 0.0f) {
            edgeEffectD = d2.d();
            i2 = -H1.a.O(O0.o.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD.onAbsorb(i2);
            } else {
                edgeEffectD.onAbsorb(i2);
            }
        }
        if (O0.o.c(jD2) > 0.0f) {
            edgeEffectE = d2.e();
            iO = H1.a.O(O0.o.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectE.onAbsorb(iO);
            } else {
                edgeEffectE.onAbsorb(iO);
            }
        } else if (O0.o.c(jD2) < 0.0f) {
            edgeEffectB = d2.b();
            i3 = -H1.a.O(O0.o.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB.onAbsorb(i3);
            } else {
                edgeEffectB.onAbsorb(i3);
            }
        }
        if (jD2 != 0) {
            c0410m.g();
        }
        c0410m.a();
        return mVar;
    }

    public final void g() {
        if (this.f5512k) {
            this.f5511j.setValue(m.a);
        }
    }

    public final float h(long j2) {
        float fD = c.d(c());
        float fE = c.e(j2) / f.b(this.f5514m);
        EdgeEffect edgeEffectB = this.f5510i.b();
        float fC = -fE;
        float f2 = 1 - fD;
        int i2 = Build.VERSION.SDK_INT;
        C0411n c0411n = C0411n.a;
        if (i2 >= 31) {
            fC = c0411n.c(edgeEffectB, fC, f2);
        } else {
            edgeEffectB.onPull(fC, f2);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffectB) : 0.0f) == 0.0f ? f.b(this.f5514m) * (-fC) : c.e(j2);
    }

    public final float i(long j2) {
        float fE = c.e(c());
        float fD = c.d(j2) / f.d(this.f5514m);
        EdgeEffect edgeEffectC = this.f5510i.c();
        float f2 = 1 - fE;
        int i2 = Build.VERSION.SDK_INT;
        C0411n c0411n = C0411n.a;
        if (i2 >= 31) {
            fD = c0411n.c(edgeEffectC, fD, f2);
        } else {
            edgeEffectC.onPull(fD, f2);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffectC) : 0.0f) == 0.0f ? f.d(this.f5514m) * fD : c.d(j2);
    }

    public final float j(long j2) {
        float fE = c.e(c());
        float fD = c.d(j2) / f.d(this.f5514m);
        EdgeEffect edgeEffectD = this.f5510i.d();
        float fC = -fD;
        int i2 = Build.VERSION.SDK_INT;
        C0411n c0411n = C0411n.a;
        if (i2 >= 31) {
            fC = c0411n.c(edgeEffectD, fC, fE);
        } else {
            edgeEffectD.onPull(fC, fE);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffectD) : 0.0f) == 0.0f ? f.d(this.f5514m) * (-fC) : c.d(j2);
    }

    public final float k(long j2) {
        float fD = c.d(c());
        float fE = c.e(j2) / f.b(this.f5514m);
        EdgeEffect edgeEffectE = this.f5510i.e();
        int i2 = Build.VERSION.SDK_INT;
        C0411n c0411n = C0411n.a;
        if (i2 >= 31) {
            fE = c0411n.c(edgeEffectE, fE, fD);
        } else {
            edgeEffectE.onPull(fE, fD);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c0411n.b(edgeEffectE) : 0.0f) == 0.0f ? f.b(this.f5514m) * fE : c.e(j2);
    }

    public final void l(long j2) {
        boolean zA = f.a(this.f5514m, 0L);
        boolean z2 = !f.a(j2, this.f5514m);
        this.f5514m = j2;
        if (z2) {
            long jD = j.d(H1.a.O(f.d(j2)), H1.a.O(f.b(j2)));
            D d2 = this.f5510i;
            d2.f5384c = jD;
            EdgeEffect edgeEffect = d2.f5385d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect2 = d2.f5386e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect3 = d2.f5387f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
            EdgeEffect edgeEffect4 = d2.f5388g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
            EdgeEffect edgeEffect5 = d2.f5389h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect6 = d2.f5390i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect7 = d2.f5391j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
            EdgeEffect edgeEffect8 = d2.f5392k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
        }
        if (zA || !z2) {
            return;
        }
        g();
        a();
    }
}
