package p045r;

import K1.j;
import V.o;
import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: renamed from: r.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0500x {
    public static final C0500x a = new C0500x();

    public static o a(o oVar) {
        if (1.0f > 0.0d) {
            return oVar.g(new LayoutWeightElement(j.q(1.0f, Float.MAX_VALUE), true));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
