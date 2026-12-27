package androidx.compose.foundation.lazy.layout;

import C.C0023l;
import F1.j;
import V.n;
import V.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p021i.B;
import p021i.E;
import p021i.G;
import p021i.y;
import p052t0.Q;
import p053t1.l;
import p053t1.q;
import p054u.A;
import p054u.C;
import p054u.C0572s;
import p054u.C0574u;
import p054u.D;
import p054u.z;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final y a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f4081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f4082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f4083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f4086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f4088i;

    public a() {
        long[] jArr = E.a;
        this.a = new y();
        int i2 = G.a;
        this.f4082c = new B();
        this.f4083d = new ArrayList();
        this.f4084e = new ArrayList();
        this.f4085f = new ArrayList();
        this.f4086g = new ArrayList();
        this.f4087h = new ArrayList();
        this.f4088i = new Q(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a f4074b;

            {
                this.f4074b = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && j.a(this.f4074b, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f4074b);
            }

            public final int hashCode() {
                return this.f4074b.hashCode();
            }

            @Override // p052t0.Q
            public final n j() {
                C0572s c0572s = new C0572s();
                c0572s.f7035u = this.f4074b;
                return c0572s;
            }

            @Override // p052t0.Q
            public final void k(n nVar) {
                C0572s c0572s = (C0572s) nVar;
                a aVar = c0572s.f7035u;
                a aVar2 = this.f4074b;
                if (j.a(aVar, aVar2) || !c0572s.f3044h.f3055t) {
                    return;
                }
                c0572s.f7035u.e();
                aVar2.getClass();
                c0572s.f7035u = aVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f4074b + ')';
            }
        };
    }

    public static int f(int[] iArr, C c2) {
        int iF = c2.f();
        int iA = c2.a() + iF;
        int iMax = 0;
        while (iF < iA) {
            int iD = c2.d() + iArr[iF];
            iArr[iF] = iD;
            iMax = Math.max(iMax, iD);
            iF++;
        }
        return iMax;
    }

    public final void a(int i2, Object obj) {
        B.j.o(this.a.e(obj));
    }

    public final long b() {
        ArrayList arrayList = this.f4087h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        B.j.o(arrayList.get(0));
        throw null;
    }

    public final void c(int i2, int i3, ArrayList arrayList, C0023l c0023l, D d2, boolean z2, int i4, boolean z3, int i5, int i6) {
        B b2;
        ArrayList arrayList2;
        long[] jArr;
        A a = this.f4081b;
        this.f4081b = c0023l;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C c2 = (C) arrayList.get(i7);
            int iB = c2.b();
            for (int i8 = 0; i8 < iB; i8++) {
                c2.c(i8);
            }
        }
        y yVar = this.a;
        if (yVar.f4964e == 0) {
            e();
            return;
        }
        C c3 = (C) l.l0(arrayList);
        if (c3 != null) {
            c3.getIndex();
        }
        boolean z4 = z2 || !z3;
        Object[] objArr = yVar.f4961b;
        long[] jArr2 = yVar.a;
        int length = jArr2.length - 2;
        B b3 = this.f4082c;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j2 = jArr2[i9];
                b2 = b3;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j2 & 255) < 128) {
                            b2.a(objArr[(i9 << 3) + i11]);
                        }
                        j2 >>= 8;
                        i11++;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i10 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                b3 = b2;
                jArr2 = jArr;
            }
        } else {
            b2 = b3;
        }
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            C c4 = (C) arrayList.get(i12);
            b2.j(c4.getKey());
            int iB2 = c4.b();
            for (int i13 = 0; i13 < iB2; i13++) {
                c4.c(i13);
            }
            d(c4.getKey());
        }
        int[] iArr = new int[i4];
        for (int i14 = 0; i14 < i4; i14++) {
            iArr[i14] = 0;
        }
        ArrayList arrayList3 = this.f4084e;
        ArrayList arrayList4 = this.f4083d;
        if (z4 && a != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    q.e0(arrayList4, new C0574u(a, 2));
                }
                if (arrayList4.size() > 0) {
                    C c5 = (C) arrayList4.get(0);
                    f(iArr, c5);
                    Object objE = yVar.e(c5.getKey());
                    j.b(objE);
                    B.j.o(objE);
                    c5.e(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i4, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    q.e0(arrayList3, new C0574u(a, 0));
                }
                if (arrayList3.size() > 0) {
                    C c6 = (C) arrayList3.get(0);
                    f(iArr, c6);
                    Object objE2 = yVar.e(c6.getKey());
                    j.b(objE2);
                    B.j.o(objE2);
                    c6.e(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i4, 0);
            }
        }
        Object[] objArr2 = b2.f4886b;
        long[] jArr3 = b2.a;
        int length2 = jArr3.length - 2;
        ArrayList arrayList5 = this.f4086g;
        ArrayList arrayList6 = this.f4085f;
        if (length2 >= 0) {
            int i15 = length2;
            int i16 = 0;
            while (true) {
                long j3 = jArr3[i16];
                arrayList2 = arrayList3;
                long[] jArr4 = jArr3;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8;
                    int i18 = 8 - ((~(i16 - i15)) >>> 31);
                    long j4 = j3;
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j4 & 255) < 128) {
                            Object obj = objArr2[(i16 << 3) + i19];
                            Object objE3 = yVar.e(obj);
                            j.b(objE3);
                            B.j.o(objE3);
                            c0023l.c(obj);
                            throw null;
                        }
                        j4 >>= i17;
                        i19++;
                        i17 = 8;
                    }
                    if (i18 != i17) {
                        break;
                    }
                }
                int i20 = i15;
                if (i16 == i20) {
                    break;
                }
                i16++;
                i15 = i20;
                arrayList3 = arrayList2;
                jArr3 = jArr4;
            }
        } else {
            arrayList2 = arrayList3;
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                q.e0(arrayList6, new C0574u(c0023l, 3));
            }
            if (arrayList6.size() > 0) {
                C c7 = (C) arrayList6.get(0);
                Object objE4 = yVar.e(c7.getKey());
                j.b(objE4);
                B.j.o(objE4);
                f(iArr, c7);
                if (!z2) {
                    throw null;
                }
                ((C) l.k0(arrayList)).e(0);
                throw null;
            }
            Arrays.fill(iArr, 0, i4, 0);
        }
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > 1) {
                q.e0(arrayList5, new C0574u(c0023l, 1));
            }
            if (arrayList5.size() > 0) {
                C c8 = (C) arrayList5.get(0);
                Object objE5 = yVar.e(c8.getKey());
                j.b(objE5);
                B.j.o(objE5);
                f(iArr, c8);
                if (!z2) {
                    throw null;
                }
                ((C) l.p0(arrayList)).e(0);
                throw null;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        b2.b();
    }

    public final void d(Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:7:0x0011->B:18:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[EDGE_INSN: B:23:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:7:0x0011->B:18:0x0048], SYNTHETIC] */
    public final void e() {
        y yVar = this.a;
        if (yVar.f4964e != 0) {
            Object[] objArr = yVar.f4962c;
            long[] jArr = yVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                B.j.o(objArr[(i2 << 3) + i4]);
                                throw null;
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            yVar.a();
        }
        this.f4081b = z.f7049h;
    }
}
