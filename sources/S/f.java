package S;

import A.I;
import J.X0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2742b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f2743c;

    public f(h hVar, Object obj) {
        this.a = obj;
        Map map = (Map) hVar.a.get(obj);
        I i2 = new I(hVar, 9);
        X0 x2 = m.a;
        this.f2743c = new l(map, i2);
    }
}
