package B;

import C0.C0043g;
import C0.G;
import C0.H;
import C0.K;
import C0.o;
import C0.q;
import java.util.List;
import p006c0.C0316s;
import p006c0.InterfaceC0317t;
import p052t0.AbstractC0534f;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class l extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m f247j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(m mVar, int i2) {
        super(1);
        this.f246i = i2;
        this.f247j = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    @Override // E1.c
    public final Object k(Object obj) {
        O0.b bVar;
        H h2;
        switch (this.f246i) {
            case 0:
                List list = (List) obj;
                m mVar = this.f247j;
                e eVarI0 = mVar.I0();
                K k2 = mVar.f253v;
                InterfaceC0317t interfaceC0317t = mVar.f249B;
                K kE = K.e(k2, interfaceC0317t != null ? interfaceC0317t.a() : C0316s.f4449g, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                O0.k kVar = eVarI0.f219o;
                H h3 = null;
                if (kVar == null || (bVar = eVarI0.f213i) == null) {
                    h2 = null;
                } else {
                    C0043g c0043g = new C0043g(eVarI0.a, null, 6);
                    if (eVarI0.f214j == null || eVarI0.f218n == null) {
                        h2 = null;
                    } else {
                        long jA = O0.a.a(eVarI0.p, 0, 0, 0, 0, 10);
                        t tVar = t.f6911h;
                        int i2 = eVarI0.f210f;
                        boolean z2 = eVarI0.f209e;
                        int i3 = eVarI0.f208d;
                        H0.e eVar = eVarI0.f207c;
                        h2 = new H(new G(c0043g, kE, tVar, i2, z2, i3, bVar, kVar, eVar, jA), new o(new q(c0043g, kE, tVar, bVar, eVar), jA, eVarI0.f210f, p031l0.c.t(eVarI0.f208d, 2)), eVarI0.f216l);
                    }
                }
                if (h2 != null) {
                    list.add(h2);
                    h3 = h2;
                }
                return Boolean.valueOf(h3 != null);
            case 1:
                String str = ((C0043g) obj).a;
                m mVar2 = this.f247j;
                k kVar2 = mVar2.f251F;
                if (kVar2 == null) {
                    k kVar3 = new k(mVar2.f252u, str);
                    e eVar2 = new e(str, mVar2.f253v, mVar2.f254w, mVar2.f255x, mVar2.f256y, mVar2.f257z, mVar2.f248A);
                    eVar2.c(mVar2.I0().f213i);
                    kVar3.f245d = eVar2;
                    mVar2.f251F = kVar3;
                } else if (!F1.j.a(str, kVar2.f243b)) {
                    kVar2.f243b = str;
                    e eVar3 = kVar2.f245d;
                    if (eVar3 != null) {
                        K k3 = mVar2.f253v;
                        H0.e eVar4 = mVar2.f254w;
                        int i4 = mVar2.f255x;
                        boolean z3 = mVar2.f256y;
                        int i5 = mVar2.f257z;
                        int i6 = mVar2.f248A;
                        eVar3.a = str;
                        eVar3.f206b = k3;
                        eVar3.f207c = eVar4;
                        eVar3.f208d = i4;
                        eVar3.f209e = z3;
                        eVar3.f210f = i5;
                        eVar3.f211g = i6;
                        eVar3.f214j = null;
                        eVar3.f218n = null;
                        eVar3.f219o = null;
                        eVar3.f220q = -1;
                        eVar3.f221r = -1;
                        eVar3.p = p031l0.c.p(0, 0, 0, 0);
                        eVar3.f216l = K1.j.d(0, 0);
                        eVar3.f215k = false;
                        p050s1.m mVar3 = p050s1.m.a;
                    }
                }
                AbstractC0534f.o(mVar2);
                AbstractC0534f.n(mVar2);
                AbstractC0534f.m(mVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                m mVar4 = this.f247j;
                k kVar4 = mVar4.f251F;
                if (kVar4 == null) {
                    return Boolean.FALSE;
                }
                kVar4.f244c = zBooleanValue;
                AbstractC0534f.o(mVar4);
                AbstractC0534f.n(mVar4);
                AbstractC0534f.m(mVar4);
                return Boolean.TRUE;
        }
    }
}
