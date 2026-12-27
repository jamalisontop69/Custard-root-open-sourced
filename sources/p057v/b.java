package p057v;

import p003b0.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f7445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f7446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7448n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7449o;
    public final /* synthetic */ c p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7450q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, p062w1.d dVar) {
        super(dVar);
        this.p = cVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f7449o = obj;
        this.f7450q |= Integer.MIN_VALUE;
        return this.p.a(null, this);
    }
}
