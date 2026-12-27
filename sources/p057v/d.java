package p057v;

import F1.j;
import V.n;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f7451u;

    @Override // V.n
    public final void A0() {
        c cVar = this.f7451u;
        if (cVar instanceof c) {
            j.c(cVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            cVar.a.m(this);
        }
        if (cVar instanceof c) {
            cVar.a.b(this);
        }
        this.f7451u = cVar;
    }

    @Override // V.n
    public final void B0() {
        c cVar = this.f7451u;
        if (cVar instanceof c) {
            j.c(cVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            cVar.a.m(this);
        }
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
