package M0;

import F1.j;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p006c0.I;
import p010e0.e;
import p010e0.g;
import p010e0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {
    public final e a;

    public a(e eVar) {
        this.a = eVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            g gVar = g.a;
            e eVar = this.a;
            if (j.a(eVar, gVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (eVar instanceof h) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((h) eVar).a);
                textPaint.setStrokeMiter(((h) eVar).f4589b);
                int i2 = ((h) eVar).f4591d;
                if (I.r(i2, 0)) {
                    join = Paint.Join.MITER;
                } else if (I.r(i2, 1)) {
                    join = Paint.Join.ROUND;
                } else {
                    join = I.r(i2, 2) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i3 = ((h) eVar).f4590c;
                if (I.q(i3, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (I.q(i3, 1)) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = I.q(i3, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                ((h) eVar).getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
