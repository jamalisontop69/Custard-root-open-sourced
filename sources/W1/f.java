package W1;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f implements NsdManager.DiscoveryListener {
    public final /* synthetic */ g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3211b;

    public f(g gVar, boolean z2) {
        this.a = gVar;
        this.f3211b = z2;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
        F1.j.e(str, "t");
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        F1.j.e(str, "t");
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        F1.j.e(nsdServiceInfo, "info");
        g gVar = this.a;
        gVar.a.resolveService(nsdServiceInfo, new e(gVar, this.f3211b));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        F1.j.e(nsdServiceInfo, "info");
        g gVar = this.a;
        p053t1.r.g0(gVar.f3212b, new d(nsdServiceInfo, 0));
        g.a(gVar);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i2) {
        F1.j.e(str, "t");
        g gVar = this.a;
        gVar.f3214d--;
        g.a(gVar);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i2) {
        F1.j.e(str, "t");
    }
}
