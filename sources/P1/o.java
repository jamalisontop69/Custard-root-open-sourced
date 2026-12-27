package P1;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ int f2503l;

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((o) l(Integer.valueOf(((Number) obj).intValue()), (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        o oVar = new o(2, dVar);
        oVar.f2503l = ((Number) obj).intValue();
        return oVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        return Boolean.valueOf(this.f2503l > 0);
    }
}
