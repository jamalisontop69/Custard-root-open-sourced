package O;

import java.util.Iterator;
import java.util.Map;
import p019h0.F;
import p019h0.H;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2362h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Iterator f2363i;

    public g(R.c cVar) {
        o[] oVarArr = new o[8];
        for (int i2 = 0; i2 < 8; i2++) {
            oVarArr[i2] = new q(this);
        }
        this.f2363i = new e(cVar, oVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2362h) {
            case 0:
                return ((e) this.f2363i).f2355j;
            default:
                return this.f2363i.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2362h) {
            case 0:
                return (Map.Entry) ((e) this.f2363i).next();
            default:
                return (H) this.f2363i.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2362h) {
            case 0:
                ((e) this.f2363i).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(F f2) {
        this.f2363i = f2.f4682q.iterator();
    }
}
