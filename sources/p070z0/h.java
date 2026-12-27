package p070z0;

import D0.m;
import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m f7898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f7899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f7900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7901n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, d dVar) {
        super(dVar);
        this.f7900m = mVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f7899l = obj;
        this.f7901n |= Integer.MIN_VALUE;
        return this.f7900m.b(0.0f, this);
    }
}
