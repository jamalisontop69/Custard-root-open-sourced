package p045r;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p007c1.C;
import p007c1.InterfaceC0323f;
import p007c1.M;
import p007c1.P;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Runnable, InterfaceC0323f, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WindowInsets f6132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final W f6134j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public P f6137m;

    public D(W w2) {
        this.f6133i = !w2.f6185r ? 1 : 0;
        this.f6134j = w2;
    }

    public final P a(View view, P p) {
        this.f6137m = p;
        W w2 = this.f6134j;
        w2.getClass();
        M m2 = p.a;
        w2.p.f(AbstractC0480c.f(m2.f(8)));
        if (this.f6135k) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f6136l) {
            w2.f6184q.f(AbstractC0480c.f(m2.f(8)));
            W.a(w2, p);
        }
        return w2.f6185r ? P.f4476b : p;
    }

    public final void b(C c2) {
        this.f6135k = false;
        this.f6136l = false;
        P p = this.f6137m;
        if (c2.a.a() != 0 && p != null) {
            W w2 = this.f6134j;
            w2.getClass();
            M m2 = p.a;
            w2.f6184q.f(AbstractC0480c.f(m2.f(8)));
            w2.p.f(AbstractC0480c.f(m2.f(8)));
            W.a(w2, p);
        }
        this.f6137m = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6135k) {
            this.f6135k = false;
            this.f6136l = false;
            P p = this.f6137m;
            if (p != null) {
                W w2 = this.f6134j;
                w2.getClass();
                w2.f6184q.f(AbstractC0480c.f(p.a.f(8)));
                W.a(w2, p);
                this.f6137m = null;
            }
        }
    }
}
