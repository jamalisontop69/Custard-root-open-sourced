package Y1;

import M1.InterfaceC0190y;
import android.content.Context;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3785m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f3786n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(Context context, boolean z2, p062w1.d dVar) {
        super(2, dVar);
        this.f3785m = context;
        this.f3786n = z2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((r1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        r1 r1Var = new r1(this.f3785m, this.f3786n, dVar);
        r1Var.f3784l = obj;
        return r1Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context applicationContext = this.f3785m.getApplicationContext();
        S0.h.a = applicationContext;
        boolean z2 = this.f3786n;
        try {
            SimpleDateFormat simpleDateFormat = V1.D.a;
            F1.j.b(applicationContext);
            objT = V1.D.i(applicationContext, z2, true, true, false);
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
            message = "SystemUX toggle failed";
        }
        return new p050s1.f(bool, message);
    }
}
