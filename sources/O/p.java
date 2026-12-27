package O;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2376k;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2376k) {
            case 0:
                int i2 = this.f2375j;
                this.f2375j = i2 + 2;
                Object[] objArr = this.f2373h;
                return new a(objArr[i2], objArr[i2 + 1]);
            case 1:
                int i3 = this.f2375j;
                this.f2375j = i3 + 2;
                return this.f2373h[i3];
            default:
                int i4 = this.f2375j;
                this.f2375j = i4 + 2;
                return this.f2373h[i4 + 1];
        }
    }
}
