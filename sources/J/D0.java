package J;

import C.C0034x;
import M1.C0187v;
import M1.InterfaceC0172f;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends AbstractC0145t {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final P1.K f1754v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicReference f1755w;
    public final C0122h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public M1.Y f1757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f1758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p021i.B f1761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L.d f1762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f1765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f1766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f1767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Set f1768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC0172f f1769o;
    public A.F p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final P1.K f1771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final M1.b0 f1772s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p062w1.i f1773t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Z f1774u;

    static {
        Object obj = P.b.f2434k;
        if (obj == null) {
            obj = Q1.c.f2542b;
        }
        f1754v = new P1.K(obj);
        f1755w = new AtomicReference(Boolean.FALSE);
    }

    public D0(p062w1.i iVar) {
        C0122h c0122h = new C0122h(new A.y(this, 11));
        this.a = c0122h;
        this.f1756b = new Object();
        this.f1759e = new ArrayList();
        this.f1761g = new p021i.B();
        this.f1762h = new L.d(new C0151w[16]);
        this.f1763i = new ArrayList();
        this.f1764j = new ArrayList();
        this.f1765k = new LinkedHashMap();
        this.f1766l = new LinkedHashMap();
        this.f1771r = new P1.K(EnumC0154x0.f2036j);
        M1.b0 b0Var = new M1.b0((M1.Y) iVar.n(C0187v.f2280i));
        b0Var.s(new A.I(this, 4));
        this.f1772s = b0Var;
        this.f1773t = iVar.j(c0122h).j(b0Var);
        this.f1774u = new Z(7);
    }

    public static /* synthetic */ void C(D0 d2, Exception exc, boolean z2, int i2) throws Exception {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        d2.B(exc, null, z2);
    }

    public static final C0151w q(D0 d2, C0151w c0151w, p021i.B b2) {
        T.c cVarB;
        d2.getClass();
        if (c0151w.f2026z.E || c0151w.f2008A) {
            return null;
        }
        Set set = d2.f1768n;
        if (set != null && set.contains(c0151w)) {
            return null;
        }
        A.I i2 = new A.I(c0151w, 5);
        C0034x c0034x = new C0034x(c0151w, 11, b2);
        T.g gVarK = T.n.k();
        T.c cVar = gVarK instanceof T.c ? (T.c) gVarK : null;
        if (cVar == null || (cVarB = cVar.B(i2, c0034x)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            T.g gVarJ = cVarB.j();
            if (b2 != null) {
                try {
                    if (b2.h()) {
                        C.d0 d0Var = new C.d0(b2, 1, c0151w);
                        r rVar = c0151w.f2026z;
                        if (!(!rVar.E)) {
                            C0114d.w("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        rVar.E = true;
                        try {
                            d0Var.b();
                            rVar.E = false;
                        } catch (Throwable th) {
                            rVar.E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    T.g.p(gVarJ);
                    throw th2;
                }
            }
            boolean zW = c0151w.w();
            T.g.p(gVarJ);
            s(cVarB);
            if (!zW) {
                c0151w = null;
            }
            return c0151w;
        } catch (Throwable th3) {
            s(cVarB);
            throw th3;
        }
    }

    public static final boolean r(D0 d2) {
        boolean z2;
        List listX;
        synchronized (d2.f1756b) {
            z2 = true;
            if (!d2.f1761g.g()) {
                L.f fVar = new L.f(d2.f1761g);
                d2.f1761g = new p021i.B();
                synchronized (d2.f1756b) {
                    listX = d2.x();
                }
                try {
                    int size = listX.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((C0151w) listX.get(i2)).y(fVar);
                        if (((EnumC0154x0) d2.f1771r.getValue()).compareTo(EnumC0154x0.f2035i) <= 0) {
                            break;
                        }
                    }
                    synchronized (d2.f1756b) {
                        d2.f1761g = new p021i.B();
                    }
                    synchronized (d2.f1756b) {
                        if (d2.u() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                        }
                        if (!d2.f1762h.l() && !d2.v()) {
                            z2 = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (d2.f1756b) {
                        p021i.B b2 = d2.f1761g;
                        b2.getClass();
                        Iterator it = fVar.iterator();
                        while (true) {
                            K1.h hVar = (K1.h) it;
                            if (!hVar.hasNext()) {
                                throw th;
                            }
                            Object next = hVar.next();
                            b2.f4886b[b2.d(next)] = next;
                        }
                    }
                }
            } else if (!d2.f1762h.l() && !d2.v()) {
                z2 = false;
            }
        }
        return z2;
    }

    public static void s(T.c cVar) {
        try {
            if (cVar.v() instanceof T.h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
            cVar.c();
        } catch (Throwable th) {
            cVar.c();
            throw th;
        }
    }

    public static final void z(ArrayList arrayList, D0 d2, C0151w c0151w) {
        arrayList.clear();
        synchronized (d2.f1756b) {
            Iterator it = d2.f1764j.iterator();
            while (it.hasNext()) {
                AbstractC0115d0 abstractC0115d0 = (AbstractC0115d0) it.next();
                abstractC0115d0.getClass();
                if (F1.j.a(null, c0151w)) {
                    arrayList.add(abstractC0115d0);
                    it.remove();
                }
            }
        }
    }

    public final List A(List list, p021i.B b2) {
        T.c cVarB;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj2 = list.get(i3);
            ((AbstractC0115d0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C0151w c0151w = (C0151w) entry.getKey();
            List list2 = (List) entry.getValue();
            C0114d.R(!c0151w.f2026z.E);
            A.I i4 = new A.I(c0151w, 5);
            C0034x c0034x = new C0034x(c0151w, 11, b2);
            T.g gVarK = T.n.k();
            Object obj3 = null;
            T.c cVar = gVarK instanceof T.c ? (T.c) gVarK : null;
            if (cVar == null || (cVarB = cVar.B(i4, c0034x)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                T.g gVarJ = cVarB.j();
                try {
                    synchronized (this.f1756b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i5 = i2;
                        while (i5 < size2) {
                            AbstractC0115d0 abstractC0115d0 = (AbstractC0115d0) list2.get(i5);
                            LinkedHashMap linkedHashMap = this.f1765k;
                            abstractC0115d0.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i2);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new p050s1.f(abstractC0115d0, obj));
                            i5++;
                            i2 = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i6 = 0; i6 < size3; i6++) {
                        if (((p050s1.f) arrayList.get(i6)).f6500i != null) {
                            int size4 = arrayList.size();
                            for (int i7 = 0; i7 < size4; i7++) {
                                if (((p050s1.f) arrayList.get(i7)).f6500i == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i8 = 0; i8 < size5; i8++) {
                                        p050s1.f fVar = (p050s1.f) arrayList.get(i8);
                                        if (fVar.f6500i == null) {
                                        }
                                    }
                                    synchronized (this.f1756b) {
                                        p053t1.r.f0(this.f1764j, arrayList3);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i9 = 0; i9 < size6; i9++) {
                                        Object obj4 = arrayList.get(i9);
                                        if (((p050s1.f) obj4).f6500i != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    c0151w.p(arrayList);
                    T.g.p(gVarJ);
                    s(cVarB);
                    i2 = 0;
                } catch (Throwable th) {
                    T.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                s(cVarB);
                throw th2;
            }
        }
        return p053t1.l.w0(map.keySet());
    }

    public final void B(Exception exc, C0151w c0151w, boolean z2) throws Exception {
        int i2 = 5;
        if (!((Boolean) f1755w.get()).booleanValue() || (exc instanceof C0130l)) {
            synchronized (this.f1756b) {
                A.F f2 = this.p;
                if (f2 != null) {
                    throw ((Exception) f2.f23i);
                }
                this.p = new A.F(exc, i2);
            }
            throw exc;
        }
        synchronized (this.f1756b) {
            try {
                int i3 = AbstractC0110b.f1898b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f1763i.clear();
                this.f1762h.g();
                this.f1761g = new p021i.B();
                this.f1764j.clear();
                this.f1765k.clear();
                this.f1766l.clear();
                this.p = new A.F(exc, i2);
                if (c0151w != null) {
                    D(c0151w);
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(C0151w c0151w) {
        ArrayList arrayList = this.f1767m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f1767m = arrayList;
        }
        if (!arrayList.contains(c0151w)) {
            arrayList.add(c0151w);
        }
        this.f1759e.remove(c0151w);
        this.f1760f = null;
    }

    @Override // J.AbstractC0145t
    public final void a(C0151w c0151w, R.a aVar) throws Exception {
        T.c cVarB;
        boolean z2 = c0151w.f2026z.E;
        try {
            A.I i2 = new A.I(c0151w, 5);
            C0034x c0034x = new C0034x(c0151w, 11, null);
            T.g gVarK = T.n.k();
            T.c cVar = gVarK instanceof T.c ? (T.c) gVarK : null;
            if (cVar == null || (cVarB = cVar.B(i2, c0034x)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                T.g gVarJ = cVarB.j();
                try {
                    c0151w.k(aVar);
                    T.g.p(gVarJ);
                    s(cVarB);
                    if (!z2) {
                        T.n.k().m();
                    }
                    synchronized (this.f1756b) {
                        if (((EnumC0154x0) this.f1771r.getValue()).compareTo(EnumC0154x0.f2035i) > 0 && !x().contains(c0151w)) {
                            this.f1759e.add(c0151w);
                            this.f1760f = null;
                        }
                    }
                    try {
                        y(c0151w);
                        try {
                            c0151w.f();
                            c0151w.h();
                            if (z2) {
                                return;
                            }
                            T.n.k().m();
                        } catch (Exception e2) {
                            C(this, e2, false, 6);
                        }
                    } catch (Exception e3) {
                        B(e3, c0151w, true);
                    }
                } catch (Throwable th) {
                    T.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                s(cVarB);
                throw th2;
            }
        } catch (Exception e4) {
            B(e4, c0151w, true);
        }
    }

    @Override // J.AbstractC0145t
    public final boolean c() {
        return ((Boolean) f1755w.get()).booleanValue();
    }

    @Override // J.AbstractC0145t
    public final boolean d() {
        return false;
    }

    @Override // J.AbstractC0145t
    public final boolean e() {
        return false;
    }

    @Override // J.AbstractC0145t
    public final int g() {
        return 1000;
    }

    @Override // J.AbstractC0145t
    public final p062w1.i h() {
        return this.f1773t;
    }

    @Override // J.AbstractC0145t
    public final void i(C0151w c0151w) {
        InterfaceC0172f interfaceC0172fU;
        synchronized (this.f1756b) {
            if (this.f1762h.h(c0151w)) {
                interfaceC0172fU = null;
            } else {
                this.f1762h.b(c0151w);
                interfaceC0172fU = u();
            }
        }
        if (interfaceC0172fU != null) {
            interfaceC0172fU.d(p050s1.m.a);
        }
    }

    @Override // J.AbstractC0145t
    public final AbstractC0113c0 j(AbstractC0115d0 abstractC0115d0) {
        AbstractC0113c0 abstractC0113c0;
        synchronized (this.f1756b) {
            abstractC0113c0 = (AbstractC0113c0) this.f1766l.remove(abstractC0115d0);
        }
        return abstractC0113c0;
    }

    @Override // J.AbstractC0145t
    public final void k(Set set) {
    }

    @Override // J.AbstractC0145t
    public final void m(C0151w c0151w) {
        synchronized (this.f1756b) {
            try {
                Set linkedHashSet = this.f1768n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f1768n = linkedHashSet;
                }
                linkedHashSet.add(c0151w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J.AbstractC0145t
    public final void p(C0151w c0151w) {
        synchronized (this.f1756b) {
            this.f1759e.remove(c0151w);
            this.f1760f = null;
            this.f1762h.m(c0151w);
            this.f1763i.remove(c0151w);
        }
    }

    public final void t() {
        synchronized (this.f1756b) {
            if (((EnumC0154x0) this.f1771r.getValue()).compareTo(EnumC0154x0.f2038l) >= 0) {
                P1.K k2 = this.f1771r;
                EnumC0154x0 enumC0154x0 = EnumC0154x0.f2035i;
                k2.getClass();
                k2.j(null, enumC0154x0);
            }
        }
        this.f1772s.a(null);
    }

    public final InterfaceC0172f u() {
        P1.K k2 = this.f1771r;
        int iCompareTo = ((EnumC0154x0) k2.getValue()).compareTo(EnumC0154x0.f2035i);
        ArrayList arrayList = this.f1764j;
        ArrayList arrayList2 = this.f1763i;
        L.d dVar = this.f1762h;
        if (iCompareTo <= 0) {
            this.f1759e.clear();
            this.f1760f = p053t1.t.f6911h;
            this.f1761g = new p021i.B();
            dVar.g();
            arrayList2.clear();
            arrayList.clear();
            this.f1767m = null;
            InterfaceC0172f interfaceC0172f = this.f1769o;
            if (interfaceC0172f != null) {
                interfaceC0172f.C(null);
            }
            this.f1769o = null;
            this.p = null;
            return null;
        }
        A.F f2 = this.p;
        EnumC0154x0 enumC0154x0 = EnumC0154x0.f2039m;
        EnumC0154x0 enumC0154x1 = EnumC0154x0.f2036j;
        if (f2 == null) {
            if (this.f1757c == null) {
                this.f1761g = new p021i.B();
                dVar.g();
                if (v()) {
                    enumC0154x1 = EnumC0154x0.f2037k;
                }
            } else {
                enumC0154x1 = (dVar.l() || this.f1761g.h() || (arrayList2.isEmpty() ^ true) || (arrayList.isEmpty() ^ true) || v()) ? enumC0154x0 : EnumC0154x0.f2038l;
            }
        }
        k2.getClass();
        k2.j(null, enumC0154x1);
        if (enumC0154x1 != enumC0154x0) {
            return null;
        }
        InterfaceC0172f interfaceC0172f2 = this.f1769o;
        this.f1769o = null;
        return interfaceC0172f2;
    }

    public final boolean v() {
        return (this.f1770q || this.a.f1916m.get() == 0) ? false : true;
    }

    public final boolean w() {
        boolean z2;
        synchronized (this.f1756b) {
            z2 = this.f1761g.h() || this.f1762h.l() || v();
        }
        return z2;
    }

    public final List x() {
        List arrayList = this.f1760f;
        if (arrayList == null) {
            ArrayList arrayList2 = this.f1759e;
            arrayList = arrayList2.isEmpty() ? p053t1.t.f6911h : new ArrayList(arrayList2);
            this.f1760f = arrayList;
        }
        return arrayList;
    }

    public final void y(C0151w c0151w) {
        synchronized (this.f1756b) {
            ArrayList arrayList = this.f1764j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((AbstractC0115d0) arrayList.get(i2)).getClass();
                if (F1.j.a(null, c0151w)) {
                    ArrayList arrayList2 = new ArrayList();
                    z(arrayList2, this, c0151w);
                    while (!arrayList2.isEmpty()) {
                        A(arrayList2, null);
                        z(arrayList2, this, c0151w);
                    }
                    return;
                }
            }
        }
    }
}
