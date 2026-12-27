package Y1;

import J.C0114d;

/* JADX INFO: renamed from: Y1.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0274z0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3886h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.c f3887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V1.H f3889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.c f3890l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f3892n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f3893o;

    public /* synthetic */ C0274z0(V1.H h2, E1.c cVar, EnumC0268w0 enumC0268w0, E1.c cVar2, C0266v0 c0266v0, E1.c cVar3, int i2) {
        this.f3889k = h2;
        this.f3887i = cVar;
        this.f3892n = enumC0268w0;
        this.f3888j = cVar2;
        this.f3893o = c0266v0;
        this.f3890l = cVar3;
        this.f3891m = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3886h) {
            case 0:
                ((Integer) obj2).intValue();
                M0.c(this.f3889k, this.f3887i, (EnumC0268w0) this.f3892n, this.f3888j, (C0266v0) this.f3893o, this.f3890l, (J.r) obj, C0114d.W(this.f3891m | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                A1.e((V1.J) this.f3892n, this.f3887i, (V1.L) this.f3893o, this.f3888j, this.f3889k, this.f3890l, (J.r) obj, C0114d.W(this.f3891m | 1));
                break;
        }
        return p050s1.m.a;
    }

    public /* synthetic */ C0274z0(V1.J j2, E1.c cVar, V1.L l2, E1.c cVar2, V1.H h2, E1.c cVar3, int i2) {
        this.f3892n = j2;
        this.f3887i = cVar;
        this.f3893o = l2;
        this.f3888j = cVar2;
        this.f3889k = h2;
        this.f3890l = cVar3;
        this.f3891m = i2;
    }
}
