package Y1;

import M1.InterfaceC0190y;

/* JADX INFO: renamed from: Y1.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0239h0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f3650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f3651n = "pgrep -f '[f]r1day' >/dev/null 2>&1 || (nohup /data/local/tmp/.tiramisu/fr1day -l 127.0.0.1:19731 </dev/null >/dev/null 2>&1 &); true";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f3652o = "pkill -f '[f]r1day' 2>/dev/null; true";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0239h0(boolean z2, p062w1.d dVar) {
        super(2, dVar);
        this.f3650m = z2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0239h0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0239h0 c0239h0 = new C0239h0(this.f3650m, dVar);
        c0239h0.f3649l = obj;
        return c0239h0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        try {
            objT = S0.h.K(this.f3650m ? this.f3651n : this.f3652o);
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
            message = thA.getClass().getSimpleName();
        }
        return new p050s1.f(bool, message);
    }
}
