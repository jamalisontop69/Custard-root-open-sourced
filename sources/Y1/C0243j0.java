package Y1;

import M1.InterfaceC0190y;

/* JADX INFO: renamed from: Y1.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0243j0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f3682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f3683m = "pgrep -f '[f]r1day' >/dev/null 2>&1 && echo on || echo off";

    public C0243j0(p062w1.d dVar) {
        super(2, dVar);
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0243j0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0243j0 c0243j0 = new C0243j0(dVar);
        c0243j0.f3682l = obj;
        return c0243j0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objT;
        S0.h.R(obj);
        try {
            p050s1.f fVarK = S0.h.K(this.f3683m);
            boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
            String str = (String) fVarK.f6500i;
            boolean z2 = false;
            if (zBooleanValue && L1.i.a0(str, "on", false)) {
                z2 = true;
            }
            objT = Boolean.valueOf(z2);
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        return objT instanceof p050s1.h ? Boolean.FALSE : objT;
    }
}
