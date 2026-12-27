package p007c1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p045r.D;

/* JADX INFO: renamed from: c1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0328k implements View.OnApplyWindowInsetsListener {
    public P a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0323f f4487c;

    public ViewOnApplyWindowInsetsListenerC0328k(View view, InterfaceC0323f interfaceC0323f) {
        this.f4486b = view;
        this.f4487c = interfaceC0323f;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        P pB = P.b(view, windowInsets);
        int i2 = Build.VERSION.SDK_INT;
        InterfaceC0323f interfaceC0323f = this.f4487c;
        if (i2 < 30) {
            AbstractC0329l.a(windowInsets, this.f4486b);
            if (pB.equals(this.a)) {
                return ((D) interfaceC0323f).a(view, pB).a();
            }
        }
        this.a = pB;
        P pA = ((D) interfaceC0323f).a(view, pB);
        if (i2 >= 30) {
            return pA.a();
        }
        int i3 = r.a;
        AbstractC0327j.c(view);
        return pA.a();
    }
}
