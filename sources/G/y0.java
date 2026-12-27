package G;

import J.C0114d;
import J.C0148u0;
import androidx.compose.foundation.BorderModifierNodeElement;
import p006c0.C0316s;
import p033m.C0416t;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    public static final J.B a = new J.B(C0097x.f1317s, J.Z.f1892m);

    public static final void a(V.o oVar, p006c0.N n2, long j2, float f2, C0416t c0416t, R.a aVar, J.r rVar, int i2, int i3) {
        V.o oVar2 = (i3 & 1) != 0 ? V.l.f3043b : oVar;
        long jA = AbstractC0098y.a(j2, rVar);
        float f3 = (i3 & 16) != 0 ? 0 : f2;
        float f4 = 0;
        C0416t c0416t2 = (i3 & 64) != 0 ? null : c0416t;
        J.B b2 = a;
        float f5 = ((O0.e) rVar.l(b2)).f2383h + f3;
        C0114d.b(new C0148u0[]{A.a.a(new C0316s(jA)), b2.a(new O0.e(f5))}, R.f.b(-70914509, new w0(oVar2, n2, j2, f5, c0416t2, f4, aVar), rVar), rVar, 56);
    }

    public static final void b(E1.a aVar, V.o oVar, boolean z2, p006c0.N n2, long j2, long j3, float f2, C0416t c0416t, p044q.j jVar, R.a aVar2, J.r rVar, int i2, int i3) {
        V.o oVar2 = (i3 & 2) != 0 ? V.l.f3043b : oVar;
        boolean z3 = (i3 & 4) != 0 ? true : z2;
        long jA = (i3 & 32) != 0 ? AbstractC0098y.a(j2, rVar) : j3;
        float f3 = 0;
        float f4 = (i3 & 128) != 0 ? 0 : f2;
        C0416t c0416t2 = (i3 & 256) != 0 ? null : c0416t;
        p044q.j jVar2 = (i3 & 512) != 0 ? null : jVar;
        J.B b2 = a;
        float f5 = f3 + ((O0.e) rVar.l(b2)).f2383h;
        C0114d.b(new C0148u0[]{A.a.a(new C0316s(jA)), b2.a(new O0.e(f5))}, R.f.b(1279702876, new x0(oVar2, n2, j2, f5, c0416t2, jVar2, z3, aVar, f4, aVar2), rVar), rVar, 56);
    }

    public static final V.o c(V.o oVar, p006c0.N n2, long j2, C0416t c0416t, float f2) {
        V.o borderModifierNodeElement = V.l.f3043b;
        V.o oVarG = oVar.g(f2 > 0.0f ? androidx.compose.ui.graphics.a.b(borderModifierNodeElement, 0.0f, f2, n2, false, 124895) : borderModifierNodeElement);
        if (c0416t != null) {
            borderModifierNodeElement = new BorderModifierNodeElement(c0416t.a, c0416t.f5559b, n2);
        }
        return S1.a.r(androidx.compose.foundation.a.a(oVarG.g(borderModifierNodeElement), j2, n2), n2);
    }

    public static final long d(long j2, float f2, J.r rVar) {
        C0096w c0096w = (C0096w) rVar.l(AbstractC0098y.a);
        boolean zBooleanValue = ((Boolean) rVar.l(AbstractC0098y.f1330b)).booleanValue();
        if (!C0316s.c(j2, c0096w.p) || !zBooleanValue) {
            return j2;
        }
        boolean zA = O0.e.a(f2, 0);
        long j3 = c0096w.p;
        return zA ? j3 : p006c0.I.l(C0316s.b(((((float) Math.log(f2 + 1)) * 4.5f) + 2.0f) / 100.0f, c0096w.f1295t), j3);
    }
}
