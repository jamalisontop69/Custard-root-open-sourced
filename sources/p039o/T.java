package p039o;

import E1.e;
import F1.r;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class T extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f5920m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f5921n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(r rVar, float f2, d dVar) {
        super(2, dVar);
        this.f5920m = rVar;
        this.f5921n = f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        T t2 = (T) l((U) obj, (d) obj2);
        m mVar = m.a;
        t2.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        T t2 = new T(this.f5920m, this.f5921n, dVar);
        t2.f5919l = obj;
        return t2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        this.f5920m.f802h = ((U) this.f5919l).a(this.f5921n);
        return m.a;
    }
}
