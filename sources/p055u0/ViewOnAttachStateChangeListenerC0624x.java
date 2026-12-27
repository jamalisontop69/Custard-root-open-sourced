package p055u0;

import F1.j;
import K1.i;
import M1.Y;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import java.util.Iterator;
import konata.app.R;
import p007c1.t;

/* JADX INFO: renamed from: u0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0624x implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f7420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f7421i;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0624x(Object obj, int i2) {
        this.f7420h = i2;
        this.f7421i = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f7420h) {
            case 0:
                G g2 = (G) this.f7421i;
                AccessibilityManager accessibilityManager = g2.f7102g;
                accessibilityManager.addAccessibilityStateChangeListener(g2.f7104i);
                accessibilityManager.addTouchExplorationStateChangeListener(g2.f7105j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z2;
        switch (this.f7420h) {
            case 0:
                G g2 = (G) this.f7421i;
                g2.f7107l.removeCallbacks(g2.f7096K);
                AccessibilityManager accessibilityManager = g2.f7102g;
                accessibilityManager.removeAccessibilityStateChangeListener(g2.f7104i);
                accessibilityManager.removeTouchExplorationStateChangeListener(g2.f7105j);
                break;
            case 1:
                AbstractC0579a abstractC0579a = (AbstractC0579a) this.f7421i;
                j.e(abstractC0579a, "<this>");
                Iterator it = i.Y(abstractC0579a.getParent(), t.p).iterator();
                while (true) {
                    z2 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            j.e(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z2 = true;
                            }
                        }
                    }
                }
                if (!z2) {
                    i1 i1Var = abstractC0579a.f7211j;
                    if (i1Var != null) {
                        i1Var.a();
                    }
                    abstractC0579a.f7211j = null;
                    abstractC0579a.requestLayout();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((Y) this.f7421i).a(null);
                break;
        }
    }
}
