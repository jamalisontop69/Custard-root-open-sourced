package p039o;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class O extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Q f5879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Q f5881m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5882n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Q q2, d dVar) {
        super(dVar);
        this.f5881m = q2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5880l = obj;
        this.f5882n |= Integer.MIN_VALUE;
        return this.f5881m.a(this);
    }
}
