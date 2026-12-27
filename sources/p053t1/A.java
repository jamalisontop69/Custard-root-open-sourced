package p053t1;

import E1.e;
import F1.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class A extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f6889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Iterator f6890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f6894o;
    public final /* synthetic */ int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Iterator f6895q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f6896r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f6897s = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(int i2, int i3, Iterator it, d dVar) {
        super(dVar);
        this.f6894o = i2;
        this.p = i3;
        this.f6895q = it;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((A) l((K1.h) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        A a = new A(this.f6894o, this.p, this.f6895q, dVar);
        a.f6893n = obj;
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x0140  */
    /* JADX WARN: Code duplicated, block: B:71:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:73:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0165  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0087 A[SYNTHETIC] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        int i2;
        z zVar;
        K1.h hVar;
        Iterator it;
        ArrayList arrayList;
        K1.h hVar2;
        int i3;
        Iterator it2;
        Object next;
        z zVar2;
        K1.h hVar3;
        Object next2;
        int iA;
        int i4;
        Object[] objArr;
        Object arrayList2;
        int i5;
        Object[] array;
        Object arrayList3;
        a aVar = a.f7495h;
        int i6 = this.f6892m;
        boolean z2 = this.f6897s;
        boolean z3 = this.f6896r;
        int i7 = this.p;
        int i8 = this.f6894o;
        if (i6 == 0) {
            S0.h.R(obj);
            K1.h hVar4 = (K1.h) this.f6893n;
            int i9 = i8 <= 1024 ? i8 : 1024;
            i2 = i7 - i8;
            Iterator it3 = this.f6895q;
            if (i2 >= 0) {
                arrayList = new ArrayList(i9);
                hVar2 = hVar4;
                i3 = 0;
                it2 = it3;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i3 > 0) {
                        i3--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i8) {
                            this.f6893n = hVar2;
                            this.f6889j = arrayList;
                            this.f6890k = it2;
                            this.f6891l = i2;
                            this.f6892m = 1;
                            hVar2.b(arrayList, this);
                            return aVar;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f6893n = null;
                    this.f6889j = null;
                    this.f6890k = null;
                    this.f6892m = 2;
                    hVar2.b(arrayList, this);
                    return aVar;
                }
            } else {
                zVar = new z(0, new Object[i9]);
                hVar = hVar4;
                it = it3;
                while (it.hasNext()) {
                    next2 = it.next();
                    iA = zVar.a();
                    i4 = zVar.f6920i;
                    if (iA != i4) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i10 = zVar.f6921j;
                    int i11 = zVar.f6922k;
                    objArr = zVar.f6919h;
                    objArr[(i10 + i11) % i4] = next2;
                    zVar.f6922k = i11 + 1;
                    if (zVar.a() != i4) {
                        if (zVar.f6922k < i8) {
                            if (z3) {
                                arrayList2 = zVar;
                            } else {
                                arrayList2 = new ArrayList(zVar);
                            }
                            this.f6893n = hVar;
                            this.f6889j = zVar;
                            this.f6890k = it;
                            this.f6892m = 3;
                            hVar.b(arrayList2, this);
                            return aVar;
                        }
                        i5 = i4 + (i4 >> 1) + 1;
                        if (i5 > i8) {
                            i5 = i8;
                        }
                        if (zVar.f6921j == 0) {
                            array = Arrays.copyOf(objArr, i5);
                            j.d(array, "copyOf(...)");
                        } else {
                            array = zVar.toArray(new Object[i5]);
                        }
                        zVar = new z(zVar.f6922k, array);
                    }
                }
                if (z2) {
                    zVar2 = zVar;
                    hVar3 = hVar;
                    if (zVar2.f6922k > i7) {
                        if (z3) {
                            arrayList3 = zVar2;
                        } else {
                            arrayList3 = new ArrayList(zVar2);
                        }
                        this.f6893n = hVar3;
                        this.f6889j = zVar2;
                        this.f6890k = null;
                        this.f6892m = 4;
                        hVar3.b(arrayList3, this);
                        return aVar;
                    }
                    if (true ^ zVar2.isEmpty()) {
                        this.f6893n = null;
                        this.f6889j = null;
                        this.f6890k = null;
                        this.f6892m = 5;
                        hVar3.b(zVar2, this);
                        return aVar;
                    }
                }
            }
        } else if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    it = this.f6890k;
                    zVar = (z) this.f6889j;
                    hVar = (K1.h) this.f6893n;
                    S0.h.R(obj);
                    zVar.b(i7);
                    while (it.hasNext()) {
                        next2 = it.next();
                        iA = zVar.a();
                        i4 = zVar.f6920i;
                        if (iA != i4) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i12 = zVar.f6921j;
                        int i13 = zVar.f6922k;
                        objArr = zVar.f6919h;
                        objArr[(i12 + i13) % i4] = next2;
                        zVar.f6922k = i13 + 1;
                        if (zVar.a() != i4) {
                            if (zVar.f6922k < i8) {
                                if (z3) {
                                    arrayList2 = zVar;
                                } else {
                                    arrayList2 = new ArrayList(zVar);
                                }
                                this.f6893n = hVar;
                                this.f6889j = zVar;
                                this.f6890k = it;
                                this.f6892m = 3;
                                hVar.b(arrayList2, this);
                                return aVar;
                            }
                            i5 = i4 + (i4 >> 1) + 1;
                            if (i5 > i8) {
                                i5 = i8;
                            }
                            if (zVar.f6921j == 0) {
                                array = Arrays.copyOf(objArr, i5);
                                j.d(array, "copyOf(...)");
                            } else {
                                array = zVar.toArray(new Object[i5]);
                            }
                            zVar = new z(zVar.f6922k, array);
                        }
                    }
                    if (z2) {
                        zVar2 = zVar;
                        hVar3 = hVar;
                    }
                } else if (i6 == 4) {
                    zVar2 = (z) this.f6889j;
                    hVar3 = (K1.h) this.f6893n;
                    S0.h.R(obj);
                    zVar2.b(i7);
                } else if (i6 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (zVar2.f6922k > i7) {
                    if (z3) {
                        arrayList3 = zVar2;
                    } else {
                        arrayList3 = new ArrayList(zVar2);
                    }
                    this.f6893n = hVar3;
                    this.f6889j = zVar2;
                    this.f6890k = null;
                    this.f6892m = 4;
                    hVar3.b(arrayList3, this);
                    return aVar;
                }
                if (true ^ zVar2.isEmpty()) {
                    this.f6893n = null;
                    this.f6889j = null;
                    this.f6890k = null;
                    this.f6892m = 5;
                    hVar3.b(zVar2, this);
                    return aVar;
                }
            }
            S0.h.R(obj);
        } else {
            i3 = this.f6891l;
            it2 = this.f6890k;
            arrayList = (ArrayList) this.f6889j;
            hVar2 = (K1.h) this.f6893n;
            S0.h.R(obj);
            if (z3) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(i8);
            }
            i2 = i3;
            while (it2.hasNext()) {
                next = it2.next();
                if (i3 > 0) {
                    i3--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i8) {
                        this.f6893n = hVar2;
                        this.f6889j = arrayList;
                        this.f6890k = it2;
                        this.f6891l = i2;
                        this.f6892m = 1;
                        hVar2.b(arrayList, this);
                        return aVar;
                    }
                }
            }
            if ((!arrayList.isEmpty()) && (z2 || arrayList.size() == i8)) {
                this.f6893n = null;
                this.f6889j = null;
                this.f6890k = null;
                this.f6892m = 2;
                hVar2.b(arrayList, this);
                return aVar;
            }
        }
        return m.a;
    }
}
