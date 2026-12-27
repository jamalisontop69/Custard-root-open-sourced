package p039o;

import E1.e;
import J.C0140q;
import M1.Y;
import R0.f;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0445i extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ X0 f5979n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0449k f5980o;
    public final /* synthetic */ InterfaceC0435d p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Y f5981q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0445i(X0 x2, C0449k c0449k, InterfaceC0435d interfaceC0435d, Y y2, d dVar) {
        super(2, dVar);
        this.f5979n = x2;
        this.f5980o = c0449k;
        this.p = interfaceC0435d;
        this.f5981q = y2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0445i) l((C0463r0) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0445i c0445i = new C0445i(this.f5979n, this.f5980o, this.p, this.f5981q, dVar);
        c0445i.f5978m = obj;
        return c0445i;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5977l;
        if (i2 == 0) {
            h.R(obj);
            C0463r0 c0463r0 = (C0463r0) this.f5978m;
            C0449k c0449k = this.f5980o;
            InterfaceC0435d interfaceC0435d = this.p;
            float fI0 = C0449k.I0(c0449k, interfaceC0435d);
            X0 x2 = this.f5979n;
            x2.f5939e = fI0;
            f fVar = new f(c0449k, this.f5981q, c0463r0, 9);
            C0140q c0140q = new C0140q(c0449k, x2, interfaceC0435d, 2);
            this.f5977l = 1;
            if (x2.a(fVar, c0140q, this) == aVar) {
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
