package C;

/* JADX INFO: loaded from: classes.dex */
public final class X extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f324j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Y y2, int i2) {
        super(0);
        this.f323i = i2;
        this.f324j = y2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f323i) {
            case 0:
                Y y2 = this.f324j;
                y2.d(true);
                y2.m();
                return p050s1.m.a;
            case 1:
                Y y3 = this.f324j;
                y3.f();
                y3.m();
                return p050s1.m.a;
            case 2:
                Y y4 = this.f324j;
                y4.n();
                y4.m();
                return p050s1.m.a;
            case 3:
                this.f324j.o();
                return p050s1.m.a;
            case 4:
                this.f324j.n();
                return Boolean.TRUE;
            case 5:
                this.f324j.h(true);
                return Boolean.TRUE;
            case 6:
                this.f324j.d(true);
                return Boolean.TRUE;
            default:
                this.f324j.f();
                return Boolean.TRUE;
        }
    }
}
