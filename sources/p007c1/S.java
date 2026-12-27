package p007c1;

import S0.h;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class S extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsController f4478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Window f4479f;

    public S(Window window) {
        this.f4478e = window.getInsetsController();
        this.f4479f = window;
    }

    @Override // S0.h
    public final void N(boolean z2) {
        Window window = this.f4479f;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f4478e.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f4478e.setSystemBarsAppearance(0, 16);
    }

    @Override // S0.h
    public final void O(boolean z2) {
        Window window = this.f4479f;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f4478e.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f4478e.setSystemBarsAppearance(0, 8);
    }
}
