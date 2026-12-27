package p055u0;

import J.C0139p0;
import M1.AbstractC0186u;
import S1.b;
import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import p050s1.j;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC0186u {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final j f7195t = b.K(N.p);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final W f7196u = new W();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Choreographer f7197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f7198k;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7203q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0139p0 f7205s;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f7199l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p053t1.j f7200m = new p053t1.j();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f7201n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f7202o = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final X f7204r = new X(this);

    public Y(Choreographer choreographer, Handler handler) {
        this.f7197j = choreographer;
        this.f7198k = handler;
        this.f7205s = new C0139p0(choreographer, this);
    }

    public static final void k(Y y2) {
        Runnable runnable;
        boolean z2;
        do {
            synchronized (y2.f7199l) {
                p053t1.j jVar = y2.f7200m;
                runnable = (Runnable) (jVar.isEmpty() ? null : jVar.k());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (y2.f7199l) {
                    p053t1.j jVar2 = y2.f7200m;
                    runnable = (Runnable) (jVar2.isEmpty() ? null : jVar2.k());
                }
            }
            synchronized (y2.f7199l) {
                if (y2.f7200m.isEmpty()) {
                    z2 = false;
                    y2.p = false;
                } else {
                    z2 = true;
                }
            }
        } while (z2);
    }

    @Override // M1.AbstractC0186u
    public final void d(i iVar, Runnable runnable) {
        synchronized (this.f7199l) {
            this.f7200m.c(runnable);
            if (!this.p) {
                this.p = true;
                this.f7198k.post(this.f7204r);
                if (!this.f7203q) {
                    this.f7203q = true;
                    this.f7197j.postFrameCallback(this.f7204r);
                }
            }
        }
    }
}
