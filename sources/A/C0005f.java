package A;

import M1.C0183q;
import M1.InterfaceC0190y;
import android.view.View;
import p055u0.T;

/* JADX INFO: renamed from: A.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005f extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f63l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f64m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ T f65n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.c f66o;
    public final /* synthetic */ C0007h p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B f67q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0005f(T t2, C0000a c0000a, C0007h c0007h, B b2, p062w1.d dVar) {
        super(2, dVar);
        this.f65n = t2;
        this.f66o = c0000a;
        this.p = c0007h;
        this.f67q = b2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((C0005f) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0005f c0005f = new C0005f(this.f65n, (C0000a) this.f66o, this.p, this.f67q, dVar);
        c0005f.f64m = obj;
        return c0005f;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f63l;
        C0007h c0007h = this.p;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
                throw new C0183q();
            }
            S0.h.R(obj);
            InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f64m;
            D d2 = E.a;
            T t2 = this.f65n;
            View view = t2.f7181h;
            d2.getClass();
            z zVar = new z(view);
            G g2 = new G(t2.f7181h, new C0004e(this.f67q), zVar);
            if (p069z.d.a) {
                M1.A.p(interfaceC0190y, null, null, new C0003d(c0007h, zVar, null), 3);
            }
            E1.c cVar = this.f66o;
            if (cVar != null) {
                cVar.k(g2);
            }
            c0007h.f73c = g2;
            this.f63l = 1;
            t2.a(g2, this);
            return aVar;
        } catch (Throwable th) {
            c0007h.f73c = null;
            throw th;
        }
    }
}
