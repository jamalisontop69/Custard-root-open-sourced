package J;

import M1.C0173g;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class F implements InterfaceC0109a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F f1778h = new F();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Choreographer f1779i;

    static {
        T1.e eVar = M1.G.a;
        f1779i = (Choreographer) M1.A.s(R1.m.a.f2345m, new D(2, null));
    }

    @Override // J.InterfaceC0109a0
    public final Object A(E1.c cVar, p062w1.d dVar) {
        C0173g c0173g = new C0173g(1, p056u1.c.e(dVar));
        c0173g.s();
        E e2 = new E(cVar, c0173g);
        f1779i.postFrameCallback(e2);
        c0173g.u(new A.I(e2, 3));
        return c0173g.q();
    }

    @Override // p062w1.i
    public final p062w1.i j(p062w1.i iVar) {
        return p058v0.a.d(this, iVar);
    }

    @Override // p062w1.i
    public final p062w1.g n(p062w1.h hVar) {
        return p058v0.a.b(this, hVar);
    }

    @Override // p062w1.i
    public final p062w1.i q(p062w1.h hVar) {
        return p058v0.a.c(this, hVar);
    }

    @Override // p062w1.i
    public final Object u(Object obj, E1.e eVar) {
        return eVar.i(obj, this);
    }
}
