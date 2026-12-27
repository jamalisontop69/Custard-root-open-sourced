package p007c1;

import N1.c;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: c1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0324g implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f4482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewTreeObserver f4483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f4484j;

    public ViewTreeObserverOnPreDrawListenerC0324g(View view, c cVar) {
        this.f4482h = view;
        this.f4483i = view.getViewTreeObserver();
        this.f4484j = cVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f4483i.isAlive();
        View view = this.f4482h;
        if (zIsAlive) {
            this.f4483i.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f4484j.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f4483i = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f4483i.isAlive();
        View view2 = this.f4482h;
        if (zIsAlive) {
            this.f4483i.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
