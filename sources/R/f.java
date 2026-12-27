package R;

import F1.j;
import J.C0132m;
import J.C0151w;
import J.C0152w0;
import J.r;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final e a = new e(0, new long[0], new Object[0]);

    public static final int a(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final a b(int i2, p050s1.c cVar, r rVar) {
        Object objK = rVar.K();
        if (objK == C0132m.a) {
            objK = new a(i2, cVar, true);
            rVar.e0(objK);
        }
        a aVar = (a) objK;
        if (!j.a(aVar.f2594j, cVar)) {
            boolean z2 = aVar.f2594j == null;
            aVar.f2594j = cVar;
            if (!z2 && aVar.f2593i) {
                C0152w0 c0152w0 = aVar.f2595k;
                if (c0152w0 != null) {
                    C0151w c0151w = c0152w0.f2027b;
                    if (c0151w != null) {
                        c0151w.q(c0152w0, null);
                    }
                    aVar.f2595k = null;
                }
                ArrayList arrayList = aVar.f2596l;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        C0152w0 c0152w1 = (C0152w0) arrayList.get(i3);
                        C0151w c0151w2 = c0152w1.f2027b;
                        if (c0151w2 != null) {
                            c0151w2.q(c0152w1, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return aVar;
    }

    public static final boolean c(C0152w0 c0152w0, C0152w0 c0152w1) {
        return c0152w0 == null || ((c0152w0 instanceof C0152w0) && (!c0152w0.b() || c0152w0.equals(c0152w1) || j.a(c0152w0.f2028c, c0152w1.f2028c)));
    }
}
