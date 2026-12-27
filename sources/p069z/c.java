package p069z;

import E1.a;
import G.O;
import p000a0.s;
import p037n0.F;
import p037n0.i;
import p037n0.j;
import p037n0.z;
import p046r0.G;
import p046r0.I;
import p046r0.J;
import p046r0.P;
import p052t0.AbstractC0541m;
import p052t0.InterfaceC0550w;
import p052t0.k0;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0541m implements InterfaceC0550w, k0, p000a0.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a f7868w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7869x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final F f7870y;

    public c(a aVar) {
        this.f7868w = aVar;
        b bVar = new b(this, null);
        i iVar = z.a;
        F f2 = new F(null, null, null, bVar);
        I0(f2);
        this.f7870y = f2;
    }

    @Override // p000a0.c
    public final void V(s sVar) {
        this.f7869x = sVar.a();
    }

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        int iQ = j2.q(androidx.compose.foundation.text.handwriting.a.a);
        int iQ2 = j2.q(androidx.compose.foundation.text.handwriting.a.f4116b);
        int i2 = iQ2 * 2;
        int i3 = iQ * 2;
        P pE = g2.e(p031l0.c.K(i2, i3, j3));
        int i4 = pE.f6275i - i3;
        return j2.x(pE.f6274h - i2, i4, u.f6912h, new O(pE, iQ2, iQ, 3));
    }

    @Override // p052t0.k0
    public final void i0(i iVar, j jVar, long j2) {
        this.f7870y.i0(iVar, jVar, j2);
    }

    @Override // p052t0.k0
    public final void t() {
        this.f7870y.t();
    }
}
