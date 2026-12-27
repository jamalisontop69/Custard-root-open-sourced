package N;

import J.C0114d;
import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f2297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f2298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2300k;

    public f(Object[] objArr, Object[] objArr2, int i2, int i3) {
        this.f2297h = objArr;
        this.f2298i = objArr2;
        this.f2299j = i2;
        this.f2300k = i3;
        if (a() > 32) {
            int length = objArr2.length;
            return;
        }
        C0114d.U("Trie-based persistent vector should have at least 33 elements, got " + a());
        throw null;
    }

    public static Object[] j(Object[] objArr, int i2, int i3, Object obj, e eVar) {
        Object[] objArrCopyOf;
        int iH = K1.j.H(i3, i2);
        if (i2 == 0) {
            if (iH == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
            }
            p053t1.k.W(objArr, objArrCopyOf, iH + 1, iH, 31);
            eVar.f2296h = objArr[31];
            objArrCopyOf[iH] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        F1.j.d(objArrCopyOf2, "copyOf(this, newSize)");
        int i4 = i2 - 5;
        Object obj2 = objArr[iH];
        F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iH] = j((Object[]) obj2, i4, i3, obj, eVar);
        while (true) {
            iH++;
            if (iH >= 32 || objArrCopyOf2[iH] == null) {
                break;
            }
            Object obj3 = objArr[iH];
            F1.j.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iH] = j((Object[]) obj3, i4, 0, eVar.f2296h, eVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] l(Object[] objArr, int i2, int i3, e eVar) {
        Object[] objArrL;
        int iH = K1.j.H(i3, i2);
        if (i2 == 5) {
            eVar.f2296h = objArr[iH];
            objArrL = null;
        } else {
            Object obj = objArr[iH];
            F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrL = l((Object[]) obj, i2 - 5, i3, eVar);
        }
        if (objArrL == null && iH == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iH] = objArrL;
        return objArrCopyOf;
    }

    public static Object[] r(Object[] objArr, int i2, int i3, Object obj) {
        int iH = K1.j.H(i3, i2);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        if (i2 == 0) {
            objArrCopyOf[iH] = obj;
        } else {
            Object obj2 = objArrCopyOf[iH];
            F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iH] = r((Object[]) obj2, i2 - 5, i3, obj);
        }
        return objArrCopyOf;
    }

    @Override // p053t1.b
    public final int a() {
        return this.f2299j;
    }

    @Override // N.c
    public final c b(int i2, Object obj) {
        int i3 = this.f2299j;
        K1.j.m(i2, i3);
        if (i2 == i3) {
            return c(obj);
        }
        int iQ = q();
        Object[] objArr = this.f2297h;
        if (i2 >= iQ) {
            return k(objArr, i2 - iQ, obj);
        }
        e eVar = new e((Object) null);
        return k(j(objArr, this.f2300k, i2, obj, eVar), 0, eVar.f2296h);
    }

    @Override // N.c
    public final c c(Object obj) {
        int iQ = q();
        int i2 = this.f2299j;
        int i3 = i2 - iQ;
        Object[] objArr = this.f2297h;
        Object[] objArr2 = this.f2298i;
        if (i3 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return m(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i3] = obj;
        return new f(objArr, objArrCopyOf, i2 + 1, this.f2300k);
    }

    @Override // N.c
    public final c f(b bVar) {
        g gVarE = e();
        gVarE.y(bVar);
        return gVarE.c();
    }

    @Override // N.c
    public final c g(int i2) {
        K1.j.l(i2, this.f2299j);
        int iQ = q();
        Object[] objArr = this.f2297h;
        int i3 = this.f2300k;
        return i2 >= iQ ? p(objArr, iQ, i3, i2 - iQ) : p(o(objArr, i3, i2, new e(this.f2298i[0])), iQ, i3, 0);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        K1.j.l(i2, a());
        if (q() <= i2) {
            objArr = this.f2298i;
        } else {
            Object[] objArr2 = this.f2297h;
            for (int i3 = this.f2300k; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[K1.j.H(i2, i3)];
                F1.j.c(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // N.c
    public final c h(int i2, Object obj) {
        int i3 = this.f2299j;
        K1.j.l(i2, i3);
        int iQ = q();
        Object[] objArr = this.f2297h;
        Object[] objArr2 = this.f2298i;
        int i4 = this.f2300k;
        if (iQ > i2) {
            return new f(r(objArr, i4, i2, obj), objArr2, i3, i4);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i2 & 31] = obj;
        return new f(objArr, objArrCopyOf, i3, i4);
    }

    @Override // N.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final g e() {
        return new g(this, this.f2297h, this.f2298i, this.f2300k);
    }

    public final f k(Object[] objArr, int i2, Object obj) {
        int iQ = q();
        int i3 = this.f2299j;
        int i4 = i3 - iQ;
        Object[] objArr2 = this.f2298i;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        if (i4 < 32) {
            p053t1.k.W(objArr2, objArrCopyOf, i2 + 1, i2, i4);
            objArrCopyOf[i2] = obj;
            return new f(objArr, objArrCopyOf, i3 + 1, this.f2300k);
        }
        Object obj2 = objArr2[31];
        p053t1.k.W(objArr2, objArrCopyOf, i2 + 1, i2, i4 - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m(objArr, objArrCopyOf, objArr3);
    }

    @Override // p053t1.e, java.util.List
    public final ListIterator listIterator(int i2) {
        K1.j.m(i2, a());
        return new h(this.f2297h, this.f2298i, i2, a(), (this.f2300k / 5) + 1);
    }

    public final f m(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i2 = this.f2299j;
        int i3 = i2 >> 5;
        int i4 = this.f2300k;
        if (i3 <= (1 << i4)) {
            return new f(n(i4, objArr, objArr2), objArr3, i2 + 1, i4);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i5 = i4 + 5;
        return new f(n(i5, objArr4, objArr2), objArr3, i2 + 1, i5);
    }

    public final Object[] n(int i2, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iH = K1.j.H(a() - 1, i2);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i2 == 5) {
            objArrCopyOf[iH] = objArr2;
        } else {
            objArrCopyOf[iH] = n(i2 - 5, (Object[]) objArrCopyOf[iH], objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] o(Object[] objArr, int i2, int i3, e eVar) {
        Object[] objArrCopyOf;
        int iH = K1.j.H(i3, i2);
        if (i2 == 0) {
            if (iH == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
            }
            p053t1.k.W(objArr, objArrCopyOf, iH, iH + 1, 32);
            objArrCopyOf[31] = eVar.f2296h;
            eVar.f2296h = objArr[iH];
            return objArrCopyOf;
        }
        int iH2 = objArr[31] == null ? K1.j.H(q() - 1, i2) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        F1.j.d(objArrCopyOf2, "copyOf(this, newSize)");
        int i4 = i2 - 5;
        int i5 = iH + 1;
        if (i5 <= iH2) {
            while (true) {
                Object obj = objArrCopyOf2[iH2];
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iH2] = o((Object[]) obj, i4, 0, eVar);
                if (iH2 == i5) {
                    break;
                }
                iH2--;
            }
        }
        Object obj2 = objArrCopyOf2[iH];
        F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iH] = o((Object[]) obj2, i4, i3, eVar);
        return objArrCopyOf2;
    }

    public final c p(Object[] objArr, int i2, int i3, int i4) {
        f fVar;
        int i5 = this.f2299j - i2;
        if (i5 != 1) {
            Object[] objArr2 = this.f2298i;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
            int i6 = i5 - 1;
            if (i4 < i6) {
                p053t1.k.W(objArr2, objArrCopyOf, i4, i4 + 1, i5);
            }
            objArrCopyOf[i6] = null;
            return new f(objArr, objArrCopyOf, (i2 + i5) - 1, i3);
        }
        if (i3 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                F1.j.d(objArr, "copyOf(this, newSize)");
            }
            return new j(objArr);
        }
        e eVar = new e((Object) null);
        Object[] objArrL = l(objArr, i3, i2 - 1, eVar);
        F1.j.b(objArrL);
        Object obj = eVar.f2296h;
        F1.j.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrL[1] == null) {
            Object obj2 = objArrL[0];
            F1.j.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            fVar = new f((Object[]) obj2, objArr3, i2, i3 - 5);
        } else {
            fVar = new f(objArrL, objArr3, i2, i3);
        }
        return fVar;
    }

    public final int q() {
        return (this.f2299j - 1) & (-32);
    }
}
