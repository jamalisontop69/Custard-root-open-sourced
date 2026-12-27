package X;

import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f3256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public O1.b f3257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f3258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f3259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3260o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(dVar);
        this.f3259n = cVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f3258m = obj;
        this.f3260o |= Integer.MIN_VALUE;
        return this.f3259n.a(this);
    }
}
