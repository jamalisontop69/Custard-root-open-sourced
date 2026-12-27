package p007c1;

import X0.c;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class L extends K {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final P f4474q = P.b(null, WindowInsets.CONSUMED);

    public L(P p, WindowInsets windowInsets) {
        super(p, windowInsets);
    }

    @Override // p007c1.H, p007c1.M
    public final void d(View view) {
    }

    @Override // p007c1.H, p007c1.M
    public c f(int i2) {
        return c.c(this.f4466c.getInsets(O.a(i2)));
    }

    @Override // p007c1.H, p007c1.M
    public c g(int i2) {
        return c.c(this.f4466c.getInsetsIgnoringVisibility(O.a(i2)));
    }

    @Override // p007c1.H, p007c1.M
    public boolean o(int i2) {
        return this.f4466c.isVisible(O.a(i2));
    }
}
