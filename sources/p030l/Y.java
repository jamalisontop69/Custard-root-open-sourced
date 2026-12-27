package p030l;

import E1.a;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0386n f5154j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(int i2, C0386n c0386n) {
        super(0);
        this.f5153i = i2;
        this.f5154j = c0386n;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f5153i) {
            case 0:
                this.f5154j.f5283m = false;
                break;
            default:
                this.f5154j.f5283m = false;
                break;
        }
        return m.a;
    }
}
