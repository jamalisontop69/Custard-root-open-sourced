package p000a0;

import E1.c;
import F1.j;
import V.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends n implements c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f3934u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s f3935v;

    @Override // p000a0.c
    public final void V(s sVar) {
        if (j.a(this.f3935v, sVar)) {
            return;
        }
        this.f3935v = sVar;
        this.f3934u.k(sVar);
    }
}
