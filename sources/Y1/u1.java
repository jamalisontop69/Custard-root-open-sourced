package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f3818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.e f3819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f3820o;
    public final /* synthetic */ V1.I p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3822r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(boolean z2, E1.e eVar, Context context, V1.I i2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, p062w1.d dVar) {
        super(2, dVar);
        this.f3818m = z2;
        this.f3819n = eVar;
        this.f3820o = context;
        this.p = i2;
        this.f3821q = interfaceC0119f0;
        this.f3822r = interfaceC0119f1;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((u1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new u1(this.f3818m, this.f3819n, this.f3820o, this.p, this.f3821q, this.f3822r, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3817l;
        boolean z2 = this.f3818m;
        if (i2 == 0) {
            S0.h.R(obj);
            T1.d dVar = M1.G.f2211b;
            t1 t1Var = new t1(this.f3820o, this.p, z2, null);
            this.f3817l = 1;
            obj = M1.A.w(dVar, t1Var, this);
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
        boolean zBooleanValue = bool.booleanValue();
        String str = (String) fVar.f6500i;
        if (zBooleanValue) {
            this.f3821q.setValue(Boolean.valueOf(z2));
        }
        float f2 = A1.a;
        this.f3822r.setValue(Boolean.FALSE);
        this.f3819n.i(bool, str);
        return p050s1.m.a;
    }
}
