package p066y;

import E1.a;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p0 f7717j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(p0 p0Var, int i2) {
        super(0);
        this.f7716i = i2;
        this.f7717j = p0Var;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f7716i) {
            case 0:
                return Boolean.valueOf(this.f7717j.a() > 0.0f);
            default:
                p0 p0Var = this.f7717j;
                return Boolean.valueOf(p0Var.a.g() < p0Var.f7755b.g());
        }
    }
}
