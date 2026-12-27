package F;

import p006c0.InterfaceC0317t;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0539k;
import p052t0.InterfaceC0543o;
import p052t0.InterfaceC0549v;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends V.n implements InterfaceC0539k, InterfaceC0543o, InterfaceC0549v {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f756A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f758C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p044q.j f759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f760v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f761w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final InterfaceC0317t f762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final E1.a f763y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public F f764z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f757B = 0;
    public final p021i.w D = new p021i.w();

    public y(p044q.j jVar, boolean z2, float f2, G.B b2, G.C c2) {
        this.f759u = jVar;
        this.f760v = z2;
        this.f761w = f2;
        this.f762x = b2;
        this.f763y = c2;
    }

    @Override // V.n
    public final void A0() {
        M1.A.p(w0(), null, null, new x(this, null), 3);
    }

    public abstract void I0(p044q.l lVar, long j2, float f2);

    public abstract void J0(p010e0.d dVar);

    public final void K0(p044q.n nVar) {
        if (nVar instanceof p044q.l) {
            I0((p044q.l) nVar, this.f757B, this.f756A);
        } else if (nVar instanceof p044q.m) {
            L0(((p044q.m) nVar).a);
        } else if (nVar instanceof p044q.k) {
            L0(((p044q.k) nVar).a);
        }
    }

    public abstract void L0(p044q.l lVar);

    @Override // p052t0.InterfaceC0549v
    public final void X(long j2) {
        this.f758C = true;
        O0.b bVar = AbstractC0534f.t(this).f6667y;
        this.f757B = K1.j.S(j2);
        float f2 = this.f761w;
        this.f756A = Float.isNaN(f2) ? q.a(bVar, this.f760v, this.f757B) : bVar.t0(f2);
        p021i.w wVar = this.D;
        Object[] objArr = wVar.a;
        int i2 = wVar.f4955b;
        for (int i3 = 0; i3 < i2; i3++) {
            K0((p044q.n) objArr[i3]);
        }
        p053t1.k.a0(wVar.a, 0, wVar.f4955b);
        wVar.f4955b = 0;
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(p052t0.F f2) {
        f2.a();
        F f3 = this.f764z;
        if (f3 != null) {
            f3.a(f2, this.f756A, this.f762x.a());
        }
        J0(f2);
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
