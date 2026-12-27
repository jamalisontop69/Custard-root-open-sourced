package Y;

import A.F;
import F1.j;
import F1.u;
import R0.f;
import V.n;
import android.view.DragEvent;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0540l;
import p052t0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements p0, InterfaceC0540l {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d f3312u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f3313v;

    @Override // V.n
    public final void B0() {
        this.f3313v = null;
        this.f3312u = null;
    }

    public final boolean I0(F f2) {
        d dVar = this.f3312u;
        if (dVar != null) {
            return dVar.I0(f2);
        }
        d dVar2 = this.f3313v;
        if (dVar2 != null) {
            return dVar2.I0(f2);
        }
        return false;
    }

    public final void J0(F f2) {
        d dVar = this.f3313v;
        if (dVar != null) {
            dVar.J0(f2);
            return;
        }
        d dVar2 = this.f3312u;
        if (dVar2 != null) {
            dVar2.J0(f2);
        }
    }

    public final void K0(F f2) {
        d dVar = this.f3313v;
        if (dVar != null) {
            dVar.K0(f2);
        }
        d dVar2 = this.f3312u;
        if (dVar2 != null) {
            dVar2.K0(f2);
        }
        this.f3312u = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void L0(F f2) {
        p0 p0Var;
        d dVar;
        d dVar2 = this.f3312u;
        if (dVar2 != null) {
            DragEvent dragEvent = (DragEvent) f2.f23i;
            if (S1.a.l(dVar2, S1.b.v(dragEvent.getX(), dragEvent.getY()))) {
                dVar = dVar2;
            } else {
                if (this.f3044h.f3055t) {
                    u uVar = new u();
                    AbstractC0534f.x(this, new f(uVar, this, f2, 3));
                    p0Var = (p0) uVar.f805h;
                } else {
                    p0Var = null;
                }
                dVar = (d) p0Var;
            }
        } else {
            if (this.f3044h.f3055t) {
                p0Var = null;
            } else {
                u uVar2 = new u();
                AbstractC0534f.x(this, new f(uVar2, this, f2, 3));
                p0Var = (p0) uVar2.f805h;
            }
            dVar = (d) p0Var;
        }
        if (dVar != null && dVar2 == null) {
            dVar.J0(f2);
            dVar.L0(f2);
            d dVar3 = this.f3313v;
            if (dVar3 != null) {
                dVar3.K0(f2);
            }
        } else if (dVar == null && dVar2 != null) {
            d dVar4 = this.f3313v;
            if (dVar4 != null) {
                dVar4.J0(f2);
                dVar4.L0(f2);
            }
            dVar2.K0(f2);
        } else if (!j.a(dVar, dVar2)) {
            if (dVar != null) {
                dVar.J0(f2);
                dVar.L0(f2);
            }
            if (dVar2 != null) {
                dVar2.K0(f2);
            }
        } else if (dVar != null) {
            dVar.L0(f2);
        } else {
            d dVar5 = this.f3313v;
            if (dVar5 != null) {
                dVar5.L0(f2);
            }
        }
        this.f3312u = dVar;
    }

    public final void M0(F f2) {
        d dVar = this.f3313v;
        if (dVar != null) {
            dVar.M0(f2);
            return;
        }
        d dVar2 = this.f3312u;
        if (dVar2 != null) {
            dVar2.M0(f2);
        }
    }

    @Override // p052t0.p0
    public final Object O() {
        return b.a;
    }
}
