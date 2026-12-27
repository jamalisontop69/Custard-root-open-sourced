package C;

/* JADX INFO: renamed from: C.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0017f extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0025n f381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f383k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0017f(InterfaceC0025n interfaceC0025n, boolean z2, boolean z3) {
        super(1);
        this.f381i = interfaceC0025n;
        this.f382j = z2;
        this.f383k = z3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        A0.i iVar = (A0.i) obj;
        long jA = this.f381i.a();
        iVar.c(F.f278c, new E(this.f382j ? p066y.G.f7520i : p066y.G.f7521j, jA, this.f383k ? 1 : 3, S1.b.H(jA)));
        return p050s1.m.a;
    }
}
