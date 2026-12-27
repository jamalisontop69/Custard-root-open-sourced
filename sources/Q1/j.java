package Q1;

import M1.InterfaceC0190y;
import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n f2558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0197f f2559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f2560o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, InterfaceC0197f interfaceC0197f, Object obj, p062w1.d dVar) {
        super(2, dVar);
        this.f2558m = nVar;
        this.f2559n = interfaceC0197f;
        this.f2560o = obj;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((j) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new j(this.f2558m, this.f2559n, this.f2560o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2557l;
        if (i2 == 0) {
            S0.h.R(obj);
            E1.f fVar = this.f2558m.f2575l;
            this.f2557l = 1;
            if (fVar.g(this.f2559n, this.f2560o, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return p050s1.m.a;
    }
}
