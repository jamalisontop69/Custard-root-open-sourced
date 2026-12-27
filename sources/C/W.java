package C;

import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public final class W implements p066y.b0 {
    public final /* synthetic */ Y a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f322b;

    public W(Y y2, boolean z2) {
        this.a = y2;
        this.f322b = z2;
    }

    @Override // p066y.b0
    public final void a() {
        Y y2 = this.a;
        Y.b(y2, null);
        Y.a(y2, null);
        y2.u(true);
    }

    @Override // p066y.b0
    public final void b() {
        Y y2 = this.a;
        Y.b(y2, null);
        Y.a(y2, null);
        y2.u(true);
    }

    @Override // p066y.b0
    public final void c(long j2) {
    }

    @Override // p066y.b0
    public final void d(long j2) {
        Y y2 = this.a;
        long jH = p003b0.c.h(y2.f338o, j2);
        y2.f338o = jH;
        y2.f339q.setValue(new p003b0.c(p003b0.c.h(y2.f336m, jH)));
        I0.z zVarL = y2.l();
        p003b0.c cVarI = y2.i();
        F1.j.b(cVarI);
        r rVar = C0029s.f421g;
        Y.c(y2, zVarL, cVarI.a, false, this.f322b, rVar, true);
        y2.u(false);
    }

    @Override // p066y.b0
    public final void e() {
        r0 r0VarD;
        boolean z2 = this.f322b;
        p066y.G g2 = z2 ? p066y.G.f7520i : p066y.G.f7521j;
        Y y2 = this.a;
        Y.b(y2, g2);
        long jK = y2.k(z2);
        float f2 = F.a;
        long jV = S1.b.v(p003b0.c.d(jK), p003b0.c.e(jK) - 1.0f);
        p066y.T t2 = y2.f327d;
        if (t2 == null || (r0VarD = t2.d()) == null) {
            return;
        }
        long jE = r0VarD.e(jV);
        y2.f336m = jE;
        y2.f339q.setValue(new p003b0.c(jE));
        y2.f338o = 0L;
        y2.f340r = -1;
        p066y.T t3 = y2.f327d;
        if (t3 != null) {
            t3.f7565q.setValue(Boolean.TRUE);
        }
        y2.u(false);
    }

    @Override // p066y.b0
    public final void onCancel() {
    }
}
