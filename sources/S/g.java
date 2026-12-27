package S;

import J.K;
import T.q;
import java.util.Map;
import p027k.C0370p;

/* JADX INFO: loaded from: classes.dex */
public final class g implements K {
    public final /* synthetic */ int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2746d;

    public g(f fVar, h hVar, Object obj) {
        this.f2745c = fVar;
        this.f2746d = hVar;
        this.f2744b = obj;
    }

    @Override // J.K
    public final void a() {
        switch (this.a) {
            case 0:
                h hVar = (h) this.f2746d;
                Map map = hVar.a;
                f fVar = (f) this.f2745c;
                if (fVar.f2742b) {
                    Map mapE = fVar.f2743c.e();
                    boolean zIsEmpty = mapE.isEmpty();
                    Object obj = fVar.a;
                    if (zIsEmpty) {
                        map.remove(obj);
                    } else {
                        map.put(obj, mapE);
                    }
                }
                hVar.f2748b.remove(this.f2744b);
                break;
            default:
                q qVar = (q) this.f2745c;
                Object obj2 = this.f2744b;
                qVar.remove(obj2);
                ((C0370p) this.f2746d).f5077d.g(obj2);
                break;
        }
    }

    public g(q qVar, Object obj, C0370p c0370p) {
        this.f2745c = qVar;
        this.f2744b = obj;
        this.f2746d = c0370p;
    }
}
