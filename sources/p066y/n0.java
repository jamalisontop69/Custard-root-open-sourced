package p066y;

import E1.c;
import E1.f;
import F1.k;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.Z;
import J.r;
import V.l;
import V.o;
import androidx.compose.foundation.gestures.a;
import p039o.C0461q;
import p039o.InterfaceC0456n0;
import p039o.N;
import p044q.j;
import p053t1.C0554a;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p0 f7725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f7726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f7727k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p0 p0Var, boolean z2, j jVar) {
        super(3);
        this.f7725i = p0Var;
        this.f7726j = z2;
        this.f7727k = jVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(805428266);
        boolean z2 = rVar.l(AbstractC0596i0.f7270l) == O0.k.f2389i;
        p0 p0Var = this.f7725i;
        boolean z3 = ((N) p0Var.f7758e.getValue()) == N.f5872h || !z2;
        boolean zG = rVar.g(p0Var);
        Object objK = rVar.K();
        Z z4 = C0132m.a;
        if (zG || objK == z4) {
            objK = new C0554a(p0Var, 11);
            rVar.e0(objK);
        }
        InterfaceC0119f0 interfaceC0119f0P = C0114d.P((c) objK, rVar);
        Object objK2 = rVar.K();
        if (objK2 == z4) {
            C0461q c0461q = new C0461q(new H.j(interfaceC0119f0P, 3));
            rVar.e0(c0461q);
            objK2 = c0461q;
        }
        InterfaceC0456n0 interfaceC0456n0 = (InterfaceC0456n0) objK2;
        boolean zG2 = rVar.g(interfaceC0456n0) | rVar.g(p0Var);
        Object objK3 = rVar.K();
        if (zG2 || objK3 == z4) {
            objK3 = new m0(interfaceC0456n0, p0Var);
            rVar.e0(objK3);
        }
        o oVarB = a.b(l.f3043b, (m0) objK3, (N) p0Var.f7758e.getValue(), null, this.f7726j && p0Var.f7755b.g() != 0.0f, z3, null, this.f7727k, null);
        rVar.r(false);
        return oVarB;
    }
}
