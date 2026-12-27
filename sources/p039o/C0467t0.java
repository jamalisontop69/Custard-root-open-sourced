package p039o;

import E1.e;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0467t0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f6060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0469u0 f6061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ e f6062o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0467t0(C0469u0 c0469u0, e eVar, d dVar) {
        super(2, dVar);
        this.f6061n = c0469u0;
        this.f6062o = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0467t0) l((U) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0467t0 c0467t0 = new C0467t0(this.f6061n, this.f6062o, dVar);
        c0467t0.f6060m = obj;
        return c0467t0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6059l;
        if (i2 == 0) {
            h.R(obj);
            U u2 = (U) this.f6060m;
            C0469u0 c0469u0 = this.f6061n;
            c0469u0.f6069h = u2;
            C0463r0 c0463r0 = c0469u0.f6070i;
            this.f6059l = 1;
            if (this.f6062o.i(c0463r0, this) == aVar) {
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
