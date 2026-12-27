package M0;

import A.y;
import J.C0114d;
import J.C0135n0;
import J.I;
import J.Z;
import K0.k;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p003b0.f;
import p006c0.L;

/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {
    public final L a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0135n0 f2196c = C0114d.M(new f(9205357640488583168L), Z.f1892m);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f2197d = C0114d.D(new y(this, 13));

    public b(L l2, float f2) {
        this.a = l2;
        this.f2195b = f2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        k.c(textPaint, this.f2195b);
        textPaint.setShader((Shader) this.f2197d.getValue());
    }
}
