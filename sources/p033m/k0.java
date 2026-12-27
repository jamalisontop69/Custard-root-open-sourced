package p033m;

import A0.g;
import A0.i;
import A0.p;
import A0.s;
import A0.t;
import J1.d;
import V.n;
import p052t0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends n implements m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public n0 f5502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5503v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5504w;

    @Override // p052t0.m0
    public final void o(i iVar) {
        d[] dVarArr = s.a;
        t tVar = p.f165l;
        d[] dVarArr2 = s.a;
        d dVar = dVarArr2[6];
        tVar.a(iVar, Boolean.TRUE);
        g gVar = new g(new j0(this, 0), new j0(this, 1), this.f5503v);
        if (this.f5504w) {
            t tVar2 = p.p;
            d dVar2 = dVarArr2[11];
            tVar2.a(iVar, gVar);
        } else {
            t tVar3 = p.f168o;
            d dVar3 = dVarArr2[10];
            tVar3.a(iVar, gVar);
        }
    }
}
