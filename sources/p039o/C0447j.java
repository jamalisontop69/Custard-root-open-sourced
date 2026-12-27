package p039o;

import E1.e;
import M1.A;
import M1.InterfaceC0190y;
import M1.Y;
import S0.h;
import java.util.concurrent.CancellationException;
import p033m.a0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0447j extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5985m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0449k f5986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ X0 f5987o;
    public final /* synthetic */ InterfaceC0435d p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0447j(C0449k c0449k, X0 x2, InterfaceC0435d interfaceC0435d, d dVar) {
        super(2, dVar);
        this.f5986n = c0449k;
        this.f5987o = x2;
        this.p = interfaceC0435d;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0447j) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0447j c0447j = new C0447j(this.f5986n, this.f5987o, this.p, dVar);
        c0447j.f5985m = obj;
        return c0447j;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5984l;
        C0449k c0449k = this.f5986n;
        try {
            try {
                if (i2 == 0) {
                    h.R(obj);
                    Y yI = A.i(((InterfaceC0190y) this.f5985m).z());
                    c0449k.D = true;
                    C0469u0 c0469u0 = c0449k.f5995v;
                    a0 a0Var = a0.f5448h;
                    C0445i c0445i = new C0445i(this.f5987o, c0449k, this.p, yI, null);
                    this.f5984l = 1;
                    if (c0469u0.e(a0Var, c0445i, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    h.R(obj);
                }
                c0449k.f5998y.e();
                c0449k.D = false;
                c0449k.f5998y.b(null);
                c0449k.f5992B = false;
                return m.a;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            c0449k.D = false;
            c0449k.f5998y.b(null);
            c0449k.f5992B = false;
            throw th;
        }
    }
}
