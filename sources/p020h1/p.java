package p020h1;

/* JADX INFO: loaded from: classes.dex */
public final class p implements o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4856i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4857j = -1;

    public p(int i2) {
        this.f4855h = i2;
    }

    @Override // p020h1.o
    public final Object b() {
        return this;
    }

    @Override // p020h1.o
    public final boolean d(CharSequence charSequence, int i2, int i3, u uVar) {
        int i4 = this.f4855h;
        if (i2 > i4 || i4 >= i3) {
            return i3 <= i4;
        }
        this.f4856i = i2;
        this.f4857j = i3;
        return false;
    }
}
