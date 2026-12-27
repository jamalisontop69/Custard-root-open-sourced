package p055u0;

import E1.e;
import I0.A;
import I0.F;
import I0.u;
import M1.C0173g;
import M1.C0183q;
import S0.h;
import p039o.C0436d0;
import p050s1.m;
import p056u1.c;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class S extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f7179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ T f7180n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(T t2, d dVar) {
        super(2, dVar);
        this.f7180n = t2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((S) l((C0617t0) obj, (d) obj2)).o(m.a);
        return a.f7495h;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        S s2 = new S(this.f7180n, dVar);
        s2.f7179m = obj;
        return s2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7178l;
        if (i2 == 0) {
            h.R(obj);
            C0617t0 c0617t0 = (C0617t0) this.f7179m;
            this.f7179m = c0617t0;
            T t2 = this.f7180n;
            this.f7178l = 1;
            C0173g c0173g = new C0173g(1, c.e(this));
            c0173g.s();
            A a = t2.f7182i;
            u uVar = a.a;
            uVar.g();
            a.f1644b.set(new F(a, uVar));
            c0173g.u(new C0436d0(c0617t0, 9, t2));
            if (c0173g.q() == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        throw new C0183q();
    }
}
