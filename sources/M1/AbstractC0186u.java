package M1;

/* JADX INFO: renamed from: M1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0186u extends p062w1.a implements p062w1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0185t f2277i = new C0185t(p062w1.e.f7485h, C0184s.f2274i);

    public AbstractC0186u() {
        super(p062w1.e.f7485h);
    }

    public abstract void d(p062w1.i iVar, Runnable runnable);

    public boolean h() {
        return !(this instanceof u0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [w1.g] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // p062w1.a, p062w1.i
    public final p062w1.g n(p062w1.h hVar) {
        ?? r3;
        F1.j.e(hVar, "key");
        if (hVar instanceof C0185t) {
            C0185t c0185t = (C0185t) hVar;
            p062w1.h hVar2 = this.f7479h;
            F1.j.e(hVar2, "key");
            if (hVar2 != c0185t && c0185t.f2276i != hVar2) {
                return null;
            }
            p062w1.g gVar = (p062w1.g) c0185t.f2275h.k(this);
            boolean z2 = gVar instanceof p062w1.g;
            r3 = gVar;
            if (!z2) {
                return null;
            }
        } else {
            this = this;
            if (p062w1.e.f7485h != hVar) {
                r3 = 0;
            }
        }
        return r3;
    }

    @Override // p062w1.a, p062w1.i
    public final p062w1.i q(p062w1.h hVar) {
        F1.j.e(hVar, "key");
        boolean z2 = hVar instanceof C0185t;
        p062w1.j jVar = p062w1.j.f7487h;
        if (z2) {
            C0185t c0185t = (C0185t) hVar;
            p062w1.h hVar2 = this.f7479h;
            F1.j.e(hVar2, "key");
            if ((hVar2 != c0185t && c0185t.f2276i != hVar2) || ((p062w1.g) c0185t.f2275h.k(this)) == null) {
                return this;
            }
        } else if (p062w1.e.f7485h != hVar) {
            return this;
        }
        return jVar;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + A.h(this);
    }
}
