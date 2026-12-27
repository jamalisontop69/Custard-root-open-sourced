package p057v;

import H0.a;
import J.C0140q;
import M1.A;
import S1.b;
import V.n;
import p003b0.d;
import p039o.C0449k;
import p046r0.r;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0549v;
import p052t0.Z;
import p052t0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements a, InterfaceC0549v, p0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f7465w = new a(27, false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0449k f7466u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7467v;

    public static final d I0(i iVar, Z z2, E1.a aVar) {
        d dVar;
        if (!iVar.f3055t || !iVar.f7467v) {
            return null;
        }
        Z zS = AbstractC0534f.s(iVar);
        if (!z2.Q0().f3055t) {
            z2 = null;
        }
        if (z2 == null || (dVar = (d) aVar.b()) == null) {
            return null;
        }
        d dVarD = zS.d(z2, false);
        return dVar.i(b.v(dVarD.a, dVarD.f4366b));
    }

    @Override // p052t0.InterfaceC0549v
    public final void M(r rVar) {
        this.f7467v = true;
    }

    @Override // p052t0.p0
    public final Object O() {
        return f7465w;
    }

    @Override // p057v.a
    public final Object e0(Z z2, E1.a aVar, p062w1.d dVar) {
        Object objD = A.d(new h(this, z2, aVar, new C0140q(this, z2, aVar, 7), null), dVar);
        return objD == p065x1.a.f7495h ? objD : m.a;
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
