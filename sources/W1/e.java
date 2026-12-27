package W1;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public final class e implements NsdManager.ResolveListener {
    public final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3210b;

    public e(g gVar, boolean z2) {
        this.a = z2;
        this.f3210b = gVar;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i2) {
        F1.j.e(nsdServiceInfo, "info");
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        String hostAddress;
        F1.j.e(nsdServiceInfo, "info");
        InetAddress host = nsdServiceInfo.getHost();
        if (host == null || (hostAddress = host.getHostAddress()) == null) {
            return;
        }
        h hVar = new h(hostAddress, nsdServiceInfo.getPort(), this.a);
        g gVar = this.f3210b;
        p053t1.r.g0(gVar.f3212b, new d(hVar, 1));
        gVar.f3212b.add(hVar);
        g.a(gVar);
    }
}
