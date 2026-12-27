package p055u0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: u0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0614s implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0618u f7330h;

    public RunnableC0614s(C0618u c0618u) {
        this.f7330h = c0618u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0618u c0618u = this.f7330h;
        c0618u.removeCallbacks(this);
        MotionEvent motionEvent = c0618u.f7401u0;
        if (motionEvent != null) {
            boolean z2 = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if (z2) {
                if (actionMasked == 10 || actionMasked == 1) {
                    return;
                }
            } else if (actionMasked == 1) {
                return;
            }
            int i2 = 7;
            if (actionMasked != 7 && actionMasked != 9) {
                i2 = 2;
            }
            C0618u c0618u2 = this.f7330h;
            c0618u2.H(motionEvent, i2, c0618u2.f7403v0, false);
        }
    }
}
