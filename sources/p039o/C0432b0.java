package p039o;

import p062w1.d;
import p068y1.c;

/* JADX INFO: renamed from: o.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0432b0 extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5948k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5949l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0434c0 f5950m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5951n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0432b0(C0434c0 c0434c0, d dVar) {
        super(dVar);
        this.f5950m = c0434c0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5949l = obj;
        this.f5951n |= Integer.MIN_VALUE;
        return this.f5950m.g0(0L, 0L, this);
    }
}
