package p006c0;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final r a = new r();

    public final void a(Canvas canvas, boolean z2) {
        if (z2) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
