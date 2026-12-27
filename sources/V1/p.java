package V1;

import M1.InterfaceC0190y;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3144m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3144m = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((p) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        p pVar = new p(this.f3144m, dVar);
        pVar.f3143l = obj;
        return pVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context context = this.f3144m;
        try {
            S0.h.a = context.getApplicationContext();
            Context applicationContext = context.getApplicationContext();
            F1.j.d(applicationContext, "getApplicationContext(...)");
            S0.h.v(applicationContext);
            X1.g gVar = X1.g.a;
            Context applicationContext2 = context.getApplicationContext();
            F1.j.d(applicationContext2, "getApplicationContext(...)");
            X1.g.b(applicationContext2);
            AtomicBoolean atomicBoolean = X1.c.a;
            Context applicationContext3 = context.getApplicationContext();
            F1.j.d(applicationContext3, "getApplicationContext(...)");
            X1.c.f3286c = applicationContext3.getApplicationContext();
            if (X1.c.a.compareAndSet(false, true)) {
                X1.c.f3285b = new Thread(new E(1), "script-engine");
                Thread thread = X1.c.f3285b;
                if (thread != null) {
                    thread.start();
                }
            }
            objT = p050s1.m.a;
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        return new p050s1.i(objT);
    }
}
