package F0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {
    public final float a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f771f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f777l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f767b = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f772g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f773h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f774i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f775j = Integer.MIN_VALUE;

    public h(float f2, int i2, boolean z2, boolean z3, float f3) {
        this.a = f2;
        this.f768c = i2;
        this.f769d = z2;
        this.f770e = z3;
        this.f771f = f3;
        if ((0.0f > f3 || f3 > 1.0f) && f3 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        if (i6 - i7 <= 0) {
            return;
        }
        boolean z2 = i2 == this.f767b;
        boolean z3 = i3 == this.f768c;
        boolean z4 = this.f770e;
        boolean z5 = this.f769d;
        if (z2 && z3 && z5 && z4) {
            return;
        }
        if (this.f772g == Integer.MIN_VALUE) {
            int i8 = i6 - i7;
            int iCeil = (int) Math.ceil(this.a);
            int i9 = iCeil - i8;
            float fAbs = this.f771f;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i9 <= 0 ? Math.ceil(i9 * fAbs) : Math.ceil((1.0f - fAbs) * i9));
            int i10 = fontMetricsInt.descent;
            int i11 = iCeil2 + i10;
            this.f774i = i11;
            int i12 = i11 - iCeil;
            this.f773h = i12;
            if (z5) {
                i12 = fontMetricsInt.ascent;
            }
            this.f772g = i12;
            if (z4) {
                i11 = i10;
            }
            this.f775j = i11;
            this.f776k = fontMetricsInt.ascent - i12;
            this.f777l = i11 - i10;
        }
        fontMetricsInt.ascent = z2 ? this.f772g : this.f773h;
        fontMetricsInt.descent = z3 ? this.f775j : this.f774i;
    }
}
