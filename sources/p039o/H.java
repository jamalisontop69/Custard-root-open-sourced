package p039o;

import p044q.b;
import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class H extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0454m0 f5836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0466t f5837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f5838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5840o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(C0454m0 c0454m0, d dVar) {
        super(dVar);
        this.f5840o = c0454m0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5839n = obj;
        this.p |= Integer.MIN_VALUE;
        return C0454m0.M0(this.f5840o, null, this);
    }
}
