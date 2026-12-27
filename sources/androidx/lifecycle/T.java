package androidx.lifecycle;

import android.view.View;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class T extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final T f4267j = new T(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final T f4268k = new T(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final T f4269l = new T(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final T f4270m = new T(1, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4271i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(int i2, int i3) {
        super(i2);
        this.f4271i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f4271i) {
            case 0:
                View view = (View) obj;
                F1.j.e(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View view2 = (View) obj;
                F1.j.e(view2, "viewParent");
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC0293t) {
                    return (InterfaceC0293t) tag;
                }
                return null;
            case 2:
                View view3 = (View) obj;
                F1.j.e(view3, "view");
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view4 = (View) obj;
                F1.j.e(view4, "view");
                Object tag2 = view4.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof S) {
                    return (S) tag2;
                }
                return null;
        }
    }
}
