package p054u;

import C.C0012a;
import E1.a;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.X0;
import J.Z;
import J.r;
import S.c;
import S.j;
import S.k;
import S.l;
import S.m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import p039o.C0436d0;

/* JADX INFO: loaded from: classes.dex */
public final class T implements k, c {
    public final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0135n0 f6968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f6969c;

    public T(k kVar, Map map) {
        Q q2 = new Q(kVar, 0);
        X0 x2 = m.a;
        this.a = new l(map, q2);
        this.f6968b = C0114d.M(null, Z.f1892m);
        this.f6969c = new LinkedHashSet();
    }

    @Override // S.k
    public final j a(String str, a aVar) {
        return this.a.a(str, aVar);
    }

    @Override // S.k
    public final Object b(String str) {
        return this.a.b(str);
    }

    @Override // S.c
    public final void c(Object obj) {
        c cVar = (c) this.f6968b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        cVar.c(obj);
    }

    @Override // S.k
    public final boolean d(Object obj) {
        return this.a.d(obj);
    }

    @Override // S.k
    public final Map e() {
        c cVar = (c) this.f6968b.getValue();
        if (cVar != null) {
            Iterator it = this.f6969c.iterator();
            while (it.hasNext()) {
                cVar.c(it.next());
            }
        }
        return this.a.e();
    }

    @Override // S.c
    public final void f(Object obj, R.a aVar, r rVar, int i2) {
        int i3;
        rVar.W(-697180401);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(this) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            c cVar = (c) this.f6968b.getValue();
            if (cVar == null) {
                throw new IllegalArgumentException("null wrappedHolder".toString());
            }
            cVar.f(obj, aVar, rVar, i3 & 126);
            boolean zI = rVar.i(this) | rVar.i(obj);
            Object objK = rVar.K();
            if (zI || objK == C0132m.a) {
                objK = new C0436d0(this, 5, obj);
                rVar.e0(objK);
            }
            C0114d.c(obj, (E1.c) objK, rVar);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(this, obj, aVar, i2, 7);
        }
    }
}
