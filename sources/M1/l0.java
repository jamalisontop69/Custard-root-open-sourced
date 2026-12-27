package M1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends p062w1.a implements Y {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l0 f2263i = new l0(C0187v.f2280i);

    @Override // M1.Y
    public final void a(CancellationException cancellationException) {
    }

    @Override // M1.Y
    public final boolean b() {
        return true;
    }

    @Override // M1.Y
    public final H f(boolean z2, boolean z3, c0 c0Var) {
        return m0.f2264h;
    }

    @Override // M1.Y
    public final InterfaceC0176j g(i0 i0Var) {
        return m0.f2264h;
    }

    @Override // M1.Y
    public final Y getParent() {
        return null;
    }

    @Override // M1.Y
    public final CancellationException i() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // M1.Y
    public final Object l(p062w1.d dVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // M1.Y
    public final boolean o() {
        return false;
    }

    @Override // M1.Y
    public final H s(E1.c cVar) {
        return m0.f2264h;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
