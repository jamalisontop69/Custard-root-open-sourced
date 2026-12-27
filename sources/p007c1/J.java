package p007c1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class J extends I {
    public J(P p, WindowInsets windowInsets) {
        super(p, windowInsets);
    }

    @Override // p007c1.M
    public P a() {
        return P.b(null, this.f4466c.consumeDisplayCutout());
    }

    @Override // p007c1.M
    public C0322e e() {
        DisplayCutout displayCutout = this.f4466c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0322e(displayCutout);
    }

    @Override // p007c1.M
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return Objects.equals(this.f4466c, j2.f4466c) && Objects.equals(this.f4470g, j2.f4470g);
    }

    @Override // p007c1.M
    public int hashCode() {
        return this.f4466c.hashCode();
    }
}
