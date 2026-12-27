package p039o;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Q f5888l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(Q q2, d dVar) {
        super(2, dVar);
        this.f5888l = q2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        P0 p2 = (P0) l((InterfaceC0190y) obj, (d) obj2);
        m mVar = m.a;
        p2.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new P0(this.f5888l, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        Q q2 = this.f5888l;
        q2.f5891j = true;
        q2.f5892k.d(null);
        return m.a;
    }
}
