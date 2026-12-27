package p006c0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import p008d0.c;
import p008d0.d;

/* JADX INFO: renamed from: c0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0309k {
    public static final c a(Bitmap bitmap) {
        c cVarB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (cVarB = w.b(colorSpace)) != null) {
            return cVarB;
        }
        float[] fArr = d.a;
        return d.f4508c;
    }

    public static final Bitmap b(int i2, int i3, int i4, boolean z2, c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i2, i3, I.C(i4), z2, w.a(cVar));
    }
}
