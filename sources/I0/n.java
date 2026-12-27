package I0;

import C.T;
import J.AbstractC0110b;
import J.W0;
import android.os.LocaleList;
import android.text.TextPaint;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p006c0.InterfaceC0315q;

/* JADX INFO: loaded from: classes.dex */
public final class n implements S.j {
    public Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1705c;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.f1704b = obj2;
        this.f1705c = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public void a(long j2, List list, boolean z2) {
        long[] jArr;
        long[] jArr2;
        int i2;
        p037n0.g gVar;
        Object objC;
        p021i.w wVar;
        Object obj;
        p037n0.h hVar = (p037n0.h) this.f1704b;
        p021i.s sVar = (p021i.s) this.f1705c;
        int i3 = 0;
        sVar.f4939e = 0;
        long[] jArr3 = sVar.a;
        char c2 = 7;
        if (jArr3 != p021i.E.a) {
            p053t1.k.b0(jArr3);
            long[] jArr4 = sVar.a;
            int i4 = sVar.f4938d;
            int i5 = i4 >> 3;
            long j3 = 255 << ((i4 & 7) << 3);
            jArr4[i5] = (jArr4[i5] & (~j3)) | j3;
        }
        p053t1.k.a0(sVar.f4937c, 0, sVar.f4938d);
        sVar.f4940f = p021i.E.c(sVar.f4938d) - sVar.f4939e;
        int size = list.size();
        p037n0.h hVar2 = hVar;
        int i6 = 0;
        boolean z3 = true;
        while (i6 < size) {
            V.n nVar = (V.n) list.get(i6);
            if (z3) {
                L.d dVar = hVar2.a;
                int i7 = dVar.f2163j;
                if (i7 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = dVar.f2161h;
                int i8 = i3;
                while (true) {
                    obj = objArr[i8];
                    if (F1.j.a(((p037n0.g) obj).f5695b, nVar)) {
                        break;
                    }
                    int i9 = i8 + 1;
                    if (i9 >= i7) {
                        obj = null;
                        break;
                    }
                    i8 = i9;
                }
                gVar = (p037n0.g) obj;
                if (gVar != null) {
                    gVar.f5701h = true;
                    gVar.f5696c.a(j2);
                    Object objC2 = sVar.c(j2);
                    p021i.w wVar2 = objC2;
                    if (objC2 == null) {
                        p021i.w wVar3 = new p021i.w();
                        sVar.e(j2, wVar3);
                        wVar2 = wVar3;
                    }
                    wVar2.a(gVar);
                } else {
                    z3 = false;
                    gVar = new p037n0.g(nVar);
                    gVar.f5696c.a(j2);
                    objC = sVar.c(j2);
                    wVar = objC;
                    if (objC == null) {
                        p021i.w wVar4 = new p021i.w();
                        sVar.e(j2, wVar4);
                        wVar = wVar4;
                    }
                    wVar.a(gVar);
                    hVar2.a.b(gVar);
                }
            } else {
                gVar = new p037n0.g(nVar);
                gVar.f5696c.a(j2);
                objC = sVar.c(j2);
                wVar = objC;
                if (objC == null) {
                    p021i.w wVar5 = new p021i.w();
                    sVar.e(j2, wVar5);
                    wVar = wVar5;
                }
                wVar.a(gVar);
                hVar2.a.b(gVar);
            }
            hVar2 = gVar;
            i6++;
            i3 = 0;
        }
        if (!z2) {
            return;
        }
        long[] jArr5 = sVar.f4936b;
        Object[] objArr2 = sVar.f4937c;
        long[] jArr6 = sVar.a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j4 = jArr6[i10];
            if ((((~j4) << c2) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j4 & 255) < 128) {
                        int i14 = (i10 << 3) + i13;
                        long j5 = jArr5[i14];
                        p021i.w wVar6 = (p021i.w) objArr2[i14];
                        L.d dVar2 = hVar.a;
                        int i15 = dVar2.f2163j;
                        if (i15 > 0) {
                            Object[] objArr3 = dVar2.f2161h;
                            int i16 = 0;
                            while (true) {
                                jArr2 = jArr6;
                                ((p037n0.g) objArr3[i16]).i(j5, wVar6);
                                int i17 = i16 + 1;
                                if (i17 >= i15) {
                                    break;
                                }
                                i16 = i17;
                                jArr6 = jArr2;
                            }
                        } else {
                            jArr2 = jArr6;
                        }
                        i2 = 8;
                    } else {
                        jArr2 = jArr6;
                        i2 = i11;
                    }
                    j4 >>= i2;
                    i13++;
                    i11 = i2;
                    jArr6 = jArr2;
                }
                jArr = jArr6;
                if (i12 != i11) {
                    return;
                }
            } else {
                jArr = jArr6;
            }
            if (i10 == length) {
                return;
            }
            i10++;
            jArr6 = jArr;
            c2 = 7;
        }
    }

    public boolean b(T t2, boolean z2) {
        boolean z3;
        boolean z4;
        p037n0.h hVar = (p037n0.h) this.f1704b;
        if (!hVar.a((p021i.m) t2.f311c, (p046r0.r) this.a, t2, z2)) {
            return false;
        }
        L.d dVar = hVar.a;
        int i2 = dVar.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVar.f2161h;
            int i3 = 0;
            z3 = false;
            do {
                z3 = ((p037n0.g) objArr[i3]).h(t2, z2) || z3;
                i3++;
            } while (i3 < i2);
        } else {
            z3 = false;
        }
        int i4 = dVar.f2163j;
        if (i4 > 0) {
            Object[] objArr2 = dVar.f2161h;
            int i5 = 0;
            z4 = false;
            do {
                z4 = ((p037n0.g) objArr2[i5]).g(t2) || z4;
                i5++;
            } while (i5 < i4);
        } else {
            z4 = false;
        }
        hVar.c(t2);
        return z4 || z3;
    }

    public Object c() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0110b.a) {
            return this.f1705c;
        }
        R.e eVar = (R.e) ((AtomicReference) this.a).get();
        int iA = eVar.a(id);
        if (iA >= 0) {
            return eVar.f2605c[iA];
        }
        return null;
    }

    public InterfaceC0315q d() {
        return ((p010e0.b) this.f1705c).f4585h.f4583c;
    }

    public J0.b e() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((H0.a) this.f1705c)) {
            try {
                J0.b bVar = (J0.b) this.f1704b;
                if (bVar != null && localeList == ((LocaleList) this.a)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(new J0.a(localeList.get(i2)));
                }
                J0.b bVar2 = new J0.b(arrayList);
                this.a = localeList;
                this.f1704b = bVar2;
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public O0.b f() {
        return ((p010e0.b) this.f1705c).f4585h.a;
    }

    public O0.k g() {
        return ((p010e0.b) this.f1705c).f4585h.f4582b;
    }

    public long h() {
        return ((p010e0.b) this.f1705c).f4585h.f4584d;
    }

    public boolean i(CharSequence charSequence, int i2, int i3, p020h1.u uVar) {
        if ((uVar.f4879c & 3) == 0) {
            p020h1.f fVar = (p020h1.f) this.f1705c;
            p023i1.a aVarC = uVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                aVarC.f4982b.getShort(iA + aVarC.a);
            }
            p020h1.c cVar = (p020h1.c) fVar;
            cVar.getClass();
            ThreadLocal threadLocal = p020h1.c.f4834b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = cVar.a;
            String string = sb.toString();
            int i4 = X0.e.a;
            boolean zA = X0.d.a(textPaint, string);
            int i5 = uVar.f4879c & 4;
            uVar.f4879c = zA ? i5 | 2 : i5 | 1;
        }
        return (uVar.f4879c & 3) == 2;
    }

    public boolean j() {
        n nVar;
        return ((W0) this.a).getValue() != this.f1705c || ((nVar = (n) this.f1704b) != null && nVar.j());
    }

    public Object k(CharSequence charSequence, int i2, int i3, int i4, boolean z2, p020h1.o oVar) {
        char c2;
        p020h1.t tVar = null;
        p020h1.q qVar = new p020h1.q((p020h1.t) ((p001a1.b) this.f1704b).f3978k, false, null);
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        int i5 = 0;
        boolean zD = true;
        int iCharCount = i2;
        int i6 = iCharCount;
        while (iCharCount < i3 && i5 < i4 && zD) {
            SparseArray sparseArray = ((p020h1.t) qVar.f4862f).a;
            p020h1.t tVar2 = sparseArray == null ? tVar : (p020h1.t) sparseArray.get(iCodePointAt);
            if (qVar.f4858b == 2) {
                if (tVar2 != null) {
                    qVar.f4862f = tVar2;
                    qVar.f4860d++;
                } else {
                    if (iCodePointAt == 65038) {
                        qVar.c();
                    } else if (iCodePointAt != 65039) {
                        p020h1.t tVar3 = (p020h1.t) qVar.f4862f;
                        if (tVar3.f4876b != null) {
                            if (qVar.f4860d != 1) {
                                qVar.f4863g = tVar3;
                                qVar.c();
                            } else if (qVar.d()) {
                                qVar.f4863g = (p020h1.t) qVar.f4862f;
                                qVar.c();
                            } else {
                                qVar.c();
                            }
                            c2 = 3;
                        } else {
                            qVar.c();
                        }
                    }
                    c2 = 1;
                }
                c2 = 2;
            } else if (tVar2 == null) {
                qVar.c();
                c2 = 1;
            } else {
                qVar.f4858b = 2;
                qVar.f4862f = tVar2;
                qVar.f4860d = 1;
                c2 = 2;
            }
            qVar.f4859c = iCodePointAt;
            if (c2 != 1) {
                if (c2 == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i3) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c2 == 3) {
                    if (z2 || !i(charSequence, i6, iCharCount, ((p020h1.t) qVar.f4863g).f4876b)) {
                        zD = oVar.d(charSequence, i6, iCharCount, ((p020h1.t) qVar.f4863g).f4876b);
                        i5++;
                    }
                }
                tVar = null;
            } else {
                iCharCount = Character.charCount(Character.codePointAt(charSequence, i6)) + i6;
                if (iCharCount < i3) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                }
            }
            i6 = iCharCount;
            tVar = null;
        }
        if (qVar.f4858b == 2 && ((p020h1.t) qVar.f4862f).f4876b != null && ((qVar.f4860d > 1 || qVar.d()) && i5 < i4 && zD && (z2 || !i(charSequence, i6, iCharCount, ((p020h1.t) qVar.f4862f).f4876b)))) {
            oVar.d(charSequence, i6, iCharCount, ((p020h1.t) qVar.f4862f).f4876b);
        }
        return oVar.b();
    }

    public void l(Object obj) {
        boolean z2;
        long id = Thread.currentThread().getId();
        if (id == AbstractC0110b.a) {
            this.f1705c = obj;
            return;
        }
        synchronized (this.f1704b) {
            R.e eVar = (R.e) ((AtomicReference) this.a).get();
            int iA = eVar.a(id);
            if (iA < 0) {
                z2 = false;
            } else {
                eVar.f2605c[iA] = obj;
                z2 = true;
            }
            if (z2) {
                return;
            }
            ((AtomicReference) this.a).set(eVar.b(id, obj));
        }
    }

    public void m(InterfaceC0315q interfaceC0315q) {
        ((p010e0.b) this.f1705c).f4585h.f4583c = interfaceC0315q;
    }

    public void n(O0.b bVar) {
        ((p010e0.b) this.f1705c).f4585h.a = bVar;
    }

    public void o(O0.k kVar) {
        ((p010e0.b) this.f1705c).f4585h.f4582b = kVar;
    }

    public void p(long j2) {
        ((p010e0.b) this.f1705c).f4585h.f4584d = j2;
    }

    public void q() {
        S.l lVar = (S.l) this.a;
        LinkedHashMap linkedHashMap = lVar.f2754c;
        String str = (String) this.f1704b;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((E1.a) this.f1705c);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        lVar.f2754c.put(str, list);
    }

    public n(int i2) {
        switch (i2) {
            case 2:
                this.f1705c = new H0.a(3, false);
                break;
            case 3:
            default:
                this.a = new AtomicReference(R.f.a);
                this.f1704b = new Object();
                break;
            case 4:
                this.a = new WeakHashMap();
                this.f1704b = new WeakHashMap();
                this.f1705c = new WeakHashMap();
                break;
        }
    }

    public n(H0.t tVar, n nVar) {
        this.a = tVar;
        this.f1704b = nVar;
        this.f1705c = tVar.f1447h;
    }
}
