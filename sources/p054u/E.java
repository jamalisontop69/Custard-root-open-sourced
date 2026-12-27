package p054u;

import I1.d;
import J.C0114d;
import J.C0135n0;
import J.W0;
import J.Z;
import K1.j;

/* JADX INFO: loaded from: classes.dex */
public final class E implements W0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0135n0 f6938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6939k;

    public E(int i2, int i3, int i4) {
        this.f6936h = i3;
        this.f6937i = i4;
        int i5 = (i2 / i3) * i3;
        this.f6938j = C0114d.M(j.T(Math.max(i5 - i4, 0), i5 + i3 + i4), Z.f1892m);
        this.f6939k = i2;
    }

    public final void a(int i2) {
        if (i2 != this.f6939k) {
            this.f6939k = i2;
            int i3 = this.f6936h;
            int i4 = (i2 / i3) * i3;
            int i5 = this.f6937i;
            this.f6938j.setValue(j.T(Math.max(i4 - i5, 0), i4 + i3 + i5));
        }
    }

    @Override // J.W0
    public final Object getValue() {
        return (d) this.f6938j.getValue();
    }
}
