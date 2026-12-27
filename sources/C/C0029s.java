package C;

/* JADX INFO: renamed from: C.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0029s implements InterfaceC0022k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0029s f416b = new C0029s(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0029s f417c = new C0029s(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f418d = new r(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f419e = new r(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f420f = new r(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f421g = new r(3);
    public final /* synthetic */ int a;

    public /* synthetic */ C0029s(int i2) {
        this.a = i2;
    }

    @Override // C.InterfaceC0022k
    public long a(C0026o c0026o, int i2) {
        switch (this.a) {
            case 0:
                String str = ((C0.H) c0026o.f410e).a.a.a;
                return H1.a.c(p066y.O.o(str, i2), p066y.O.n(str, i2));
            default:
                return ((C0.H) c0026o.f410e).k(i2);
        }
    }
}
