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
public final class A0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f5796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Q f5797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ s f5798o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(f fVar, Q q2, s sVar, d dVar) {
        super(2, dVar);
        this.f5796m = fVar;
        this.f5797n = q2;
        this.f5798o = sVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((A0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new A0(this.f5796m, this.f5797n, this.f5798o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5795l;
        if (i2 == 0) {
            h.R(obj);
            c cVar = new c(this.f5798o.f5717c);
            this.f5795l = 1;
            if (this.f5796m.g(this.f5797n, cVar, this) == aVar) {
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
