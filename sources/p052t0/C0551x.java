package p052t0;

import F1.j;
import O0.a;
import p046r0.C0516n;
import p046r0.P;

/* JADX INFO: renamed from: t0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0551x extends N {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ C0552y f6884y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0551x(C0552y c0552y) {
        super(c0552y);
        this.f6884y = c0552y;
    }

    @Override // p046r0.G
    public final int R(int i2) {
        C0552y c0552y = this.f6884y;
        InterfaceC0550w interfaceC0550w = c0552y.f6886S;
        Z z2 = c0552y.f6805u;
        j.b(z2);
        N nO0 = z2.O0();
        j.b(nO0);
        return interfaceC0550w.i(this, nO0, i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        C0552y c0552y = this.f6884y;
        InterfaceC0550w interfaceC0550w = c0552y.f6886S;
        Z z2 = c0552y.f6805u;
        j.b(z2);
        N nO0 = z2.O0();
        j.b(nO0);
        return interfaceC0550w.b(this, nO0, i2);
    }

    @Override // p046r0.G
    public final P e(long j2) {
        g0(j2);
        new a(j2);
        C0552y c0552y = this.f6884y;
        c0552y.getClass();
        InterfaceC0550w interfaceC0550w = c0552y.f6886S;
        Z z2 = c0552y.f6805u;
        j.b(z2);
        N nO0 = z2.O0();
        j.b(nO0);
        N.E0(this, interfaceC0550w.d(this, nO0, j2));
        return this;
    }

    @Override // p046r0.G
    public final int f(int i2) {
        C0552y c0552y = this.f6884y;
        InterfaceC0550w interfaceC0550w = c0552y.f6886S;
        Z z2 = c0552y.f6805u;
        j.b(z2);
        N nO0 = z2.O0();
        j.b(nO0);
        return interfaceC0550w.e(this, nO0, i2);
    }

    @Override // p052t0.M
    public final int i0(C0516n c0516n) {
        int iC = AbstractC0534f.c(this, c0516n);
        this.f6754x.put(c0516n, Integer.valueOf(iC));
        return iC;
    }

    @Override // p046r0.G
    public final int s(int i2) {
        C0552y c0552y = this.f6884y;
        InterfaceC0550w interfaceC0550w = c0552y.f6886S;
        Z z2 = c0552y.f6805u;
        j.b(z2);
        N nO0 = z2.O0();
        j.b(nO0);
        return interfaceC0550w.h(this, nO0, i2);
    }
}
