package Q1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f2549n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, p062w1.d dVar) {
        super(2, dVar);
        this.f2549n = hVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((f) l((O1.p) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        f fVar = new f(this.f2549n, dVar);
        fVar.f2548m = obj;
        return fVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2547l;
        p050s1.m mVar = p050s1.m.a;
        if (i2 == 0) {
            S0.h.R(obj);
            O1.p pVar = (O1.p) this.f2548m;
            this.f2547l = 1;
            h hVar = this.f2549n;
            hVar.getClass();
            Object objD = hVar.d(new w(pVar), this);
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
