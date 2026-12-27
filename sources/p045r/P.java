package p045r;

import K1.j;
import V.o;
import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: loaded from: classes.dex */
public final class P {
    public static final P a = new P();

    public static o a(float f2) {
        if (f2 > 0.0d) {
            return new LayoutWeightElement(j.q(f2, Float.MAX_VALUE), true);
        }
        throw new IllegalArgumentException(("invalid weight " + f2 + "; must be greater than zero").toString());
    }
}
