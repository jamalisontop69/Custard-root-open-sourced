package p046r0;

import B.h;
import C.P;
import O0.a;
import java.util.ArrayList;
import java.util.List;
import p031l0.c;
import p052t0.B;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class T extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f6283b = new T("Undefined intrinsics block and it is required");

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        boolean zIsEmpty = list.isEmpty();
        u uVar = u.f6912h;
        if (zIsEmpty) {
            return j2.x(a.j(j3), a.i(j3), uVar, Q.f6280k);
        }
        if (list.size() == 1) {
            P pE = ((G) list.get(0)).e(j3);
            return j2.x(c.n(j3, pE.f6274h), c.m(j3, pE.f6275i), uVar, new h(pE, 10));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((G) list.get(i2)).e(j3));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            P p = (P) arrayList.get(i3);
            iMax = Math.max(p.f6274h, iMax);
            iMax2 = Math.max(p.f6275i, iMax2);
        }
        return j2.x(c.n(j3, iMax), c.m(j3, iMax2), uVar, new P(12, arrayList));
    }
}
