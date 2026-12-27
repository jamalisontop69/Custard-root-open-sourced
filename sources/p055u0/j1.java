package p055u0;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    public static final j1 a = new j1();

    public final void a(C0618u c0618u) {
        ViewParent parent = c0618u.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c0618u, c0618u);
        }
    }
}
