package p055u0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p067y0.d;

/* JADX INFO: loaded from: classes.dex */
public final class P implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f7174h;

    public P(d dVar) {
        this.f7174h = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        d dVar = this.f7174h;
        synchronized (dVar) {
            dVar.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        d dVar = this.f7174h;
        synchronized (dVar) {
            dVar.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        d dVar = this.f7174h;
        synchronized (dVar) {
            dVar.a.a();
        }
    }
}
