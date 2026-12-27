package p039o;

import A.I;
import C0.C0037a;
import E1.c;
import M1.A;
import O1.g;
import S0.h;
import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a;
import java.util.List;
import p000a0.k;
import p000a0.n;
import p000a0.t;
import p030l.C0396y;
import p031l0.d;
import p033m.L;
import p033m.h0;
import p037n0.F;
import p037n0.q;
import p037n0.s;
import p037n0.z;
import p044q.b;
import p044q.j;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.InterfaceC0539k;
import p052t0.b0;
import p052t0.k0;
import p052t0.m0;
import p057v.i;

/* JADX INFO: renamed from: o.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0454m0 extends AbstractC0541m implements b0, n, d, m0, k0, InterfaceC0539k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public g f6013A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f6014B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f6015C;
    public F D;
    public h0 E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public C0453m f6016F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final p034m0.d f6017G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final V f6018H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final C0453m f6019I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final C0469u0 f6020J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final C0434c0 f6021K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0449k f6022L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0429a f6023M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0037a f6024N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public C0452l0 f6025O;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public N f6026w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public c f6027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6028y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f6029z;

    public C0454m0(h0 h0Var, InterfaceC0435d interfaceC0435d, C0453m c0453m, N n2, InterfaceC0456n0 interfaceC0456n0, j jVar, boolean z2, boolean z3) {
        X x2 = a.a;
        C0437e c0437e = C0437e.f5960k;
        this.f6026w = n2;
        this.f6027x = c0437e;
        this.f6028y = z2;
        this.f6029z = jVar;
        this.E = h0Var;
        this.f6016F = c0453m;
        p034m0.d dVar = new p034m0.d();
        this.f6017G = dVar;
        V v2 = new V();
        v2.f5927u = z2;
        I0(v2);
        this.f6018H = v2;
        C0453m c0453m2 = new C0453m(new C0396y(new A.F(a.f4043c)));
        this.f6019I = c0453m2;
        h0 h0Var2 = this.E;
        C0453m c0453m3 = this.f6016F;
        C0469u0 c0469u0 = new C0469u0(interfaceC0456n0, h0Var2, c0453m3 == null ? c0453m2 : c0453m3, n2, z3, dVar);
        this.f6020J = c0469u0;
        C0434c0 c0434c0 = new C0434c0(c0469u0, z2);
        this.f6021K = c0434c0;
        C0449k c0449k = new C0449k(n2, c0469u0, z3, interfaceC0435d);
        I0(c0449k);
        this.f6022L = c0449k;
        I0(new p034m0.g(c0434c0, dVar));
        I0(new t());
        i iVar = new i();
        iVar.f7466u = c0449k;
        I0(iVar);
        I0(new L(new I(this, 24)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object L0(C0454m0 c0454m0, p062w1.d dVar) {
        G g2;
        c0454m0.getClass();
        if (dVar instanceof G) {
            g2 = (G) dVar;
            int i2 = g2.f5833n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g2.f5833n = i2 - Integer.MIN_VALUE;
            } else {
                g2 = new G(c0454m0, dVar);
            }
        } else {
            g2 = new G(c0454m0, dVar);
        }
        Object obj = g2.f5831l;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = g2.f5833n;
        if (i3 == 0) {
            h.R(obj);
            b bVar = c0454m0.f6014B;
            if (bVar != null) {
                j jVar = c0454m0.f6029z;
                if (jVar != null) {
                    p044q.a aVar2 = new p044q.a(bVar);
                    g2.f5830k = c0454m0;
                    g2.f5833n = 1;
                    if (jVar.a(aVar2, g2) == aVar) {
                        return aVar;
                    }
                }
            }
            A.p(c0454m0.f6017G.c(), null, null, new C0440f0(c0454m0, 0L, null), 3);
            return m.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0454m0 = g2.f5830k;
        h.R(obj);
        c0454m0.f6014B = null;
        A.p(c0454m0.f6017G.c(), null, null, new C0440f0(c0454m0, 0L, null), 3);
        return m.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object M0(C0454m0 c0454m0, C0466t c0466t, p062w1.d dVar) {
        H h2;
        j jVar;
        b bVar;
        C0454m0 c0454m1;
        b bVar2;
        c0454m0.getClass();
        if (dVar instanceof H) {
            h2 = (H) dVar;
            int i2 = h2.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h2.p = i2 - Integer.MIN_VALUE;
            } else {
                h2 = new H(c0454m0, dVar);
            }
        } else {
            h2 = new H(c0454m0, dVar);
        }
        Object obj = h2.f5839n;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = h2.p;
        if (i3 != 0) {
            if (i3 == 1) {
                c0466t = h2.f5837l;
                c0454m0 = h2.f5836k;
                h.R(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = h2.f5838m;
                c0466t = h2.f5837l;
                c0454m1 = h2.f5836k;
                h.R(obj);
            }
            bVar = bVar2;
            c0454m0 = c0454m1;
            c0454m0.f6014B = bVar;
            long j2 = c0466t.a;
            return m.a;
        }
        h.R(obj);
        b bVar3 = c0454m0.f6014B;
        if (bVar3 != null && (jVar = c0454m0.f6029z) != null) {
            p044q.a aVar2 = new p044q.a(bVar3);
            h2.f5836k = c0454m0;
            h2.f5837l = c0466t;
            h2.p = 1;
            if (jVar.a(aVar2, h2) == aVar) {
                return aVar;
            }
        }
        bVar = new b();
        j jVar2 = c0454m0.f6029z;
        if (jVar2 != null) {
            h2.f5836k = c0454m0;
            h2.f5837l = c0466t;
            h2.f5838m = bVar;
            h2.p = 2;
            if (jVar2.a(bVar, h2) == aVar) {
                return aVar;
            }
            c0454m1 = c0454m0;
            bVar2 = bVar;
            bVar = bVar2;
            c0454m0 = c0454m1;
        }
        c0454m0.f6014B = bVar;
        long j3 = c0466t.a;
        return m.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object N0(C0454m0 c0454m0, C0468u c0468u, p062w1.d dVar) {
        I i2;
        c0454m0.getClass();
        if (dVar instanceof I) {
            i2 = (I) dVar;
            int i3 = i2.f5849o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                i2.f5849o = i3 - Integer.MIN_VALUE;
            } else {
                i2 = new I(c0454m0, dVar);
            }
        } else {
            i2 = new I(c0454m0, dVar);
        }
        Object obj = i2.f5847m;
        p065x1.a aVar = p065x1.a.f7495h;
        int i4 = i2.f5849o;
        if (i4 == 0) {
            h.R(obj);
            b bVar = c0454m0.f6014B;
            if (bVar != null) {
                j jVar = c0454m0.f6029z;
                if (jVar != null) {
                    p044q.c cVar = new p044q.c(bVar);
                    i2.f5845k = c0454m0;
                    i2.f5846l = c0468u;
                    i2.f5849o = 1;
                    if (jVar.a(cVar, i2) == aVar) {
                        return aVar;
                    }
                }
            }
            A.p(c0454m0.f6017G.c(), null, null, new C0440f0(c0454m0, c0468u.a, null), 3);
            return m.a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0468u = i2.f5846l;
        c0454m0 = i2.f5845k;
        h.R(obj);
        c0454m0.f6014B = null;
        A.p(c0454m0.f6017G.c(), null, null, new C0440f0(c0454m0, c0468u.a, null), 3);
        return m.a;
    }

    @Override // V.n
    public final void A0() {
        AbstractC0534f.q(this, new E(this, 2));
        this.f6023M = C0429a.a;
    }

    @Override // V.n
    public final void B0() {
        this.f6015C = false;
        O0();
    }

    @Override // p031l0.d
    public final boolean F(KeyEvent keyEvent) {
        long jV;
        if (!this.f6028y) {
            return false;
        }
        if ((!p031l0.a.a(p031l0.c.z(keyEvent), p031l0.a.f5361l) && !p031l0.a.a(S1.b.p(keyEvent.getKeyCode()), p031l0.a.f5360k)) || !S1.a.w(p031l0.c.G(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z2 = this.f6020J.f6065d == N.f5872h;
        C0449k c0449k = this.f6022L;
        if (z2) {
            int i2 = (int) (c0449k.f5993C & 4294967295L);
            jV = S1.b.v(0.0f, p031l0.a.a(S1.b.p(keyEvent.getKeyCode()), p031l0.a.f5360k) ? i2 : -i2);
        } else {
            int i3 = (int) (c0449k.f5993C >> 32);
            jV = S1.b.v(p031l0.a.a(S1.b.p(keyEvent.getKeyCode()), p031l0.a.f5360k) ? i3 : -i3, 0.0f);
        }
        A.p(w0(), null, null, new C0444h0(this, jV, null), 3);
        return true;
    }

    public final void O0() {
        b bVar = this.f6014B;
        if (bVar != null) {
            j jVar = this.f6029z;
            if (jVar != null) {
                jVar.b(new p044q.a(bVar));
            }
            this.f6014B = null;
        }
    }

    @Override // p052t0.b0
    public final void c0() {
        AbstractC0534f.q(this, new E(this, 2));
    }

    @Override // p052t0.k0
    public final void i0(p037n0.i iVar, p037n0.j jVar, long j2) {
        long j3;
        List list = iVar.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((Boolean) this.f6027x.k((s) list.get(i2))).booleanValue()) {
                if (this.f6028y && this.D == null) {
                    F f2 = new F(this, null);
                    p037n0.i iVar2 = z.a;
                    F f3 = new F(null, null, null, f2);
                    I0(f3);
                    this.D = f3;
                }
                F f4 = this.D;
                if (f4 == null) {
                    break;
                }
                f4.i0(iVar, jVar, j2);
                break;
            }
        }
        if (jVar == p037n0.j.f5707i && q.d(iVar.f5705d, 6)) {
            List list2 = iVar.a;
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (!(!((s) list2.get(i3)).b())) {
                    return;
                }
            }
            F1.j.b(this.f6023M);
            O0.b bVar = AbstractC0534f.t(this).f6667y;
            p003b0.c cVar = new p003b0.c(0L);
            int size3 = list2.size();
            int i4 = 0;
            while (true) {
                j3 = cVar.a;
                if (i4 >= size3) {
                    break;
                }
                cVar = new p003b0.c(p003b0.c.h(j3, ((s) list2.get(i4)).f5724j));
                i4++;
            }
            A.p(w0(), null, null, new C0448j0(this, p003b0.c.i(-bVar.t0(64), j3), null), 3);
            int size4 = list2.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((s) list2.get(i5)).a();
            }
        }
    }

    @Override // p000a0.n
    public final void k0(k kVar) {
        kVar.b(false);
    }

    @Override // p052t0.m0
    public final void o(A0.i iVar) {
        if (this.f6028y && (this.f6024N == null || this.f6025O == null)) {
            this.f6024N = new C0037a(this, 8);
            this.f6025O = new C0452l0(this, null);
        }
        C0037a c0037a = this.f6024N;
        if (c0037a != null) {
            J1.d[] dVarArr = A0.s.a;
            iVar.c(A0.h.f103d, new A0.a(null, c0037a));
        }
        C0452l0 c0452l0 = this.f6025O;
        if (c0452l0 != null) {
            J1.d[] dVarArr2 = A0.s.a;
            iVar.c(A0.h.f104e, c0452l0);
        }
    }

    @Override // p052t0.k0
    public final void t() {
        F f2 = this.D;
        if (f2 != null) {
            f2.t();
        }
    }

    @Override // p031l0.d
    public final boolean v(KeyEvent keyEvent) {
        return false;
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
