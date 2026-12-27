package p030l;

import E1.e;
import G.C0075h;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.InterfaceC0119f0;
import J.Z;
import J.r;
import L.d;

/* JADX INFO: loaded from: classes.dex */
public final class K {
    public final d a = new d(new H[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0135n0 f5122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f5124d;

    public K() {
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        this.f5122b = C0114d.M(bool, z2);
        this.f5123c = Long.MIN_VALUE;
        this.f5124d = C0114d.M(Boolean.TRUE, z2);
    }

    public final void a(int i2, r rVar) {
        int i3;
        rVar.W(-318043801);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            Object objK = rVar.K();
            Z z2 = C0132m.a;
            if (objK == z2) {
                objK = C0114d.M(null, Z.f1892m);
                rVar.e0(objK);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
            if (((Boolean) this.f5124d.getValue()).booleanValue() || ((Boolean) this.f5122b.getValue()).booleanValue()) {
                rVar.U(1719915818);
                boolean zI = rVar.i(this);
                Object objK2 = rVar.K();
                if (zI || objK2 == z2) {
                    objK2 = new J(interfaceC0119f0, this, null);
                    rVar.e0(objK2);
                }
                C0114d.e((e) objK2, rVar, this);
                rVar.r(false);
            } else {
                rVar.U(1721436120);
                rVar.r(false);
            }
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(i2, 3, this);
        }
    }
}
