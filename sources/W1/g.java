package W1;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final NsdManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f3212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f3213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3214d;

    public g(Context context) {
        F1.j.e(context, "context");
        Object systemService = context.getSystemService("servicediscovery");
        F1.j.c(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
        this.a = (NsdManager) systemService;
        this.f3212b = new CopyOnWriteArrayList();
        this.f3213c = new CopyOnWriteArrayList();
        Object systemService2 = context.getSystemService("wifi");
        F1.j.c(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager.MulticastLock multicastLockCreateMulticastLock = ((WifiManager) systemService2).createMulticastLock("tiramisu-mdns");
        multicastLockCreateMulticastLock.setReferenceCounted(false);
        multicastLockCreateMulticastLock.acquire();
    }

    public static final void a(g gVar) {
        Iterator it = gVar.f3213c.iterator();
        while (it.hasNext()) {
            ((E1.c) it.next()).k(new c(p053t1.l.w0(gVar.f3212b), gVar.f3214d == 0));
        }
    }

    public final void b(String str) {
        try {
            this.a.discoverServices(str, 1, new f(this, str.equals("_adb-tls-pairing._tcp.")));
            this.f3214d++;
        } catch (Throwable unused) {
        }
    }
}
