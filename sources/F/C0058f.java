package F;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.W0;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p006c0.C0316s;
import p033m.P;
import p033m.Q;

/* JADX INFO: renamed from: F.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0058f implements P {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W0 f703c;

    public C0058f(boolean z2, float f2, InterfaceC0119f0 interfaceC0119f0) {
        this.a = z2;
        this.f702b = f2;
        this.f703c = interfaceC0119f0;
    }

    @Override // p033m.P
    public final Q a(p044q.j jVar, J.r rVar) {
        long jB;
        rVar.U(988743187);
        z zVar = (z) rVar.l(B.a);
        W0 w2 = this.f703c;
        if (((C0316s) w2.getValue()).a != 16) {
            rVar.U(-303571590);
            rVar.r(false);
            jB = ((C0316s) w2.getValue()).a;
        } else {
            rVar.U(-303521246);
            jB = zVar.b(rVar);
            rVar.r(false);
        }
        InterfaceC0119f0 interfaceC0119f0P = C0114d.P(new C0316s(jB), rVar);
        InterfaceC0119f0 interfaceC0119f0P2 = C0114d.P(zVar.a(rVar), rVar);
        rVar.U(331259447);
        ViewGroup viewGroupB = C.b((View) rVar.l(AndroidCompositionLocals_androidKt.f4212f));
        boolean zG = rVar.g(jVar) | rVar.g(this) | rVar.g(viewGroupB);
        Object objK = rVar.K();
        Object obj = C0132m.a;
        if (zG || objK == obj) {
            objK = new C0053a(this.a, this.f702b, interfaceC0119f0P, interfaceC0119f0P2, viewGroupB);
            rVar.e0(objK);
        }
        C0053a c0053a = (C0053a) objK;
        rVar.r(false);
        boolean zG2 = rVar.g(jVar) | rVar.i(c0053a);
        Object objK2 = rVar.K();
        if (zG2 || objK2 == obj) {
            objK2 = new C0059g(jVar, c0053a, null);
            rVar.e0(objK2);
        }
        C0114d.f(c0053a, jVar, (E1.e) objK2, rVar);
        rVar.r(false);
        return c0053a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0058f)) {
            return false;
        }
        C0058f c0058f = (C0058f) obj;
        return this.a == c0058f.a && O0.e.a(this.f702b, c0058f.f702b) && F1.j.a(this.f703c, c0058f.f703c);
    }

    public final int hashCode() {
        return this.f703c.hashCode() + B.j.a(this.f702b, Boolean.hashCode(this.a) * 31, 31);
    }
}
