package p037n0;

import E1.e;
import M1.A;
import M1.InterfaceC0172f;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f5664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ D f5665n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(long j2, D d2, d dVar) {
        super(2, dVar);
        this.f5664m = j2;
        this.f5665n = d2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((B) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new B(this.f5664m, this.f5665n, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        InterfaceC0172f interfaceC0172f;
        a aVar = a.f7495h;
        int i2 = this.f5663l;
        long j2 = this.f5664m;
        if (i2 != 0) {
            if (i2 == 1) {
                h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h.R(obj);
            }
            interfaceC0172f = this.f5665n.f5671j;
            if (interfaceC0172f != null) {
                interfaceC0172f.d(h.t(new k(j2)));
            }
            return m.a;
        }
        h.R(obj);
        this.f5663l = 1;
        if (A.e(j2 - 1, this) == aVar) {
            return aVar;
        }
        this.f5663l = 2;
        if (A.e(1L, this) == aVar) {
            return aVar;
        }
        interfaceC0172f = this.f5665n.f5671j;
        if (interfaceC0172f != null) {
            interfaceC0172f.d(h.t(new k(j2)));
        }
        return m.a;
    }
}
