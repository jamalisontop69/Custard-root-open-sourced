package p033m;

import F1.j;
import F1.u;
import J.C0140q;
import M1.C0183q;
import O0.k;
import S1.b;
import V.n;
import p003b0.a;
import p003b0.e;
import p003b0.f;
import p006c0.AbstractC0313o;
import p006c0.C;
import p006c0.C0307i;
import p006c0.C0316s;
import p006c0.D;
import p006c0.E;
import p006c0.F;
import p006c0.G;
import p006c0.I;
import p006c0.N;
import p010e0.d;
import p010e0.g;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0543o;
import p052t0.b0;

/* JADX INFO: renamed from: m.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0412o extends n implements InterfaceC0543o, b0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public F f5527A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public N f5528B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AbstractC0313o f5530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f5531w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public N f5532x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f5533y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public k f5534z;

    @Override // p052t0.b0
    public final void c0() {
        this.f5533y = 9205357640488583168L;
        this.f5534z = null;
        this.f5527A = null;
        this.f5528B = null;
        AbstractC0534f.m(this);
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(p052t0.F f2) {
        G g2;
        if (this.f5532x == I.a) {
            if (!C0316s.c(this.f5529u, C0316s.f4449g)) {
                d.j0(f2, this.f5529u, 0L, 0L, 126);
            }
            AbstractC0313o abstractC0313o = this.f5530v;
            if (abstractC0313o != null) {
                d.s0(f2, abstractC0313o, 0L, 0L, this.f5531w, null, 118);
            }
        } else {
            u uVar = new u();
            if (f.a(f2.f6678h.c(), this.f5533y) && f2.getLayoutDirection() == this.f5534z && j.a(this.f5528B, this.f5532x)) {
                F f3 = this.f5527A;
                j.b(f3);
                uVar.f805h = f3;
            } else {
                AbstractC0534f.q(this, new C0140q(uVar, this, f2, 1));
            }
            this.f5527A = (F) uVar.f805h;
            this.f5533y = f2.f6678h.c();
            this.f5534z = f2.getLayoutDirection();
            this.f5528B = this.f5532x;
            Object obj = uVar.f805h;
            j.b(obj);
            F f4 = (F) obj;
            if (!C0316s.c(this.f5529u, C0316s.f4449g)) {
                I.m(f2, f4, this.f5529u);
            }
            AbstractC0313o abstractC0313o2 = this.f5530v;
            if (abstractC0313o2 != null) {
                float f5 = this.f5531w;
                g gVar = g.a;
                if (f4 instanceof D) {
                    p003b0.d dVar = ((D) f4).a;
                    f2.I(abstractC0313o2, b.v(dVar.a, dVar.f4366b), b.y(dVar.d(), dVar.c()), f5, gVar, null, 3);
                } else {
                    if (f4 instanceof E) {
                        E e2 = (E) f4;
                        C0307i c0307i = e2.f4385b;
                        if (c0307i != null) {
                            g2 = c0307i;
                        } else {
                            e eVar = e2.a;
                            float fB = a.b(eVar.f4375h);
                            f2.J(abstractC0313o2, b.v(eVar.a, eVar.f4369b), b.y(eVar.b(), eVar.a()), b.m(fB, fB), f5, gVar, null, 3);
                        }
                    } else {
                        if (!(f4 instanceof C)) {
                            throw new C0183q();
                        }
                        g2 = ((C) f4).a;
                    }
                    f2.U(g2, abstractC0313o2, f5, gVar, null, 3);
                }
            }
        }
        f2.a();
    }
}
