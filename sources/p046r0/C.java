package p046r0;

import J.C0149v;
import L.d;
import S1.b;
import V.n;
import p037n0.l;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.D;
import p052t0.G;
import p052t0.o0;
import p052t0.p0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class C implements W {
    public final /* synthetic */ D a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6250b;

    public C(D d2, Object obj) {
        this.a = d2;
        this.f6250b = obj;
    }

    @Override // p046r0.W
    public final void a() {
        D d2 = this.a;
        d2.e();
        D d3 = (D) d2.f6259q.remove(this.f6250b);
        if (d3 != null) {
            if (d2.f6264v <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose".toString());
            }
            D d4 = d2.f6251h;
            int iIndexOf = d4.q().indexOf(d3);
            int size = d4.q().size();
            int i2 = d2.f6264v;
            if (iIndexOf < size - i2) {
                throw new IllegalStateException("Item is not in pre-composed item range".toString());
            }
            d2.f6263u++;
            d2.f6264v = i2 - 1;
            int size2 = (d4.q().size() - d2.f6264v) - d2.f6263u;
            d4.f6661s = true;
            d4.I(iIndexOf, size2, 1);
            d4.f6661s = false;
            d2.d(size2);
        }
    }

    @Override // p046r0.W
    public final int b() {
        D d2 = (D) this.a.f6259q.get(this.f6250b);
        if (d2 != null) {
            return d2.o().size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [n0.l] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [V.n] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // p046r0.W
    public final void c(l lVar) {
        C0149v c0149v;
        n nVar;
        o0 o0Var;
        D d2 = (D) this.a.f6259q.get(this.f6250b);
        if (d2 == null || (c0149v = d2.D) == null || (nVar = (n) c0149v.f2000f) == null) {
            return;
        }
        n nVar2 = nVar.f3044h;
        if (!nVar2.f3055t) {
            b.Y("visitSubtreeIf called on an unattached node");
            throw null;
        }
        d dVar = new d(new n[16]);
        n nVar3 = nVar2.f3049m;
        if (nVar3 == null) {
            AbstractC0534f.b(dVar, nVar2);
        } else {
            dVar.b(nVar3);
        }
        while (dVar.l()) {
            n nVar4 = (n) dVar.n(dVar.f2163j - 1);
            if ((nVar4.f3047k & 262144) != 0) {
                n nVar5 = nVar4;
                while (true) {
                    if (nVar5 != null) {
                        if ((nVar5.f3046j & 262144) != 0) {
                            ?? dVar2 = 0;
                            ?? F2 = nVar5;
                            while (F2 != 0) {
                                if (F2 instanceof p0) {
                                    p0 p0Var = (p0) F2;
                                    boolean zEquals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(p0Var.O());
                                    o0 o0Var2 = o0.f6860i;
                                    if (zEquals) {
                                        lVar.k(p0Var);
                                        o0Var = o0Var2;
                                    } else {
                                        o0Var = o0.f6859h;
                                    }
                                    if (o0Var != o0.f6861j) {
                                        if (o0Var == o0Var2) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((F2.f3046j & 262144) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar6 = ((AbstractC0541m) F2).f6854v;
                                    int i2 = 0;
                                    F2 = F2;
                                    dVar2 = dVar2;
                                    while (nVar6 != null) {
                                        if ((nVar6.f3046j & 262144) != 0) {
                                            i2++;
                                            dVar2 = dVar2;
                                            if (i2 == 1) {
                                                F2 = nVar6;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new n[16]);
                                                }
                                                if (F2 != 0) {
                                                    dVar2.b(F2);
                                                    F2 = 0;
                                                }
                                                dVar2.b(nVar6);
                                            }
                                        }
                                        nVar6 = nVar6.f3049m;
                                        F2 = F2;
                                        dVar2 = dVar2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                F2 = AbstractC0534f.f(dVar2);
                            }
                        }
                        nVar5 = nVar5.f3049m;
                    }
                }
            }
            AbstractC0534f.b(dVar, nVar4);
        }
    }

    @Override // p046r0.W
    public final void d(long j2, int i2) {
        D d2 = this.a;
        D d3 = (D) d2.f6259q.get(this.f6250b);
        if (d3 == null || !d3.E()) {
            return;
        }
        int size = d3.o().size();
        if (i2 < 0 || i2 >= size) {
            throw new IndexOutOfBoundsException("Index (" + i2 + ") is out of bound of [0, " + size + ')');
        }
        if (!(!d3.F())) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed".toString());
        }
        D d4 = d2.f6251h;
        d4.f6661s = true;
        ((C0618u) G.a(d3)).u((D) d3.o().get(i2), j2);
        d4.f6661s = false;
    }
}
