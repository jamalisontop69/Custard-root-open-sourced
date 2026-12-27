package p007c1;

import E1.c;
import F1.h;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t extends h implements c {
    public static final t p = new t(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);

    @Override // E1.c
    public final Object k(Object obj) {
        return ((ViewParent) obj).getParent();
    }
}
