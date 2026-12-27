package T0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends S0.h {
    @Override // S0.h
    public final void F(f fVar, f fVar2) {
        fVar.f2946b = fVar2;
    }

    @Override // S0.h
    public final void G(f fVar, Thread thread) {
        fVar.a = thread;
    }

    @Override // S0.h
    public final boolean n(g gVar, c cVar) {
        c cVar2 = c.f2939b;
        synchronized (gVar) {
            try {
                if (gVar.f2951b != cVar) {
                    return false;
                }
                gVar.f2951b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // S0.h
    public final boolean o(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.a != obj) {
                    return false;
                }
                gVar.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // S0.h
    public final boolean p(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f2952c != fVar) {
                    return false;
                }
                gVar.f2952c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
