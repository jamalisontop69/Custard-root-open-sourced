package p039o;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class G extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0454m0 f5830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f5831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5833n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(C0454m0 c0454m0, d dVar) {
        super(dVar);
        this.f5832m = c0454m0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5831l = obj;
        this.f5833n |= Integer.MIN_VALUE;
        return C0454m0.L0(this.f5832m, this);
    }
}
