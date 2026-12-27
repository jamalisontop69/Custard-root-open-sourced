package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC0282h {
    final /* synthetic */ B this$0;

    public A(B b2) {
        this.this$0 = b2;
    }

    @Override // androidx.lifecycle.AbstractC0282h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        F1.j.e(activity, "activity");
    }

    @Override // androidx.lifecycle.AbstractC0282h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        F1.j.e(activity, "activity");
        B b2 = this.this$0;
        int i2 = b2.f4236i - 1;
        b2.f4236i = i2;
        if (i2 == 0) {
            Handler handler = b2.f4239l;
            F1.j.b(handler);
            handler.postDelayed(b2.f4241n, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        F1.j.e(activity, "activity");
        y.a(activity, new z(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0282h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        F1.j.e(activity, "activity");
        B b2 = this.this$0;
        int i2 = b2.f4235h - 1;
        b2.f4235h = i2;
        if (i2 == 0 && b2.f4237j) {
            b2.f4240m.d(EnumC0288n.ON_STOP);
            b2.f4238k = true;
        }
    }
}
