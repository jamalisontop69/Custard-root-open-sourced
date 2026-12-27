package p046r0;

import O0.k;
import p052t0.M;
import p052t0.f0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class E extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6267c;

    public /* synthetic */ E(Object obj, int i2) {
        this.f6266b = i2;
        this.f6267c = obj;
    }

    @Override // p046r0.O
    public final k b() {
        switch (this.f6266b) {
            case 0:
                return ((M) this.f6267c).getLayoutDirection();
            default:
                return ((C0618u) ((f0) this.f6267c)).getLayoutDirection();
        }
    }

    @Override // p046r0.O
    public final int c() {
        switch (this.f6266b) {
            case 0:
                return ((M) this.f6267c).X();
            default:
                return ((C0618u) ((f0) this.f6267c)).getRoot().E.f6739r.f6274h;
        }
    }
}
