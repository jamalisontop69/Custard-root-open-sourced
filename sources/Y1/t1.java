package Y1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3805m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V1.I f3806n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f3807o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(Context context, V1.I i2, boolean z2, p062w1.d dVar) {
        super(2, dVar);
        this.f3805m = context;
        this.f3806n = i2;
        this.f3807o = z2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((t1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        t1 t1Var = new t1(this.f3805m, this.f3806n, this.f3807o, dVar);
        t1Var.f3804l = obj;
        return t1Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context applicationContext = this.f3805m.getApplicationContext();
        S0.h.a = applicationContext;
        V1.I i2 = this.f3806n;
        boolean z2 = this.f3807o;
        try {
            F1.j.b(applicationContext);
            objT = Boolean.valueOf(S0.h.M(applicationContext, i2, z2));
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Throwable thA = p050s1.i.a(objT);
        if (thA == null) {
            Boolean bool = (Boolean) objT;
            return new p050s1.f(bool, bool.booleanValue() ? null : S0.h.f2782b);
        }
        Boolean bool2 = Boolean.FALSE;
        String message = thA.getMessage();
        if (message == null) {
            message = "request failed";
        }
        return new p050s1.f(bool2, message);
    }
}
