package p052t0;

import E1.a;
import F1.k;
import V.n;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class X extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z f6778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f6779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0532d f6780l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f6781m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f6782n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f6783o;
    public final /* synthetic */ boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f6784q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Z z2, n nVar, C0532d c0532d, long j2, r rVar, boolean z3, boolean z4, float f2, int i2) {
        super(0);
        this.f6777i = i2;
        this.f6778j = z2;
        this.f6779k = nVar;
        this.f6780l = c0532d;
        this.f6781m = j2;
        this.f6782n = rVar;
        this.f6783o = z3;
        this.p = z4;
        this.f6784q = f2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f6777i) {
            case 0:
                n nVarE = AbstractC0534f.e(this.f6779k, this.f6780l.c());
                boolean z2 = this.p;
                Z z3 = this.f6778j;
                C0532d c0532d = this.f6780l;
                long j2 = this.f6781m;
                r rVar = this.f6782n;
                boolean z4 = this.f6783o;
                if (nVarE == null) {
                    z3.V0(c0532d, j2, rVar, z4, z2);
                } else {
                    z3.getClass();
                    float f2 = this.f6784q;
                    rVar.b(nVarE, f2, z2, new X(z3, nVarE, c0532d, j2, rVar, z4, z2, f2, 0));
                }
                break;
            default:
                this.f6778j.h1(AbstractC0534f.e(this.f6779k, this.f6780l.c()), this.f6780l, this.f6781m, this.f6782n, this.f6783o, this.p, this.f6784q);
                break;
        }
        return m.a;
    }
}
