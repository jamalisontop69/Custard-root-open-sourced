package p036n;

import E1.a;
import E1.f;
import G.E0;
import J.C0152w0;
import J.r;
import T.q;
import V.l;
import p066y.C0639j;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final q a = new q();

    public static void b(j jVar, C0639j c0639j, boolean z2, a aVar) {
        l lVar = l.f3043b;
        jVar.getClass();
        jVar.a.add(new R.a(262103052, new i(c0639j, z2, lVar, null, aVar, 0), true));
    }

    public final void a(c cVar, r rVar, int i2) {
        rVar.W(1320309496);
        int i3 = (i2 & 6) == 0 ? (rVar.g(cVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(this) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            q qVar = this.a;
            int size = qVar.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((f) qVar.get(i4)).g(cVar, rVar, Integer.valueOf(i3 & 14));
            }
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E0(i2, 6, this, cVar);
        }
    }
}
