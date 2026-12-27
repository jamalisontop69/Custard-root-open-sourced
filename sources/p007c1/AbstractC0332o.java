package p007c1;

import android.view.View;
import java.util.Objects;
import konata.app.R;
import p011e1.a;
import p021i.H;

/* JADX INFO: renamed from: c1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0332o {
    public static void a(View view, InterfaceC0334q interfaceC0334q) {
        H h2 = (H) view.getTag(R.id.tag_unhandled_key_listeners);
        if (h2 == null) {
            h2 = new H();
            view.setTag(R.id.tag_unhandled_key_listeners, h2);
        }
        Objects.requireNonNull(interfaceC0334q);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC0331n = new ViewOnUnhandledKeyEventListenerC0331n();
        h2.put(interfaceC0334q, viewOnUnhandledKeyEventListenerC0331n);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC0331n);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, InterfaceC0334q interfaceC0334q) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        H h2 = (H) view.getTag(R.id.tag_unhandled_key_listeners);
        if (h2 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) h2.get(interfaceC0334q)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i2) {
        return (T) view.requireViewById(i2);
    }

    public static void g(View view, boolean z2) {
        view.setAccessibilityHeading(z2);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, a aVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z2) {
        view.setScreenReaderFocusable(z2);
    }
}
