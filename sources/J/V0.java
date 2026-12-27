package J;

import java.util.ArrayList;
import java.util.Iterator;
import p019h0.C0345j;
import p030l.AbstractC0390s;
import p030l.InterfaceC0391t;

/* JADX INFO: loaded from: classes.dex */
public final class V0 implements InterfaceC0391t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1883h;

    public V0(int i2) {
        switch (i2) {
            case 1:
                this.f1883h = new ArrayList(32);
                break;
            default:
                this.f1883h = new ArrayList();
                break;
        }
    }

    public void a() {
        this.f1883h.add(C0345j.f4783c);
    }

    public void b(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f1883h.add(new p019h0.k(f2, f3, f4, f5, f6, f7));
    }

    public void c(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f1883h.add(new p019h0.s(f2, f3, f4, f5, f6, f7));
    }

    public void d(float f2) {
        this.f1883h.add(new p019h0.l(f2));
    }

    public void e(float f2) {
        this.f1883h.add(new p019h0.t(f2));
    }

    public void f(float f2, float f3) {
        this.f1883h.add(new p019h0.m(f2, f3));
    }

    public void g(float f2, float f3) {
        this.f1883h.add(new p019h0.u(f2, f3));
    }

    @Override // p030l.InterfaceC0391t
    public p030l.D get(int i2) {
        return (p030l.E) this.f1883h.get(i2);
    }

    public void h(float f2, float f3) {
        this.f1883h.add(new p019h0.n(f2, f3));
    }

    public void i(float f2, float f3, float f4, float f5) {
        this.f1883h.add(new p019h0.p(f2, f3, f4, f5));
    }

    public void j(float f2, float f3, float f4, float f5) {
        this.f1883h.add(new p019h0.x(f2, f3, f4, f5));
    }

    public void k(float f2) {
        this.f1883h.add(new p019h0.A(f2));
    }

    public void l(float f2) {
        this.f1883h.add(new p019h0.z(f2));
    }

    public V0(float f2, float f3, AbstractC0390s abstractC0390s) {
        I1.d dVarT = K1.j.T(0, abstractC0390s.b());
        ArrayList arrayList = new ArrayList(p053t1.n.d0(dVarT));
        Iterator it = dVarT.iterator();
        while (((I1.c) it).f1725j) {
            arrayList.add(new p030l.E(f2, f3, abstractC0390s.a(((I1.c) it).a())));
        }
        this.f1883h = arrayList;
    }
}
