package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC0293t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final B f4234o = new B();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4236i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f4239l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4237j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4238k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v f4240m = new v(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final F.t f4241n = new F.t(this, 4);

    @Override // androidx.lifecycle.InterfaceC0293t
    public final v c() {
        return this.f4240m;
    }

    public final void d() {
        int i2 = this.f4236i + 1;
        this.f4236i = i2;
        if (i2 == 1) {
            if (this.f4237j) {
                this.f4240m.d(EnumC0288n.ON_RESUME);
                this.f4237j = false;
            } else {
                Handler handler = this.f4239l;
                F1.j.b(handler);
                handler.removeCallbacks(this.f4241n);
            }
        }
    }
}
