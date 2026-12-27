package p002b;

import F1.j;
import S0.h;
import S1.b;
import android.os.Build;
import android.view.View;
import android.view.Window;
import p007c1.C0326i;
import p007c1.Q;
import p007c1.S;

/* JADX INFO: loaded from: classes.dex */
public class p extends o {
    @Override // p002b.n
    public void a(E e2, E e3, Window window, View view, boolean z2, boolean z3) {
        j.e(e2, "statusBarStyle");
        j.e(e3, "navigationBarStyle");
        j.e(window, "window");
        j.e(view, "view");
        b.V(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        if (Build.VERSION.SDK_INT >= 30) {
            new C0326i(view, 14).f4485j = view;
        }
        h s2 = Build.VERSION.SDK_INT >= 30 ? new S(window) : new Q(window);
        s2.O(!z2);
        s2.N(true ^ z3);
    }
}
