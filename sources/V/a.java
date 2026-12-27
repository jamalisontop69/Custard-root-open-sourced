package V;

import C0.C0037a;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final d a = new d(-1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f3019b = new d(1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final StackTraceElement[] f3020c = new StackTraceElement[0];

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final o b(o oVar, E1.f fVar) {
        return oVar.g(new j(fVar));
    }

    public static final o c(J.r rVar, o oVar) {
        if (oVar.c(k.f3042i)) {
            return oVar;
        }
        rVar.V(1219399079);
        o oVar2 = (o) oVar.a(l.f3043b, new C0037a(rVar, 6));
        rVar.r(false);
        return oVar2;
    }

    public static final o d(J.r rVar, o oVar) {
        rVar.U(439770924);
        o oVarC = c(rVar, oVar);
        rVar.r(false);
        return oVarC;
    }
}
