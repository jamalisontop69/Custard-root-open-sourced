package C;

/* JADX INFO: renamed from: C.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0026o {
    public final /* synthetic */ int a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f410e;

    public /* synthetic */ C0026o() {
    }

    public C0027p a(int i2) {
        return new C0027p(p031l0.c.F((C0.H) this.f410e, i2), i2, 1L);
    }

    public int b() {
        return this.f409d - this.f408c;
    }

    public int c(int i2) {
        return ((K.H) this.f410e).f2058k[this.f408c + i2];
    }

    public Object d(int i2) {
        return ((K.H) this.f410e).f2060m[this.f409d + i2];
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i2 = this.f407b;
                sb.append(i2);
                sb.append('-');
                C0.H h2 = (C0.H) this.f410e;
                sb.append(p031l0.c.F(h2, i2));
                sb.append(',');
                int i3 = this.f408c;
                sb.append(i3);
                sb.append('-');
                sb.append(p031l0.c.F(h2, i3));
                sb.append("), prevOffset=");
                return B.j.i(sb, this.f409d, ')');
            case 1:
                return "";
            default:
                return super.toString();
        }
    }

    public C0026o(K.H h2) {
        this.f410e = h2;
    }

    public C0026o(int i2, int i3, int i4, C0.H h2) {
        this.f407b = i2;
        this.f408c = i3;
        this.f409d = i4;
        this.f410e = h2;
    }
}
