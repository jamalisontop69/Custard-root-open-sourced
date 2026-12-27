package C;

/* JADX INFO: renamed from: C.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0030t extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0026o f422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p050s1.d f426m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0030t(C0026o c0026o, int i2, int i3, T t2, p050s1.d dVar) {
        super(0);
        this.f422i = c0026o;
        this.f423j = i2;
        this.f424k = i3;
        this.f425l = t2;
        this.f426m = dVar;
    }

    @Override // E1.a
    public final Object b() {
        int iIntValue = ((Number) this.f426m.getValue()).intValue();
        T t2 = this.f425l;
        boolean z2 = t2.f310b;
        boolean z3 = t2.f() == 1;
        C0026o c0026o = this.f422i;
        C0.H h2 = (C0.H) c0026o.f410e;
        int i2 = this.f423j;
        long jK = h2.k(i2);
        int i3 = C0.J.f524c;
        int iH = (int) (jK >> 32);
        C0.H h3 = (C0.H) c0026o.f410e;
        int iE = h3.e(iH);
        C0.o oVar = h3.f515b;
        if (iE != iIntValue) {
            int i4 = oVar.f566f;
            iH = iIntValue >= i4 ? h3.h(i4 - 1) : h3.h(iIntValue);
        }
        int iD = (int) (jK & 4294967295L);
        if (h3.e(iD) != iIntValue) {
            int i5 = oVar.f566f;
            iD = iIntValue >= i5 ? h3.d(i5 - 1, false) : h3.d(iIntValue, false);
        }
        int i6 = this.f424k;
        if (iH == i6) {
            return c0026o.a(iD);
        }
        if (iD == i6) {
            return c0026o.a(iH);
        }
        if (!(z2 ^ z3) ? i2 >= iH : i2 > iD) {
            iH = iD;
        }
        return c0026o.a(iH);
    }
}
