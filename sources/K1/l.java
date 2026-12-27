package K1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f2151h;

    public l(L1.c cVar) {
        this.f2151h = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2151h.iterator();
    }
}
