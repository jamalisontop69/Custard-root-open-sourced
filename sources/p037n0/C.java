package p037n0;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class C extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ D f5667l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5668m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d2, d dVar) {
        super(dVar);
        this.f5667l = d2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5666k = obj;
        this.f5668m |= Integer.MIN_VALUE;
        return this.f5667l.i(0L, null, this);
    }
}
