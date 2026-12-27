package p033m;

import A.F;
import A0.i;
import A0.r;
import J.C0114d;
import J.C0135n0;
import J.I;
import J.Z;
import M1.A;
import O0.b;
import O0.g;
import O0.j;
import O1.c;
import V.n;
import android.view.View;
import android.widget.Magnifier;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0543o;
import p052t0.InterfaceC0544p;
import p052t0.b0;
import p052t0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends n implements InterfaceC0544p, InterfaceC0543o, m0, b0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f5429A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f5430B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f5431C;
    public e0 D;
    public View E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public b f5432F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public F f5433G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public I f5435I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public j f5437K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public c f5438L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public E1.c f5439u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public E1.c f5440v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public E1.c f5441w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f5442x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5443y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f5444z;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0135n0 f5434H = C0114d.M(null, Z.f1889j);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f5436J = 9205357640488583168L;

    public Y(r rVar, E1.c cVar, E1.c cVar2, float f2, boolean z2, long j2, float f3, float f4, boolean z3, e0 e0Var) {
        this.f5439u = rVar;
        this.f5440v = cVar;
        this.f5441w = cVar2;
        this.f5442x = f2;
        this.f5443y = z2;
        this.f5444z = j2;
        this.f5429A = f3;
        this.f5430B = f4;
        this.f5431C = z3;
        this.D = e0Var;
    }

    @Override // V.n
    public final void A0() {
        c0();
        this.f5438L = O1.j.a(0, 7, null);
        A.p(w0(), null, null, new X(this, null), 3);
    }

    @Override // V.n
    public final void B0() {
        F f2 = this.f5433G;
        if (f2 != null) {
            ((Magnifier) f2.f23i).dismiss();
        }
        this.f5433G = null;
    }

    public final long I0() {
        if (this.f5435I == null) {
            this.f5435I = C0114d.D(new W(this, 0));
        }
        I i2 = this.f5435I;
        if (i2 != null) {
            return ((p003b0.c) i2.getValue()).a;
        }
        return 9205357640488583168L;
    }

    public final void J0() {
        F f2 = this.f5433G;
        if (f2 != null) {
            ((Magnifier) f2.f23i).dismiss();
        }
        View viewV = this.E;
        if (viewV == null) {
            viewV = AbstractC0534f.v(this);
        }
        View view = viewV;
        this.E = view;
        b bVar = this.f5432F;
        if (bVar == null) {
            bVar = AbstractC0534f.t(this).f6667y;
        }
        b bVar2 = bVar;
        this.f5432F = bVar2;
        this.f5433G = this.D.g(view, this.f5443y, this.f5444z, this.f5429A, this.f5430B, this.f5431C, bVar2, this.f5442x);
        L0();
    }

    public final void K0() {
        b bVar = this.f5432F;
        if (bVar == null) {
            bVar = AbstractC0534f.t(this).f6667y;
            this.f5432F = bVar;
        }
        long j2 = ((p003b0.c) this.f5439u.k(bVar)).a;
        long jH = 9205357640488583168L;
        if (!S1.b.H(j2) || !S1.b.H(I0())) {
            this.f5436J = 9205357640488583168L;
            F f2 = this.f5433G;
            if (f2 != null) {
                ((Magnifier) f2.f23i).dismiss();
                return;
            }
            return;
        }
        this.f5436J = p003b0.c.h(I0(), j2);
        E1.c cVar = this.f5440v;
        if (cVar != null) {
            long j3 = ((p003b0.c) cVar.k(bVar)).a;
            p003b0.c cVar2 = new p003b0.c(j3);
            if (!S1.b.H(j3)) {
                cVar2 = null;
            }
            if (cVar2 != null) {
                jH = p003b0.c.h(I0(), cVar2.a);
            }
        }
        long j4 = jH;
        if (this.f5433G == null) {
            J0();
        }
        F f3 = this.f5433G;
        if (f3 != null) {
            f3.F(this.f5436J, j4, this.f5442x);
        }
        L0();
    }

    public final void L0() {
        b bVar;
        F f2 = this.f5433G;
        if (f2 == null || (bVar = this.f5432F) == null) {
            return;
        }
        Magnifier magnifier = (Magnifier) f2.f23i;
        long jD = K1.j.d(magnifier.getWidth(), magnifier.getHeight());
        j jVar = this.f5437K;
        if ((jVar instanceof j) && jD == jVar.a) {
            return;
        }
        E1.c cVar = this.f5441w;
        if (cVar != null) {
            cVar.k(new g(bVar.o0(K1.j.S(K1.j.d(magnifier.getWidth(), magnifier.getHeight())))));
        }
        this.f5437K = new j(K1.j.d(magnifier.getWidth(), magnifier.getHeight()));
    }

    @Override // p052t0.InterfaceC0544p
    public final void a0(p052t0.Z z2) {
        this.f5434H.setValue(z2);
    }

    @Override // p052t0.b0
    public final void c0() {
        AbstractC0534f.q(this, new W(this, 2));
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(p052t0.F f2) {
        f2.a();
        c cVar = this.f5438L;
        if (cVar != null) {
            cVar.y(m.a);
        }
    }

    @Override // p052t0.m0
    public final void o(i iVar) {
        iVar.c(Z.a, new W(this, 1));
    }
}
