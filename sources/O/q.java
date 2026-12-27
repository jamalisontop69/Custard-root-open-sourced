package O;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f2377k;

    public q(g gVar) {
        this.f2377k = gVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f2375j;
        this.f2375j = i2 + 2;
        Object[] objArr = this.f2373h;
        return new b(this.f2377k, objArr[i2], objArr[i2 + 1]);
    }
}
