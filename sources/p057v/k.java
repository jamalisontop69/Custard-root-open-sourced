package p057v;

import A0.f;
import A0.g;
import A0.h;
import A0.p;
import A0.t;
import C.d0;
import E1.e;
import S1.b;
import V.n;
import V.o;
import java.util.LinkedHashMap;
import java.util.List;
import p003b0.d;
import p046r0.V;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0540l;
import p052t0.Z;
import p065x1.a;
import p070z0.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final Object a(InterfaceC0540l interfaceC0540l, d dVar, p062w1.d dVar2) {
        a aVar;
        Object objE0;
        boolean z2 = ((n) interfaceC0540l).f3044h.f3055t;
        m mVar = m.a;
        if (!z2) {
            return mVar;
        }
        Z zS = AbstractC0534f.s(interfaceC0540l);
        if (((n) interfaceC0540l).f3044h.f3055t) {
            a jVar = (a) AbstractC0534f.j(interfaceC0540l, i.f7465w);
            if (jVar == null) {
                jVar = new j(interfaceC0540l);
            }
            aVar = jVar;
        } else {
            aVar = null;
        }
        return (aVar != null && (objE0 = aVar.e0(zS, new d0(dVar, 13, zS), dVar2)) == a.f7495h) ? objE0 : mVar;
    }

    public static o b(o oVar, boolean z2, f fVar, E1.a aVar) {
        return V.a.b(oVar, new androidx.compose.foundation.selection.a(z2, true, fVar, aVar));
    }

    public static final void c(A0.m mVar, int i2, i iVar) {
        L.d dVar = new L.d(new A0.m[16]);
        List listG = mVar.g(false, false, false);
        while (true) {
            dVar.d(dVar.f2163j, listG);
            while (dVar.l()) {
                A0.m mVar2 = (A0.m) dVar.n(dVar.f2163j - 1);
                Z zC = mVar2.c();
                if (!(zC != null ? zC.X0() : false)) {
                    t tVar = p.f166m;
                    A0.i iVar2 = mVar2.f133d;
                    if (iVar2.f125h.containsKey(tVar)) {
                        continue;
                    } else {
                        t tVar2 = p.f162i;
                        LinkedHashMap linkedHashMap = iVar2.f125h;
                        if (linkedHashMap.containsKey(tVar2)) {
                            continue;
                        } else {
                            Z zC2 = mVar2.c();
                            if (zC2 == null) {
                                b.Z("Expected semantics node to have a coordinator.");
                                throw null;
                            }
                            d dVarE = V.e(zC2);
                            int iRound = Math.round(dVarE.a);
                            int iRound2 = Math.round(dVarE.f4366b);
                            int iRound3 = Math.round(dVarE.f4367c);
                            int iRound4 = Math.round(dVarE.f4368d);
                            O0.i iVar3 = new O0.i(iRound, iRound2, iRound3, iRound4);
                            if (iRound < iRound3 && iRound2 < iRound4) {
                                e eVar = (e) H1.a.y(iVar2, h.f104e);
                                Object obj = linkedHashMap.get(p.p);
                                g gVar = (g) (obj != null ? obj : null);
                                if (eVar == null || gVar == null || ((Number) gVar.f98b.b()).floatValue() <= 0.0f) {
                                    listG = mVar2.g(false, false, false);
                                } else {
                                    int i3 = i2 + 1;
                                    iVar.k(new p070z0.k(mVar2, i3, iVar3, zC2));
                                    c(mVar2, i3, iVar);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }
}
