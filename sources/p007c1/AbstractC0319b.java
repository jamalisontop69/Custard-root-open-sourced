package p007c1;

import N.e;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;
import p009d1.h;

/* JADX INFO: renamed from: c1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0319b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f4480c = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate a = f4480c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0318a f4481b = new C0318a(this);

    public e a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new e(accessibilityNodeProvider);
        }
        return null;
    }

    public void b(View view, h hVar) {
        this.a.onInitializeAccessibilityNodeInfo(view, hVar.a);
    }
}
