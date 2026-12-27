package N;

import J.C0114d;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p053t1.g implements Collection, G1.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f2301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f2302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f2303j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2304k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Q.b f2305l = new Q.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object[] f2306m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object[] f2307n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2308o;

    public g(c cVar, Object[] objArr, Object[] objArr2, int i2) {
        this.f2301h = cVar;
        this.f2302i = objArr;
        this.f2303j = objArr2;
        this.f2304k = i2;
        this.f2306m = objArr;
        this.f2307n = objArr2;
        this.f2308o = cVar.size();
    }

    public static void d(Object[] objArr, int i2, Iterator it) {
        while (i2 < 32 && it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
    }

    public final Object A(Object[] objArr, int i2, int i3, int i4) {
        int i5 = this.f2308o - i2;
        if (i5 == 1) {
            Object obj = this.f2307n[0];
            q(objArr, i2, i3);
            return obj;
        }
        Object[] objArr2 = this.f2307n;
        Object obj2 = objArr2[i4];
        Object[] objArrK = k(objArr2);
        p053t1.k.W(objArr2, objArrK, i4, i4 + 1, i5);
        objArrK[i5 - 1] = null;
        this.f2306m = objArr;
        this.f2307n = objArrK;
        this.f2308o = (i2 + i5) - 1;
        this.f2304k = i3;
        return obj2;
    }

    public final int B() {
        int i2 = this.f2308o;
        if (i2 <= 32) {
            return 0;
        }
        return (i2 - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i2, int i3, Object obj, e eVar) {
        int iH = K1.j.H(i3, i2);
        Object[] objArrK = k(objArr);
        if (i2 != 0) {
            Object obj2 = objArrK[iH];
            F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK[iH] = C((Object[]) obj2, i2 - 5, i3, obj, eVar);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        eVar.f2296h = objArrK[iH];
        objArrK[iH] = obj;
        return objArrK;
    }

    public final void D(Collection collection, int i2, Object[] objArr, int i3, Object[][] objArr2, int i4, Object[] objArr3) {
        Object[] objArrM;
        if (i4 < 1) {
            C0114d.U("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrK = k(objArr);
        objArr2[0] = objArrK;
        int i5 = i2 & 31;
        int size = ((collection.size() + i2) - 1) & 31;
        int i6 = (i3 - i5) + size;
        if (i6 < 32) {
            p053t1.k.W(objArrK, objArr3, size + 1, i5, i3);
        } else {
            int i7 = i6 - 31;
            if (i4 == 1) {
                objArrM = objArrK;
            } else {
                objArrM = m();
                i4--;
                objArr2[i4] = objArrM;
            }
            int i8 = i3 - i7;
            p053t1.k.W(objArrK, objArr3, 0, i8, i3);
            p053t1.k.W(objArrK, objArrM, size + 1, i5, i8);
            objArr3 = objArrM;
        }
        Iterator it = collection.iterator();
        d(objArrK, i5, it);
        for (int i9 = 1; i9 < i4; i9++) {
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            objArr2[i9] = objArrM2;
        }
        d(objArr3, 0, it);
    }

    public final int E() {
        int i2 = this.f2308o;
        return i2 <= 32 ? i2 : i2 - ((i2 - 1) & (-32));
    }

    @Override // p053t1.g
    public final int a() {
        return this.f2308o;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        K1.j.m(i2, a());
        if (i2 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i2 >= iB) {
            h(this.f2306m, i2 - iB, obj);
            return;
        }
        e eVar = new e((Object) null);
        Object[] objArr = this.f2306m;
        F1.j.b(objArr);
        h(g(objArr, this.f2304k, i2, obj, eVar), 0, eVar.f2296h);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        Object[] objArrM;
        K1.j.m(i2, this.f2308o);
        if (i2 == this.f2308o) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i3 = (i2 >> 5) << 5;
        int size = ((collection.size() + (this.f2308o - i3)) - 1) / 32;
        if (size == 0) {
            int i4 = i2 & 31;
            int size2 = ((collection.size() + i2) - 1) & 31;
            Object[] objArr = this.f2307n;
            Object[] objArrK = k(objArr);
            p053t1.k.W(objArr, objArrK, size2 + 1, i4, E());
            d(objArrK, i4, collection.iterator());
            this.f2307n = objArrK;
            this.f2308o = collection.size() + this.f2308o;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iE = E();
        int size3 = collection.size() + this.f2308o;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i2 >= B()) {
            objArrM = m();
            D(collection, i2, this.f2307n, iE, objArr2, size, objArrM);
        } else if (size3 > iE) {
            int i5 = size3 - iE;
            objArrM = l(i5, this.f2307n);
            f(collection, i2, i5, objArr2, size, objArrM);
        } else {
            Object[] objArr3 = this.f2307n;
            objArrM = m();
            int i6 = iE - size3;
            p053t1.k.W(objArr3, objArrM, 0, i6, iE);
            int i7 = 32 - i6;
            Object[] objArrL = l(i7, this.f2307n);
            int i8 = size - 1;
            objArr2[i8] = objArrL;
            f(collection, i2, i7, objArr2, i8, objArrL);
        }
        this.f2306m = s(this.f2306m, i3, objArr2);
        this.f2307n = objArrM;
        this.f2308o = collection.size() + this.f2308o;
        return true;
    }

    @Override // p053t1.g
    public final Object b(int i2) {
        K1.j.l(i2, a());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i2 >= iB) {
            return A(this.f2306m, iB, this.f2304k, i2 - iB);
        }
        e eVar = new e(this.f2307n[0]);
        Object[] objArr = this.f2306m;
        F1.j.b(objArr);
        A(z(objArr, this.f2304k, i2, eVar), iB, this.f2304k, 0);
        return eVar.f2296h;
    }

    public final c c() {
        c fVar;
        Object[] objArr = this.f2306m;
        if (objArr == this.f2302i && this.f2307n == this.f2303j) {
            fVar = this.f2301h;
        } else {
            this.f2305l = new Q.b();
            this.f2302i = objArr;
            Object[] objArr2 = this.f2307n;
            this.f2303j = objArr2;
            if (objArr != null) {
                F1.j.b(objArr);
                fVar = new f(objArr, this.f2307n, a(), this.f2304k);
            } else if (objArr2.length == 0) {
                fVar = j.f2315i;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f2307n, a());
                F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
                fVar = new j(objArrCopyOf);
            }
        }
        this.f2301h = fVar;
        return fVar;
    }

    public final int e() {
        return ((AbstractList) this).modCount;
    }

    public final void f(Collection collection, int i2, int i3, Object[][] objArr, int i4, Object[] objArr2) {
        if (this.f2306m == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i5 = i2 >> 5;
        a aVarJ = j(B() >> 5);
        int i6 = i4;
        Object[] objArrL = objArr2;
        while (aVarJ.f2290h - 1 != i5) {
            Object[] objArr3 = (Object[]) aVarJ.previous();
            p053t1.k.W(objArr3, objArrL, 0, 32 - i3, 32);
            objArrL = l(i3, objArr3);
            i6--;
            objArr[i6] = objArrL;
        }
        Object[] objArr4 = (Object[]) aVarJ.previous();
        int iB = i4 - (((B() >> 5) - 1) - i5);
        if (iB < i4) {
            objArr2 = objArr[iB];
            F1.j.b(objArr2);
        }
        D(collection, i2, objArr4, 32, objArr, iB, objArr2);
    }

    public final Object[] g(Object[] objArr, int i2, int i3, Object obj, e eVar) {
        Object obj2;
        int iH = K1.j.H(i3, i2);
        if (i2 == 0) {
            eVar.f2296h = objArr[31];
            Object[] objArrK = k(objArr);
            p053t1.k.W(objArr, objArrK, iH + 1, iH, 31);
            objArrK[iH] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        Object obj3 = objArrK2[iH];
        F1.j.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iH] = g((Object[]) obj3, i4, i3, obj, eVar);
        while (true) {
            iH++;
            if (iH >= 32 || (obj2 = objArrK2[iH]) == null) {
                break;
            }
            objArrK2[iH] = g((Object[]) obj2, i4, 0, eVar.f2296h, eVar);
        }
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        K1.j.l(i2, a());
        if (B() <= i2) {
            objArr = this.f2307n;
        } else {
            Object[] objArr2 = this.f2306m;
            F1.j.b(objArr2);
            for (int i3 = this.f2304k; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[K1.j.H(i2, i3)];
                F1.j.c(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    public final void h(Object[] objArr, int i2, Object obj) {
        int iE = E();
        Object[] objArrK = k(this.f2307n);
        if (iE < 32) {
            p053t1.k.W(this.f2307n, objArrK, i2 + 1, i2, iE);
            objArrK[i2] = obj;
            this.f2306m = objArr;
            this.f2307n = objArrK;
            this.f2308o++;
            return;
        }
        Object[] objArr2 = this.f2307n;
        Object obj2 = objArr2[31];
        p053t1.k.W(objArr2, objArrK, i2 + 1, i2, 31);
        objArrK[i2] = obj;
        t(objArr, objArrK, n(obj2));
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f2305l;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final a j(int i2) {
        Object[] objArr = this.f2306m;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int iB = B() >> 5;
        K1.j.m(i2, iB);
        int i3 = this.f2304k;
        return i3 == 0 ? new d(objArr, i2) : new k(objArr, i2, iB, i3 / 5);
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] objArrM = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        p053t1.k.Y(objArr, objArrM, 0, length, 6);
        return objArrM;
    }

    public final Object[] l(int i2, Object[] objArr) {
        if (i(objArr)) {
            p053t1.k.W(objArr, objArr, i2, 0, 32 - i2);
            return objArr;
        }
        Object[] objArrM = m();
        p053t1.k.W(objArr, objArrM, i2, 0, 32 - i2);
        return objArrM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        K1.j.m(i2, a());
        return new i(this, i2);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f2305l;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f2305l;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i2, int i3) {
        if (!(i3 >= 0)) {
            C0114d.U("shift should be positive");
            throw null;
        }
        if (i3 == 0) {
            return objArr;
        }
        int iH = K1.j.H(i2, i3);
        Object obj = objArr[iH];
        F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objO = o((Object[]) obj, i2, i3 - 5);
        if (iH < 31) {
            int i4 = iH + 1;
            if (objArr[i4] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArrM = m();
                p053t1.k.W(objArr, objArrM, 0, 0, i4);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iH]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iH] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i2, int i3, e eVar) {
        Object[] objArrP;
        int iH = K1.j.H(i3 - 1, i2);
        if (i2 == 5) {
            eVar.f2296h = objArr[iH];
            objArrP = null;
        } else {
            Object obj = objArr[iH];
            F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrP = p((Object[]) obj, i2 - 5, i3, eVar);
        }
        if (objArrP == null && iH == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iH] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i2, int i3) {
        if (i3 == 0) {
            this.f2306m = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f2307n = objArr;
            this.f2308o = i2;
            this.f2304k = i3;
            return;
        }
        e eVar = new e((Object) null);
        F1.j.b(objArr);
        Object[] objArrP = p(objArr, i3, i2, eVar);
        F1.j.b(objArrP);
        Object obj = eVar.f2296h;
        F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f2307n = (Object[]) obj;
        this.f2308o = i2;
        if (objArrP[1] == null) {
            this.f2306m = (Object[]) objArrP[0];
            this.f2304k = i3 - 5;
        } else {
            this.f2306m = objArrP;
            this.f2304k = i3;
        }
    }

    public final Object[] r(Object[] objArr, int i2, int i3, Iterator it) {
        if (!it.hasNext()) {
            C0114d.U("invalid buffersIterator");
            throw null;
        }
        if (!(i3 >= 0)) {
            C0114d.U("negative shift");
            throw null;
        }
        if (i3 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iH = K1.j.H(i2, i3);
        int i4 = i3 - 5;
        objArrK[iH] = r((Object[]) objArrK[iH], i2, i4, it);
        while (true) {
            iH++;
            if (iH >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iH] = r((Object[]) objArrK[iH], 0, i4, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new b(1, collection));
    }

    public final Object[] s(Object[] objArr, int i2, Object[][] objArr2) {
        F1.a aVar = new F1.a(objArr2, 0);
        int i3 = i2 >> 5;
        int i4 = this.f2304k;
        Object[] objArrR = i3 < (1 << i4) ? r(objArr, i2, i4, aVar) : k(objArr);
        while (aVar.hasNext()) {
            this.f2304k += 5;
            objArrR = n(objArrR);
            int i5 = this.f2304k;
            r(objArrR, 1 << i5, i5, aVar);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        K1.j.l(i2, a());
        if (B() > i2) {
            e eVar = new e((Object) null);
            Object[] objArr = this.f2306m;
            F1.j.b(objArr);
            this.f2306m = C(objArr, this.f2304k, i2, obj, eVar);
            return eVar.f2296h;
        }
        Object[] objArrK = k(this.f2307n);
        if (objArrK != this.f2307n) {
            ((AbstractList) this).modCount++;
        }
        int i3 = i2 & 31;
        Object obj2 = objArrK[i3];
        objArrK[i3] = obj;
        this.f2307n = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i2 = this.f2308o;
        int i3 = i2 >> 5;
        int i4 = this.f2304k;
        if (i3 > (1 << i4)) {
            this.f2306m = u(this.f2304k + 5, n(objArr), objArr2);
            this.f2307n = objArr3;
            this.f2304k += 5;
            this.f2308o++;
            return;
        }
        if (objArr == null) {
            this.f2306m = objArr2;
            this.f2307n = objArr3;
            this.f2308o = i2 + 1;
        } else {
            this.f2306m = u(i4, objArr, objArr2);
            this.f2307n = objArr3;
            this.f2308o++;
        }
    }

    public final Object[] u(int i2, Object[] objArr, Object[] objArr2) {
        int iH = K1.j.H(a() - 1, i2);
        Object[] objArrK = k(objArr);
        if (i2 == 5) {
            objArrK[iH] = objArr2;
        } else {
            objArrK[iH] = u(i2 - 5, (Object[]) objArrK[iH], objArr2);
        }
        return objArrK;
    }

    public final int v(E1.c cVar, Object[] objArr, int i2, int i3, e eVar, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = eVar.f2296h;
        F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj2 = objArr[i4];
            if (!((Boolean) cVar.k(obj2)).booleanValue()) {
                if (i3 == 32) {
                    objArrM = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i3 = 0;
                }
                objArrM[i3] = obj2;
                i3++;
            }
        }
        eVar.f2296h = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i3;
    }

    public final int w(E1.c cVar, Object[] objArr, int i2, e eVar) {
        Object[] objArrK = objArr;
        int i3 = i2;
        boolean z2 = false;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) cVar.k(obj)).booleanValue()) {
                if (!z2) {
                    objArrK = k(objArr);
                    z2 = true;
                    i3 = i4;
                }
            } else if (z2) {
                objArrK[i3] = obj;
                i3++;
            }
        }
        eVar.f2296h = objArrK;
        return i3;
    }

    public final int x(E1.c cVar, int i2, e eVar) {
        int iW = w(cVar, this.f2307n, i2, eVar);
        if (iW == i2) {
            return i2;
        }
        Object obj = eVar.f2296h;
        F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i2, (Object) null);
        this.f2307n = objArr;
        this.f2308o -= i2 - iW;
        return iW;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    public final boolean y(E1.c cVar) {
        Object[] objArrR;
        int i2;
        int iE = E();
        Object[] objArrO = null;
        e eVar = new e((Object) null);
        boolean z2 = false;
        if (this.f2306m != null) {
            a aVarJ = j(0);
            int i3 = 32;
            int iW = 32;
            while (iW == 32 && aVarJ.hasNext()) {
                iW = w(cVar, (Object[]) aVarJ.next(), 32, eVar);
            }
            if (iW == 32) {
                int iX = x(cVar, iE, eVar);
                if (iX == 0) {
                    q(this.f2306m, this.f2308o, this.f2304k);
                }
                if (iX != iE) {
                    z2 = true;
                }
            } else {
                int i4 = (aVarJ.f2290h - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (aVarJ.hasNext()) {
                    iV = v(cVar, (Object[]) aVarJ.next(), 32, iV, eVar, arrayList2, arrayList);
                    i4 = i4;
                    i3 = i3;
                }
                int i5 = i4;
                int iV2 = v(cVar, this.f2307n, iE, iV, eVar, arrayList2, arrayList);
                Object obj = eVar.f2296h;
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, i3, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrR = this.f2306m;
                    F1.j.b(objArrR);
                } else {
                    objArrR = r(this.f2306m, i5, this.f2304k, arrayList.iterator());
                }
                int size = i5 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C0114d.U("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f2304k = 0;
                } else {
                    int i6 = size - 1;
                    while (true) {
                        i2 = this.f2304k;
                        if ((i6 >> i2) != 0) {
                            break;
                        }
                        this.f2304k = i2 - 5;
                        Object[] objArr2 = objArrR[0];
                        F1.j.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i6, i2);
                }
                this.f2306m = objArrO;
                this.f2307n = objArr;
                this.f2308o = size + iV2;
                z2 = true;
            }
        } else if (x(cVar, iE, eVar) != iE) {
            z2 = true;
        }
        if (z2) {
            ((AbstractList) this).modCount++;
        }
        return z2;
    }

    public final Object[] z(Object[] objArr, int i2, int i3, e eVar) {
        int iH = K1.j.H(i3, i2);
        if (i2 == 0) {
            Object obj = objArr[iH];
            Object[] objArrK = k(objArr);
            p053t1.k.W(objArr, objArrK, iH, iH + 1, 32);
            objArrK[31] = eVar.f2296h;
            eVar.f2296h = obj;
            return objArrK;
        }
        int iH2 = objArr[31] == null ? K1.j.H(B() - 1, i2) : 31;
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        int i5 = iH + 1;
        if (i5 <= iH2) {
            while (true) {
                Object obj2 = objArrK2[iH2];
                F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrK2[iH2] = z((Object[]) obj2, i4, 0, eVar);
                if (iH2 == i5) {
                    break;
                }
                iH2--;
            }
        }
        Object obj3 = objArrK2[iH];
        F1.j.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iH] = z((Object[]) obj3, i4, i3, eVar);
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE = E();
        if (iE < 32) {
            Object[] objArrK = k(this.f2307n);
            objArrK[iE] = obj;
            this.f2307n = objArrK;
            this.f2308o = a() + 1;
        } else {
            t(this.f2306m, this.f2307n, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        Iterator it = collection.iterator();
        if (32 - iE >= collection.size()) {
            Object[] objArrK = k(this.f2307n);
            d(objArrK, iE, it);
            this.f2307n = objArrK;
            this.f2308o = collection.size() + this.f2308o;
        } else {
            int size = ((collection.size() + iE) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrK2 = k(this.f2307n);
            d(objArrK2, iE, it);
            objArr[0] = objArrK2;
            for (int i2 = 1; i2 < size; i2++) {
                Object[] objArrM = m();
                d(objArrM, 0, it);
                objArr[i2] = objArrM;
            }
            this.f2306m = s(this.f2306m, B(), objArr);
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            this.f2307n = objArrM2;
            this.f2308o = collection.size() + this.f2308o;
        }
        return true;
    }
}
