package p049s0;

import S0.h;
import S1.b;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f6489e;

    @Override // S0.h
    public final boolean s(g gVar) {
        return gVar == this.f6489e.getKey();
    }

    @Override // S0.h
    public final Object x(g gVar) {
        if (gVar == this.f6489e.getKey()) {
            return this.f6489e.getValue();
        }
        b.Y("Check failed.");
        throw null;
    }
}
