package androidx.compose.foundation.layout;

import O0.k;
import V.o;
import p045r.J;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static J a(float f2, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0;
        }
        float f3 = 0;
        return new J(f2, f3, f2, f3);
    }

    public static final J b(float f2, float f3, float f4, float f5) {
        return new J(f2, f3, f4, f5);
    }

    public static J c(float f2) {
        return new J(0, 0, 0, f2);
    }

    public static final float d(J j2, k kVar) {
        return kVar == k.f2388h ? j2.b(kVar) : j2.a(kVar);
    }

    public static final float e(J j2, k kVar) {
        return kVar == k.f2388h ? j2.a(kVar) : j2.b(kVar);
    }

    public static final o f(o oVar, J j2) {
        return oVar.g(new PaddingValuesElement(j2));
    }

    public static final o g(o oVar, float f2) {
        return oVar.g(new PaddingElement(f2, f2, f2, f2));
    }

    public static final o h(o oVar, float f2, float f3) {
        return oVar.g(new PaddingElement(f2, f3, f2, f3));
    }

    public static o i(o oVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0;
        }
        if ((i2 & 2) != 0) {
            f3 = 0;
        }
        return h(oVar, f2, f3);
    }

    public static final o j(o oVar, float f2, float f3, float f4, float f5) {
        return oVar.g(new PaddingElement(f2, f3, f4, f5));
    }

    public static o k(o oVar, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0;
        }
        if ((i2 & 2) != 0) {
            f3 = 0;
        }
        if ((i2 & 4) != 0) {
            f4 = 0;
        }
        if ((i2 & 8) != 0) {
            f5 = 0;
        }
        return j(oVar, f2, f3, f4, f5);
    }

    public static final o l(o oVar) {
        return oVar.g(new IntrinsicWidthElement());
    }
}
