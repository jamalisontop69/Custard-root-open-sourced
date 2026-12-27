package p049s0;

import J.C0149v;
import S0.h;
import S1.b;
import V.n;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.D;
import p052t0.InterfaceC0540l;
import p052t0.n0;

/* JADX INFO: loaded from: classes.dex */
public interface d extends f, InterfaceC0540l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [V.n] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [s0.d, t0.l] */
    @Override // p049s0.f
    default Object a(g gVar) {
        C0149v c0149v;
        n nVar = ((n) this).f3044h;
        boolean z2 = nVar.f3055t;
        if (!z2) {
            b.X("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z2) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(this);
        while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 32) != 0) {
                        ?? F2 = nVar2;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof d) {
                                d dVar2 = (d) F2;
                                if (dVar2.r().s(gVar)) {
                                    return dVar2.r().x(gVar);
                                }
                            } else if ((F2.f3046j & 32) != 0 && (F2 instanceof AbstractC0541m)) {
                                n nVar3 = ((AbstractC0541m) F2).f6854v;
                                int i2 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f3046j & 32) != 0) {
                                        i2++;
                                        dVar = dVar;
                                        if (i2 == 1) {
                                            F2 = nVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new L.d(new n[16]);
                                            }
                                            if (F2 != 0) {
                                                dVar.b(F2);
                                                F2 = 0;
                                            }
                                            dVar.b(nVar3);
                                        }
                                    }
                                    nVar3 = nVar3.f3049m;
                                    F2 = F2;
                                    dVar = dVar;
                                }
                                if (i2 == 1) {
                                }
                            }
                            F2 = AbstractC0534f.f(dVar);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
        }
        return gVar.a.b();
    }

    default h r() {
        return b.f6490e;
    }
}
