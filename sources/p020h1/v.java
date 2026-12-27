package p020h1;

import S0.h;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import p001a1.b;
import p023i1.a;

/* JADX INFO: loaded from: classes.dex */
public final class v extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f4880b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextPaint f4883e;
    public final Paint.FontMetricsInt a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f4881c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4882d = 1.0f;

    public v(u uVar) {
        h.q(uVar, "rasterizer cannot be null");
        this.f4880b = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i2, i3, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f4883e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f4883e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint2);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint2 instanceof TextPaint) {
                    textPaint = (TextPaint) paint2;
                }
            } else if (paint2 instanceof TextPaint) {
                textPaint = (TextPaint) paint2;
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
        }
        if (textPaint != null && textPaint.bgColor != 0) {
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(f2, i4, f2 + this.f4881c, i6, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        i.a().getClass();
        float f3 = i5;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        u uVar = this.f4880b;
        b bVar = uVar.f4878b;
        Typeface typeface = (Typeface) bVar.f3979l;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) bVar.f3977j, uVar.a * 2, 2, f2, f3, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        u uVar = this.f4880b;
        a aVarC = uVar.c();
        int iA = aVarC.a(14);
        this.f4882d = fAbs / (iA != 0 ? aVarC.f4982b.getShort(iA + aVarC.a) : (short) 0);
        a aVarC2 = uVar.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            aVarC2.f4982b.getShort(iA2 + aVarC2.a);
        }
        a aVarC3 = uVar.c();
        int iA3 = aVarC3.a(12);
        short s2 = (short) ((iA3 != 0 ? aVarC3.f4982b.getShort(iA3 + aVarC3.a) : (short) 0) * this.f4882d);
        this.f4881c = s2;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s2;
    }
}
