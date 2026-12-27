package p030l;

import E1.c;
import E1.e;
import F1.j;
import J.InterfaceC0119f0;
import J.W0;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: l.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0378f extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5231l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f5232m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0376d f5233n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W0 f5234o;
    public final /* synthetic */ W0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0378f(Object obj, C0376d c0376d, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, d dVar) {
        super(2, dVar);
        this.f5232m = obj;
        this.f5233n = c0376d;
        this.f5234o = interfaceC0119f0;
        this.p = interfaceC0119f1;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0378f) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0378f(this.f5232m, this.f5233n, (InterfaceC0119f0) this.f5234o, (InterfaceC0119f0) this.p, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5231l;
        C0376d c0376d = this.f5233n;
        if (i2 == 0) {
            h.R(obj);
            if (!j.a(this.f5232m, c0376d.f5212e.getValue())) {
                int i3 = AbstractC0380h.a;
                InterfaceC0385m interfaceC0385m = (InterfaceC0385m) this.f5234o.getValue();
                this.f5231l = 1;
                if (C0376d.c(this.f5233n, this.f5232m, interfaceC0385m, null, this, 12) == aVar) {
                    return aVar;
                }
            }
            return m.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h.R(obj);
        int i4 = AbstractC0380h.a;
        c cVar = (c) this.p.getValue();
        if (cVar != null) {
            cVar.k(c0376d.d());
        }
        return m.a;
    }
}
