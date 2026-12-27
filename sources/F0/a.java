package F0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MetricAffectingSpan {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f765b;

    public /* synthetic */ a(float f2, int i2) {
        this.a = i2;
        this.f765b = f2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f765b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f765b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f765b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f765b);
                break;
        }
    }
}
