package p066y;

import I0.t;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements t {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7813b;

    public t0(int i2, int i3) {
        this.a = i2;
        this.f7813b = i3;
    }

    @Override // I0.t
    public final int a(int i2) {
        if (i2 >= 0 && i2 <= this.a) {
            O.t(i2, this.f7813b, i2);
        }
        return i2;
    }

    @Override // I0.t
    public final int b(int i2) {
        if (i2 >= 0 && i2 <= this.f7813b) {
            O.u(i2, this.a, i2);
        }
        return i2;
    }
}
