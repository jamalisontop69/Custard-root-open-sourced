package Y1;

/* JADX INFO: loaded from: classes.dex */
public final class E0 implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.c f3356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3357j;

    public /* synthetic */ E0(int i2, E1.c cVar, Object obj) {
        this.f3355h = i2;
        this.f3356i = cVar;
        this.f3357j = obj;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3355h) {
            case 0:
                this.f3356i.k((EnumC0268w0) this.f3357j);
                break;
            case 1:
                this.f3356i.k((C0266v0) this.f3357j);
                break;
            case 2:
                this.f3356i.k((V1.J) this.f3357j);
                break;
            default:
                this.f3356i.k((V1.L) this.f3357j);
                break;
        }
        return p050s1.m.a;
    }
}
