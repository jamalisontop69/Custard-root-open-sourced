package U1;

import M1.AbstractC0186u;
import M1.C0173g;
import M1.InterfaceC0172f;
import M1.x0;
import R1.r;
import R1.t;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0172f, x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0173g f3003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d f3005j;

    public c(d dVar, C0173g c0173g, Object obj) {
        this.f3005j = dVar;
        this.f3003h = c0173g;
        this.f3004i = obj;
    }

    @Override // M1.InterfaceC0172f
    public final boolean C(Throwable th) {
        return this.f3003h.C(th);
    }

    @Override // M1.x0
    public final void a(r rVar, int i2) {
        this.f3003h.a(rVar, i2);
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        this.f3003h.d(obj);
    }

    @Override // M1.InterfaceC0172f
    public final t h(Object obj, E1.c cVar) {
        d dVar = this.f3005j;
        b bVar = new b(dVar, this, 1);
        t tVarH = this.f3003h.h((m) obj, bVar);
        if (tVarH != null) {
            d.f3006h.set(dVar, this.f3004i);
        }
        return tVarH;
    }

    @Override // M1.InterfaceC0172f
    public final void m(AbstractC0186u abstractC0186u) {
        this.f3003h.m(abstractC0186u);
    }

    @Override // p062w1.d
    public final p062w1.i v() {
        return this.f3003h.f2248l;
    }

    @Override // M1.InterfaceC0172f
    public final void w(Object obj) {
        this.f3003h.w(obj);
    }
}
