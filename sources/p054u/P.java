package p054u;

import A0.b;
import A0.g;
import A0.h;
import A0.i;
import A0.p;
import A0.r;
import A0.s;
import A0.t;
import E1.a;
import F1.j;
import J1.c;
import J1.d;
import V.n;
import p039o.N;
import p052t0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class P extends n implements m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final N f6957A = new N(this, 0);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public N f6958B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f6959u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public L f6960v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public N f6961w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6963y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public g f6964z;

    public P(c cVar, L l2, N n2, boolean z2, boolean z3) {
        this.f6959u = cVar;
        this.f6960v = l2;
        this.f6961w = n2;
        this.f6962x = z2;
        this.f6963y = z3;
        I0();
    }

    public final void I0() {
        this.f6964z = new g(new M(this, 1), new M(this, 2), this.f6963y);
        this.f6958B = this.f6962x ? new N(this, 1) : null;
    }

    @Override // p052t0.m0
    public final void o(i iVar) {
        int i2 = 0;
        d[] dVarArr = s.a;
        t tVar = p.f165l;
        d[] dVarArr2 = s.a;
        d dVar = dVarArr2[6];
        tVar.a(iVar, Boolean.TRUE);
        iVar.c(p.E, this.f6957A);
        if (this.f6961w == N.f5872h) {
            g gVar = this.f6964z;
            if (gVar == null) {
                j.h("scrollAxisRange");
                throw null;
            }
            t tVar2 = p.p;
            d dVar2 = dVarArr2[11];
            tVar2.a(iVar, gVar);
        } else {
            g gVar2 = this.f6964z;
            if (gVar2 == null) {
                j.h("scrollAxisRange");
                throw null;
            }
            t tVar3 = p.f168o;
            d dVar3 = dVarArr2[10];
            tVar3.a(iVar, gVar2);
        }
        N n2 = this.f6958B;
        if (n2 != null) {
            iVar.c(h.f105f, new A0.a(null, n2));
        }
        iVar.c(h.f100A, new A0.a(null, new r(new M(this, 0), i2)));
        b bVarD = this.f6960v.d();
        t tVar4 = p.f159f;
        d dVar4 = dVarArr2[20];
        tVar4.a(iVar, bVarD);
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
