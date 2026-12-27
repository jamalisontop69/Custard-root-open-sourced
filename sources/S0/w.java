package S0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p055u0.O0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends ViewOutlineProvider {
    public final /* synthetic */ int a;

    public /* synthetic */ w(int i2) {
        this.a = i2;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            default:
                F1.j.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline outlineB = ((O0) view).f7164l.b();
                F1.j.b(outlineB);
                outline.set(outlineB);
                break;
        }
    }
}
