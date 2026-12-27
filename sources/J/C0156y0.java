package J;

/* JADX INFO: renamed from: J.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0156y0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f2041l;

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0156y0) l((EnumC0154x0) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0156y0 c0156y0 = new C0156y0(2, dVar);
        c0156y0.f2041l = obj;
        return c0156y0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        return Boolean.valueOf(((EnumC0154x0) this.f2041l) == EnumC0154x0.f2034h);
    }
}
