package p039o;

import E1.e;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import p033m.a0;
import p033m.c0;
import p033m.d0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0457o extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0461q f6035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ a0 f6036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ e f6037o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0457o(C0461q c0461q, a0 a0Var, e eVar, d dVar) {
        super(2, dVar);
        this.f6035m = c0461q;
        this.f6036n = a0Var;
        this.f6037o = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0457o) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0457o(this.f6035m, this.f6036n, this.f6037o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6034l;
        if (i2 == 0) {
            h.R(obj);
            C0461q c0461q = this.f6035m;
            d0 d0Var = c0461q.f6044c;
            C0455n c0455n = new C0455n(c0461q, this.f6037o, null);
            this.f6034l = 1;
            d0Var.getClass();
            if (A.d(new c0(this.f6036n, d0Var, c0455n, c0461q.f6043b, null), this) == aVar) {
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
