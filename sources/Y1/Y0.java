package Y1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3524l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3525m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.c f3526n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(Context context, E1.c cVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3525m = context;
        this.f3526n = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((Y0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        Y0 y2 = new Y0(this.f3525m, this.f3526n, dVar);
        y2.f3524l = obj;
        return y2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context applicationContext = this.f3525m.getApplicationContext();
        S0.h.a = applicationContext;
        E1.c cVar = this.f3526n;
        try {
            F1.j.b(applicationContext);
            objT = (p050s1.f) cVar.k(applicationContext);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Throwable thA = p050s1.i.a(objT);
        if (thA == null) {
            return objT;
        }
        Boolean bool = Boolean.FALSE;
        String message = thA.getMessage();
        if (message == null) {
            message = "request failed";
        }
        return new p050s1.f(bool, message);
    }
}
