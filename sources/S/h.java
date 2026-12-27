package S;

import A.z;
import C.C0012a;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.r;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f2747d;
    public final Map a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2748b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f2749c;

    static {
        d dVar = d.f2736j;
        e eVar = e.f2739j;
        z zVar = o.a;
        f2747d = new z(dVar, 8, eVar);
    }

    public h(Map map) {
        this.a = map;
    }

    @Override // S.c
    public final void c(Object obj) {
        f fVar = (f) this.f2748b.get(obj);
        if (fVar != null) {
            fVar.f2742b = false;
        } else {
            this.a.remove(obj);
        }
    }

    @Override // S.c
    public final void f(Object obj, R.a aVar, r rVar, int i2) {
        int i3;
        rVar.W(-1198538093);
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
            rVar.X(obj);
            Object objK = rVar.K();
            Object obj2 = C0132m.a;
            if (objK == obj2) {
                k kVar = this.f2749c;
                if (!(kVar != null ? kVar.d(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objK = new f(this, obj);
                rVar.e0(objK);
            }
            f fVar = (f) objK;
            C0114d.a(m.a.a(fVar.f2743c), aVar, rVar, (i3 & 112) | 8);
            p050s1.m mVar = p050s1.m.a;
            boolean zI = rVar.i(this) | rVar.i(obj) | rVar.i(fVar);
            Object objK2 = rVar.K();
            if (zI || objK2 == obj2) {
                objK2 = new R0.f(this, obj, fVar, 2);
                rVar.e0(objK2);
            }
            C0114d.c(mVar, (E1.c) objK2, rVar);
            rVar.u();
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(this, obj, aVar, i2, 3);
        }
    }
}
