package p037n0;

import M1.p0;
import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class A extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p0 f5659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ D f5661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5662n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(D d2, d dVar) {
        super(dVar);
        this.f5661m = d2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5660l = obj;
        this.f5662n |= Integer.MIN_VALUE;
        return this.f5661m.f(0L, null, this);
    }
}
