package F0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f783d;

    public j(int i2, float f2, float f3, float f4) {
        this.a = i2;
        this.f781b = f2;
        this.f782c = f3;
        this.f783d = f4;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f783d, this.f781b, this.f782c, this.a);
    }
}
