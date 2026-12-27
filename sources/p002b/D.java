package p002b;

import E1.c;
import F1.j;
import F1.k;
import android.content.res.Resources;
import android.view.View;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class D extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final D f4303j = new D(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final D f4304k = new D(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final D f4305l = new D(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4306i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(int i2, int i3) {
        super(i2);
        this.f4306i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f4306i) {
            case 0:
                Resources resources = (Resources) obj;
                j.e(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                View view = (View) obj;
                j.e(view, "it");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                j.e(view2, "it");
                Object tag = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof C) {
                    return (C) tag;
                }
                return null;
        }
    }
}
