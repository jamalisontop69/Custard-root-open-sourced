package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3750m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V1.z f3751n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3752o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(Context context, V1.z zVar, InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f3750m = context;
        this.f3751n = zVar;
        this.f3752o = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((o1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new o1(this.f3750m, this.f3751n, this.f3752o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3749l;
        if (i2 == 0) {
            S0.h.R(obj);
            T1.d dVar = M1.G.f2211b;
            n1 n1Var = new n1(this.f3750m, this.f3751n, null);
            this.f3749l = 1;
            obj = M1.A.w(dVar, n1Var, this);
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
        boolean zBooleanValue = ((Boolean) fVar.f6499h).booleanValue();
        String str = (String) fVar.f6500i;
        if (!zBooleanValue) {
            float f2 = A1.a;
            this.f3752o.setValue(str);
        }
        return p050s1.m.a;
    }
}
