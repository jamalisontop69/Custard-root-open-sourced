package p030l;

import J.C0114d;
import J.C0135n0;
import J.W0;
import J.Z;

/* JADX INFO: renamed from: l.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0386n implements W0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f5278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0135n0 f5279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AbstractC0390s f5280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5282l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5283m;

    public /* synthetic */ C0386n(o0 o0Var, Object obj, AbstractC0390s abstractC0390s, int i2) {
        this(o0Var, obj, (i2 & 4) != 0 ? null : abstractC0390s, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // J.W0
    public final Object getValue() {
        return this.f5279i.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f5279i.getValue() + ", velocity=" + this.f5278h.f5286b.k(this.f5280j) + ", isRunning=" + this.f5283m + ", lastFrameTimeNanos=" + this.f5281k + ", finishedTimeNanos=" + this.f5282l + ')';
    }

    public C0386n(o0 o0Var, Object obj, AbstractC0390s abstractC0390s, long j2, long j3, boolean z2) {
        AbstractC0390s abstractC0390sG;
        this.f5278h = o0Var;
        this.f5279i = C0114d.M(obj, Z.f1892m);
        if (abstractC0390s != null) {
            abstractC0390sG = AbstractC0377e.g(abstractC0390s);
        } else {
            abstractC0390sG = (AbstractC0390s) o0Var.a.k(obj);
            abstractC0390sG.d();
        }
        this.f5280j = abstractC0390sG;
        this.f5281k = j2;
        this.f5282l = j3;
        this.f5283m = z2;
    }
}
