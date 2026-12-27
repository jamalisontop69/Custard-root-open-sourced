package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.e f3847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f3848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V1.I f3849o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(E1.e eVar, Context context, V1.I i2, InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f3847m = eVar;
        this.f3848n = context;
        this.f3849o = i2;
        this.p = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((w1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new w1(this.f3847m, this.f3848n, this.f3849o, this.p, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3846l;
        if (i2 == 0) {
            S0.h.R(obj);
            T1.d dVar = M1.G.f2211b;
            v1 v1Var = new v1(this.f3848n, this.f3849o, null);
            this.f3846l = 1;
            obj = M1.A.w(dVar, v1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        p050s1.f fVar = (p050s1.f) obj;
        Boolean bool = (Boolean) fVar.f6499h;
        bool.booleanValue();
        String str = (String) fVar.f6500i;
        float f2 = A1.a;
        this.p.setValue(Boolean.FALSE);
        this.f3847m.i(bool, str);
        return p050s1.m.a;
    }
}
