package p062w1;

import E1.e;
import F1.j;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f7480j = new b(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f7481k = new b(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7482i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f7482i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        c cVar;
        switch (this.f7482i) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                j.e(str, "acc");
                j.e(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                j.e(iVar, "acc");
                j.e(gVar2, "element");
                i iVarQ = iVar.q(gVar2.getKey());
                j jVar = j.f7487h;
                if (iVarQ == jVar) {
                    return gVar2;
                }
                e eVar = e.f7485h;
                f fVar = (f) iVarQ.n(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarQ);
                } else {
                    i iVarQ2 = iVarQ.q(eVar);
                    if (iVarQ2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarQ2));
                }
                return cVar;
        }
    }
}
