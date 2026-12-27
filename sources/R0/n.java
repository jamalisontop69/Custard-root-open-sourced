package R0;

import C.C0034x;
import J.C0114d;
import S0.B;

/* JADX INFO: loaded from: classes.dex */
public final class n extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2664i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ V.o f2665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.c f2666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2667l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2668m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p050s1.c f2669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f2670o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(E1.c cVar, V.o oVar, E1.c cVar2, E1.c cVar3, E1.c cVar4, int i2) {
        super(2);
        this.f2666k = cVar;
        this.f2665j = oVar;
        this.f2668m = cVar2;
        this.f2669n = cVar3;
        this.f2670o = cVar4;
        this.f2667l = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f2664i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f2667l | 1);
                V.o oVar = this.f2665j;
                E1.c cVar = (E1.c) this.f2668m;
                androidx.compose.ui.viewinterop.a.a(this.f2666k, oVar, cVar, (E1.c) this.f2669n, (E1.c) this.f2670o, (J.r) obj, iW);
                break;
            default:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f2667l | 1);
                p036n.h hVar = (p036n.h) ((B) this.f2668m);
                C0034x c0034x = (C0034x) this.f2666k;
                p036n.p.d(hVar, (E1.a) this.f2669n, this.f2665j, (p036n.c) this.f2670o, c0034x, (J.r) obj, iW2);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p036n.h hVar, E1.a aVar, V.o oVar, p036n.c cVar, C0034x c0034x, int i2) {
        super(2);
        this.f2668m = hVar;
        this.f2669n = aVar;
        this.f2665j = oVar;
        this.f2670o = cVar;
        this.f2666k = c0034x;
        this.f2667l = i2;
    }
}
