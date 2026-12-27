package T;

import C.P;
import J.C0111b0;
import java.util.List;

/* JADX INFO: renamed from: T.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0208b extends c {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0208b(int i2, l lVar) {
        E1.c p;
        synchronized (n.f2890b) {
            List list = n.f2896h;
            F1.j.e(list, "<this>");
            p = (E1.c) (list.size() == 1 ? list.get(0) : null);
            p = p == null ? new P(3, list) : p;
        }
        super(i2, lVar, null, p);
    }

    @Override // T.c
    public final c B(E1.c cVar, E1.c cVar2) {
        return (c) ((g) n.f(new C0111b0(2, new C0207a(cVar, cVar2, 0))));
    }

    @Override // T.c, T.g
    public final void c() {
        synchronized (n.f2890b) {
            int i2 = this.f2870d;
            if (i2 >= 0) {
                n.u(i2);
                this.f2870d = -1;
            }
        }
    }

    @Override // T.c, T.g
    public final void k() {
        r.g();
        throw null;
    }

    @Override // T.c, T.g
    public final void l() {
        r.g();
        throw null;
    }

    @Override // T.c, T.g
    public final void m() {
        n.a();
    }

    @Override // T.c, T.g
    public final g t(E1.c cVar) {
        return (g) n.f(new C0111b0(2, new C0111b0(1, cVar)));
    }

    @Override // T.c
    public final r v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }
}
