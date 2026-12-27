package C;

/* JADX INFO: loaded from: classes.dex */
public final class B extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p066y.b0 f267j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(p066y.b0 b0Var, int i2) {
        super(1);
        this.f266i = i2;
        this.f267j = b0Var;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f266i) {
            case 0:
                p037n0.s sVar = (p037n0.s) obj;
                this.f267j.d(p037n0.q.h(sVar, false));
                sVar.a();
                break;
            default:
                this.f267j.c(((p003b0.c) obj).a);
                break;
        }
        return p050s1.m.a;
    }
}
