package p055u0;

import J.D0;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class X0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f7193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D0 f7194i;

    public X0(View view, D0 d2) {
        this.f7193h = view;
        this.f7194i = d2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f7193h.removeOnAttachStateChangeListener(this);
        this.f7194i.t();
    }
}
