package p058v0;

import F1.j;
import S1.b;
import java.util.ArrayList;
import p003b0.c;
import p053t1.l;
import p053t1.m;
import p053t1.t;
import p062w1.g;
import p062w1.h;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [t1.t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean a(ArrayList arrayList) {
        ?? arrayList2;
        long j2;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = t.f6911h;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iZ = m.Z(arrayList);
            int i2 = 0;
            while (i2 < iZ) {
                i2++;
                Object obj2 = arrayList.get(i2);
                A0.m mVar = (A0.m) obj2;
                A0.m mVar2 = (A0.m) obj;
                arrayList2.add(new c(b.v(Math.abs(c.d(mVar2.e().b()) - c.d(mVar.e().b())), Math.abs(c.e(mVar2.e().b()) - c.e(mVar.e().b())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            j2 = ((c) l.k0(arrayList2)).a;
        } else {
            if (arrayList2.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objK0 = l.k0(arrayList2);
            int iZ2 = m.Z(arrayList2);
            if (1 <= iZ2) {
                int i3 = 1;
                while (true) {
                    objK0 = new c(c.h(((c) objK0).a, ((c) arrayList2.get(i3)).a));
                    if (i3 == iZ2) {
                        break;
                    }
                    i3++;
                }
            }
            j2 = ((c) objK0).a;
        }
        return c.e(j2) < c.d(j2);
    }

    public static g b(g gVar, h hVar) {
        j.e(hVar, "key");
        if (j.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static i c(g gVar, h hVar) {
        j.e(hVar, "key");
        return j.a(gVar.getKey(), hVar) ? p062w1.j.f7487h : gVar;
    }

    public static i d(g gVar, i iVar) {
        j.e(iVar, "context");
        return iVar == p062w1.j.f7487h ? gVar : (i) iVar.u(gVar, p062w1.b.f7481k);
    }
}
