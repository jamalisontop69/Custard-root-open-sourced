package I0;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Runnable f1665i;

    public /* synthetic */ E(Runnable runnable, int i2) {
        this.f1664h = i2;
        this.f1665i = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        switch (this.f1664h) {
            case 0:
                this.f1665i.run();
                break;
            default:
                this.f1665i.run();
                break;
        }
    }
}
