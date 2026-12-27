package p051t;

import C.C0023l;
import F1.j;
import G.C0075h;
import J.C0152w0;
import J.r;
import R.f;
import S0.h;
import p048s.i;
import p054u.A;
import p054u.InterfaceC0578y;

/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC0578y {
    public final x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f6519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f6520c;

    public g(x xVar, f fVar, C0023l c0023l) {
        this.a = xVar;
        this.f6519b = fVar;
        this.f6520c = c0023l;
    }

    @Override // p054u.InterfaceC0578y
    public final int a() {
        return this.f6519b.A().f402h;
    }

    @Override // p054u.InterfaceC0578y
    public final Object b(int i2) {
        Object objB = this.f6520c.b(i2);
        return objB == null ? this.f6519b.B(i2) : objB;
    }

    @Override // p054u.InterfaceC0578y
    public final int c(Object obj) {
        return this.f6520c.c(obj);
    }

    @Override // p054u.InterfaceC0578y
    public final void d(int i2, Object obj, r rVar, int i3) {
        int i4;
        rVar.W(1493551140);
        if ((i3 & 6) == 0) {
            i4 = (rVar.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.i(obj) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.g(this) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            h.e(obj, i2, this.a.f6630o, f.b(726189336, new C0075h(i2, 6, this), rVar), rVar, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new i(this, i2, obj, i3, 1);
        }
    }

    @Override // p054u.InterfaceC0578y
    public final Object e(int i2) {
        return this.f6519b.z(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return j.a(this.f6519b, ((g) obj).f6519b);
    }

    public final int hashCode() {
        return this.f6519b.hashCode();
    }
}
