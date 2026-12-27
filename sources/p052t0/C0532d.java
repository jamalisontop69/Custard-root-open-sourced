package p052t0;

import A0.i;
import J.C0149v;
import L.d;
import V.n;
import p006c0.K;
import p049s0.f;
import p049s0.g;

/* JADX INFO: renamed from: t0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0532d implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6817h;

    public /* synthetic */ C0532d(int i2) {
        this.f6817h = i2;
    }

    @Override // p049s0.f
    public Object a(g gVar) {
        return gVar.a.b();
    }

    public void b(D d2, long j2, r rVar, boolean z2, boolean z3) {
        switch (this.f6817h) {
            case 1:
                d2.x(j2, rVar, z2, z3);
                break;
            default:
                C0149v c0149v = d2.D;
                Z z4 = (Z) c0149v.f1998d;
                K k2 = Z.f6787N;
                ((Z) c0149v.f1998d).U0(Z.f6791R, z4.N0(j2, true), rVar, true, z3);
                break;
        }
    }

    public int c() {
        switch (this.f6817h) {
            case 1:
                return 16;
            default:
                return 8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public boolean d(n nVar) {
        switch (this.f6817h) {
            case 1:
                ?? dVar = 0;
                while (true) {
                    int i2 = 0;
                    if (nVar != 0) {
                        if (nVar instanceof k0) {
                            ((k0) nVar).T();
                        } else if ((nVar.f3046j & 16) != 0 && (nVar instanceof AbstractC0541m)) {
                            n nVar2 = ((AbstractC0541m) nVar).f6854v;
                            dVar = dVar;
                            nVar = nVar;
                            while (nVar2 != null) {
                                if ((nVar2.f3046j & 16) != 0) {
                                    i2++;
                                    dVar = dVar;
                                    if (i2 == 1) {
                                        nVar = nVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (nVar != 0) {
                                            dVar.b(nVar);
                                            nVar = 0;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f3049m;
                                dVar = dVar;
                                nVar = nVar;
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVar = AbstractC0534f.f(dVar);
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public boolean e(D d2) {
        switch (this.f6817h) {
            case 1:
                return true;
            default:
                i iVarP = d2.p();
                boolean z2 = false;
                if (iVarP != null && iVarP.f127j) {
                    z2 = true;
                }
                return !z2;
        }
    }
}
