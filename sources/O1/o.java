package O1;

import M1.A;
import M1.AbstractC0167a;
import M1.C0181o;
import M1.Z;
import M1.g0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC0167a implements p, g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f2432k;

    public o(p062w1.i iVar, c cVar) {
        super(iVar, true);
        this.f2432k = cVar;
    }

    @Override // M1.i0
    public final void G(CancellationException cancellationException) {
        this.f2432k.a(cancellationException);
        F(cancellationException);
    }

    @Override // M1.i0, M1.Y
    public final void a(CancellationException cancellationException) {
        Object objR = R();
        if (objR instanceof C0181o) {
            return;
        }
        if ((objR instanceof g0) && ((g0) objR).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new Z(I(), null, this);
        }
        G(cancellationException);
    }

    @Override // O1.q
    public final Object c(p062w1.d dVar) {
        return this.f2432k.c(dVar);
    }

    @Override // M1.AbstractC0167a
    public final void h0(Throwable th, boolean z2) {
        if (this.f2432k.x(th) || z2) {
            return;
        }
        A.k(th, this.f2233j);
    }

    @Override // M1.AbstractC0167a
    public final void i0(Object obj) {
        this.f2432k.x(null);
    }

    @Override // O1.q
    public final b iterator() {
        return this.f2432k.iterator();
    }

    @Override // O1.r
    public final Object k(Object obj, p062w1.d dVar) {
        return this.f2432k.k(obj, dVar);
    }

    @Override // O1.q
    public final Object t() {
        return this.f2432k.t();
    }

    @Override // O1.r
    public final boolean x(Throwable th) {
        return this.f2432k.x(th);
    }

    @Override // O1.r
    public final Object y(Object obj) {
        return this.f2432k.y(obj);
    }
}
