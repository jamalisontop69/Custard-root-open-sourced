package J;

/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC0146t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1734b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1735c;

    public B(E1.a aVar, Q0 q0) {
        super(aVar);
        this.f1735c = q0;
    }

    @Override // J.AbstractC0146t0
    public final C0148u0 a(Object obj) {
        switch (this.f1734b) {
            case 0:
                return new C0148u0(this, obj, obj == null, null, true);
            default:
                return new C0148u0(this, obj, obj == null, (Q0) this.f1735c, true);
        }
    }

    @Override // J.AbstractC0146t0
    public Z0 b() {
        switch (this.f1734b) {
            case 0:
                return (C) this.f1735c;
            default:
                return super.b();
        }
    }

    public B() {
        super(C0108a.f1895k);
        this.f1735c = new C();
    }
}
