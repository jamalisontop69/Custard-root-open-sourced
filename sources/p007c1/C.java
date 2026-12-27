package p007c1;

import D0.h;
import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class C {
    public B a;

    public C(int i2, Interpolator interpolator, long j2) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new A(h.h(i2, interpolator, j2));
        } else {
            this.a = new y(interpolator, j2);
        }
    }
}
