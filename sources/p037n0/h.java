package p037n0;

import C.T;
import L.d;
import M1.InterfaceC0172f;
import java.util.concurrent.CancellationException;
import p021i.m;
import p039o.C0443h;
import p046r0.r;
import p054u.C0567m;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public final d a;

    public h(int i2) {
        switch (i2) {
            case 1:
                this.a = new d(new C0443h[16]);
                break;
            case 2:
                this.a = new d(new C0567m[16]);
                break;
            default:
                this.a = new d(new g[16]);
                break;
        }
    }

    public boolean a(m mVar, r rVar, T t2, boolean z2) {
        d dVar = this.a;
        int i2 = dVar.f2163j;
        if (i2 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f2161h;
        int i3 = 0;
        boolean z3 = false;
        do {
            z3 = ((g) objArr[i3]).a(mVar, rVar, t2, z2) || z3;
            i3++;
        } while (i3 < i2);
        return z3;
    }

    public void b(CancellationException cancellationException) {
        d dVar = this.a;
        int i2 = dVar.f2163j;
        InterfaceC0172f[] interfaceC0172fArr = new InterfaceC0172f[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            interfaceC0172fArr[i3] = ((C0443h) dVar.f2161h[i3]).f5973b;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            interfaceC0172fArr[i4].C(cancellationException);
        }
        if (!dVar.k()) {
            throw new IllegalStateException("uncancelled requests present".toString());
        }
    }

    public void c(T t2) {
        d dVar = this.a;
        int i2 = dVar.f2163j;
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            if (((g) dVar.f2161h[i2]).f5696c.a == 0) {
                dVar.n(i2);
            }
        }
    }

    public void d() {
        int i2 = 0;
        while (true) {
            d dVar = this.a;
            if (i2 >= dVar.f2163j) {
                return;
            }
            g gVar = (g) dVar.f2161h[i2];
            if (gVar.f5695b.f3055t) {
                i2++;
                gVar.d();
            } else {
                gVar.f();
                dVar.n(i2);
            }
        }
    }

    public void e() {
        d dVar = this.a;
        int i2 = 0;
        int i3 = new I1.d(0, dVar.f2163j - 1, 1).f1721i;
        if (i3 >= 0) {
            while (true) {
                ((C0443h) dVar.f2161h[i2]).f5973b.d(p050s1.m.a);
                if (i2 == i3) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        dVar.g();
    }
}
