package p002b;

import F.t;
import F1.j;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4315h = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f4316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f4318k;

    public i(MainActivity mainActivity) {
        this.f4318k = mainActivity;
    }

    public final void a(View view) {
        if (this.f4317j) {
            return;
        }
        this.f4317j = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j.e(runnable, "runnable");
        this.f4316i = runnable;
        View decorView = this.f4318k.getWindow().getDecorView();
        j.d(decorView, "window.decorView");
        if (!this.f4317j) {
            decorView.postOnAnimation(new t(this, 5));
        } else if (j.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f4316i;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f4315h) {
                this.f4317j = false;
                this.f4318k.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f4316i = null;
        r rVar = (r) this.f4318k.f4333n.getValue();
        synchronized (rVar.a) {
            z2 = rVar.f4344b;
        }
        if (z2) {
            this.f4317j = false;
            this.f4318k.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4318k.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
