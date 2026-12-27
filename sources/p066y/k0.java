package p066y;

import E1.e;
import J.InterfaceC0119f0;
import J.W0;
import M1.A;
import M1.InterfaceC0190y;
import R1.d;
import S0.h;
import p037n0.F;
import p039o.C0471v0;
import p039o.E0;
import p039o.Q;
import p039o.U0;
import p044q.j;
import p050s1.m;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f7710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f7711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f7712o;
    public final /* synthetic */ j p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ W0 f7713q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(d dVar, InterfaceC0119f0 interfaceC0119f0, j jVar, InterfaceC0119f0 interfaceC0119f1, p062w1.d dVar2) {
        super(2, dVar2);
        this.f7711n = dVar;
        this.f7712o = interfaceC0119f0;
        this.p = jVar;
        this.f7713q = interfaceC0119f1;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((k0) l((F) obj, (p062w1.d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        k0 k0Var = new k0((d) this.f7711n, this.f7712o, this.p, (InterfaceC0119f0) this.f7713q, dVar);
        k0Var.f7710m = obj;
        return k0Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7709l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            F f2 = (F) this.f7710m;
            j0 j0Var = new j0(this.f7711n, this.f7712o, this.p, null);
            H.j jVar = new H.j((InterfaceC0119f0) this.f7713q, 4);
            this.f7709l = 1;
            C0471v0 c0471v0 = U0.a;
            Object objD = A.d(new E0(f2, j0Var, jVar, new Q(f2), null), this);
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return mVar;
    }
}
