package p066y;

import E1.f;
import J.InterfaceC0119f0;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import p003b0.c;
import p039o.Q;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i implements f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Q f7700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ long f7701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f7702o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ j f7703q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(InterfaceC0190y interfaceC0190y, InterfaceC0119f0 interfaceC0119f0, j jVar, d dVar) {
        super(3, dVar);
        this.f7702o = interfaceC0190y;
        this.p = interfaceC0119f0;
        this.f7703q = jVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j2 = ((c) obj2).a;
        j0 j0Var = new j0(this.f7702o, this.p, this.f7703q, (d) obj3);
        j0Var.f7700m = (Q) obj;
        j0Var.f7701n = j2;
        return j0Var.o(m.a);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7699l;
        InterfaceC0190y interfaceC0190y = this.f7702o;
        if (i2 == 0) {
            h.R(obj);
            Q q2 = this.f7700m;
            A.p(interfaceC0190y, null, null, new h0(this.p, this.f7701n, this.f7703q, null), 3);
            this.f7699l = 1;
            obj = q2.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        A.p(interfaceC0190y, null, null, new i0(this.p, ((Boolean) obj).booleanValue(), this.f7703q, null), 3);
        return m.a;
    }
}
