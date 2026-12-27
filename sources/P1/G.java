package P1;

/* JADX INFO: loaded from: classes.dex */
public final class G extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f2452l;

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((G) l((z) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        G g2 = new G(2, dVar);
        g2.f2452l = obj;
        return g2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        return Boolean.valueOf(((z) this.f2452l) != z.f2533h);
    }
}
