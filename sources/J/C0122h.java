package J;

import C.C0034x;
import M1.C0173g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: J.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0122h implements InterfaceC0109a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E1.a f1911h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Throwable f1913j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f1912i = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f1914k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1915l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0118f f1916m = new C0118f(0);

    public C0122h(A.y yVar) {
        this.f1911h = yVar;
    }

    @Override // J.InterfaceC0109a0
    public final Object A(E1.c cVar, p062w1.d dVar) {
        E1.a aVar;
        C0173g c0173g = new C0173g(1, p056u1.c.e(dVar));
        c0173g.s();
        C0120g c0120g = new C0120g(cVar, c0173g);
        synchronized (this.f1912i) {
            Throwable th = this.f1913j;
            if (th != null) {
                c0173g.d(S0.h.t(th));
            } else {
                boolean zIsEmpty = this.f1914k.isEmpty();
                boolean z2 = !zIsEmpty;
                this.f1914k.add(c0120g);
                if (!z2) {
                    this.f1916m.set(1);
                }
                c0173g.u(new C0034x(this, 8, c0120g));
                if (zIsEmpty && (aVar = this.f1911h) != null) {
                    try {
                        aVar.b();
                    } catch (Throwable th2) {
                        synchronized (this.f1912i) {
                            try {
                                if (this.f1913j == null) {
                                    this.f1913j = th2;
                                    List list = this.f1914k;
                                    int size = list.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        ((C0120g) list.get(i2)).f1908b.d(S0.h.t(th2));
                                    }
                                    this.f1914k.clear();
                                    this.f1916m.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return c0173g.q();
    }

    public final void c(long j2) {
        Object objT;
        synchronized (this.f1912i) {
            try {
                List list = this.f1914k;
                this.f1914k = this.f1915l;
                this.f1915l = list;
                this.f1916m.set(0);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C0120g c0120g = (C0120g) list.get(i2);
                    c0120g.getClass();
                    try {
                        objT = c0120g.a.k(Long.valueOf(j2));
                    } catch (Throwable th) {
                        objT = S0.h.t(th);
                    }
                    c0120g.f1908b.d(objT);
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
