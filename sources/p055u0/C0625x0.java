package p055u0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: u0.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0625x0 {
    public static final C0625x0 a = new C0625x0();

    public final boolean a(MotionEvent motionEvent, int i2) {
        float rawX = motionEvent.getRawX(i2);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i2);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
