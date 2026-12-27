package Y1;

import M1.InterfaceC0190y;
import android.content.Context;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V1.z f3738n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(Context context, V1.z zVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3737m = context;
        this.f3738n = zVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((n1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        n1 n1Var = new n1(this.f3737m, this.f3738n, dVar);
        n1Var.f3736l = obj;
        return n1Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context applicationContext = this.f3737m.getApplicationContext();
        S0.h.a = applicationContext;
        V1.z zVar = this.f3738n;
        try {
            SimpleDateFormat simpleDateFormat = V1.D.a;
            F1.j.b(applicationContext);
            objT = V1.D.c(applicationContext, zVar);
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
            message = "could not open shell";
        }
        return new p050s1.f(bool, message);
    }
}
