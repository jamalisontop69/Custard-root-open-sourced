package V1;

import J.C0114d;
import Y1.C0272y0;
import Y1.M0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3154h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.c f3155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3158l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3159m;

    public /* synthetic */ t(int i2, E1.a aVar, E1.a aVar2, E1.a aVar3, E1.c cVar) {
        this.f3155i = cVar;
        this.f3157k = aVar;
        this.f3158l = aVar2;
        this.f3159m = aVar3;
        this.f3156j = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3154h) {
            case 0:
                ((Integer) obj2).intValue();
                S1.b.w(this.f3155i, (E1.a) this.f3157k, (E1.a) this.f3158l, (E1.a) this.f3159m, (J.r) obj, C0114d.W(this.f3156j | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iW = C0114d.W(this.f3156j | 1);
                W1.r rVar = (W1.r) this.f3158l;
                V.o oVar = (V.o) this.f3159m;
                S1.b.j((H) this.f3157k, this.f3155i, rVar, oVar, (J.r) obj, iW);
                break;
            default:
                ((Integer) obj2).getClass();
                int iW2 = C0114d.W(this.f3156j | 1);
                E1.c cVar = this.f3155i;
                V.o oVar2 = (V.o) this.f3159m;
                M0.b((C0272y0) this.f3157k, (H) this.f3158l, cVar, oVar2, (J.r) obj, iW2);
                break;
        }
        return p050s1.m.a;
    }

    public /* synthetic */ t(H h2, E1.c cVar, W1.r rVar, V.o oVar, int i2) {
        this.f3157k = h2;
        this.f3155i = cVar;
        this.f3158l = rVar;
        this.f3159m = oVar;
        this.f3156j = i2;
    }

    public /* synthetic */ t(C0272y0 c0272y0, H h2, E1.c cVar, V.o oVar, int i2) {
        this.f3157k = c0272y0;
        this.f3158l = h2;
        this.f3155i = cVar;
        this.f3159m = oVar;
        this.f3156j = i2;
    }
}
