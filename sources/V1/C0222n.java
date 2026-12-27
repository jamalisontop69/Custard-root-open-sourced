package V1;

import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: renamed from: V1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0222n extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3138m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0222n(Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3138m = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0222n) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0222n c0222n = new C0222n(this.f3138m, dVar);
        c0222n.f3137l = obj;
        return c0222n;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        Context context = this.f3138m;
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
