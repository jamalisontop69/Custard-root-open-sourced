package Q1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final p062w1.d[] a = new p062w1.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R1.t f2542b = new R1.t("NULL", 0);

    public static final Object a(p062w1.i iVar, Object obj, Object obj2, E1.e eVar, p062w1.d dVar) {
        Object objI;
        Object objL = R1.a.l(iVar, obj2);
        try {
            x xVar = new x(dVar, iVar);
            if (eVar instanceof p068y1.a) {
                F1.x.d(2, eVar);
                objI = eVar.i(obj, xVar);
            } else {
                objI = p056u1.c.f(eVar, obj, xVar);
            }
            R1.a.g(iVar, objL);
            if (objI == p065x1.a.f7495h) {
                F1.j.e(dVar, "frame");
            }
            return objI;
        } catch (Throwable th) {
            R1.a.g(iVar, objL);
            throw th;
        }
    }
}
