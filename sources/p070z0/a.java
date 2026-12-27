package p070z0;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f7872m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Runnable f7873n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, Runnable runnable, d dVar) {
        super(2, dVar);
        this.f7872m = fVar;
        this.f7873n = runnable;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((a) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new a(this.f7872m, this.f7873n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f7871l;
        m mVar = m.a;
        f fVar = this.f7872m;
        if (i2 == 0) {
            h.R(obj);
            D0.m mVar2 = fVar.f7896e;
            this.f7871l = 1;
            Object objB = mVar2.b(0.0f - mVar2.f635b, this);
            if (objB != aVar) {
                objB = mVar;
            }
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        j jVar = fVar.f7894c;
        jVar.a.setValue(Boolean.FALSE);
        this.f7873n.run();
        return mVar;
    }
}
