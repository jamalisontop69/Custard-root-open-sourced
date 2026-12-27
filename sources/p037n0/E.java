package p037n0;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class E extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5674l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ F f5675m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(F f2, d dVar) {
        super(2, dVar);
        this.f5675m = f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((E) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new E(this.f5675m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5674l;
        if (i2 == 0) {
            h.R(obj);
            F f2 = this.f5675m;
            e eVar = f2.f5682x;
            this.f5674l = 1;
            if (eVar.i(f2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return m.a;
    }
}
