package B;

import C0.C0043g;
import C0.G;
import C0.H;
import C0.K;
import java.util.List;
import p006c0.C0316s;
import p006c0.InterfaceC0317t;
import p052t0.AbstractC0534f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f226j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(i iVar, int i2) {
        super(1);
        this.f225i = i2;
        this.f226j = iVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        H h2;
        switch (this.f225i) {
            case 0:
                List list = (List) obj;
                i iVar = this.f226j;
                H h3 = iVar.J0().f204n;
                if (h3 != null) {
                    G g2 = h3.a;
                    C0043g c0043g = g2.a;
                    K k2 = iVar.f238v;
                    InterfaceC0317t interfaceC0317t = iVar.E;
                    h2 = new H(new G(c0043g, K.e(k2, interfaceC0317t != null ? interfaceC0317t.a() : C0316s.f4449g, 0L, null, null, null, 0L, null, 0, 0L, 16777214), g2.f507c, g2.f508d, g2.f509e, g2.f510f, g2.f511g, g2.f512h, g2.f513i, g2.f514j), h3.f515b, h3.f516c);
                    list.add(h2);
                } else {
                    h2 = null;
                }
                return Boolean.valueOf(h2 != null);
            case 1:
                C0043g c0043g2 = (C0043g) obj;
                i iVar2 = this.f226j;
                f fVar = iVar2.f236J;
                if (fVar == null) {
                    f fVar2 = new f(iVar2.f237u, c0043g2);
                    d dVar = new d(c0043g2, iVar2.f238v, iVar2.f239w, iVar2.f241y, iVar2.f242z, iVar2.f229A, iVar2.f230B, iVar2.f231C);
                    dVar.c(iVar2.J0().f201k);
                    fVar2.f224d = dVar;
                    iVar2.f236J = fVar2;
                } else if (!F1.j.a(c0043g2, fVar.f222b)) {
                    fVar.f222b = c0043g2;
                    d dVar2 = fVar.f224d;
                    if (dVar2 != null) {
                        K k3 = iVar2.f238v;
                        H0.e eVar = iVar2.f239w;
                        int i2 = iVar2.f241y;
                        boolean z2 = iVar2.f242z;
                        int i3 = iVar2.f229A;
                        int i4 = iVar2.f230B;
                        List list2 = iVar2.f231C;
                        dVar2.a = c0043g2;
                        dVar2.f192b = k3;
                        dVar2.f193c = eVar;
                        dVar2.f194d = i2;
                        dVar2.f195e = z2;
                        dVar2.f196f = i3;
                        dVar2.f197g = i4;
                        dVar2.f198h = list2;
                        dVar2.f202l = null;
                        dVar2.f204n = null;
                        dVar2.p = -1;
                        dVar2.f205o = -1;
                        p050s1.m mVar = p050s1.m.a;
                    }
                }
                AbstractC0534f.o(iVar2);
                AbstractC0534f.n(iVar2);
                AbstractC0534f.m(iVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i iVar3 = this.f226j;
                f fVar3 = iVar3.f236J;
                if (fVar3 == null) {
                    return Boolean.FALSE;
                }
                E1.c cVar = iVar3.f232F;
                if (cVar != null) {
                    cVar.k(fVar3);
                }
                f fVar4 = iVar3.f236J;
                if (fVar4 != null) {
                    fVar4.f223c = zBooleanValue;
                }
                AbstractC0534f.o(iVar3);
                AbstractC0534f.n(iVar3);
                AbstractC0534f.m(iVar3);
                return Boolean.TRUE;
        }
    }
}
