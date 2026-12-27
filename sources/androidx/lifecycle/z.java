package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AbstractC0282h {
    final /* synthetic */ B this$0;

    public z(B b2) {
        this.this$0 = b2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        F1.j.e(activity, "activity");
        this.this$0.d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        F1.j.e(activity, "activity");
        B b2 = this.this$0;
        int i2 = b2.f4235h + 1;
        b2.f4235h = i2;
        if (i2 == 1 && b2.f4238k) {
            b2.f4240m.d(EnumC0288n.ON_START);
            b2.f4238k = false;
        }
    }
}
