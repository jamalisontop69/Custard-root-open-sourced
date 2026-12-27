package p020h1;

import K0.k;
import K0.l;
import S0.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4838i;

    public g(List list, int i2, Throwable th) {
        h.q(list, "initCallbacks cannot be null");
        this.f4837h = new ArrayList(list);
        this.f4838i = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f4837h;
        int size = arrayList.size();
        int i2 = 0;
        if (this.f4838i != 1) {
            while (i2 < size) {
                ((K0.h) arrayList.get(i2)).f2127b.f23i = k.a;
                i2++;
            }
            return;
        }
        while (i2 < size) {
            K0.h hVar = (K0.h) arrayList.get(i2);
            hVar.a.setValue(Boolean.TRUE);
            hVar.f2127b.f23i = new l(true);
            i2++;
        }
    }
}
