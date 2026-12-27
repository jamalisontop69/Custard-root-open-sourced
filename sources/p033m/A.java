package p033m;

import V.n;
import p006c0.C0316s;
import p010e0.b;
import p010e0.d;
import p044q.j;
import p052t0.F;
import p052t0.InterfaceC0543o;

/* JADX INFO: loaded from: classes.dex */
public final class A extends n implements InterfaceC0543o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f5375u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5377w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5378x;

    public A(j jVar) {
        this.f5375u = jVar;
    }

    @Override // V.n
    public final void A0() {
        M1.A.p(w0(), null, null, new C0422z(this, null), 3);
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        f2.a();
        boolean z2 = this.f5376v;
        b bVar = f2.f6678h;
        if (z2) {
            d.j0(f2, C0316s.b(0.3f, C0316s.f4444b), 0L, bVar.c(), 122);
        } else if (this.f5377w || this.f5378x) {
            d.j0(f2, C0316s.b(0.1f, C0316s.f4444b), 0L, bVar.c(), 122);
        }
    }
}
