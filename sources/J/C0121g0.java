package J;

/* JADX INFO: renamed from: J.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0121g0 implements InterfaceC0116e {
    public final InterfaceC0116e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1910c;

    public C0121g0(InterfaceC0116e interfaceC0116e, int i2) {
        this.a = interfaceC0116e;
        this.f1909b = i2;
    }

    @Override // J.InterfaceC0116e
    public final void a(int i2, Object obj) {
        this.a.a(i2 + (this.f1910c == 0 ? this.f1909b : 0), obj);
    }

    @Override // J.InterfaceC0116e
    public final void b() {
        int i2 = this.f1910c;
        if (!(i2 > 0)) {
            C0114d.w("OffsetApplier up called with no corresponding down");
            throw null;
        }
        this.f1910c = i2 - 1;
        this.a.b();
    }

    @Override // J.InterfaceC0116e
    public final void c(int i2, Object obj) {
        this.a.c(i2 + (this.f1910c == 0 ? this.f1909b : 0), obj);
    }

    @Override // J.InterfaceC0116e
    public final void clear() {
        C0114d.w("Clear is not valid on OffsetApplier");
        throw null;
    }

    @Override // J.InterfaceC0116e
    public final void e(int i2, int i3, int i4) {
        int i5 = this.f1910c == 0 ? this.f1909b : 0;
        this.a.e(i2 + i5, i3 + i5, i4);
    }

    @Override // J.InterfaceC0116e
    public final Object f() {
        return this.a.f();
    }

    @Override // J.InterfaceC0116e
    public final void g(int i2, int i3) {
        this.a.g(i2 + (this.f1910c == 0 ? this.f1909b : 0), i3);
    }

    @Override // J.InterfaceC0116e
    public final void h(Object obj) {
        this.f1910c++;
        this.a.h(obj);
    }
}
