package p006c0;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: c0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0304f {
    public final Bitmap a;

    public C0304f(Bitmap bitmap) {
        this.a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.a.getConfig();
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config != Bitmap.Config.ARGB_4444) {
            if (config == Bitmap.Config.RGBA_F16) {
                return 3;
            }
            if (config == Bitmap.Config.HARDWARE) {
                return 4;
            }
        }
        return 0;
    }
}
