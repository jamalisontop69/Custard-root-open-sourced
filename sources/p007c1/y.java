package p007c1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import konata.app.R;
import p026j1.a;
import p045r.D;
import p045r.W;

/* JADX INFO: loaded from: classes.dex */
public final class y extends B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PathInterpolator f4494d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f4495e = new a(a.f4987c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DecelerateInterpolator f4496f = new DecelerateInterpolator();

    public static void d(View view, C c2) {
        D dI = i(view);
        if (dI != null) {
            dI.b(c2);
            if (dI.f6133i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                d(viewGroup.getChildAt(i2), c2);
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z2) {
        D dI = i(view);
        if (dI != null) {
            dI.f6132h = windowInsets;
            if (!z2) {
                z2 = true;
                dI.f6135k = true;
                dI.f6136l = true;
                if (dI.f6133i != 0) {
                    z2 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), windowInsets, z2);
            }
        }
    }

    public static void f(View view, P p) {
        D dI = i(view);
        if (dI != null) {
            W w2 = dI.f6134j;
            W.a(w2, p);
            if (w2.f6185r) {
                p = P.f4476b;
            }
            if (dI.f6133i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), p);
            }
        }
    }

    public static void g(View view) {
        D dI = i(view);
        if (dI != null) {
            dI.f6135k = false;
            if (dI.f6133i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static D i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof x) {
            return ((x) tag).a;
        }
        return null;
    }
}
