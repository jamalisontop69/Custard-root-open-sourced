package O;

import J.C0114d;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f2369e = new n(0, 0, new Object[0], null);
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q.b f2371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f2372d;

    public n(int i2, int i3, Object[] objArr, Q.b bVar) {
        this.a = i2;
        this.f2370b = i3;
        this.f2371c = bVar;
        this.f2372d = objArr;
    }

    public static n j(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, int i4, Q.b bVar) {
        if (i4 > 30) {
            return new n(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iG = H1.a.G(i2, i4);
        int iG2 = H1.a.G(i3, i4);
        if (iG != iG2) {
            return new n((1 << iG) | (1 << iG2), 0, iG < iG2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new n(0, 1 << iG, new Object[]{j(i2, obj, obj2, i3, obj3, obj4, i4 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i2, int i3, int i4, Object obj, Object obj2, int i5, Q.b bVar) {
        Object obj3 = this.f2372d[i2];
        n nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i2), i4, obj, obj2, i5 + 5, bVar);
        int iT = t(i3);
        int i6 = iT + 1;
        Object[] objArr = this.f2372d;
        Object[] objArr2 = new Object[objArr.length - 1];
        p053t1.k.Y(objArr, objArr2, 0, i2, 6);
        p053t1.k.W(objArr, objArr2, i2, i2 + 2, i6);
        objArr2[iT - 1] = nVarJ;
        p053t1.k.W(objArr, objArr2, iT, i6, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f2370b == 0) {
            return this.f2372d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.f2372d.length;
        for (int i2 = iBitCount * 2; i2 < length; i2++) {
            iBitCount += s(i2).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        I1.b bVarR = K1.j.R(K1.j.T(0, this.f2372d.length));
        int i2 = bVarR.f1720h;
        int i3 = bVarR.f1721i;
        int i4 = bVarR.f1722j;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (!F1.j.a(obj, this.f2372d[i2])) {
                if (i2 != i3) {
                    i2 += i4;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i2, int i3, Object obj) {
        int iG = 1 << H1.a.G(i2, i3);
        if (h(iG)) {
            return F1.j.a(obj, this.f2372d[f(iG)]);
        }
        if (!i(iG)) {
            return false;
        }
        n nVarS = s(t(iG));
        return i3 == 30 ? nVarS.c(obj) : nVarS.d(i2, i3 + 5, obj);
    }

    public final boolean e(n nVar) {
        if (this == nVar) {
            return true;
        }
        if (this.f2370b != nVar.f2370b || this.a != nVar.a) {
            return false;
        }
        int length = this.f2372d.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f2372d[i2] != nVar.f2372d[i2]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i2) {
        return Integer.bitCount(this.a & (i2 - 1)) * 2;
    }

    public final Object g(int i2, int i3, Object obj) {
        int iG = 1 << H1.a.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            if (F1.j.a(obj, this.f2372d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iG)) {
            return null;
        }
        n nVarS = s(t(iG));
        if (i3 != 30) {
            return nVarS.g(i2, i3 + 5, obj);
        }
        I1.b bVarR = K1.j.R(K1.j.T(0, nVarS.f2372d.length));
        int i4 = bVarR.f1720h;
        int i5 = bVarR.f1721i;
        int i6 = bVarR.f1722j;
        if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
            return null;
        }
        while (!F1.j.a(obj, nVarS.f2372d[i4])) {
            if (i4 == i5) {
                return null;
            }
            i4 += i6;
        }
        return nVarS.x(i4);
    }

    public final boolean h(int i2) {
        return (this.a & i2) != 0;
    }

    public final boolean i(int i2) {
        return (this.f2370b & i2) != 0;
    }

    public final n k(int i2, R.c cVar) {
        cVar.getClass();
        cVar.e(cVar.f2601l - 1);
        cVar.f2599j = x(i2);
        Object[] objArr = this.f2372d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f2371c != cVar.f2597h) {
            return new n(0, 0, H1.a.i(i2, objArr), cVar.f2597h);
        }
        this.f2372d = H1.a.i(i2, objArr);
        return this;
    }

    public final n l(int i2, Object obj, Object obj2, int i3, R.c cVar) {
        n nVarL;
        int iG = 1 << H1.a.G(i2, i3);
        boolean zH = h(iG);
        Q.b bVar = this.f2371c;
        if (zH) {
            int iF = f(iG);
            if (!F1.j.a(obj, this.f2372d[iF])) {
                cVar.getClass();
                cVar.e(cVar.f2601l + 1);
                Q.b bVar2 = cVar.f2597h;
                if (bVar != bVar2) {
                    return new n(this.a ^ iG, this.f2370b | iG, a(iF, iG, i2, obj, obj2, i3, bVar2), bVar2);
                }
                this.f2372d = a(iF, iG, i2, obj, obj2, i3, bVar2);
                this.a ^= iG;
                this.f2370b |= iG;
                return this;
            }
            cVar.f2599j = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == cVar.f2597h) {
                this.f2372d[iF + 1] = obj2;
                return this;
            }
            cVar.f2600k++;
            Object[] objArr = this.f2372d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            F1.j.d(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new n(this.a, this.f2370b, objArrCopyOf, cVar.f2597h);
        }
        if (!i(iG)) {
            cVar.getClass();
            cVar.e(cVar.f2601l + 1);
            Q.b bVar3 = cVar.f2597h;
            int iF2 = f(iG);
            if (bVar != bVar3) {
                return new n(this.a | iG, this.f2370b, H1.a.g(this.f2372d, iF2, obj, obj2), bVar3);
            }
            this.f2372d = H1.a.g(this.f2372d, iF2, obj, obj2);
            this.a |= iG;
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            I1.b bVarR = K1.j.R(K1.j.T(0, nVarS.f2372d.length));
            int i4 = bVarR.f1720h;
            int i5 = bVarR.f1721i;
            int i6 = bVarR.f1722j;
            if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
                cVar.getClass();
                cVar.e(cVar.f2601l + 1);
                nVarL = new n(0, 0, H1.a.g(nVarS.f2372d, 0, obj, obj2), cVar.f2597h);
            } else {
                while (true) {
                    if (!F1.j.a(obj, nVarS.f2372d[i4])) {
                        if (i4 == i5) {
                            break;
                        }
                        i4 += i6;
                    } else {
                        cVar.f2599j = nVarS.x(i4);
                        if (nVarS.f2371c == cVar.f2597h) {
                            nVarS.f2372d[i4 + 1] = obj2;
                            nVarL = nVarS;
                        } else {
                            cVar.f2600k++;
                            Object[] objArr2 = nVarS.f2372d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            F1.j.d(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i4 + 1] = obj2;
                            nVarL = new n(0, 0, objArrCopyOf2, cVar.f2597h);
                        }
                    }
                }
                cVar.getClass();
                cVar.e(cVar.f2601l + 1);
                nVarL = new n(0, 0, H1.a.g(nVarS.f2372d, 0, obj, obj2), cVar.f2597h);
            }
        } else {
            nVarL = nVarS.l(i2, obj, obj2, i3 + 5, cVar);
        }
        return nVarS == nVarL ? this : r(iT, nVarL, cVar.f2597h);
    }

    public final n m(n nVar, int i2, Q.a aVar, R.c cVar) {
        n nVar2;
        Object[] objArr;
        int i3;
        n nVarJ;
        if (this == nVar) {
            aVar.a += b();
            return this;
        }
        int i4 = 0;
        if (i2 > 30) {
            Q.b bVar = cVar.f2597h;
            int i5 = nVar.f2370b;
            Object[] objArr2 = this.f2372d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + nVar.f2372d.length);
            F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f2372d.length;
            I1.b bVarR = K1.j.R(K1.j.T(0, nVar.f2372d.length));
            int i6 = bVarR.f1720h;
            int i7 = bVarR.f1721i;
            int i8 = bVarR.f1722j;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (c(nVar.f2372d[i6])) {
                        aVar.a++;
                    } else {
                        Object[] objArr3 = nVar.f2372d;
                        objArrCopyOf[length] = objArr3[i6];
                        objArrCopyOf[length + 1] = objArr3[i6 + 1];
                        length += 2;
                    }
                    if (i6 == i7) {
                        break;
                    }
                    i6 += i8;
                }
            }
            if (length == this.f2372d.length) {
                return this;
            }
            if (length == nVar.f2372d.length) {
                return nVar;
            }
            if (length == objArrCopyOf.length) {
                return new n(0, 0, objArrCopyOf, bVar);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            F1.j.d(objArrCopyOf2, "copyOf(this, newSize)");
            return new n(0, 0, objArrCopyOf2, bVar);
        }
        int i9 = this.f2370b | nVar.f2370b;
        int i10 = this.a;
        int i11 = nVar.a;
        int i12 = (i10 ^ i11) & (~i9);
        int i13 = i10 & i11;
        int i14 = i12;
        while (i13 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i13);
            if (F1.j.a(this.f2372d[f(iLowestOneBit)], nVar.f2372d[nVar.f(iLowestOneBit)])) {
                i14 |= iLowestOneBit;
            } else {
                i9 |= iLowestOneBit;
            }
            i13 ^= iLowestOneBit;
        }
        if (!((i9 & i14) == 0)) {
            C0114d.V("Check failed.");
            throw null;
        }
        if (F1.j.a(this.f2371c, cVar.f2597h) && this.a == i14 && this.f2370b == i9) {
            nVar2 = this;
        } else {
            nVar2 = new n(i14, i9, new Object[Integer.bitCount(i9) + (Integer.bitCount(i14) * 2)], null);
        }
        int i15 = i9;
        int i16 = 0;
        while (i15 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i15);
            Object[] objArr4 = nVar2.f2372d;
            int length2 = (objArr4.length - 1) - i16;
            if (i(iLowestOneBit2)) {
                nVarJ = s(t(iLowestOneBit2));
                if (nVar.i(iLowestOneBit2)) {
                    nVarJ = nVarJ.m(nVar.s(nVar.t(iLowestOneBit2)), i2 + 5, aVar, cVar);
                } else if (nVar.h(iLowestOneBit2)) {
                    int iF = nVar.f(iLowestOneBit2);
                    Object obj = nVar.f2372d[iF];
                    Object objX = nVar.x(iF);
                    int i17 = cVar.f2601l;
                    objArr = objArr4;
                    nVarJ = nVarJ.l(obj != null ? obj.hashCode() : i4, obj, objX, i2 + 5, cVar);
                    if (cVar.f2601l == i17) {
                        aVar.a++;
                    }
                    i3 = iLowestOneBit2;
                }
                objArr = objArr4;
                i3 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i3 = iLowestOneBit2;
                if (nVar.i(i3)) {
                    nVarJ = nVar.s(nVar.t(i3));
                    if (h(i3)) {
                        int iF2 = f(i3);
                        Object obj2 = this.f2372d[iF2];
                        int i18 = i2 + 5;
                        if (nVarJ.d(obj2 != null ? obj2.hashCode() : 0, i18, obj2)) {
                            aVar.a++;
                        } else {
                            nVarJ = nVarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i18, cVar);
                        }
                    }
                } else {
                    int iF3 = f(i3);
                    Object obj3 = this.f2372d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = nVar.f(i3);
                    Object obj4 = nVar.f2372d[iF4];
                    nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, nVar.x(iF4), i2 + 5, cVar.f2597h);
                }
            }
            objArr[length2] = nVarJ;
            i16++;
            i15 ^= i3;
            i4 = 0;
        }
        int i19 = 0;
        while (i14 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i14);
            int i20 = i19 * 2;
            if (nVar.h(iLowestOneBit3)) {
                int iF5 = nVar.f(iLowestOneBit3);
                Object[] objArr5 = nVar2.f2372d;
                objArr5[i20] = nVar.f2372d[iF5];
                objArr5[i20 + 1] = nVar.x(iF5);
                if (h(iLowestOneBit3)) {
                    aVar.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = nVar2.f2372d;
                objArr6[i20] = this.f2372d[iF6];
                objArr6[i20 + 1] = x(iF6);
            }
            i19++;
            i14 ^= iLowestOneBit3;
        }
        if (e(nVar2)) {
            return this;
        }
        return nVar.e(nVar2) ? nVar : nVar2;
    }

    public final n n(int i2, Object obj, int i3, R.c cVar) {
        n nVarN;
        int iG = 1 << H1.a.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            return F1.j.a(obj, this.f2372d[iF]) ? p(iF, iG, cVar) : this;
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            I1.b bVarR = K1.j.R(K1.j.T(0, nVarS.f2372d.length));
            int i4 = bVarR.f1720h;
            int i5 = bVarR.f1721i;
            int i6 = bVarR.f1722j;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!F1.j.a(obj, nVarS.f2372d[i4])) {
                        if (i4 == i5) {
                            nVarN = nVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        nVarN = nVarS.k(i4, cVar);
                        break;
                    }
                }
            } else {
                nVarN = nVarS;
                break;
            }
        } else {
            nVarN = nVarS.n(i2, obj, i3 + 5, cVar);
        }
        return q(nVarS, nVarN, iT, iG, cVar.f2597h);
    }

    public final n o(int i2, Object obj, Object obj2, int i3, R.c cVar) {
        n nVarO;
        int iG = 1 << H1.a.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            return (F1.j.a(obj, this.f2372d[iF]) && F1.j.a(obj2, x(iF))) ? p(iF, iG, cVar) : this;
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            I1.b bVarR = K1.j.R(K1.j.T(0, nVarS.f2372d.length));
            int i4 = bVarR.f1720h;
            int i5 = bVarR.f1721i;
            int i6 = bVarR.f1722j;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!F1.j.a(obj, nVarS.f2372d[i4]) || !F1.j.a(obj2, nVarS.x(i4))) {
                        if (i4 == i5) {
                            nVarO = nVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        nVarO = nVarS.k(i4, cVar);
                        break;
                    }
                }
            } else {
                nVarO = nVarS;
                break;
            }
        } else {
            nVarO = nVarS.o(i2, obj, obj2, i3 + 5, cVar);
        }
        return q(nVarS, nVarO, iT, iG, cVar.f2597h);
    }

    public final n p(int i2, int i3, R.c cVar) {
        cVar.getClass();
        cVar.e(cVar.f2601l - 1);
        cVar.f2599j = x(i2);
        Object[] objArr = this.f2372d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f2371c != cVar.f2597h) {
            return new n(i3 ^ this.a, this.f2370b, H1.a.i(i2, objArr), cVar.f2597h);
        }
        this.f2372d = H1.a.i(i2, objArr);
        this.a ^= i3;
        return this;
    }

    public final n q(n nVar, n nVar2, int i2, int i3, Q.b bVar) {
        Q.b bVar2 = this.f2371c;
        if (nVar2 != null) {
            return (bVar2 == bVar || nVar != nVar2) ? r(i2, nVar2, bVar) : this;
        }
        Object[] objArr = this.f2372d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new n(this.a, this.f2370b ^ i3, H1.a.j(i2, objArr), bVar);
        }
        this.f2372d = H1.a.j(i2, objArr);
        this.f2370b ^= i3;
        return this;
    }

    public final n r(int i2, n nVar, Q.b bVar) {
        Object[] objArr = this.f2372d;
        if (objArr.length == 1 && nVar.f2372d.length == 2 && nVar.f2370b == 0) {
            nVar.a = this.f2370b;
            return nVar;
        }
        if (this.f2371c == bVar) {
            objArr[i2] = nVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        F1.j.d(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i2] = nVar;
        return new n(this.a, this.f2370b, objArrCopyOf, bVar);
    }

    public final n s(int i2) {
        Object obj = this.f2372d[i2];
        F1.j.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) obj;
    }

    public final int t(int i2) {
        return (this.f2372d.length - 1) - Integer.bitCount(this.f2370b & (i2 - 1));
    }

    public final m u(int i2, int i3, Object obj, Object obj2) {
        m mVarU;
        int i4 = 1;
        int iG = 1 << H1.a.G(i2, i3);
        int i5 = 0;
        if (h(iG)) {
            int iF = f(iG);
            if (!F1.j.a(obj, this.f2372d[iF])) {
                return new m(new n(this.a ^ iG, this.f2370b | iG, a(iF, iG, i2, obj, obj2, i3, null), null), i4);
            }
            if (x(iF) == obj2) {
                return null;
            }
            Object[] objArr = this.f2372d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            F1.j.d(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new m(new n(this.a, this.f2370b, objArrCopyOf, null), i5);
        }
        if (!i(iG)) {
            return new m(new n(this.a | iG, this.f2370b, H1.a.g(this.f2372d, f(iG), obj, obj2), null), i4);
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            I1.b bVarR = K1.j.R(K1.j.T(0, nVarS.f2372d.length));
            int i6 = bVarR.f1720h;
            int i7 = bVarR.f1721i;
            int i8 = bVarR.f1722j;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!F1.j.a(obj, nVarS.f2372d[i6])) {
                        if (i6 == i7) {
                            mVarU = new m(new n(0, 0, H1.a.g(nVarS.f2372d, 0, obj, obj2), null), i4);
                            break;
                        }
                        i6 += i8;
                    } else {
                        if (obj2 != nVarS.x(i6)) {
                            Object[] objArr2 = nVarS.f2372d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            F1.j.d(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i6 + 1] = obj2;
                            mVarU = new m(new n(0, 0, objArrCopyOf2, null), i5);
                            break;
                        }
                        mVarU = null;
                        break;
                    }
                }
            } else {
                mVarU = new m(new n(0, 0, H1.a.g(nVarS.f2372d, 0, obj, obj2), null), i4);
                break;
            }
            if (mVarU == null) {
                return null;
            }
        } else {
            mVarU = nVarS.u(i2, i3 + 5, obj, obj2);
            if (mVarU == null) {
                return null;
            }
        }
        mVarU.f2368b = w(iT, iG, (n) mVarU.f2368b);
        return mVarU;
    }

    public final n v(int i2, int i3, Object obj) {
        n nVarV;
        int iG = 1 << H1.a.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            if (!F1.j.a(obj, this.f2372d[iF])) {
                return this;
            }
            Object[] objArr = this.f2372d;
            if (objArr.length == 2) {
                return null;
            }
            return new n(this.a ^ iG, this.f2370b, H1.a.i(iF, objArr), null);
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            I1.b bVarR = K1.j.R(K1.j.T(0, nVarS.f2372d.length));
            int i4 = bVarR.f1720h;
            int i5 = bVarR.f1721i;
            int i6 = bVarR.f1722j;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!F1.j.a(obj, nVarS.f2372d[i4])) {
                        if (i4 == i5) {
                            nVarV = nVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        Object[] objArr2 = nVarS.f2372d;
                        if (objArr2.length != 2) {
                            nVarV = new n(0, 0, H1.a.i(i4, objArr2), null);
                            break;
                        }
                        nVarV = null;
                        break;
                    }
                }
            } else {
                nVarV = nVarS;
                break;
            }
        } else {
            nVarV = nVarS.v(i2, i3 + 5, obj);
        }
        if (nVarV != null) {
            return nVarS != nVarV ? w(iT, iG, nVarV) : this;
        }
        Object[] objArr3 = this.f2372d;
        if (objArr3.length == 1) {
            return null;
        }
        return new n(this.a, this.f2370b ^ iG, H1.a.j(iT, objArr3), null);
    }

    public final n w(int i2, int i3, n nVar) {
        Object[] objArr = nVar.f2372d;
        if (objArr.length != 2 || nVar.f2370b != 0) {
            Object[] objArr2 = this.f2372d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i2] = nVar;
            return new n(this.a, this.f2370b, objArrCopyOf, null);
        }
        if (this.f2372d.length == 1) {
            nVar.a = this.f2370b;
            return nVar;
        }
        int iF = f(i3);
        Object[] objArr3 = this.f2372d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        F1.j.d(objArrCopyOf2, "copyOf(this, newSize)");
        p053t1.k.W(objArrCopyOf2, objArrCopyOf2, i2 + 2, i2 + 1, objArr3.length);
        p053t1.k.W(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new n(this.a ^ i3, this.f2370b ^ i3, objArrCopyOf2, null);
    }

    public final Object x(int i2) {
        return this.f2372d[i2 + 1];
    }
}
