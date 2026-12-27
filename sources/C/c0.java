package C;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p036n.o f361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y f362k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(p036n.o oVar, Y y2, int i2) {
        super(0);
        this.f360i = i2;
        this.f361j = oVar;
        this.f362k = y2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f360i) {
            case 0:
                this.f362k.f();
                this.f361j.a.setValue(p036n.l.a);
                break;
            case 1:
                this.f362k.d(false);
                this.f361j.a.setValue(p036n.l.a);
                break;
            case 2:
                this.f362k.n();
                this.f361j.a.setValue(p036n.l.a);
                break;
            default:
                this.f362k.o();
                this.f361j.a.setValue(p036n.l.a);
                break;
        }
        return p050s1.m.a;
    }
}
