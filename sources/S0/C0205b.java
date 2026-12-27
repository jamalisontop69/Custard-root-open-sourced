package S0;

/* JADX INFO: renamed from: S0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0205b extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ x f2761j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0205b(x xVar, int i2) {
        super(1);
        this.f2760i = i2;
        this.f2761j = xVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f2760i) {
            case 0:
                x xVar = this.f2761j;
                xVar.show();
                return new C0204a(xVar, 0);
            default:
                x xVar2 = this.f2761j;
                if (xVar2.f2815l.a) {
                    xVar2.f2814k.b();
                }
                return p050s1.m.a;
        }
    }
}
