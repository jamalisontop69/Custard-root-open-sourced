package p039o;

import E1.e;
import E1.f;
import M1.InterfaceC0190y;
import S0.h;
import p003b0.c;
import p037n0.s;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f5842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Q f5843n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ s f5844o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(f fVar, Q q2, s sVar, d dVar) {
        super(2, dVar);
        this.f5842m = fVar;
        this.f5843n = q2;
        this.f5844o = sVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((H0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new H0(this.f5842m, this.f5843n, this.f5844o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5841l;
        if (i2 == 0) {
            h.R(obj);
            c cVar = new c(this.f5844o.f5717c);
            this.f5841l = 1;
            if (this.f5842m.g(this.f5843n, cVar, this) == aVar) {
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
