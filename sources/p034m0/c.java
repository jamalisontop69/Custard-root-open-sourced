package p034m0;

import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f5593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5594m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, d dVar2) {
        super(dVar2);
        this.f5593l = dVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5592k = obj;
        this.f5594m |= Integer.MIN_VALUE;
        return this.f5593l.b(0L, this);
    }
}
