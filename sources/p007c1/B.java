package p007c1;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Interpolator f4454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4455c;

    public B(Interpolator interpolator, long j2) {
        this.f4454b = interpolator;
        this.f4455c = j2;
    }

    public long a() {
        return this.f4455c;
    }

    public float b() {
        Interpolator interpolator = this.f4454b;
        return interpolator != null ? interpolator.getInterpolation(this.a) : this.a;
    }

    public void c(float f2) {
        this.a = f2;
    }
}
