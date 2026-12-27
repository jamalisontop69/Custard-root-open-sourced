package p055u0;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: u0.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0580a0 implements M0 {
    public final ViewConfiguration a;

    public C0580a0(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // p055u0.M0
    public final long a() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p055u0.M0
    public final float b() {
        return this.a.getScaledTouchSlop();
    }

    @Override // p055u0.M0
    public final float c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0582b0.a.b(this.a);
        }
        return 2.0f;
    }

    @Override // p055u0.M0
    public final float e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0582b0.a.a(this.a);
        }
        return 16.0f;
    }

    @Override // p055u0.M0
    public final float f() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // p055u0.M0
    public final long g() {
        return ViewConfiguration.getDoubleTapTimeout();
    }
}
