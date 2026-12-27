package J;

/* JADX INFO: renamed from: J.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0148u0 {
    public final AbstractC0146t0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q0 f1992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1995f = true;

    public C0148u0(AbstractC0146t0 abstractC0146t0, Object obj, boolean z2, Q0 q0, boolean z3) {
        this.a = abstractC0146t0;
        this.f1991b = z2;
        this.f1992c = q0;
        this.f1993d = z3;
        this.f1994e = obj;
    }

    public final Object a() {
        if (this.f1991b) {
            return null;
        }
        Object obj = this.f1994e;
        if (obj != null) {
            return obj;
        }
        C0114d.x("Unexpected form of a provided value");
        throw null;
    }
}
