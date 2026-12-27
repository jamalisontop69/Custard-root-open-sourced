package p039o;

import E1.e;
import M1.InterfaceC0190y;
import O0.o;
import S0.h;
import p033m.h0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0440f0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f5969n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0440f0(C0454m0 c0454m0, long j2, d dVar) {
        super(2, dVar);
        this.f5968m = c0454m0;
        this.f5969n = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0440f0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0440f0(this.f5968m, this.f5969n, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objO;
        a aVar = a.f7495h;
        int i2 = this.f5967l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            C0469u0 c0469u0 = this.f5968m.f6020J;
            this.f5967l = 1;
            N n2 = c0469u0.f6065d;
            N n3 = N.f5873i;
            long j2 = this.f5969n;
            long jA = n2 == n3 ? o.a(0.0f, 0.0f, 1, j2) : o.a(0.0f, 0.0f, 2, j2);
            C0465s0 c0465s0 = new C0465s0(c0469u0, null);
            h0 h0Var = c0469u0.f6063b;
            if (h0Var == null || !(c0469u0.a.a() || c0469u0.a.e())) {
                C0465s0 c0465s1 = new C0465s0(c0465s0.f6058o, this);
                c0465s1.f6057n = jA;
                objO = c0465s1.o(mVar);
                if (objO != aVar) {
                    objO = mVar;
                }
            } else {
                objO = h0Var.f(jA, c0465s0, this);
                if (objO != aVar) {
                    objO = mVar;
                }
            }
            if (objO == aVar) {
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
