package p054u;

import J.E0;
import L.d;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: u.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0556b implements W, E0, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static long f6983n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f6984h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6986j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6989m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f6985i = new d(new U[16]);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Choreographer f6987k = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public RunnableC0556b(View view) {
        float refreshRate;
        this.f6984h = view;
        if (f6983n == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f6983n = (long) (1000000000 / refreshRate);
        }
    }

    @Override // p054u.W
    public final void a(U u2) {
        this.f6985i.b(u2);
        if (this.f6986j) {
            return;
        }
        this.f6986j = true;
        this.f6984h.post(this);
    }

    @Override // J.E0
    public final void b() {
        this.f6988l = false;
        this.f6984h.removeCallbacks(this);
        this.f6987k.removeFrameCallback(this);
    }

    @Override // J.E0
    public final void c() {
        this.f6988l = true;
    }

    @Override // J.E0
    public final void d() {
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        if (this.f6988l) {
            this.f6989m = j2;
            this.f6984h.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f6985i;
        if (dVar.k() || !this.f6986j || !this.f6988l || this.f6984h.getWindowVisibility() != 0) {
            this.f6986j = false;
            return;
        }
        C0555a c0555a = new C0555a(this.f6989m + f6983n);
        boolean z2 = false;
        while (dVar.l() && !z2) {
            if (c0555a.a() <= 0 || ((U) dVar.f2161h[0]).b(c0555a)) {
                z2 = true;
            } else {
                dVar.n(0);
            }
        }
        if (z2) {
            this.f6987k.postFrameCallback(this);
        } else {
            this.f6986j = false;
        }
    }
}
