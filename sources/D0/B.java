package D0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class B {
    public final TextPaint a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f615b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E0.d f618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout f619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final F0.h[] f628o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0.q f629q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f616c = true;
    public final Rect p = new Rect();

    /* JADX WARN: Code duplicated, block: B:84:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    public B(CharSequence charSequence, float f2, TextPaint textPaint, int i2, TextUtils.TruncateAt truncateAt, int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, p pVar) {
        boolean z3;
        s sVar;
        Layout layoutA;
        long j2;
        F0.h[] hVarArr;
        int i10;
        Paint.FontMetricsInt fontMetricsInt;
        BoringLayout boringLayoutA;
        this.a = textPaint;
        this.f615b = z2;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = C.a(i3);
        Layout.Alignment alignment = z.a;
        Layout.Alignment alignment2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? Layout.Alignment.ALIGN_NORMAL : z.f664b : z.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, F0.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = pVar.a();
            double d2 = f2;
            int iCeil = (int) Math.ceil(d2);
            s sVar2 = w.a;
            if (metricsA == null || pVar.b() > f2 || z4) {
                z3 = true;
                this.f625l = false;
                sVar = sVar2;
                layoutA = sVar.a(new y(charSequence, 0, charSequence.length(), textPaint, iCeil, textDirectionHeuristicA, alignment2, i4, truncateAt, (int) Math.ceil(d2), 1.0f, 0.0f, i9, z2, true, i5, i6, i7, i8, null, null));
            } else {
                this.f625l = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width".toString());
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width".toString());
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    z3 = true;
                    boringLayoutA = AbstractC0052c.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z2, true, truncateAt, iCeil);
                } else {
                    z3 = true;
                    boringLayoutA = d.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z2, truncateAt, iCeil);
                }
                layoutA = boringLayoutA;
                sVar = sVar2;
            }
            this.f619f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i4);
            this.f620g = iMin;
            int i11 = iMin - 1;
            this.f617d = iMin >= i4 && (layoutA.getEllipsisCount(i11) > 0 || layoutA.getLineEnd(i11) != charSequence.length());
            long j3 = C.f630b;
            if (z2) {
                j2 = j3;
            } else {
                if (this.f625l ? Build.VERSION.SDK_INT >= 33 ? AbstractC0052c.c((BoringLayout) layoutA) : false : Build.VERSION.SDK_INT >= 33 ? v.a((StaticLayout) layoutA) : z3) {
                    j2 = j3;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    Rect rectA = w.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    int i12 = rectA.top;
                    int topPadding = i12 < lineAscent ? lineAscent - i12 : layoutA.getTopPadding();
                    rectA = iMin != 1 ? w.a(paint, text, layoutA.getLineStart(i11), layoutA.getLineEnd(i11)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i11);
                    int i13 = rectA.bottom;
                    int bottomPadding = i13 > lineDescent ? i13 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        j2 = j3;
                    } else {
                        j2 = (((long) topPadding) << 32) | (((long) bottomPadding) & 4294967295L);
                    }
                }
            }
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text2 = layoutA.getText();
                F1.j.c(text2, "null cannot be cast to non-null type android.text.Spanned");
                if (w.e((Spanned) text2, F0.h.class) || layoutA.getText().length() <= 0) {
                    CharSequence text3 = layoutA.getText();
                    F1.j.c(text3, "null cannot be cast to non-null type android.text.Spanned");
                    hVarArr = (F0.h[]) ((Spanned) text3).getSpans(0, layoutA.getText().length(), F0.h.class);
                } else {
                    hVarArr = null;
                }
            } else {
                hVarArr = null;
            }
            this.f628o = hVarArr;
            if (hVarArr != null) {
                int iMax = 0;
                int iMax2 = 0;
                for (F0.h hVar : hVarArr) {
                    int i14 = hVar.f776k;
                    iMax = i14 < 0 ? Math.max(iMax, Math.abs(i14)) : iMax;
                    int i15 = hVar.f777l;
                    if (i15 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i15));
                    }
                }
                j3 = (iMax == 0 && iMax2 == 0) ? C.f630b : (((long) iMax) << 32) | (((long) iMax2) & 4294967295L);
            }
            this.f621h = Math.max((int) (j2 >> 32), (int) (j3 >> 32));
            this.f622i = Math.max((int) (j2 & 4294967295L), (int) (j3 & 4294967295L));
            TextPaint textPaint2 = this.a;
            F0.h[] hVarArr2 = this.f628o;
            int i16 = this.f620g - 1;
            Layout layout = this.f619f;
            if (layout.getLineStart(i16) != layout.getLineEnd(i16) || hVarArr2 == null || hVarArr2.length == 0) {
                i10 = 0;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (hVarArr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                F0.h hVar2 = hVarArr2[0];
                spannableString.setSpan(new F0.h(hVar2.a, spannableString.length(), (i16 == 0 || !hVar2.f770e) ? hVar2.f770e : false, hVar2.f770e, hVar2.f771f), 0, spannableString.length(), 33);
                i10 = 0;
                StaticLayout staticLayoutA = sVar.a(new y(spannableString, 0, spannableString.length(), textPaint2, Integer.MAX_VALUE, textDirectionHeuristicA, n.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, this.f615b, this.f616c, 0, 0, 0, 0, null, null));
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
                fontMetricsInt.top = staticLayoutA.getLineTop(0);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
            }
            this.f627n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i11) - g(i11))) : i10;
            this.f626m = fontMetricsInt;
            Layout layout2 = this.f619f;
            this.f623j = H1.a.u(layout2, i11, layout2.getPaint());
            Layout layout3 = this.f619f;
            this.f624k = H1.a.v(layout3, i11, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z2 = this.f617d;
        Layout layout = this.f619f;
        return (z2 ? layout.getLineBottom(this.f620g - 1) : layout.getHeight()) + this.f621h + this.f622i + this.f627n;
    }

    public final float b(int i2) {
        if (i2 == this.f620g - 1) {
            return this.f623j + this.f624k;
        }
        return 0.0f;
    }

    public final C0.q c() {
        C0.q qVar = this.f629q;
        if (qVar != null) {
            F1.j.b(qVar);
            return qVar;
        }
        C0.q qVar2 = new C0.q(this.f619f);
        this.f629q = qVar2;
        return qVar2;
    }

    public final float d(int i2) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f621h + ((i2 != this.f620g + (-1) || (fontMetricsInt = this.f626m) == null) ? this.f619f.getLineBaseline(i2) : g(i2) - fontMetricsInt.ascent);
    }

    public final float e(int i2) {
        Paint.FontMetricsInt fontMetricsInt;
        int i3 = this.f620g;
        int i4 = i3 - 1;
        Layout layout = this.f619f;
        if (i2 != i4 || (fontMetricsInt = this.f626m) == null) {
            return this.f621h + layout.getLineBottom(i2) + (i2 == i3 + (-1) ? this.f622i : 0);
        }
        return layout.getLineBottom(i2 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i2) {
        Layout layout = this.f619f;
        return layout.getEllipsisStart(i2) == 0 ? layout.getLineEnd(i2) : layout.getText().length();
    }

    public final float g(int i2) {
        return this.f619f.getLineTop(i2) + (i2 == 0 ? 0 : this.f621h);
    }

    public final float h(int i2, boolean z2) {
        return b(this.f619f.getLineForOffset(i2)) + c().f(i2, true, z2);
    }

    public final float i(int i2, boolean z2) {
        return b(this.f619f.getLineForOffset(i2)) + c().f(i2, false, z2);
    }

    public final E0.d j() {
        E0.d dVar = this.f618e;
        if (dVar != null) {
            return dVar;
        }
        Layout layout = this.f619f;
        E0.d dVar2 = new E0.d(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.f618e = dVar2;
        return dVar2;
    }
}
