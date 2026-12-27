package Y1;

import M1.InterfaceC0190y;
import android.content.Context;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3774m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3774m = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((q1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        q1 q1Var = new q1(this.f3774m, dVar);
        q1Var.f3773l = obj;
        return q1Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        S0.h.a = this.f3774m;
        Context context = this.f3774m;
        try {
            SimpleDateFormat simpleDateFormat = V1.D.a;
            F1.j.b(context);
            objT = Boolean.valueOf(V1.D.b(context, true));
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Boolean bool = Boolean.FALSE;
        if (objT instanceof p050s1.h) {
            objT = bool;
        }
        Context context2 = this.f3774m;
        F1.j.b(context2);
        return new p050s1.f(objT, Boolean.valueOf(S1.b.M(context2).f3078d));
    }
}
