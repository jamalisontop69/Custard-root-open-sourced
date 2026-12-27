package Z;

import C.d0;
import K1.j;
import O0.k;
import V.n;
import p052t0.AbstractC0534f;
import p052t0.F;
import p052t0.InterfaceC0543o;
import p052t0.b0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements b0, a, InterfaceC0543o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f3901u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3902v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public E1.c f3903w;

    public b(c cVar, E1.c cVar2) {
        this.f3901u = cVar;
        this.f3903w = cVar2;
        cVar.f3904h = this;
    }

    @Override // V.n
    public final void B0() {
    }

    public final void I0() {
        this.f3902v = false;
        this.f3901u.f3905i = null;
        AbstractC0534f.m(this);
    }

    @Override // p052t0.InterfaceC0543o
    public final void N() {
        I0();
    }

    @Override // Z.a
    public final long c() {
        return j.S(AbstractC0534f.r(this, 128).f6276j);
    }

    @Override // p052t0.b0
    public final void c0() {
        I0();
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        boolean z2 = this.f3902v;
        c cVar = this.f3901u;
        if (!z2) {
            cVar.f3905i = null;
            AbstractC0534f.q(this, new d0(this, 2, cVar));
            if (cVar.f3905i == null) {
                S1.b.Z("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f3902v = true;
        }
        f fVar = cVar.f3905i;
        F1.j.b(fVar);
        fVar.f3907h.k(f2);
    }

    @Override // Z.a
    public final O0.b g() {
        return AbstractC0534f.t(this).f6667y;
    }

    @Override // Z.a
    public final k getLayoutDirection() {
        return AbstractC0534f.t(this).f6668z;
    }
}
