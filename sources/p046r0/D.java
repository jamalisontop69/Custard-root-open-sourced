package p046r0;

import E1.c;
import E1.e;
import F1.j;
import G.C0081k;
import J.AbstractC0145t;
import J.C0114d;
import J.C0151w;
import J.InterfaceC0128k;
import J.Z;
import J.r;
import L.d;
import R.a;
import T.C0208b;
import T.g;
import T.n;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p021i.B;
import p021i.y;
import p052t0.I;
import p052t0.K;
import p052t0.r0;
import p055u0.k1;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0128k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p052t0.D f6251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC0145t f6252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b0 f6253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6255l;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6263u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6264v;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f6256m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f6257n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0526y f6258o = new C0526y(this);
    public final C0524w p = new C0524w(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap f6259q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a0 f6260r = new a0();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f6261s = new LinkedHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f6262t = new d(new Object[16]);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f6265w = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public D(p052t0.D d2, b0 b0Var) {
        this.f6251h = d2;
        this.f6253j = b0Var;
    }

    public static C0151w i(C0151w c0151w, p052t0.D d2, boolean z2, AbstractC0145t abstractC0145t, a aVar) {
        if (c0151w == null || c0151w.f2008A) {
            ViewGroup.LayoutParams layoutParams = k1.a;
            c0151w = new C0151w(abstractC0145t, new r0(d2));
        }
        if (z2) {
            r rVar = c0151w.f2026z;
            rVar.f1987y = 100;
            rVar.f1986x = true;
            c0151w.l(aVar);
            if (rVar.E || rVar.f1987y != 100) {
                C0114d.U("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            rVar.f1987y = -1;
            rVar.f1986x = false;
        } else {
            c0151w.l(aVar);
        }
        return c0151w;
    }

    @Override // J.InterfaceC0128k
    public final void a() {
        f(false);
    }

    @Override // J.InterfaceC0128k
    public final void b() {
        f(true);
    }

    @Override // J.InterfaceC0128k
    public final void c() {
        p052t0.D d2 = this.f6251h;
        d2.f6661s = true;
        HashMap map = this.f6256m;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C0151w c0151w = ((C0523v) it.next()).f6317c;
            if (c0151w != null) {
                c0151w.a();
            }
        }
        d2.M();
        d2.f6661s = false;
        map.clear();
        this.f6257n.clear();
        this.f6264v = 0;
        this.f6263u = 0;
        this.f6259q.clear();
        e();
    }

    public final void d(int i2) {
        boolean z2;
        boolean z3 = false;
        this.f6263u = 0;
        int size = (this.f6251h.q().size() - this.f6264v) - 1;
        if (i2 <= size) {
            this.f6260r.clear();
            if (i2 <= size) {
                int i3 = i2;
                while (true) {
                    Object obj = this.f6256m.get((p052t0.D) this.f6251h.q().get(i3));
                    j.b(obj);
                    this.f6260r.f6291h.add(((C0523v) obj).a);
                    if (i3 == size) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f6253j.j(this.f6260r);
            g gVarC = T.r.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = T.r.d(gVarC);
            z2 = false;
            while (size >= i2) {
                try {
                    p052t0.D d2 = (p052t0.D) this.f6251h.q().get(size);
                    Object obj2 = this.f6256m.get(d2);
                    j.b(obj2);
                    C0523v c0523v = (C0523v) obj2;
                    Object obj3 = c0523v.a;
                    if (this.f6260r.f6291h.contains(obj3)) {
                        this.f6263u++;
                        if (((Boolean) c0523v.f6320f.getValue()).booleanValue()) {
                            K k2 = d2.E;
                            k2.f6739r.f6715r = 3;
                            I i4 = k2.f6740s;
                            if (i4 != null) {
                                i4.p = 3;
                            }
                            c0523v.f6320f.setValue(Boolean.FALSE);
                            z2 = true;
                        }
                    } else {
                        p052t0.D d3 = this.f6251h;
                        d3.f6661s = true;
                        this.f6256m.remove(d2);
                        C0151w c0151w = c0523v.f6317c;
                        if (c0151w != null) {
                            c0151w.a();
                        }
                        this.f6251h.N(size, 1);
                        d3.f6661s = false;
                    }
                    this.f6257n.remove(obj3);
                    size--;
                } catch (Throwable th) {
                    T.r.f(gVarC, gVarD, cVarF);
                    throw th;
                }
            }
            T.r.f(gVarC, gVarD, cVarF);
        } else {
            z2 = false;
        }
        if (z2) {
            synchronized (n.f2890b) {
                B b2 = ((C0208b) n.f2897i.get()).f2857h;
                if (b2 != null && b2.h()) {
                    z3 = true;
                }
            }
            if (z3) {
                n.a();
            }
        }
        e();
    }

    public final void e() {
        int size = this.f6251h.q().size();
        HashMap map = this.f6256m;
        if (map.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.f6263u) - this.f6264v < 0) {
            StringBuilder sbJ = B.j.j(size, "Incorrect state. Total children ", ". Reusable children ");
            sbJ.append(this.f6263u);
            sbJ.append(". Precomposed children ");
            sbJ.append(this.f6264v);
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
        HashMap map2 = this.f6259q;
        if (map2.size() == this.f6264v) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f6264v + ". Map size " + map2.size()).toString());
    }

    public final void f(boolean z2) {
        this.f6264v = 0;
        this.f6259q.clear();
        p052t0.D d2 = this.f6251h;
        int size = d2.q().size();
        if (this.f6263u != size) {
            this.f6263u = size;
            g gVarC = T.r.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = T.r.d(gVarC);
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    p052t0.D d3 = (p052t0.D) d2.q().get(i2);
                    C0523v c0523v = (C0523v) this.f6256m.get(d3);
                    if (c0523v != null && ((Boolean) c0523v.f6320f.getValue()).booleanValue()) {
                        K k2 = d3.E;
                        k2.f6739r.f6715r = 3;
                        I i3 = k2.f6740s;
                        if (i3 != null) {
                            i3.p = 3;
                        }
                        if (z2) {
                            C0151w c0151w = c0523v.f6317c;
                            if (c0151w != null) {
                                c0151w.m();
                            }
                            c0523v.f6320f = C0114d.M(Boolean.FALSE, Z.f1892m);
                        } else {
                            c0523v.f6320f.setValue(Boolean.FALSE);
                        }
                        c0523v.a = V.a;
                    }
                } catch (Throwable th) {
                    T.r.f(gVarC, gVarD, cVarF);
                    throw th;
                }
            }
            T.r.f(gVarC, gVarD, cVarF);
            this.f6257n.clear();
        }
        e();
    }

    public final W g(Object obj, e eVar) {
        p052t0.D d2 = this.f6251h;
        if (!d2.E()) {
            return new B();
        }
        e();
        if (!this.f6257n.containsKey(obj)) {
            this.f6261s.remove(obj);
            HashMap map = this.f6259q;
            Object objJ = map.get(obj);
            if (objJ == null) {
                objJ = j(obj);
                if (objJ != null) {
                    int iIndexOf = d2.q().indexOf(objJ);
                    int size = d2.q().size();
                    d2.f6661s = true;
                    d2.I(iIndexOf, size, 1);
                    d2.f6661s = false;
                    this.f6264v++;
                } else {
                    int size2 = d2.q().size();
                    p052t0.D d3 = new p052t0.D(2, 0, true);
                    d2.f6661s = true;
                    d2.y(size2, d3);
                    d2.f6661s = false;
                    this.f6264v++;
                    objJ = d3;
                }
                map.put(obj, objJ);
            }
            h((p052t0.D) objJ, obj, eVar);
        }
        return new C(this, obj);
    }

    public final void h(p052t0.D d2, Object obj, e eVar) {
        boolean z2;
        HashMap map = this.f6256m;
        Object obj2 = map.get(d2);
        Object obj3 = obj2;
        if (obj2 == null) {
            a aVar = AbstractC0512j.a;
            C0523v c0523v = new C0523v();
            c0523v.a = obj;
            c0523v.f6316b = aVar;
            c0523v.f6317c = null;
            c0523v.f6320f = C0114d.M(Boolean.TRUE, Z.f1892m);
            map.put(d2, c0523v);
            obj3 = c0523v;
        }
        C0523v c0523v2 = (C0523v) obj3;
        C0151w c0151w = c0523v2.f6317c;
        if (c0151w != null) {
            synchronized (c0151w.f2012k) {
                z2 = ((y) c0151w.f2021u.f23i).f4964e > 0;
            }
        } else {
            z2 = true;
        }
        if (c0523v2.f6316b != eVar || z2 || c0523v2.f6318d) {
            c0523v2.f6316b = eVar;
            g gVarC = T.r.c();
            c cVarF = gVarC != null ? gVarC.f() : null;
            g gVarD = T.r.d(gVarC);
            try {
                p052t0.D d3 = this.f6251h;
                d3.f6661s = true;
                e eVar2 = c0523v2.f6316b;
                C0151w c0151w2 = c0523v2.f6317c;
                AbstractC0145t abstractC0145t = this.f6252i;
                if (abstractC0145t == null) {
                    throw new IllegalStateException("parent composition reference not set".toString());
                }
                c0523v2.f6317c = i(c0151w2, d2, c0523v2.f6319e, abstractC0145t, new a(-1750409193, new C0081k(c0523v2, 7, eVar2), true));
                c0523v2.f6319e = false;
                d3.f6661s = false;
                T.r.f(gVarC, gVarD, cVarF);
                c0523v2.f6318d = false;
            } catch (Throwable th) {
                T.r.f(gVarC, gVarD, cVarF);
                throw th;
            }
        }
    }

    public final p052t0.D j(Object obj) {
        HashMap map;
        int i2;
        if (this.f6263u == 0) {
            return null;
        }
        p052t0.D d2 = this.f6251h;
        int size = d2.q().size() - this.f6264v;
        int i3 = size - this.f6263u;
        int i4 = size - 1;
        int i5 = i4;
        while (true) {
            map = this.f6256m;
            if (i5 < i3) {
                i2 = -1;
                break;
            }
            Object obj2 = map.get((p052t0.D) d2.q().get(i5));
            j.b(obj2);
            if (j.a(((C0523v) obj2).a, obj)) {
                i2 = i5;
                break;
            }
            i5--;
        }
        if (i2 == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object obj3 = map.get((p052t0.D) d2.q().get(i4));
                j.b(obj3);
                C0523v c0523v = (C0523v) obj3;
                Object obj4 = c0523v.a;
                if (obj4 == V.a || this.f6253j.f(obj, obj4)) {
                    c0523v.a = obj;
                    i5 = i4;
                    i2 = i5;
                    break;
                }
                i4--;
            }
        }
        if (i2 == -1) {
            return null;
        }
        if (i5 != i3) {
            d2.f6661s = true;
            d2.I(i5, i3, 1);
            d2.f6661s = false;
        }
        this.f6263u--;
        p052t0.D d3 = (p052t0.D) d2.q().get(i3);
        Object obj5 = map.get(d3);
        j.b(obj5);
        C0523v c0523v2 = (C0523v) obj5;
        c0523v2.f6320f = C0114d.M(Boolean.TRUE, Z.f1892m);
        c0523v2.f6319e = true;
        c0523v2.f6318d = true;
        return d3;
    }
}
