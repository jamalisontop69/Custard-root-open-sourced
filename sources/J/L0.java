package J;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class L0 {
    public final J0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f1826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f1827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f1828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p021i.q f1829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1838o;
    public final Q p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Q f1839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Q f1840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p021i.q f1841s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1842t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1843u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1844v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1845w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public A.F f1846x;

    public L0(J0 j2) {
        this.a = j2;
        int[] iArr = j2.f1813h;
        this.f1825b = iArr;
        Object[] objArr = j2.f1815j;
        this.f1826c = objArr;
        this.f1827d = j2.f1820o;
        this.f1828e = j2.p;
        this.f1829f = j2.f1821q;
        int i2 = j2.f1814i;
        this.f1830g = i2;
        this.f1831h = (iArr.length / 5) - i2;
        int i3 = j2.f1816k;
        this.f1834k = i3;
        this.f1835l = objArr.length - i3;
        this.f1836m = i2;
        this.p = new Q();
        this.f1839q = new Q();
        this.f1840r = new Q();
        this.f1843u = i2;
        this.f1844v = -1;
    }

    public static int h(int i2, int i3, int i4, int i5) {
        return i2 > i3 ? -(((i5 - i4) - i2) + 1) : i2;
    }

    public static void u(L0 l2) {
        int i2 = l2.f1844v;
        int iP = l2.p(i2);
        int[] iArr = l2.f1825b;
        int i3 = (iP * 5) + 1;
        int i4 = iArr[i3];
        if ((i4 & 134217728) != 0) {
            return;
        }
        iArr[i3] = i4 | 134217728;
        if (C0114d.h(iArr, iP)) {
            return;
        }
        l2.P(l2.z(l2.f1825b, i2));
    }

    public final Object A(Object obj) {
        if (this.f1837n > 0) {
            t(1, this.f1844v);
        }
        Object[] objArr = this.f1826c;
        int i2 = this.f1832i;
        this.f1832i = i2 + 1;
        Object obj2 = objArr[g(i2)];
        int i3 = this.f1832i;
        if (i3 <= this.f1833j) {
            this.f1826c[g(i3 - 1)] = obj;
            return obj2;
        }
        C0114d.w("Writing to an invalid slot");
        throw null;
    }

    public final void B() {
        boolean z2;
        A.F f2 = this.f1846x;
        if (f2 != null) {
            while (!((List) f2.f23i).isEmpty()) {
                int iD = f2.D();
                int iP = p(iD);
                int iQ = iD + 1;
                int iQ2 = q(iD) + iD;
                while (true) {
                    if (iQ >= iQ2) {
                        z2 = false;
                        break;
                    } else {
                        if ((this.f1825b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z2 = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (C0114d.h(this.f1825b, iP) != z2) {
                    int[] iArr = this.f1825b;
                    int i2 = (iP * 5) + 1;
                    if (z2) {
                        iArr[i2] = iArr[i2] | 67108864;
                    } else {
                        iArr[i2] = iArr[i2] & (-67108865);
                    }
                    int iZ = z(iArr, iD);
                    if (iZ >= 0) {
                        f2.p(iZ);
                    }
                }
            }
        }
    }

    public final boolean C() {
        if (this.f1837n != 0) {
            C0114d.w("Cannot remove group while inserting");
            throw null;
        }
        int i2 = this.f1842t;
        int i3 = this.f1832i;
        int iF = f(this.f1825b, p(i2));
        int iF2 = F();
        J(this.f1844v);
        A.F f2 = this.f1846x;
        if (f2 != null) {
            while (true) {
                List list = (List) f2.f23i;
                if (!(!list.isEmpty()) || ((Number) p053t1.l.k0(list)).intValue() < i2) {
                    break;
                }
                f2.D();
            }
        }
        boolean zD = D(i2, this.f1842t - i2);
        E(iF, this.f1832i - iF, i2 - 1);
        this.f1842t = i2;
        this.f1832i = i3;
        this.f1838o -= iF2;
        return zD;
    }

    public final boolean D(int i2, int i3) {
        boolean z2 = false;
        if (i3 > 0) {
            ArrayList arrayList = this.f1827d;
            w(i2);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f1828e;
                int i4 = i2 + i3;
                int iN = C0114d.n(this.f1827d, i4, m() - this.f1831h);
                if (iN >= this.f1827d.size()) {
                    iN--;
                }
                int i5 = iN + 1;
                int i6 = 0;
                while (iN >= 0) {
                    C0112c c0112c = (C0112c) this.f1827d.get(iN);
                    int iC = c(c0112c);
                    if (iC < i2) {
                        break;
                    }
                    if (iC < i4) {
                        c0112c.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i6 == 0) {
                            i6 = iN + 1;
                        }
                        i5 = iN;
                    }
                    iN--;
                }
                z2 = i5 < i6;
                if (z2) {
                    this.f1827d.subList(i5, i6).clear();
                }
            }
            this.f1830g = i2;
            this.f1831h += i3;
            int i7 = this.f1836m;
            if (i7 > i2) {
                this.f1836m = Math.max(i2, i7 - i3);
            }
            int i8 = this.f1843u;
            if (i8 >= this.f1830g) {
                this.f1843u = i8 - i3;
            }
            int i9 = this.f1844v;
            if (i9 >= 0 && C0114d.h(this.f1825b, p(i9))) {
                P(i9);
            }
        }
        return z2;
    }

    public final void E(int i2, int i3, int i4) {
        if (i3 > 0) {
            int i5 = this.f1835l;
            int i6 = i2 + i3;
            x(i6, i4);
            this.f1834k = i2;
            this.f1835l = i5 + i3;
            p053t1.k.a0(this.f1826c, i2, i6);
            int i7 = this.f1833j;
            if (i7 >= i2) {
                this.f1833j = i7 - i3;
            }
        }
    }

    public final int F() {
        int iP = p(this.f1842t);
        int iJ = C0114d.j(this.f1825b, iP) + this.f1842t;
        this.f1842t = iJ;
        this.f1832i = f(this.f1825b, p(iJ));
        if (C0114d.m(this.f1825b, iP)) {
            return 1;
        }
        return C0114d.o(this.f1825b, iP);
    }

    public final void G() {
        int i2 = this.f1843u;
        this.f1842t = i2;
        this.f1832i = f(this.f1825b, p(i2));
    }

    public final int H(int[] iArr, int i2) {
        if (i2 >= m()) {
            return this.f1826c.length - this.f1835l;
        }
        int iR = C0114d.r(iArr, i2);
        return iR < 0 ? (this.f1826c.length - this.f1835l) + iR + 1 : iR;
    }

    public final int I(int i2, int i3) {
        int iH = H(this.f1825b, p(i2));
        int i4 = iH + i3;
        if (i4 >= iH && i4 < f(this.f1825b, p(i2 + 1))) {
            return i4;
        }
        C0114d.w("Write to an invalid slot index " + i3 + " for group " + i2);
        throw null;
    }

    public final P J(int i2) {
        C0112c c0112cM;
        HashMap map = this.f1828e;
        if (map == null || (c0112cM = M(i2)) == null) {
            return null;
        }
        return (P) map.get(c0112cM);
    }

    public final void K() {
        if (this.f1837n != 0) {
            C0114d.w("Key must be supplied when inserting");
            throw null;
        }
        Z z2 = C0132m.a;
        L(0, z2, false, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(int i2, Object obj, boolean z2, Object obj2) {
        int iJ;
        int i3 = this.f1844v;
        byte b2 = this.f1837n > 0;
        this.f1840r.b(this.f1838o);
        Z z3 = C0132m.a;
        if (b2 == true) {
            int i4 = this.f1842t;
            int iF = f(this.f1825b, p(i4));
            s(1);
            this.f1832i = iF;
            this.f1833j = iF;
            int iP = p(i4);
            int i5 = obj != z3 ? 1 : 0;
            int i6 = (z2 || obj2 == z3) ? 0 : 1;
            int iH = h(iF, this.f1834k, this.f1835l, this.f1826c.length);
            if (iH >= 0 && this.f1836m < i4) {
                iH = -(((this.f1826c.length - this.f1835l) - iH) + 1);
            }
            int[] iArr = this.f1825b;
            int i7 = this.f1844v;
            int i8 = z2 ? 1073741824 : 0;
            int i9 = i5 != 0 ? 536870912 : 0;
            int i10 = i6 != 0 ? 268435456 : 0;
            int i11 = iP * 5;
            iArr[i11] = i2;
            iArr[i11 + 1] = i8 | i9 | i10;
            iArr[i11 + 2] = i7;
            iArr[i11 + 3] = 0;
            iArr[i11 + 4] = iH;
            int i12 = (z2 ? 1 : 0) + i5 + i6;
            if (i12 > 0) {
                t(i12, i4);
                Object[] objArr = this.f1826c;
                int i13 = this.f1832i;
                if (z2) {
                    objArr[i13] = obj2;
                    i13++;
                }
                if (i5 != 0) {
                    objArr[i13] = obj;
                    i13++;
                }
                if (i6 != 0) {
                    objArr[i13] = obj2;
                    i13++;
                }
                this.f1832i = i13;
            }
            this.f1838o = 0;
            iJ = i4 + 1;
            this.f1844v = i4;
            this.f1842t = iJ;
            if (i3 >= 0) {
                J(i3);
            }
        } else {
            this.p.b(i3);
            this.f1839q.b((m() - this.f1831h) - this.f1843u);
            int i14 = this.f1842t;
            int iP2 = p(i14);
            if (!F1.j.a(obj2, z3)) {
                if (z2) {
                    Q(this.f1842t, obj2);
                } else {
                    O(obj2);
                }
            }
            this.f1832i = H(this.f1825b, iP2);
            this.f1833j = f(this.f1825b, p(this.f1842t + 1));
            this.f1838o = C0114d.o(this.f1825b, iP2);
            this.f1844v = i14;
            this.f1842t = i14 + 1;
            iJ = i14 + C0114d.j(this.f1825b, iP2);
        }
        this.f1843u = iJ;
    }

    public final C0112c M(int i2) {
        ArrayList arrayList;
        int iS;
        if (i2 < 0 || i2 >= n() || (iS = C0114d.S((arrayList = this.f1827d), i2, n())) < 0) {
            return null;
        }
        return (C0112c) arrayList.get(iS);
    }

    public final void N(Object obj) {
        if (this.f1837n <= 0 || this.f1832i == this.f1834k) {
            A(obj);
            return;
        }
        p021i.q qVar = this.f1841s;
        if (qVar == null) {
            qVar = new p021i.q();
        }
        this.f1841s = qVar;
        int i2 = this.f1844v;
        Object objF = qVar.f(i2);
        if (objF == null) {
            objF = new p021i.w();
            qVar.i(i2, objF);
        }
        ((p021i.w) objF).a(obj);
    }

    public final void O(Object obj) {
        int iP = p(this.f1842t);
        if (!C0114d.k(this.f1825b, iP)) {
            C0114d.w("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f1826c;
        int[] iArr = this.f1825b;
        objArr[g(C0114d.y(iArr[(iP * 5) + 1] >> 29) + f(iArr, iP))] = obj;
    }

    public final void P(int i2) {
        if (i2 >= 0) {
            A.F f2 = this.f1846x;
            if (f2 == null) {
                f2 = new A.F(4);
                this.f1846x = f2;
            }
            f2.p(i2);
        }
    }

    public final void Q(int i2, Object obj) {
        int iP = p(i2);
        int[] iArr = this.f1825b;
        if (iP < iArr.length && C0114d.m(iArr, iP)) {
            this.f1826c[g(f(this.f1825b, iP))] = obj;
            return;
        }
        C0114d.w("Updating the node of a group at " + i2 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i2) {
        boolean z2 = false;
        if (!(i2 >= 0)) {
            C0114d.w("Cannot seek backwards");
            throw null;
        }
        if (!(this.f1837n <= 0)) {
            C0114d.V("Cannot call seek() while inserting");
            throw null;
        }
        if (i2 == 0) {
            return;
        }
        int i3 = this.f1842t + i2;
        if (i3 >= this.f1844v && i3 <= this.f1843u) {
            z2 = true;
        }
        if (z2) {
            this.f1842t = i3;
            int iF = f(this.f1825b, p(i3));
            this.f1832i = iF;
            this.f1833j = iF;
            return;
        }
        C0114d.w("Cannot seek outside the current group (" + this.f1844v + '-' + this.f1843u + ')');
        throw null;
    }

    public final C0112c b(int i2) {
        ArrayList arrayList = this.f1827d;
        int iS = C0114d.S(arrayList, i2, n());
        if (iS >= 0) {
            return (C0112c) arrayList.get(iS);
        }
        if (i2 > this.f1830g) {
            i2 = -(n() - i2);
        }
        C0112c c0112c = new C0112c(i2);
        arrayList.add(-(iS + 1), c0112c);
        return c0112c;
    }

    public final int c(C0112c c0112c) {
        int i2 = c0112c.a;
        return i2 < 0 ? i2 + n() : i2;
    }

    public final void d() {
        int i2 = this.f1837n;
        this.f1837n = i2 + 1;
        if (i2 == 0) {
            this.f1839q.b((m() - this.f1831h) - this.f1843u);
        }
    }

    public final void e(boolean z2) {
        this.f1845w = true;
        if (z2 && this.p.f1858b == 0) {
            w(n());
            x(this.f1826c.length - this.f1835l, this.f1830g);
            int i2 = this.f1834k;
            p053t1.k.a0(this.f1826c, i2, this.f1835l + i2);
            B();
        }
        int[] iArr = this.f1825b;
        int i3 = this.f1830g;
        Object[] objArr = this.f1826c;
        int i4 = this.f1834k;
        ArrayList arrayList = this.f1827d;
        HashMap map = this.f1828e;
        p021i.q qVar = this.f1829f;
        J0 j2 = this.a;
        j2.getClass();
        if (!j2.f1818m) {
            C0114d.U("Unexpected writer close()");
            throw null;
        }
        j2.f1818m = false;
        j2.f1813h = iArr;
        j2.f1814i = i3;
        j2.f1815j = objArr;
        j2.f1816k = i4;
        j2.f1820o = arrayList;
        j2.p = map;
        j2.f1821q = qVar;
    }

    public final int f(int[] iArr, int i2) {
        if (i2 >= m()) {
            return this.f1826c.length - this.f1835l;
        }
        int i3 = C0114d.i(iArr, i2);
        return i3 < 0 ? (this.f1826c.length - this.f1835l) + i3 + 1 : i3;
    }

    public final int g(int i2) {
        return i2 < this.f1834k ? i2 : i2 + this.f1835l;
    }

    public final void i() {
        p021i.w wVar;
        boolean z2 = this.f1837n > 0;
        int i2 = this.f1842t;
        int i3 = this.f1843u;
        int i4 = this.f1844v;
        int iP = p(i4);
        int i5 = this.f1838o;
        int i6 = i2 - i4;
        boolean zM = C0114d.m(this.f1825b, iP);
        Q q2 = this.f1840r;
        if (z2) {
            p021i.q qVar = this.f1841s;
            if (qVar != null && (wVar = (p021i.w) qVar.f(i4)) != null) {
                Object[] objArr = wVar.a;
                int i7 = wVar.f4955b;
                for (int i8 = 0; i8 < i7; i8++) {
                    A(objArr[i8]);
                }
            }
            C0114d.s(this.f1825b, iP, i6);
            C0114d.t(this.f1825b, iP, i5);
            int iA = q2.a();
            if (zM) {
                i5 = 1;
            }
            this.f1838o = iA + i5;
            int iZ = z(this.f1825b, i4);
            this.f1844v = iZ;
            int iN = iZ < 0 ? n() : p(iZ + 1);
            int iF = iN >= 0 ? f(this.f1825b, iN) : 0;
            this.f1832i = iF;
            this.f1833j = iF;
            return;
        }
        if (i2 != i3) {
            C0114d.w("Expected to be at the end of a group");
            throw null;
        }
        int iJ = C0114d.j(this.f1825b, iP);
        int iO = C0114d.o(this.f1825b, iP);
        C0114d.s(this.f1825b, iP, i6);
        C0114d.t(this.f1825b, iP, i5);
        int iA2 = this.p.a();
        this.f1843u = (m() - this.f1831h) - this.f1839q.a();
        this.f1844v = iA2;
        int iZ2 = z(this.f1825b, i4);
        int iA3 = q2.a();
        this.f1838o = iA3;
        if (iZ2 == iA2) {
            this.f1838o = iA3 + (zM ? 0 : i5 - iO);
            return;
        }
        int i9 = i6 - iJ;
        int i10 = zM ? 0 : i5 - iO;
        if (i9 != 0 || i10 != 0) {
            while (iZ2 != 0 && iZ2 != iA2 && (i10 != 0 || i9 != 0)) {
                int iP2 = p(iZ2);
                if (i9 != 0) {
                    C0114d.s(this.f1825b, iP2, C0114d.j(this.f1825b, iP2) + i9);
                }
                if (i10 != 0) {
                    int[] iArr = this.f1825b;
                    C0114d.t(iArr, iP2, C0114d.o(iArr, iP2) + i10);
                }
                if (C0114d.m(this.f1825b, iP2)) {
                    i10 = 0;
                }
                iZ2 = z(this.f1825b, iZ2);
            }
        }
        this.f1838o += i10;
    }

    public final void j() {
        int i2 = this.f1837n;
        if (!(i2 > 0)) {
            C0114d.V("Unbalanced begin/end insert");
            throw null;
        }
        int i3 = i2 - 1;
        this.f1837n = i3;
        if (i3 == 0) {
            if (this.f1840r.f1858b == this.p.f1858b) {
                this.f1843u = (m() - this.f1831h) - this.f1839q.a();
            } else {
                C0114d.w("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i2) {
        boolean z2 = false;
        if (!(this.f1837n <= 0)) {
            C0114d.w("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i3 = this.f1844v;
        if (i3 != i2) {
            if (i2 >= i3 && i2 < this.f1843u) {
                z2 = true;
            }
            if (!z2) {
                C0114d.w("Started group at " + i2 + " must be a subgroup of the group at " + i3);
                throw null;
            }
            int i4 = this.f1842t;
            int i5 = this.f1832i;
            int i6 = this.f1833j;
            this.f1842t = i2;
            K();
            this.f1842t = i4;
            this.f1832i = i5;
            this.f1833j = i6;
        }
    }

    public final void l(int i2, int i3, int i4) {
        if (i2 >= this.f1830g) {
            i2 = -((n() - i2) + 2);
        }
        while (i4 < i3) {
            this.f1825b[(p(i4) * 5) + 2] = i2;
            int iJ = C0114d.j(this.f1825b, p(i4)) + i4;
            l(i4, iJ, i4 + 1);
            i4 = iJ;
        }
    }

    public final int m() {
        return this.f1825b.length / 5;
    }

    public final int n() {
        return m() - this.f1831h;
    }

    public final int o() {
        return this.f1826c.length - this.f1835l;
    }

    public final int p(int i2) {
        return i2 < this.f1830g ? i2 : i2 + this.f1831h;
    }

    public final int q(int i2) {
        return C0114d.j(this.f1825b, p(i2));
    }

    public final boolean r(int i2, int i3) {
        int iM;
        int iQ;
        if (i3 == this.f1844v) {
            iM = this.f1843u;
        } else {
            Q q2 = this.p;
            int i4 = q2.f1858b;
            if (i3 > (i4 > 0 ? q2.a[i4 - 1] : 0)) {
                iQ = q(i3);
            } else {
                int i5 = 0;
                while (true) {
                    if (i5 >= i4) {
                        i5 = -1;
                        break;
                    }
                    if (q2.a[i5] == i3) {
                        break;
                    }
                    i5++;
                }
                if (i5 < 0) {
                    iQ = q(i3);
                } else {
                    iM = (m() - this.f1831h) - this.f1839q.a[i5];
                }
            }
            iM = iQ + i3;
        }
        return i2 > i3 && i2 < iM;
    }

    public final void s(int i2) {
        if (i2 > 0) {
            int i3 = this.f1842t;
            w(i3);
            int i4 = this.f1830g;
            int i5 = this.f1831h;
            int[] iArr = this.f1825b;
            int length = iArr.length / 5;
            int i6 = length - i5;
            if (i5 < i2) {
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                int[] iArr2 = new int[iMax * 5];
                int i7 = iMax - i6;
                p053t1.k.V(iArr, iArr2, 0, 0, i4 * 5);
                p053t1.k.V(iArr, iArr2, (i4 + i7) * 5, (i5 + i4) * 5, length * 5);
                this.f1825b = iArr2;
                i5 = i7;
            }
            int i8 = this.f1843u;
            if (i8 >= i4) {
                this.f1843u = i8 + i2;
            }
            int i9 = i4 + i2;
            this.f1830g = i9;
            this.f1831h = i5 - i2;
            int iH = h(i6 > 0 ? f(this.f1825b, p(i3 + i2)) : 0, this.f1836m >= i4 ? this.f1834k : 0, this.f1835l, this.f1826c.length);
            for (int i10 = i4; i10 < i9; i10++) {
                this.f1825b[(i10 * 5) + 4] = iH;
            }
            int i11 = this.f1836m;
            if (i11 >= i4) {
                this.f1836m = i11 + i2;
            }
        }
    }

    public final void t(int i2, int i3) {
        if (i2 > 0) {
            x(this.f1832i, i3);
            int i4 = this.f1834k;
            int i5 = this.f1835l;
            if (i5 < i2) {
                Object[] objArr = this.f1826c;
                int length = objArr.length;
                int i6 = length - i5;
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i7 = 0; i7 < iMax; i7++) {
                    objArr2[i7] = null;
                }
                int i8 = iMax - i6;
                p053t1.k.W(objArr, objArr2, 0, 0, i4);
                p053t1.k.W(objArr, objArr2, i4 + i8, i5 + i4, length);
                this.f1826c = objArr2;
                i5 = i8;
            }
            int i9 = this.f1833j;
            if (i9 >= i4) {
                this.f1833j = i9 + i2;
            }
            this.f1834k = i4 + i2;
            this.f1835l = i5 - i2;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f1842t + " end=" + this.f1843u + " size = " + n() + " gap=" + this.f1830g + '-' + (this.f1830g + this.f1831h) + ')';
    }

    public final void v(J0 j2, int i2) {
        byte b2 = 0;
        byte b3 = 0;
        boolean z2 = false;
        C0114d.R(this.f1837n > 0);
        if (i2 == 0 && this.f1842t == 0 && this.a.f1814i == 0) {
            int iJ = C0114d.j(j2.f1813h, i2);
            int i3 = j2.f1814i;
            if (iJ == i3) {
                int[] iArr = this.f1825b;
                Object[] objArr = this.f1826c;
                ArrayList arrayList = this.f1827d;
                HashMap map = this.f1828e;
                p021i.q qVar = this.f1829f;
                int[] iArr2 = j2.f1813h;
                Object[] objArr2 = j2.f1815j;
                int i4 = j2.f1816k;
                HashMap map2 = j2.p;
                p021i.q qVar2 = j2.f1821q;
                this.f1825b = iArr2;
                this.f1826c = objArr2;
                this.f1827d = j2.f1820o;
                this.f1830g = i3;
                this.f1831h = (iArr2.length / 5) - i3;
                this.f1834k = i4;
                this.f1835l = objArr2.length - i4;
                this.f1836m = i3;
                this.f1828e = map2;
                this.f1829f = qVar2;
                j2.f1813h = iArr;
                j2.f1814i = b3 == true ? 1 : 0;
                j2.f1815j = objArr;
                j2.f1816k = b2 == true ? 1 : 0;
                j2.f1820o = arrayList;
                j2.p = map;
                j2.f1821q = qVar;
                return;
            }
        }
        L0 l0D = j2.d();
        try {
            C0114d.J(l0D, i2, this, true, true, false);
        } finally {
            l0D.e(z2);
        }
    }

    public final void w(int i2) {
        C0112c c0112c;
        int i3;
        C0112c c0112c2;
        int i4;
        int i5;
        int i6 = this.f1831h;
        int i7 = this.f1830g;
        if (i7 != i2) {
            if (!this.f1827d.isEmpty()) {
                int iM = m() - this.f1831h;
                if (i7 < i2) {
                    for (int iN = C0114d.n(this.f1827d, i7, iM); iN < this.f1827d.size() && (i4 = (c0112c2 = (C0112c) this.f1827d.get(iN)).a) < 0 && (i5 = i4 + iM) < i2; iN++) {
                        c0112c2.a = i5;
                    }
                } else {
                    for (int iN2 = C0114d.n(this.f1827d, i2, iM); iN2 < this.f1827d.size() && (i3 = (c0112c = (C0112c) this.f1827d.get(iN2)).a) >= 0; iN2++) {
                        c0112c.a = -(iM - i3);
                    }
                }
            }
            if (i6 > 0) {
                int[] iArr = this.f1825b;
                int i8 = i2 * 5;
                int i9 = i6 * 5;
                int i10 = i7 * 5;
                if (i2 < i7) {
                    p053t1.k.V(iArr, iArr, i9 + i8, i8, i10);
                } else {
                    p053t1.k.V(iArr, iArr, i10, i10 + i9, i8 + i9);
                }
            }
            if (i2 < i7) {
                i7 = i2 + i6;
            }
            int iM2 = m();
            C0114d.R(i7 < iM2);
            while (i7 < iM2) {
                int iP = C0114d.p(this.f1825b, i7);
                int iN3 = iP > -2 ? iP : (n() + iP) - (-2);
                if (iN3 >= i2) {
                    iN3 = -((n() - iN3) - (-2));
                }
                if (iN3 != iP) {
                    this.f1825b[(i7 * 5) + 2] = iN3;
                }
                i7++;
                if (i7 == i2) {
                    i7 += i6;
                }
            }
        }
        this.f1830g = i2;
    }

    public final void x(int i2, int i3) {
        int i4 = this.f1835l;
        int i5 = this.f1834k;
        int i6 = this.f1836m;
        if (i5 != i2) {
            Object[] objArr = this.f1826c;
            if (i2 < i5) {
                p053t1.k.W(objArr, objArr, i2 + i4, i2, i5);
            } else {
                p053t1.k.W(objArr, objArr, i5, i5 + i4, i2 + i4);
            }
        }
        int iMin = Math.min(i3 + 1, n());
        if (i6 != iMin) {
            int length = this.f1826c.length - i4;
            if (iMin < i6) {
                int iP = p(iMin);
                int iP2 = p(i6);
                int i7 = this.f1830g;
                while (iP < iP2) {
                    int i8 = C0114d.i(this.f1825b, iP);
                    if (i8 < 0) {
                        C0114d.w("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    this.f1825b[(iP * 5) + 4] = -((length - i8) + 1);
                    iP++;
                    if (iP == i7) {
                        iP += this.f1831h;
                    }
                }
            } else {
                int iP3 = p(i6);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int i9 = C0114d.i(this.f1825b, iP3);
                    if (i9 >= 0) {
                        C0114d.w("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    this.f1825b[(iP3 * 5) + 4] = i9 + length + 1;
                    iP3++;
                    if (iP3 == this.f1830g) {
                        iP3 += this.f1831h;
                    }
                }
            }
            this.f1836m = iMin;
        }
        this.f1834k = i2;
    }

    public final Object y(int i2) {
        int iP = p(i2);
        if (C0114d.m(this.f1825b, iP)) {
            return this.f1826c[g(f(this.f1825b, iP))];
        }
        return null;
    }

    public final int z(int[] iArr, int i2) {
        int iP = C0114d.p(iArr, p(i2));
        return iP > -2 ? iP : n() + iP + 2;
    }
}
