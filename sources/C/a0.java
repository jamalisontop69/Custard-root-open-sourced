package C;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p066y.b0 f353n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(p066y.b0 b0Var, p062w1.d dVar) {
        super(2, dVar);
        this.f353n = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((a0) l((p037n0.F) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        a0 a0Var = new a0(this.f353n, dVar);
        a0Var.f352m = obj;
        return a0Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f351l;
        p050s1.m mVar = p050s1.m.a;
        if (i2 == 0) {
            S0.h.R(obj);
            p037n0.F f2 = (p037n0.F) this.f352m;
            this.f351l = 1;
            Object objD = M1.A.d(new p066y.W(f2, this.f353n, null), this);
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return mVar;
    }
}
