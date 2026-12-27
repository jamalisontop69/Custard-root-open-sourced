package Y1;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p050s1.c f3510k;

    public /* synthetic */ W(Object obj, p050s1.c cVar, int i2, int i3) {
        this.f3507h = i3;
        this.f3509j = obj;
        this.f3510k = cVar;
        this.f3508i = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        Integer num = (Integer) obj2;
        switch (this.f3507h) {
            case 0:
                num.getClass();
                int iW = C0114d.W(this.f3508i | 1);
                S1.b.i((V.o) this.f3509j, (R.a) ((E1.e) this.f3510k), rVar, iW);
                break;
            case 1:
                num.intValue();
                M0.d((V1.H) this.f3509j, (E1.c) this.f3510k, rVar, C0114d.W(this.f3508i | 1));
                break;
            default:
                num.getClass();
                int iW2 = C0114d.W(this.f3508i | 1);
                e1.a((V.o) this.f3509j, (R.a) ((E1.f) this.f3510k), rVar, iW2);
                break;
        }
        return p050s1.m.a;
    }
}
