package p034m0;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f5602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f5605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5606o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, d dVar) {
        super(dVar);
        this.f5605n = gVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5604m = obj;
        this.f5606o |= Integer.MIN_VALUE;
        return this.f5605n.m(0L, this);
    }
}
