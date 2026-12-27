package p039o;

import E1.e;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: o.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0446i0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f5983m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0446i0(long j2, d dVar) {
        super(2, dVar);
        this.f5983m = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0446i0 c0446i0 = (C0446i0) l((C0463r0) obj, (d) obj2);
        m mVar = m.a;
        c0446i0.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0446i0 c0446i0 = new C0446i0(this.f5983m, dVar);
        c0446i0.f5982l = obj;
        return c0446i0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        C0469u0 c0469u0 = ((C0463r0) this.f5982l).a;
        C0469u0.a(c0469u0, c0469u0.f6069h, this.f5983m, 1);
        return m.a;
    }
}
