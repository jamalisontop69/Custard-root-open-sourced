package p007c1;

import X0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class I extends H {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f4471m;

    public I(P p, WindowInsets windowInsets) {
        super(p, windowInsets);
        this.f4471m = null;
    }

    @Override // p007c1.M
    public P b() {
        return P.b(null, this.f4466c.consumeStableInsets());
    }

    @Override // p007c1.M
    public P c() {
        return P.b(null, this.f4466c.consumeSystemWindowInsets());
    }

    @Override // p007c1.M
    public final c i() {
        if (this.f4471m == null) {
            WindowInsets windowInsets = this.f4466c;
            this.f4471m = c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f4471m;
    }

    @Override // p007c1.M
    public boolean m() {
        return this.f4466c.isConsumed();
    }
}
