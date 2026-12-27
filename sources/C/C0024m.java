package C;

/* JADX INFO: renamed from: C.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0024m implements S0.B {
    public final V.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0025n f405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f406c = 0;

    public C0024m(V.c cVar, InterfaceC0025n interfaceC0025n) {
        this.a = cVar;
        this.f405b = interfaceC0025n;
    }

    @Override // S0.B
    public final long a(O0.i iVar, long j2, O0.k kVar, long j3) {
        long jA = this.f405b.a();
        if (!S1.b.H(jA)) {
            jA = this.f406c;
        }
        this.f406c = jA;
        return O0.h.c(O0.h.c(H1.a.b(iVar.a, iVar.f2385b), H1.a.N(jA)), this.a.a(j3, 0L, kVar));
    }
}
