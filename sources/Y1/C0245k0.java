package Y1;

import G.AbstractC0088n0;
import p045r.AbstractC0480c;

/* JADX INFO: renamed from: Y1.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0245k0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f3696h;

    public C0245k0(boolean z2) {
        this.f3696h = z2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e((p045r.P) obj, "$this$Button");
        if ((iIntValue & 17) == 16 && rVar.A()) {
            rVar.P();
        } else {
            V.l lVar = V.l.f3043b;
            if (this.f3696h) {
                rVar.U(-307349176);
                AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar, 18), e1.e(), (float) 2.5d, 0L, 0, rVar, 390);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.j(8));
                G.G0.b("rooting...", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f941m, rVar, 6, 0, 65534);
                rVar.r(false);
            } else {
                rVar.U(-306852990);
                G.L.a(H1.a.z(), null, androidx.compose.foundation.layout.d.g(lVar, 17), 0L, rVar, 432, 8);
                AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.j(7));
                G.G0.b("root", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f941m, rVar, 6, 0, 65534);
                rVar.r(false);
            }
        }
        return p050s1.m.a;
    }
}
