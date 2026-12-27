package p049s0;

import A.y;
import L.d;
import S1.b;
import V.n;
import java.util.HashSet;
import p045r.E;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.C0531c;
import p052t0.D;
import p052t0.f0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final f0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f6491b = new d(new C0531c[16]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f6492c = new d(new g[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f6493d = new d(new D[16]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f6494e = new d(new g[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6495f;

    public c(f0 f0Var) {
        this.a = f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [V.n] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(n nVar, g gVar, HashSet hashSet) {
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
            if ((nVar4.f3047k & 32) != 0) {
                n nVar5 = nVar4;
                while (true) {
                    if (nVar5 != null) {
                        if ((nVar5.f3046j & 32) != 0) {
                            ?? dVar2 = 0;
                            ?? F2 = nVar5;
                            while (F2 != 0) {
                                if (F2 instanceof d) {
                                    d dVar3 = (d) F2;
                                    if (dVar3 instanceof C0531c) {
                                        C0531c c0531c = (C0531c) dVar3;
                                        if ((c0531c.f6813u instanceof E) && c0531c.f6815w.contains(gVar)) {
                                            hashSet.add(dVar3);
                                        }
                                    }
                                    if (!(!dVar3.r().s(gVar))) {
                                        break;
                                    }
                                } else if ((F2.f3046j & 32) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar6 = ((AbstractC0541m) F2).f6854v;
                                    int i2 = 0;
                                    F2 = F2;
                                    dVar2 = dVar2;
                                    while (nVar6 != null) {
                                        if ((nVar6.f3046j & 32) != 0) {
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

    public final void a() {
        if (this.f6495f) {
            return;
        }
        this.f6495f = true;
        y yVar = new y(this, 25);
        d dVar = ((C0618u) this.a).f7407x0;
        if (dVar.h(yVar)) {
            return;
        }
        dVar.b(yVar);
    }
}
