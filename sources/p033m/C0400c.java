package p033m;

import E1.e;
import J.C0149v;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import V.n;
import android.view.ViewGroup;
import android.view.ViewParent;
import p039o.C0429a;
import p039o.V;
import p044q.j;
import p044q.l;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.D;
import p052t0.n0;
import p052t0.p0;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0400c extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f5455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0419w f5457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f5458o;
    public final /* synthetic */ j p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0400c(C0419w c0419w, long j2, j jVar, d dVar) {
        super(2, dVar);
        this.f5457n = c0419w;
        this.f5458o = j2;
        this.p = jVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0400c) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0400c(this.f5457n, this.f5458o, this.p, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [V.n] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [V.n] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // p068y1.a
    public final Object o(Object obj) {
        boolean z2;
        boolean z3;
        C0149v c0149v;
        boolean z4;
        l lVar;
        a aVar = a.f7495h;
        int i2 = this.f5456m;
        C0419w c0419w = this.f5457n;
        if (i2 != 0) {
            if (i2 == 1) {
                h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = this.f5455l;
                h.R(obj);
            }
            c0419w.f5573G = lVar;
            return m.a;
        }
        h.R(obj);
        C0429a c0429a = V.f5926v;
        n nVar = c0419w.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(c0419w);
        boolean z5 = false;
        loop0: while (dT != null) {
            if ((((n) dT.D.f2000f).f3047k & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 262144) != 0) {
                        ?? F2 = nVar2;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof p0) {
                                p0 p0Var = (p0) F2;
                                if (c0429a.equals(p0Var.O())) {
                                    z5 = z5 || ((V) p0Var).f5927u;
                                    z4 = !z5;
                                } else {
                                    z4 = true;
                                }
                                if (!z4) {
                                    break loop0;
                                }
                            } else if ((F2.f3046j & 262144) != 0 && (F2 instanceof AbstractC0541m)) {
                                n nVar3 = ((AbstractC0541m) F2).f6854v;
                                int i3 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f3046j & 262144) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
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
                                if (i3 == 1) {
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
        if (z5) {
            z2 = true;
        } else {
            int i4 = AbstractC0420x.f5584b;
            ViewParent parent = AbstractC0534f.v(c0419w).getParent();
            while (true) {
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z3 = false;
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z3 = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
            if (z3) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            long j2 = AbstractC0420x.a;
            this.f5456m = 1;
            if (A.e(j2, this) == aVar) {
                return aVar;
            }
        }
        l lVar2 = new l(this.f5458o);
        this.f5455l = lVar2;
        this.f5456m = 2;
        if (this.p.a(lVar2, this) == aVar) {
            return aVar;
        }
        lVar = lVar2;
        c0419w.f5573G = lVar;
        return m.a;
    }
}
