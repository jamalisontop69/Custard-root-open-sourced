package p007c1;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class A extends B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowInsetsAnimation f4453d;

    public A(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.f4453d = windowInsetsAnimation;
    }

    @Override // p007c1.B
    public final long a() {
        return this.f4453d.getDurationMillis();
    }

    @Override // p007c1.B
    public final float b() {
        return this.f4453d.getInterpolatedFraction();
    }

    @Override // p007c1.B
    public final void c(float f2) {
        this.f4453d.setFraction(f2);
    }
}
