package p045r;

import F1.j;
import G.C0075h;
import J.C0114d;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.r;
import O0.k;
import V.a;
import V.b;
import V.c;
import V.g;
import V.o;
import java.util.HashMap;
import p046r0.G;
import p046r0.H;
import p046r0.O;
import p046r0.P;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: r.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0492o {
    public static final HashMap a = c(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f6221b = c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0491n f6222c = C0491n.f6219b;

    public static final void a(o oVar, r rVar, int i2) {
        int i3;
        rVar.W(-211209833);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            int i4 = rVar.f1964P;
            o oVarD = a.d(rVar, oVar);
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, f6222c);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h);
            }
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(i2, 4, oVar);
        }
    }

    public static final void b(O o2, P p, G g2, k kVar, int i2, int i3, c cVar) {
        c cVar2;
        Object objN = g2.N();
        C0489l c0489l = objN instanceof C0489l ? (C0489l) objN : null;
        O.e(o2, p, ((c0489l == null || (cVar2 = c0489l.f6213u) == null) ? cVar : cVar2).a(K1.j.d(p.f6274h, p.f6275i), K1.j.d(i2, i3), kVar));
    }

    public static final HashMap c(boolean z2) {
        HashMap map = new HashMap(9);
        d(map, z2, b.f3021h);
        d(map, z2, b.f3022i);
        d(map, z2, b.f3023j);
        d(map, z2, b.f3024k);
        d(map, z2, b.f3025l);
        d(map, z2, b.f3026m);
        d(map, z2, b.f3027n);
        d(map, z2, b.f3028o);
        d(map, z2, b.p);
        return map;
    }

    public static final void d(HashMap map, boolean z2, g gVar) {
        map.put(gVar, new r(gVar, z2));
    }

    public static final H e(c cVar, boolean z2) {
        H h2 = (H) (z2 ? a : f6221b).get(cVar);
        return h2 == null ? new r(cVar, z2) : h2;
    }
}
