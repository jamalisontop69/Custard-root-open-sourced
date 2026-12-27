package K1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {
    public final g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.c f2134c;

    public d(f fVar, boolean z2, E1.c cVar) {
        this.a = fVar;
        this.f2133b = z2;
        this.f2134c = cVar;
    }

    @Override // K1.g
    public final Iterator iterator() {
        return new c(this);
    }
}
