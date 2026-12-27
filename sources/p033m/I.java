package p033m;

import A.y;
import A0.a;
import A0.h;
import A0.i;
import A0.p;
import C.d0;
import F1.u;
import M1.A;
import p000a0.c;
import p000a0.q;
import p000a0.s;
import p000a0.t;
import p044q.d;
import p044q.e;
import p044q.j;
import p046r0.r;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.InterfaceC0544p;
import p052t0.Z;
import p052t0.m0;
import p054u.F;

/* JADX INFO: loaded from: classes.dex */
public final class I extends AbstractC0541m implements c, m0, InterfaceC0544p, q {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public s f5401w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final G f5402x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final J f5403y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final K f5404z;

    public I(j jVar) {
        G g2 = new G();
        g2.f5397u = jVar;
        I0(g2);
        this.f5402x = g2;
        J j2 = new J();
        I0(j2);
        this.f5403y = j2;
        K k2 = new K();
        I0(k2);
        this.f5404z = k2;
        I0(new t());
    }

    public final void L0(j jVar) {
        d dVar;
        G g2 = this.f5402x;
        if (F1.j.a(g2.f5397u, jVar)) {
            return;
        }
        j jVar2 = g2.f5397u;
        if (jVar2 != null && (dVar = g2.f5398v) != null) {
            jVar2.b(new e(dVar));
        }
        g2.f5398v = null;
        g2.f5397u = jVar;
    }

    @Override // p000a0.c
    public final void V(s sVar) {
        L lI0;
        if (F1.j.a(this.f5401w, sVar)) {
            return;
        }
        boolean zA = sVar.a();
        F f2 = null;
        if (zA) {
            A.p(w0(), null, null, new H(this, null), 3);
        }
        if (this.f3055t) {
            AbstractC0534f.o(this);
        }
        G g2 = this.f5402x;
        j jVar = g2.f5397u;
        if (jVar != null) {
            if (zA) {
                d dVar = g2.f5398v;
                if (dVar != null) {
                    g2.I0(jVar, new e(dVar));
                    g2.f5398v = null;
                }
                d dVar2 = new d();
                g2.I0(jVar, dVar2);
                g2.f5398v = dVar2;
            } else {
                d dVar3 = g2.f5398v;
                if (dVar3 != null) {
                    g2.I0(jVar, new e(dVar3));
                    g2.f5398v = null;
                }
            }
        }
        K k2 = this.f5404z;
        if (zA != k2.f5408u) {
            if (zA) {
                r rVar = k2.f5409v;
                if (rVar != null && rVar.M() && (lI0 = k2.I0()) != null) {
                    lI0.I0(k2.f5409v);
                }
            } else {
                L lI1 = k2.I0();
                if (lI1 != null) {
                    lI1.I0(null);
                }
            }
            k2.f5408u = zA;
        }
        J j2 = this.f5403y;
        if (zA) {
            j2.getClass();
            u uVar = new u();
            AbstractC0534f.q(j2, new d0(uVar, 5, j2));
            F f3 = (F) uVar.f805h;
            if (f3 != null) {
                f3.b();
                f2 = f3;
            }
            j2.f5405u = f2;
        } else {
            F f4 = j2.f5405u;
            if (f4 != null) {
                f4.c();
            }
            j2.f5405u = null;
        }
        j2.f5406v = zA;
        this.f5401w = sVar;
    }

    @Override // p052t0.InterfaceC0544p
    public final void a0(Z z2) {
        this.f5404z.a0(z2);
    }

    @Override // p052t0.m0
    public final void o(i iVar) {
        s sVar = this.f5401w;
        boolean z2 = false;
        if (sVar != null && sVar.a()) {
            z2 = true;
        }
        J1.d[] dVarArr = A0.s.a;
        A0.t tVar = p.f164k;
        J1.d dVar = A0.s.a[4];
        tVar.a(iVar, Boolean.valueOf(z2));
        iVar.c(h.f119u, new a(null, new y(this, 21)));
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
