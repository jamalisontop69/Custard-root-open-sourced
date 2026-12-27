package p037n0;

import F1.q;
import F1.u;
import V.n;
import Y.c;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0539k;
import p052t0.k0;
import p052t0.p0;
import p055u0.AbstractC0596i0;
import p055u0.C0611q;
import p055u0.K;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n implements p0, k0, InterfaceC0539k {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o f5712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5714w;

    @Override // V.n
    public final void B0() {
        K0();
    }

    public final void I0() {
        o oVar;
        u uVar = new u();
        AbstractC0534f.w(this, new l(uVar, 2));
        m mVar = (m) uVar.f805h;
        if (mVar == null || (oVar = mVar.f5712u) == null) {
            oVar = this.f5712u;
        }
        p pVar = (p) AbstractC0534f.i(this, AbstractC0596i0.f7276s);
        if (pVar != null) {
            C0611q c0611q = (C0611q) pVar;
            if (oVar == null) {
                o.a.getClass();
                oVar = q.a;
            }
            K.a.a(c0611q.a, oVar);
        }
    }

    public final void J0() {
        q qVar = new q();
        qVar.f801h = true;
        if (!this.f5713v) {
            AbstractC0534f.x(this, new c(qVar));
        }
        if (qVar.f801h) {
            I0();
        }
    }

    public final void K0() {
        p050s1.m mVar;
        p pVar;
        if (this.f5714w) {
            this.f5714w = false;
            if (this.f3055t) {
                u uVar = new u();
                AbstractC0534f.w(this, new l(uVar, 0));
                m mVar2 = (m) uVar.f805h;
                if (mVar2 != null) {
                    mVar2.I0();
                    mVar = p050s1.m.a;
                } else {
                    mVar = null;
                }
                if (mVar != null || (pVar = (p) AbstractC0534f.i(this, AbstractC0596i0.f7276s)) == null) {
                    return;
                }
                o.a.getClass();
                K.a.a(((C0611q) pVar).a, q.a);
            }
        }
    }

    @Override // p052t0.p0
    public final /* bridge */ /* synthetic */ Object O() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p052t0.k0
    public final void i0(i iVar, j jVar, long j2) {
        if (jVar == j.f5707i) {
            if (q.d(iVar.f5705d, 4)) {
                this.f5714w = true;
                J0();
            } else if (q.d(iVar.f5705d, 5)) {
                K0();
            }
        }
    }

    @Override // p052t0.k0
    public final void t() {
        K0();
    }
}
