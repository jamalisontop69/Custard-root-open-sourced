package M1;

/* JADX INFO: loaded from: classes.dex */
public final class U implements V {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E1.c f2226h;

    public U(E1.c cVar) {
        this.f2226h = cVar;
    }

    @Override // M1.V
    public final void e(Throwable th) {
        this.f2226h.k(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.f2226h.getClass().getSimpleName() + '@' + A.h(this) + ']';
    }
}
