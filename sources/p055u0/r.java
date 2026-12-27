package p055u0;

import E1.a;
import F1.k;
import android.os.SystemClock;
import android.view.MotionEvent;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0618u f7310j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(C0618u c0618u, int i2) {
        super(0);
        this.f7309i = i2;
        this.f7310j = c0618u;
    }

    @Override // E1.a
    public final Object b() {
        int actionMasked;
        switch (this.f7309i) {
            case 0:
                C0618u c0618u = this.f7310j;
                MotionEvent motionEvent = c0618u.f7401u0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c0618u.f7403v0 = SystemClock.uptimeMillis();
                    c0618u.post(c0618u.f7409y0);
                }
                return m.a;
            default:
                return this.f7310j.get_viewTreeOwners();
        }
    }
}
