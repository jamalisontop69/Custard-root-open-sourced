package p027k;

import C.f0;
import C0.C0037a;
import E1.c;
import E1.e;
import E1.f;
import E1.g;
import F1.j;
import F1.k;
import J.C0132m;
import J.C0135n0;
import J.Z;
import J.r;
import R.a;
import T.q;
import V.l;
import V.o;
import p030l.k0;
import p050s1.m;

/* JADX INFO: renamed from: k.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0361g extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k0 f5050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f5052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0370p f5053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q f5054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f5055n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0361g(k0 k0Var, Object obj, c cVar, C0370p c0370p, q qVar, a aVar) {
        super(2);
        this.f5050i = k0Var;
        this.f5051j = obj;
        this.f5052k = cVar;
        this.f5053l = c0370p;
        this.f5054m = qVar;
        this.f5055n = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            Object objK = rVar.K();
            Z z2 = C0132m.a;
            c cVar = this.f5052k;
            C0370p c0370p = this.f5053l;
            if (objK == z2) {
                objK = (w) cVar.k(c0370p);
                rVar.e0(objK);
            }
            w wVar = (w) objK;
            k0 k0Var = this.f5050i;
            Object objC = k0Var.f().c();
            Object obj3 = this.f5051j;
            boolean zH = rVar.h(j.a(objC, obj3));
            Object objK2 = rVar.K();
            if (zH || objK2 == z2) {
                objK2 = j.a(k0Var.f().c(), obj3) ? I.f5016b : ((w) cVar.k(c0370p)).f5085b;
                rVar.e0(objK2);
            }
            I i2 = (I) objK2;
            Object objK3 = rVar.K();
            C0135n0 c0135n0 = k0Var.f5261d;
            if (objK3 == z2) {
                objK3 = new C0367m(j.a(obj3, c0135n0.getValue()));
                rVar.e0(objK3);
            }
            C0367m c0367m = (C0367m) objK3;
            H h2 = wVar.a;
            l lVar = l.f3043b;
            boolean zI = rVar.i(wVar);
            Object objK4 = rVar.K();
            if (zI || objK4 == z2) {
                objK4 = new f0(wVar, 1);
                rVar.e0(objK4);
            }
            o oVarB = androidx.compose.ui.layout.a.b(lVar, (f) objK4);
            c0367m.f5068b.setValue(Boolean.valueOf(j.a(obj3, c0135n0.getValue())));
            o oVarG = oVarB.g(c0367m);
            boolean zI2 = rVar.i(obj3);
            Object objK5 = rVar.K();
            if (zI2 || objK5 == z2) {
                objK5 = new C0359e(obj3, 0);
                rVar.e0(objK5);
            }
            c cVar2 = (c) objK5;
            boolean zG = rVar.g(i2);
            Object objK6 = rVar.K();
            if (zG || objK6 == z2) {
                objK6 = new C0037a(i2, 7);
                rVar.e0(objK6);
            }
            androidx.compose.animation.a.a(this.f5050i, cVar2, oVarG, h2, i2, (e) objK6, R.f.b(-616195562, new C0360f(this.f5054m, obj3, c0370p, (a) this.f5055n, 0), rVar), rVar, 12582912);
        }
        return m.a;
    }
}
