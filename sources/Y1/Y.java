package Y1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ W1.r f3523i;

    public /* synthetic */ Y(W1.r rVar, int i2) {
        this.f3522h = i2;
        this.f3523i = rVar;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3522h) {
            case 0:
                this.f3523i.E(null);
                break;
            case 1:
                W1.r rVar = this.f3523i;
                rVar.f3249h = true;
                rVar.a.setValue(W1.o.f3238l);
                rVar.w("WARN", "runner cancelled");
                break;
            default:
                this.f3523i.E(null);
                break;
        }
        return p050s1.m.a;
    }
}
