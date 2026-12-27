package p055u0;

import android.view.Choreographer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class X implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Y f7192h;

    public X(Y y2) {
        this.f7192h = y2;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.f7192h.f7198k.removeCallbacks(this);
        Y.k(this.f7192h);
        Y y2 = this.f7192h;
        synchronized (y2.f7199l) {
            if (y2.f7203q) {
                y2.f7203q = false;
                List list = y2.f7201n;
                y2.f7201n = y2.f7202o;
                y2.f7202o = list;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Choreographer.FrameCallback) list.get(i2)).doFrame(j2);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Y.k(this.f7192h);
        Y y2 = this.f7192h;
        synchronized (y2.f7199l) {
            if (y2.f7201n.isEmpty()) {
                y2.f7197j.removeFrameCallback(this);
                y2.f7203q = false;
            }
        }
    }
}
