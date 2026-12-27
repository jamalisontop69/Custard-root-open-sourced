package p027k;

import A.F;
import E1.e;
import J.C0144s0;
import J.InterfaceC0119f0;
import J.T0;
import J.W0;
import P1.C0194c;
import S0.h;
import p030l.k0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: k.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0372s extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k0 f5083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W0 f5084o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0372s(k0 k0Var, InterfaceC0119f0 interfaceC0119f0, d dVar) {
        super(2, dVar);
        this.f5083n = k0Var;
        this.f5084o = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0372s) l((C0144s0) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0372s c0372s = new C0372s(this.f5083n, (InterfaceC0119f0) this.f5084o, dVar);
        c0372s.f5082m = obj;
        return c0372s;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5081l;
        if (i2 == 0) {
            h.R(obj);
            C0144s0 c0144s0 = (C0144s0) this.f5082m;
            k0 k0Var = this.f5083n;
            F f2 = new F(new T0(new r(k0Var, 0), null), 9);
            C0194c c0194c = new C0194c(c0144s0, k0Var, (InterfaceC0119f0) this.f5084o, 3);
            this.f5081l = 1;
            if (f2.g(c0194c, this) == aVar) {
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
