package p039o;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class I extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0454m0 f5845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0468u f5846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5849o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C0454m0 c0454m0, d dVar) {
        super(dVar);
        this.f5848n = c0454m0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5847m = obj;
        this.f5849o |= Integer.MIN_VALUE;
        return C0454m0.N0(this.f5848n, null, this);
    }
}
