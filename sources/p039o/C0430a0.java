package p039o;

import C.C0034x;
import E1.e;
import F1.r;
import H.g;
import S0.h;
import p030l.AbstractC0377e;
import p030l.C0386n;
import p030l.C0387o;
import p030l.U;
import p030l.c0;
import p030l.o0;
import p030l.p0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0430a0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0469u0 f5946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f5947o;
    public final /* synthetic */ r p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0430a0(C0469u0 c0469u0, long j2, r rVar, d dVar) {
        super(2, dVar);
        this.f5946n = c0469u0;
        this.f5947o = j2;
        this.p = rVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0430a0) l((C0463r0) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0430a0 c0430a0 = new C0430a0(this.f5946n, this.f5947o, this.p, dVar);
        c0430a0.f5945m = obj;
        return c0430a0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5944l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            C0463r0 c0463r0 = (C0463r0) this.f5945m;
            C0469u0 c0469u0 = this.f5946n;
            float f2 = c0469u0.f(this.f5947o);
            g gVar = new g(this.p, c0469u0, c0463r0, 2);
            this.f5944l = 1;
            U uL = AbstractC0377e.l(0.0f, null, 7);
            o0 o0Var = p0.a;
            Float f3 = new Float(0.0f);
            Float f4 = new Float(f2);
            C0387o c0387o = new C0387o(new Float(0.0f).floatValue());
            Object objC = AbstractC0377e.c(new C0386n(o0Var, f3, c0387o, 56), new c0(uL, o0Var, f3, f4, c0387o), Long.MIN_VALUE, new C0034x(gVar), this);
            if (objC != aVar) {
                objC = mVar;
            }
            if (objC != aVar) {
                objC = mVar;
            }
            if (objC == aVar) {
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
