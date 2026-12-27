package p007c1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P f4476b;
    public final M a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f4476b = L.f4474q;
        } else {
            f4476b = M.f4475b;
        }
    }

    public P(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new L(this, windowInsets);
        } else {
            this.a = new K(this, windowInsets);
        }
    }

    public static P b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        P p = new P(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i2 = r.a;
            P pA = AbstractC0330m.a(view);
            M m2 = p.a;
            m2.q(pA);
            m2.d(view.getRootView());
        }
        return p;
    }

    public final WindowInsets a() {
        M m2 = this.a;
        if (m2 instanceof H) {
            return ((H) m2).f4466c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        return Objects.equals(this.a, ((P) obj).a);
    }

    public final int hashCode() {
        M m2 = this.a;
        if (m2 == null) {
            return 0;
        }
        return m2.hashCode();
    }

    public P() {
        this.a = new M(this);
    }
}
