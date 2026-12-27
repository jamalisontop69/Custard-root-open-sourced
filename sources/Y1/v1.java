package Y1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3829m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V1.I f3830n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Context context, V1.I i2, p062w1.d dVar) {
        super(2, dVar);
        this.f3829m = context;
        this.f3830n = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((v1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        v1 v1Var = new v1(this.f3829m, this.f3830n, dVar);
        v1Var.f3828l = obj;
        return v1Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context applicationContext = this.f3829m.getApplicationContext();
        S0.h.a = applicationContext;
        V1.I i2 = this.f3830n;
        try {
            F1.j.b(applicationContext);
            objT = Boolean.valueOf(S0.h.I(applicationContext, i2));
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
