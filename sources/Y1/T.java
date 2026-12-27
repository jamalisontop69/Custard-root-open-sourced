package Y1;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V.o f3480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3481j;

    public /* synthetic */ T(V.o oVar, int i2, int i3) {
        this.f3479h = i3;
        this.f3480i = oVar;
        this.f3481j = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = this.f3479h;
        J.r rVar = (J.r) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                S1.a.e(this.f3480i, rVar, C0114d.W(this.f3481j | 1));
                break;
            case 1:
                S1.a.e(this.f3480i, rVar, C0114d.W(this.f3481j | 1));
                break;
            case 2:
                S1.b.n(this.f3480i, rVar, C0114d.W(this.f3481j | 1));
                break;
            case 3:
                AbstractC0225a1.c(this.f3480i, rVar, C0114d.W(this.f3481j | 1));
                break;
            default:
                S0.h.h(this.f3480i, rVar, C0114d.W(this.f3481j | 1));
                break;
        }
        return p050s1.m.a;
    }
}
