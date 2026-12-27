package p007c1;

import S0.h;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Window f4477e;

    public Q(Window window) {
        this.f4477e = window;
    }

    @Override // S0.h
    public final void N(boolean z2) {
        Window window = this.f4477e;
        if (!z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }

    @Override // S0.h
    public final void O(boolean z2) {
        Window window = this.f4477e;
        if (!z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
