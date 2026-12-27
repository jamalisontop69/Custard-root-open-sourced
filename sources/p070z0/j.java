package p070z0;

import A0.m;
import A0.n;
import E1.c;
import H1.a;
import J.C0114d;
import J.C0135n0;
import J.Z;
import L.d;
import M1.A;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.Comparator;
import java.util.function.Consumer;
import p006c0.I;
import p046r0.V;
import p057v.k;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final C0135n0 a = C0114d.M(Boolean.FALSE, Z.f1892m);

    public final void a(View view, n nVar, i iVar, Consumer<ScrollCaptureTarget> consumer) {
        d dVar = new d(new k[16]);
        k.c(nVar.a(), 0, new i(dVar));
        final c[] cVarArr = {d.f7886k, d.f7887l};
        dVar.p(new Comparator() { // from class: v1.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                for (c cVar : cVarArr) {
                    int iC = p056u1.c.c((Comparable) cVar.k(obj), (Comparable) cVar.k(obj2));
                    if (iC != 0) {
                        return iC;
                    }
                }
                return 0;
            }
        });
        k kVar = (k) (dVar.k() ? null : dVar.f2161h[dVar.f2163j - 1]);
        if (kVar == null) {
            return;
        }
        R1.d dVarA = A.a(iVar);
        m mVar = kVar.a;
        O0.i iVar2 = kVar.f7904c;
        f fVar = new f(mVar, iVar2, dVarA, this);
        p052t0.Z z2 = (p052t0.Z) kVar.f7905d;
        p003b0.d dVarD = V.g(z2).d(z2, true);
        long jB = a.b(iVar2.a, iVar2.f2385b);
        ScrollCaptureTarget scrollCaptureTargetD = D0.j.d(view, new Rect(Math.round(dVarD.a), Math.round(dVarD.f4366b), Math.round(dVarD.f4367c), Math.round(dVarD.f4368d)), new Point((int) (jB >> 32), (int) (jB & 4294967295L)), fVar);
        scrollCaptureTargetD.setScrollBounds(I.y(iVar2));
        consumer.accept(scrollCaptureTargetD);
    }
}
