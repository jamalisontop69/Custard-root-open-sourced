package D0;

import C0.C0037a;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.text.Bidi;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final s a = new s();

    public static final Rect a(TextPaint textPaint, CharSequence charSequence, int i2, int i3) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i2 - 1, i3, MetricAffectingSpan.class) != i3) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i2 < i3) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i2, i3, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i2, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    r.a(textPaint2, charSequence, i2, iNextSpanTransition, rect2);
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i2 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        r.a(textPaint, charSequence, i2, i3, rect3);
        return rect3;
    }

    public static final float b(int i2, int i3, float[] fArr) {
        return fArr[((i2 - i3) * 2) + 1];
    }

    public static final int c(Layout layout, int i2, boolean z2) {
        if (i2 <= 0) {
            return 0;
        }
        if (i2 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i2 && lineEnd != i2) {
            return lineForOffset;
        }
        if (lineStart == i2) {
            return z2 ? lineForOffset - 1 : lineForOffset;
        }
        return z2 ? lineForOffset : lineForOffset + 1;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0262 A[EDGE_INSN: B:143:0x0262->B:170:0x02bf BREAK  A[LOOP:5: B:153:0x027e->B:204:0x027e]] */
    public static final int d(B b2, Layout layout, C0.q qVar, int i2, RectF rectF, E0.c cVar, C0037a c0037a, boolean z2) {
        o[] oVarArr;
        int i3;
        o[] oVarArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        int iH;
        Bidi bidiCreateLineBidi;
        boolean z3;
        float fA;
        float fA2;
        int lineTop = layout.getLineTop(i2);
        int lineBottom = layout.getLineBottom(i2);
        int lineStart = layout.getLineStart(i2);
        int lineEnd = layout.getLineEnd(i2);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i8 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i8];
        Layout layout2 = b2.f619f;
        int lineStart2 = layout2.getLineStart(i2);
        int iF = b2.f(i2);
        if (i8 < (iF - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2".toString());
        }
        m mVar = new m(b2);
        boolean z4 = false;
        boolean z5 = layout2.getParagraphDirection(i2) == 1;
        int i9 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z5 && !zIsRtlCharAt) {
                fA = mVar.a(lineStart2, z4, z4, true);
                fA2 = mVar.a(lineStart2 + 1, true, true, true);
                z3 = z5;
            } else if (z5 && zIsRtlCharAt) {
                z3 = z5;
                fA2 = mVar.a(lineStart2, false, false, false);
                fA = mVar.a(lineStart2 + 1, true, true, false);
            } else {
                z3 = z5;
                if (zIsRtlCharAt) {
                    float fA3 = mVar.a(lineStart2, false, false, true);
                    fA = mVar.a(lineStart2 + 1, true, true, true);
                    fA2 = fA3;
                } else {
                    fA = mVar.a(lineStart2, false, false, false);
                    fA2 = mVar.a(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i9] = fA;
            fArr[i9 + 1] = fA2;
            i9 += 2;
            lineStart2++;
            z5 = z3;
            z4 = false;
        }
        Layout layout3 = (Layout) qVar.f571b;
        int lineStart3 = layout3.getLineStart(i2);
        int lineEnd2 = layout3.getLineEnd(i2);
        int iG = qVar.g(lineStart3, false);
        int iH2 = qVar.h(iG);
        int i10 = lineStart3 - iH2;
        int i11 = lineEnd2 - iH2;
        Bidi bidiD = qVar.d(iG);
        if (bidiD == null || (bidiCreateLineBidi = bidiD.createLineBidi(i10, i11)) == null) {
            oVarArr = new o[]{new o(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            oVarArr = new o[runCount];
            int i12 = 0;
            while (i12 < runCount) {
                int i13 = runCount;
                oVarArr[i12] = new o(bidiCreateLineBidi.getRunStart(i12) + lineStart3, bidiCreateLineBidi.getRunLimit(i12) + lineStart3, bidiCreateLineBidi.getRunLevel(i12) % 2 == 1);
                i12++;
                runCount = i13;
            }
        }
        I1.b dVar = z2 ? new I1.d(0, oVarArr.length - 1, 1) : new I1.b(oVarArr.length - 1, 0, -1);
        int i14 = dVar.f1720h;
        int i15 = dVar.f1721i;
        int i16 = dVar.f1722j;
        if ((i16 <= 0 || i14 > i15) && (i16 >= 0 || i15 > i14)) {
            return -1;
        }
        while (true) {
            o oVar = oVarArr[i14];
            boolean z6 = oVar.f638c;
            int iL = oVar.a;
            int iM = oVar.f637b;
            float f2 = z6 ? fArr[((iM - 1) - lineStart) * 2] : fArr[(iL - lineStart) * 2];
            float fB = z6 ? b(iL, lineStart, fArr) : b(iM - 1, lineStart, fArr);
            boolean z7 = oVar.f638c;
            if (z2) {
                float f3 = rectF.left;
                if (fB >= f3) {
                    oVarArr2 = oVarArr;
                    float f4 = rectF.right;
                    if (f2 <= f4) {
                        if ((z7 || f3 > f2) && (!z7 || f4 < fB)) {
                            int i17 = iL;
                            i7 = iM;
                            while (true) {
                                i3 = i16;
                                if (i7 - i17 <= 1) {
                                    break;
                                }
                                int i18 = (i7 + i17) / 2;
                                float f5 = fArr[(i18 - lineStart) * 2];
                                if ((z7 || f5 <= rectF.left) && (!z7 || f5 >= rectF.right)) {
                                    i17 = i18;
                                } else {
                                    i7 = i18;
                                }
                                i16 = i3;
                            }
                            if (!z7) {
                                i7 = i17;
                            }
                        } else {
                            i3 = i16;
                            i7 = iL;
                        }
                        int i19 = cVar.i(i7);
                        if (i19 != -1 && (iH = cVar.h(i19)) < iM) {
                            if (iH >= iL) {
                                iL = iH;
                            }
                            if (i19 > iM) {
                                i19 = iM;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i20 = i19;
                            while (true) {
                                rectF2.left = z7 ? fArr[((i20 - 1) - lineStart) * 2] : fArr[(iL - lineStart) * 2];
                                rectF2.right = z7 ? b(iL, lineStart, fArr) : b(i20 - 1, lineStart, fArr);
                                if (((Boolean) c0037a.i(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iL = cVar.l(iL);
                                if (iL != -1 && iL < iM) {
                                    i20 = cVar.i(iL);
                                    if (i20 > iM) {
                                        i20 = iM;
                                    }
                                }
                            }
                        }
                    } else {
                        i3 = i16;
                    }
                } else {
                    i3 = i16;
                    oVarArr2 = oVarArr;
                }
                iL = -1;
                break;
            } else {
                i3 = i16;
                oVarArr2 = oVarArr;
                float f6 = rectF.left;
                if (fB < f6) {
                    i4 = -1;
                    break;
                }
                float f7 = rectF.right;
                if (f2 <= f7) {
                    if ((z7 || f7 < fB) && (!z7 || f6 > f2)) {
                        int i21 = iL;
                        int i22 = iM;
                        while (i22 - i21 > 1) {
                            int i23 = (i22 + i21) / 2;
                            float f8 = fArr[(i23 - lineStart) * 2];
                            int i24 = i22;
                            if ((z7 || f8 <= rectF.right) && (!z7 || f8 >= rectF.left)) {
                                i22 = i24;
                                i21 = i23;
                            } else {
                                i22 = i23;
                            }
                        }
                        i5 = z7 ? i22 : i21;
                    } else {
                        i5 = iM - 1;
                    }
                    int iH3 = cVar.h(i5 + 1);
                    if (iH3 == -1 || (i6 = cVar.i(iH3)) <= iL) {
                        i4 = -1;
                        break;
                    }
                    if (iH3 < iL) {
                        iH3 = iL;
                    }
                    if (i6 <= iM) {
                        iM = i6;
                    }
                    RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iH4 = iH3;
                    while (true) {
                        rectF3.left = z7 ? fArr[((iM - 1) - lineStart) * 2] : fArr[(iH4 - lineStart) * 2];
                        rectF3.right = z7 ? b(iH4, lineStart, fArr) : b(iM - 1, lineStart, fArr);
                        if (((Boolean) c0037a.i(rectF3, rectF)).booleanValue()) {
                            i4 = iM;
                            break;
                        }
                        iM = cVar.m(iM);
                        if (iM == -1 || iM <= iL) {
                            i4 = -1;
                            break;
                        }
                        iH4 = cVar.h(iM);
                        if (iH4 < iL) {
                            iH4 = iL;
                        }
                    }
                } else {
                    i4 = -1;
                    break;
                }
                iL = i4;
            }
            if (iL >= 0) {
                return iL;
            }
            if (i14 == i15) {
                return -1;
            }
            i14 += i3;
            oVarArr = oVarArr2;
            i16 = i3;
        }
    }

    public static final boolean e(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
