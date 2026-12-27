package p057v;

import E1.a;
import E1.e;
import J.C0140q;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.Z;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i f7459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ a f7460n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, C0140q c0140q, d dVar) {
        super(2, dVar);
        this.f7459m = iVar;
        this.f7460n = c0140q;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((g) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new g(this.f7459m, (C0140q) this.f7460n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a jVar;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f7458l;
        if (i2 == 0) {
            h.R(obj);
            i iVar = this.f7459m;
            if (iVar.f3055t) {
                if (iVar.f3044h.f3055t) {
                    jVar = (a) AbstractC0534f.j(iVar, i.f7465w);
                    if (jVar == null) {
                        jVar = new j(iVar);
                    }
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    Z zS = AbstractC0534f.s(iVar);
                    this.f7458l = 1;
                    if (jVar.e0(zS, this.f7460n, this) == aVar) {
                        return aVar;
                    }
                }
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
