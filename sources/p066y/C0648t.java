package p066y;

import C0.H;
import C0.J;
import E1.e;
import I0.t;
import I0.z;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p057v.c;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: y.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0648t extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f7809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f7810n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ T f7811o;
    public final /* synthetic */ r0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ t f7812q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0648t(c cVar, z zVar, T t2, r0 r0Var, t tVar, d dVar) {
        super(2, dVar);
        this.f7809m = cVar;
        this.f7810n = zVar;
        this.f7811o = t2;
        this.p = r0Var;
        this.f7812q = tVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0648t) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0648t(this.f7809m, this.f7810n, this.f7811o, this.p, this.f7812q, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p003b0.d dVarB;
        a aVar = a.f7495h;
        int i2 = this.f7808l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            a0 a0Var = this.f7811o.a;
            H h2 = this.p.a;
            this.f7808l = 1;
            int iA = this.f7812q.a(J.d(this.f7810n.f1717b));
            if (iA < h2.a.a.a.length()) {
                dVarB = h2.b(iA);
            } else {
                dVarB = iA != 0 ? h2.b(iA - 1) : new p003b0.d(0.0f, 0.0f, 1.0f, (int) (e0.a(a0Var.f7614b, a0Var.f7619g, a0Var.f7620h, e0.a, 1) & 4294967295L));
            }
            Object objA = this.f7809m.a(dVarB, this);
            if (objA != aVar) {
                objA = mVar;
            }
            if (objA == aVar) {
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
