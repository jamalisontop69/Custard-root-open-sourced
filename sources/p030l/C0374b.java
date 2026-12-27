package p030l;

import E1.c;
import F1.q;
import S0.h;
import java.util.concurrent.CancellationException;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: l.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374b extends i implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0386n f5172l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q f5173m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5174n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0376d f5175o;
    public final /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0381i f5176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f5177r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c f5178s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0374b(C0376d c0376d, Object obj, c0 c0Var, long j2, c cVar, d dVar) {
        super(1, dVar);
        this.f5175o = c0376d;
        this.p = obj;
        this.f5176q = c0Var;
        this.f5177r = j2;
        this.f5178s = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        c0 c0Var = (c0) this.f5176q;
        return new C0374b(this.f5175o, this.p, c0Var, this.f5177r, this.f5178s, (d) obj).o(m.a);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        q qVar;
        C0386n c0386n;
        a aVar = a.f7495h;
        int i2 = this.f5174n;
        int i3 = 1;
        C0376d c0376d = this.f5175o;
        try {
            if (i2 == 0) {
                h.R(obj);
                c0376d.f5210c.f5280j = (AbstractC0390s) c0376d.a.a.k(this.p);
                c0376d.f5212e.setValue(this.f5176q.b());
                c0376d.f5211d.setValue(Boolean.TRUE);
                C0386n c0386n2 = c0376d.f5210c;
                C0386n c0386n3 = new C0386n(c0386n2.f5278h, c0386n2.f5279i.getValue(), AbstractC0377e.g(c0386n2.f5280j), c0386n2.f5281k, Long.MIN_VALUE, c0386n2.f5283m);
                q qVar2 = new q();
                InterfaceC0381i interfaceC0381i = this.f5176q;
                long j2 = this.f5177r;
                C0373a c0373a = new C0373a(c0376d, c0386n3, this.f5178s, qVar2, 0);
                this.f5172l = c0386n3;
                this.f5173m = qVar2;
                this.f5174n = 1;
                if (AbstractC0377e.c(c0386n3, interfaceC0381i, j2, c0373a, this) == aVar) {
                    return aVar;
                }
                qVar = qVar2;
                c0386n = c0386n3;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar = this.f5173m;
                c0386n = this.f5172l;
                h.R(obj);
            }
            if (!qVar.f801h) {
                i3 = 2;
            }
            C0376d.b(c0376d);
            return new C0383k(i3, c0386n);
        } catch (CancellationException e2) {
            C0376d.b(c0376d);
            throw e2;
        }
    }
}
