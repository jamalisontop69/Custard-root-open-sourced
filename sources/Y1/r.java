package Y1;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p000a0.h f3775l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p000a0.h hVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3775l = hVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        r rVar = (r) l((InterfaceC0190y) obj, (p062w1.d) obj2);
        p050s1.m mVar = p050s1.m.a;
        rVar.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new r(this.f3775l, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        ((androidx.compose.ui.focus.b) this.f3775l).a(8, false, true);
        return p050s1.m.a;
    }
}
