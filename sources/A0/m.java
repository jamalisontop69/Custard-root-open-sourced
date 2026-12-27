package A0;

import A.I;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p046r0.V;
import p052t0.AbstractC0534f;
import p052t0.D;
import p052t0.InterfaceC0540l;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final V.n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f136g;

    public m(V.n nVar, boolean z2, D d2, i iVar) {
        this.a = nVar;
        this.f131b = z2;
        this.f132c = d2;
        this.f133d = iVar;
        this.f136g = d2.f6652i;
    }

    public static /* synthetic */ List h(m mVar, boolean z2, int i2) {
        boolean z3 = (i2 & 1) != 0 ? !mVar.f131b : false;
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return mVar.g(z3, z2, false);
    }

    public final m a(f fVar, E1.c cVar) {
        i iVar = new i();
        iVar.f126i = false;
        iVar.f127j = false;
        cVar.k(iVar);
        m mVar = new m(new l(cVar), false, new D(this.f136g + (fVar != null ? 1000000000 : 2000000000), true), iVar);
        mVar.f134e = true;
        mVar.f135f = this;
        return mVar;
    }

    public final void b(D d2, ArrayList arrayList, boolean z2) {
        L.d dVarV = d2.v();
        int i2 = dVarV.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarV.f2161h;
            int i3 = 0;
            do {
                D d3 = (D) objArr[i3];
                if (d3.E() && (z2 || !d3.f6648N)) {
                    if (d3.D.f(8)) {
                        arrayList.add(K1.j.g(d3, this.f131b));
                    } else {
                        b(d3, arrayList, z2);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final Z c() {
        if (this.f134e) {
            m mVarJ = j();
            if (mVarJ != null) {
                return mVarJ.c();
            }
            return null;
        }
        InterfaceC0540l interfaceC0540lE = K1.j.E(this.f132c);
        if (interfaceC0540lE == null) {
            interfaceC0540lE = this.a;
        }
        return AbstractC0534f.r(interfaceC0540lE, 8);
    }

    public final void d(List list) {
        List listP = p(false, false);
        int size = listP.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = (m) listP.get(i2);
            if (mVar.m()) {
                list.add(mVar);
            } else if (!mVar.f133d.f127j) {
                mVar.d(list);
            }
        }
    }

    public final p003b0.d e() {
        Z zC = c();
        if (zC != null) {
            if (!zC.Q0().f3055t) {
                zC = null;
            }
            if (zC != null) {
                return V.g(zC).d(zC, true);
            }
        }
        return p003b0.d.f4365e;
    }

    public final p003b0.d f() {
        Z zC = c();
        if (zC != null) {
            if (!zC.Q0().f3055t) {
                zC = null;
            }
            if (zC != null) {
                return V.e(zC);
            }
        }
        return p003b0.d.f4365e;
    }

    public final List g(boolean z2, boolean z3, boolean z4) {
        if (!z2 && this.f133d.f127j) {
            return p053t1.t.f6911h;
        }
        if (!m()) {
            return p(z3, z4);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final i i() {
        boolean zM = m();
        i iVar = this.f133d;
        if (!zM) {
            return iVar;
        }
        iVar.getClass();
        i iVar2 = new i();
        iVar2.f126i = iVar.f126i;
        iVar2.f127j = iVar.f127j;
        iVar2.f125h.putAll(iVar.f125h);
        o(iVar2);
        return iVar2;
    }

    public final m j() {
        D dT;
        m mVar = this.f135f;
        if (mVar != null) {
            return mVar;
        }
        D d2 = this.f132c;
        boolean z2 = this.f131b;
        if (!z2) {
            dT = null;
            break;
        }
        dT = d2.t();
        while (true) {
            if (dT == null) {
                dT = null;
                break;
            }
            i iVarP = dT.p();
            boolean z3 = false;
            if (iVarP != null && iVarP.f126i) {
                z3 = true;
            }
            if (z3) {
                break;
            }
            dT = dT.t();
        }
        if (dT == null) {
            for (D dT2 = d2.t(); dT2 != null; dT2 = dT2.t()) {
                if (dT2.D.f(8)) {
                    dT = dT2;
                }
            }
            dT = null;
        }
        if (dT == null) {
            return null;
        }
        return K1.j.g(dT, z2);
    }

    public final List k() {
        return h(this, true, 4);
    }

    public final i l() {
        return this.f133d;
    }

    public final boolean m() {
        return this.f131b && this.f133d.f126i;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public final boolean n() {
        if (this.f134e || !k().isEmpty()) {
            return false;
        }
        D dT = this.f132c.t();
        while (dT != null) {
            i iVarP = dT.p();
            if (Boolean.valueOf(iVarP != null && iVarP.f126i).booleanValue()) {
                if (dT == null) {
                    return true;
                }
                return false;
            }
            dT = dT.t();
        }
        dT = null;
        if (dT == null) {
            return true;
        }
        return false;
    }

    public final void o(i iVar) {
        if (this.f133d.f127j) {
            return;
        }
        List listP = p(false, false);
        int size = listP.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = (m) listP.get(i2);
            if (!mVar.m()) {
                for (Map.Entry entry : mVar.f133d.f125h.entrySet()) {
                    t tVar = (t) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = iVar.f125h;
                    Object obj = linkedHashMap.get(tVar);
                    F1.j.c(tVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objI = tVar.f181b.i(obj, value);
                    if (objI != null) {
                        linkedHashMap.put(tVar, objI);
                    }
                }
                mVar.o(iVar);
            }
        }
    }

    public final List p(boolean z2, boolean z3) {
        if (this.f134e) {
            return p053t1.t.f6911h;
        }
        ArrayList arrayList = new ArrayList();
        b(this.f132c, arrayList, z3);
        if (z2) {
            t tVar = p.f171s;
            i iVar = this.f133d;
            f fVar = (f) H1.a.y(iVar, tVar);
            if (fVar != null && iVar.f126i && (!arrayList.isEmpty())) {
                arrayList.add(a(fVar, new I(fVar, 1)));
            }
            t tVar2 = p.a;
            LinkedHashMap linkedHashMap = iVar.f125h;
            if (linkedHashMap.containsKey(tVar2) && (!arrayList.isEmpty()) && iVar.f126i) {
                Object obj = linkedHashMap.get(tVar2);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String str = list != null ? (String) p053t1.l.l0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new k(str, 0)));
                }
            }
        }
        return arrayList;
    }
}
