package p041o1;

import E1.c;
import F1.j;
import F1.k;
import android.view.View;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f6111j = new g(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f6112k = new g(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6113i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i2, int i3) {
        super(i2);
        this.f6113i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f6113i) {
            case 0:
                View view = (View) obj;
                j.e(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                j.e(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof f) {
                    return (f) tag;
                }
                return null;
        }
    }
}
