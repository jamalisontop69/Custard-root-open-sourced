package D0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public final CharSequence a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f641d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f642e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f644g;

    public p(CharSequence charSequence, TextPaint textPaint, int i2) {
        this.a = charSequence;
        this.f639b = textPaint;
        this.f640c = i2;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f644g) {
            TextDirectionHeuristic textDirectionHeuristicA = C.a(this.f640c);
            int i2 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.a;
            TextPaint textPaint = this.f639b;
            this.f643f = i2 >= 33 ? AbstractC0052c.b(charSequence, textPaint, textDirectionHeuristicA) : d.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f644g = true;
        }
        return this.f643f;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    public final float b() {
        if (!Float.isNaN(this.f641d)) {
            return this.f641d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.f639b;
        CharSequence charSequence = this.a;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (w.e(spanned, F0.f.class) || w.e(spanned, F0.e.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f641d = fCeil;
        return fCeil;
    }
}
