package G;

/* JADX INFO: renamed from: G.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0080j0 extends F1.k implements E1.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0080j0 f1159i = new C0080j0(3);

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        p046r0.J j2 = (p046r0.J) obj;
        long j3 = ((O0.a) obj3).a;
        int iQ = j2.q(AbstractC0088n0.a);
        int i2 = iQ * 2;
        p046r0.P pE = ((p046r0.G) obj2).e(p031l0.c.K(0, i2, j3));
        int i3 = pE.f6275i - i2;
        return j2.x(pE.f6274h, i3, p053t1.u.f6912h, new C0078i0(iQ, 0, pE));
    }
}
