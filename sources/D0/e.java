package D0;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e a = new e();

    public final void a(Canvas canvas, CharSequence charSequence, int i2, int i3, int i4, int i5, float f2, float f3, boolean z2, Paint paint) {
        canvas.drawTextRun(charSequence, i2, i3, i4, i5, f2, f3, z2, paint);
    }

    public final void b(Canvas canvas, char[] cArr, int i2, int i3, int i4, int i5, float f2, float f3, boolean z2, Paint paint) {
        canvas.drawTextRun(cArr, i2, i3, i4, i5, f2, f3, z2, paint);
    }
}
