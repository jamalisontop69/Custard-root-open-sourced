package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class X0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3521n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(Context context, InterfaceC0119f0 interfaceC0119f0, p062w1.d dVar) {
        super(2, dVar);
        this.f3520m = context;
        this.f3521n = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((X0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        X0 x2 = new X0(this.f3520m, this.f3521n, dVar);
        x2.f3519l = obj;
        return x2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context context = this.f3520m;
        try {
            S0.h.a = context;
            SimpleDateFormat simpleDateFormat = V1.D.a;
            F1.j.b(context);
            boolean zH = V1.D.h(context, true);
            objT = new p050s1.k(Boolean.valueOf(zH), Boolean.valueOf(zH ? V1.D.b(context, true) : false), Boolean.valueOf(S1.b.M(context).f3078d));
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        Boolean bool = Boolean.FALSE;
        InterfaceC0119f0 interfaceC0119f0 = this.f3521n;
        List list = AbstractC0225a1.a;
        Boolean bool2 = (Boolean) interfaceC0119f0.getValue();
        bool2.booleanValue();
        return objT instanceof p050s1.h ? new p050s1.k(bool, bool, bool2) : objT;
    }
}
