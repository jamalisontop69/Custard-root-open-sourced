package D0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final CharSequence a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f658o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f660r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f661s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f662t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f663u;

    public y(CharSequence charSequence, int i2, int i3, TextPaint textPaint, int i4, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i5, TextUtils.TruncateAt truncateAt, int i6, float f2, float f3, int i7, boolean z2, boolean z3, int i8, int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        this.a = charSequence;
        this.f645b = i2;
        this.f646c = i3;
        this.f647d = textPaint;
        this.f648e = i4;
        this.f649f = textDirectionHeuristic;
        this.f650g = alignment;
        this.f651h = i5;
        this.f652i = truncateAt;
        this.f653j = i6;
        this.f654k = f2;
        this.f655l = f3;
        this.f656m = i7;
        this.f657n = z2;
        this.f658o = z3;
        this.p = i8;
        this.f659q = i9;
        this.f660r = i10;
        this.f661s = i11;
        this.f662t = iArr;
        this.f663u = iArr2;
        if (i2 < 0 || i2 > i3) {
            throw new IllegalArgumentException("invalid start value".toString());
        }
        int length = charSequence.length();
        if (i3 < 0 || i3 > length) {
            throw new IllegalArgumentException("invalid end value".toString());
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid maxLines value".toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid width value".toString());
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value".toString());
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value".toString());
        }
    }
}
