package p007c1;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: c1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0330m {
    public static P a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        P pB = P.b(null, rootWindowInsets);
        M m2 = pB.a;
        m2.q(pB);
        m2.d(view.getRootView());
        return pB;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i2) {
        view.setScrollIndicators(i2);
    }

    public static void d(View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }
}
