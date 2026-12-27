package p057v;

import E1.a;
import E1.e;
import J.C0140q;
import M1.A;
import M1.InterfaceC0190y;
import p046r0.r;
import p050s1.m;
import p052t0.Z;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f7461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i f7462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f7463n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a f7464o;
    public final /* synthetic */ a p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Z z2, a aVar, C0140q c0140q, d dVar) {
        super(2, dVar);
        this.f7462m = iVar;
        this.f7463n = z2;
        this.f7464o = aVar;
        this.p = c0140q;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((h) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        h hVar = new h(this.f7462m, (Z) this.f7463n, this.f7464o, (C0140q) this.p, dVar);
        hVar.f7461l = obj;
        return hVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f7461l;
        Z z2 = (Z) this.f7463n;
        i iVar = this.f7462m;
        A.p(interfaceC0190y, null, null, new f(iVar, z2, this.f7464o, null), 3);
        return A.p(interfaceC0190y, null, null, new g(iVar, (C0140q) this.p, null), 3);
    }
}
