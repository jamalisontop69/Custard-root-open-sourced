package p066y;

import E1.e;
import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import S0.h;
import p044q.j;
import p044q.k;
import p044q.l;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC0119f0 f7694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f7696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f7697o;
    public final /* synthetic */ j p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(InterfaceC0119f0 interfaceC0119f0, boolean z2, j jVar, d dVar) {
        super(2, dVar);
        this.f7696n = interfaceC0119f0;
        this.f7697o = z2;
        this.p = jVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((i0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new i0(this.f7696n, this.f7697o, this.p, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        InterfaceC0119f0 interfaceC0119f0;
        InterfaceC0119f0 interfaceC0119f1;
        a aVar = a.f7495h;
        int i2 = this.f7695m;
        if (i2 == 0) {
            h.R(obj);
            interfaceC0119f0 = this.f7696n;
            l lVar = (l) interfaceC0119f0.getValue();
            if (lVar != null) {
                p044q.i mVar = this.f7697o ? new p044q.m(lVar) : new k(lVar);
                j jVar = this.p;
                if (jVar != null) {
                    this.f7694l = interfaceC0119f0;
                    this.f7695m = 1;
                    if (jVar.a(mVar, this) == aVar) {
                        return aVar;
                    }
                    interfaceC0119f1 = interfaceC0119f0;
                }
                interfaceC0119f0.setValue(null);
            }
            return m.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC0119f1 = this.f7694l;
        h.R(obj);
        interfaceC0119f0 = interfaceC0119f1;
        interfaceC0119f0.setValue(null);
        return m.a;
    }
}
