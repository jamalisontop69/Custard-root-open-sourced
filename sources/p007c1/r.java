package p007c1;

import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.WeakHashMap;
import konata.app.R;
import p045r.D;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final /* synthetic */ int a = 0;

    static {
        new WeakHashMap();
    }

    public static void a(View view, AbstractC0319b abstractC0319b) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(abstractC0319b.f4481b);
    }

    public static void b(View view, D d2) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(d2 != null ? new z(d2) : null);
            return;
        }
        PathInterpolator pathInterpolator = y.f4494d;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (d2 == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener xVar = new x(view, d2);
        view.setTag(R.id.tag_window_insets_animation_callback, xVar);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(xVar);
        }
    }
}
