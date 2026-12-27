package p013f0;

import android.graphics.Outline;
import p006c0.C0307i;
import p006c0.G;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d a = new d();

    public final void a(Outline outline, G g2) {
        if (!(g2 instanceof C0307i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C0307i) g2).a);
    }
}
