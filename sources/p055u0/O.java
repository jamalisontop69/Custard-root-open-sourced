package p055u0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p067y0.a;
import p067y0.c;

/* JADX INFO: loaded from: classes.dex */
public final class O implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Configuration f7153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f7154i;

    public O(Configuration configuration, c cVar) {
        this.f7153h = configuration;
        this.f7154i = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f7153h;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f7154i.a.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.f7851b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f7154i.a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        this.f7154i.a.clear();
    }
}
