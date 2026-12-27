package V1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: renamed from: V1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0221m extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3136m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0221m(Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3136m = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0221m) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0221m c0221m = new C0221m(this.f3136m, dVar);
        c0221m.f3135l = obj;
        return c0221m;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context context = this.f3136m;
        try {
            W1.b bVar = W1.b.a;
            Context applicationContext = context.getApplicationContext();
            F1.j.d(applicationContext, "getApplicationContext(...)");
            objT = bVar.f(applicationContext);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (objT instanceof p050s1.h) {
            return null;
        }
        return objT;
    }
}
