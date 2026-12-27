package p033m;

import K1.j;
import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class M extends EdgeEffect {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5412b;

    public M(Context context) {
        super(context);
        this.a = j.a(context).f2380h * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i2) {
        this.f5412b = 0.0f;
        super.onAbsorb(i2);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f2, float f3) {
        this.f5412b = 0.0f;
        super.onPull(f2, f3);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f5412b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f2) {
        this.f5412b = 0.0f;
        super.onPull(f2);
    }
}
