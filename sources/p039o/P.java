package p039o;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class P extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Q f5884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Q f5886m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5887n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Q q2, d dVar) {
        super(dVar);
        this.f5886m = q2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5885l = obj;
        this.f5887n |= Integer.MIN_VALUE;
        return this.f5886m.b(this);
    }
}
