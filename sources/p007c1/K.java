package p007c1;

import X0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class K extends J {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f4472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f4473o;
    public c p;

    public K(P p, WindowInsets windowInsets) {
        super(p, windowInsets);
        this.f4472n = null;
        this.f4473o = null;
        this.p = null;
    }

    @Override // p007c1.M
    public c h() {
        if (this.f4473o == null) {
            this.f4473o = c.c(this.f4466c.getMandatorySystemGestureInsets());
        }
        return this.f4473o;
    }

    @Override // p007c1.M
    public c j() {
        if (this.f4472n == null) {
            this.f4472n = c.c(this.f4466c.getSystemGestureInsets());
        }
        return this.f4472n;
    }

    @Override // p007c1.M
    public c l() {
        if (this.p == null) {
            this.p = c.c(this.f4466c.getTappableElementInsets());
        }
        return this.p;
    }
}
