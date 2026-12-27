package p039o;

import E1.e;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: o.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0442g0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f5972m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0442g0(long j2, d dVar) {
        super(2, dVar);
        this.f5972m = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0442g0 c0442g0 = (C0442g0) l((C0463r0) obj, (d) obj2);
        m mVar = m.a;
        c0442g0.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0442g0 c0442g0 = new C0442g0(this.f5972m, dVar);
        c0442g0.f5971l = obj;
        return c0442g0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        C0469u0 c0469u0 = ((C0463r0) this.f5971l).a;
        C0469u0.a(c0469u0, c0469u0.f6069h, this.f5972m, 1);
        return m.a;
    }
}
