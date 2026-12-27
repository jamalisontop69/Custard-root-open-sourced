package K1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.c f2139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2140c;

    public /* synthetic */ f(int i2, E1.c cVar, Object obj) {
        this.a = i2;
        this.f2140c = obj;
        this.f2139b = cVar;
    }

    @Override // K1.g
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new e(this);
            default:
                return new n(this);
        }
    }
}
