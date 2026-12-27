package p048s;

import A.I;
import A.z;
import E1.c;
import E1.e;
import G.C0078i0;
import I0.n;
import J.C0114d;
import J.C0135n0;
import J.InterfaceC0119f0;
import J.Z;
import K1.j;
import M1.A;
import M1.InterfaceC0190y;
import S1.b;
import T.g;
import T.r;
import androidx.compose.foundation.lazy.layout.a;
import java.util.List;
import p030l.AbstractC0377e;
import p030l.C0386n;
import p030l.C0387o;
import p030l.p0;
import p033m.a0;
import p037n0.h;
import p039o.C0461q;
import p039o.InterfaceC0456n0;
import p050s1.m;
import p052t0.D;
import p053t1.l;
import p054u.C0558d;
import p054u.C0561g;
import p054u.G;
import p054u.J;
import p054u.U;
import p054u.W;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class x implements InterfaceC0456n0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final z f6464x = j.L(r.f6449i, n.f6411k);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f6466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f6467d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6471h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public D f6474k;
    public final J p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0135n0 f6482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0135n0 f6483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final InterfaceC0119f0 f6484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0386n f6485w;
    public final C0528a a = new C0528a(2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f6468e = new e(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f6469f = C0114d.M(A.f6347b, Z.f1889j);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p044q.j f6470g = new p044q.j();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0461q f6472i = new C0461q(new I(this, 26));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6473j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f6475l = new s(this, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0558d f6476m = new C0558d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f6477n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f6478o = new h(2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f6479q = new e(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final G f6480r = new G();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC0119f0 f6481s = b.C();

    public x(int i2, int i3) {
        this.f6467d = new q(i2, i3, 0);
        this.p = new J(new C0078i0(i2, 3, this));
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        this.f6482t = C0114d.M(bool, z2);
        this.f6483u = C0114d.M(bool, z2);
        this.f6484v = b.C();
        this.f6485w = new C0386n(p0.a, Float.valueOf(0.0f), new C0387o(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean a() {
        return ((Boolean) this.f6482t.getValue()).booleanValue();
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean b() {
        return this.f6472i.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p039o.InterfaceC0456n0
    public final Object c(a0 a0Var, e eVar, d dVar) {
        t tVar;
        if (dVar instanceof t) {
            tVar = (t) dVar;
            int i2 = tVar.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tVar.p = i2 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, dVar);
            }
        } else {
            tVar = new t(this, dVar);
        }
        Object obj = tVar.f6455n;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = tVar.p;
        if (i3 != 0) {
            if (i3 == 1) {
                eVar = tVar.f6454m;
                a0Var = tVar.f6453l;
                this = tVar.f6452k;
                S0.h.R(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            return m.a;
        }
        S0.h.R(obj);
        tVar.f6452k = this;
        tVar.f6453l = a0Var;
        tVar.f6454m = eVar;
        tVar.p = 1;
        if (this.f6476m.j(tVar) == aVar) {
            return aVar;
        }
        C0461q c0461q = this.f6472i;
        tVar.f6452k = null;
        tVar.f6453l = null;
        tVar.f6454m = null;
        tVar.p = 2;
        if (c0461q.c(a0Var, eVar, tVar) == aVar) {
            return aVar;
        }
        return m.a;
    }

    @Override // p039o.InterfaceC0456n0
    public final float d(float f2) {
        return this.f6472i.d(f2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean e() {
        return ((Boolean) this.f6483u.getValue()).booleanValue();
    }

    public final void f(o oVar, boolean z2, boolean z3) {
        if (!z2 && this.f6465b) {
            this.f6466c = oVar;
            return;
        }
        if (z2) {
            this.f6465b = true;
        }
        p pVar = oVar.a;
        this.f6483u.setValue(Boolean.valueOf(((pVar != null ? pVar.a : 0) == 0 && oVar.f6413b == 0) ? false : true));
        this.f6482t.setValue(Boolean.valueOf(oVar.f6414c));
        this.f6471h -= oVar.f6415d;
        this.f6469f.setValue(oVar);
        q qVar = this.f6467d;
        if (z3) {
            int i2 = oVar.f6413b;
            if (i2 < 0.0f) {
                qVar.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i2 + ')').toString());
            }
            qVar.f6445c.h(i2);
        } else {
            qVar.getClass();
            qVar.f6447e = pVar != null ? pVar.f6436j : null;
            if (qVar.f6446d || oVar.f6424m > 0) {
                qVar.f6446d = true;
                int i3 = oVar.f6413b;
                if (i3 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i3 + ')').toString());
                }
                qVar.c(pVar != null ? pVar.a : 0, i3);
            }
            if (this.f6473j) {
                C0528a c0528a = this.a;
                if (c0528a.f6348b != -1) {
                    List list = oVar.f6421j;
                    if (!list.isEmpty()) {
                        if (c0528a.f6348b != (c0528a.f6349c ? ((p) l.p0(list)).a + 1 : ((p) l.k0(list)).a - 1)) {
                            c0528a.f6348b = -1;
                            p054u.I i4 = (p054u.I) c0528a.f6350d;
                            if (i4 != null) {
                                i4.cancel();
                            }
                            c0528a.f6350d = null;
                        }
                    }
                }
            }
        }
        if (z2) {
            float fT0 = oVar.f6419h.t0(A.a);
            float f2 = oVar.f6416e;
            if (f2 <= fT0) {
                return;
            }
            g gVarC = r.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = r.d(gVarC);
            try {
                float fFloatValue = ((Number) this.f6485w.f5279i.getValue()).floatValue();
                C0386n c0386n = this.f6485w;
                boolean z4 = c0386n.f5283m;
                InterfaceC0190y interfaceC0190y = oVar.f6418g;
                if (z4) {
                    this.f6485w = AbstractC0377e.h(c0386n, fFloatValue - f2);
                    A.p(interfaceC0190y, null, null, new v(this, null), 3);
                } else {
                    this.f6485w = new C0386n(p0.a, Float.valueOf(-f2), null, 60);
                    A.p(interfaceC0190y, null, null, new w(this, null), 3);
                }
            } finally {
                r.f(gVarC, gVarD, cVarF);
            }
        }
    }

    public final o g() {
        return (o) this.f6469f.getValue();
    }

    public final void h(float f2, o oVar) {
        p054u.I i2;
        p054u.I i3;
        Object obj;
        p054u.I i4;
        if (this.f6473j) {
            C0528a c0528a = this.a;
            c0528a.getClass();
            if (!oVar.f6421j.isEmpty()) {
                boolean z2 = f2 < 0.0f;
                List list = oVar.f6421j;
                int i5 = z2 ? ((p) l.p0(list)).a + 1 : ((p) l.k0(list)).a - 1;
                if (i5 < 0 || i5 >= oVar.f6424m) {
                    return;
                }
                if (i5 != c0528a.f6348b) {
                    if (c0528a.f6349c != z2 && (i4 = (p054u.I) c0528a.f6350d) != null) {
                        i4.cancel();
                    }
                    c0528a.f6349c = z2;
                    c0528a.f6348b = i5;
                    x xVar = this.f6479q.a;
                    g gVarC = r.c();
                    c cVarF = gVarC != null ? gVarC.f() : null;
                    g gVarD = r.d(gVarC);
                    try {
                        long j2 = ((o) xVar.f6469f.getValue()).f6420i;
                        r.f(gVarC, gVarD, cVarF);
                        J j3 = xVar.p;
                        n nVar = j3.f6948c;
                        if (nVar != null) {
                            U u2 = new U(nVar, i5, j2, j3.f6947b);
                            ((W) nVar.f1705c).a(u2);
                            obj = u2;
                        } else {
                            obj = C0561g.a;
                        }
                        c0528a.f6350d = obj;
                    } catch (Throwable th) {
                        r.f(gVarC, gVarD, cVarF);
                        throw th;
                    }
                }
                if (!z2) {
                    if (oVar.f6422k - ((p) l.k0(list)).f6439m >= f2 || (i2 = (p054u.I) c0528a.f6350d) == null) {
                        return;
                    }
                    i2.a();
                    return;
                }
                p pVar = (p) l.p0(list);
                if (((pVar.f6439m + pVar.f6440n) + oVar.p) - oVar.f6423l >= (-f2) || (i3 = (p054u.I) c0528a.f6350d) == null) {
                    return;
                }
                i3.a();
            }
        }
    }

    public final void i(int i2, int i3) {
        q qVar = this.f6467d;
        if (qVar.f6444b.g() != i2 || qVar.f6445c.g() != i3) {
            this.f6477n.e();
        }
        qVar.c(i2, i3);
        qVar.f6447e = null;
        D d2 = this.f6474k;
        if (d2 != null) {
            d2.l();
        }
    }
}
