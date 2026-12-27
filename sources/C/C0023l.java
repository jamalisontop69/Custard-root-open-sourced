package C;

import android.view.MotionEvent;
import java.util.List;
import p054u.C0560f;
import p054u.C0562h;

/* JADX INFO: renamed from: C.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0023l implements p054u.A {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f404j;

    /* JADX WARN: Code duplicated, block: B:16:0x007f  */
    public C0023l(I1.d dVar, S1.a aVar) {
        Object c0560f;
        C0023l c0023lA = aVar.A();
        int i2 = dVar.f1720h;
        if (i2 < 0) {
            throw new IllegalStateException("negative nearestRange.first".toString());
        }
        int iMin = Math.min(dVar.f1721i, c0023lA.f402h - 1);
        if (iMin < i2) {
            p021i.v vVar = p021i.C.a;
            F1.j.c(vVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.f403i = vVar;
            this.f404j = new Object[0];
            this.f402h = 0;
            return;
        }
        int i3 = (iMin - i2) + 1;
        this.f404j = new Object[i3];
        this.f402h = i2;
        p021i.v vVar2 = new p021i.v(i3);
        c0023lA.d(i2);
        c0023lA.d(iMin);
        if (iMin < i2) {
            throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i2 + ')').toString());
        }
        L.d dVar2 = (L.d) c0023lA.f403i;
        int iK = S1.a.k(i2, dVar2);
        int i4 = ((C0562h) dVar2.f2161h[iK]).a;
        while (i4 <= iMin) {
            C0562h c0562h = (C0562h) dVar2.f2161h[iK];
            E1.c key = ((p054u.r) c0562h.f6998c).getKey();
            int i5 = c0562h.a;
            int iMax = Math.max(i2, i5);
            int iMin2 = Math.min(iMin, (c0562h.f6997b + i5) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        c0560f = key.k(Integer.valueOf(iMax - i5));
                        c0560f = c0560f == null ? new C0560f(iMax) : c0560f;
                    }
                    vVar2.f(iMax, c0560f);
                    ((Object[]) this.f404j)[iMax - this.f402h] = c0560f;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i4 += c0562h.f6997b;
            iK++;
        }
        this.f403i = vVar2;
    }

    public void a(int i2, p054u.r rVar) {
        if (i2 < 0) {
            throw new IllegalArgumentException(B.j.f("size should be >=0, but was ", i2).toString());
        }
        if (i2 == 0) {
            return;
        }
        C0562h c0562h = new C0562h(this.f402h, i2, rVar);
        this.f402h += i2;
        ((L.d) this.f403i).b(c0562h);
    }

    @Override // p054u.A
    public Object b(int i2) {
        int i3 = i2 - this.f402h;
        if (i3 >= 0) {
            Object[] objArr = (Object[]) this.f404j;
            F1.j.e(objArr, "<this>");
            if (i3 <= objArr.length - 1) {
                return objArr[i3];
            }
        }
        return null;
    }

    @Override // p054u.A
    public int c(Object obj) {
        p021i.v vVar = (p021i.v) this.f403i;
        int iC = vVar.c(obj);
        if (iC >= 0) {
            return vVar.f4951c[iC];
        }
        return -1;
    }

    public void d(int i2) {
        if (i2 < 0 || i2 >= this.f402h) {
            StringBuilder sbJ = B.j.j(i2, "Index ", ", size ");
            sbJ.append(this.f402h);
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
    }

    public void e(p037n0.i iVar) {
        List list = iVar.a;
        int size = list.size();
        int i2 = 0;
        while (true) {
            p037n0.v vVar = (p037n0.v) this.f404j;
            if (i2 >= size) {
                p046r0.r rVar = (p046r0.r) this.f403i;
                if (rVar == null) {
                    throw new IllegalStateException("layoutCoordinates not set".toString());
                }
                long jM = rVar.m(0L);
                MotionEvent motionEventA = iVar.a();
                if (motionEventA == null) {
                    throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
                }
                int action = motionEventA.getAction();
                motionEventA.offsetLocation(-p003b0.c.d(jM), -p003b0.c.e(jM));
                if (motionEventA.getActionMasked() == 0) {
                    this.f402h = ((Boolean) vVar.j().k(motionEventA)).booleanValue() ? 2 : 3;
                } else {
                    vVar.j().k(motionEventA);
                }
                motionEventA.offsetLocation(p003b0.c.d(jM), p003b0.c.e(jM));
                motionEventA.setAction(action);
                if (this.f402h == 2) {
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((p037n0.s) list.get(i3)).a();
                    }
                    T t2 = iVar.f5703b;
                    if (t2 == null) {
                        return;
                    }
                    t2.f310b = !vVar.f5742d;
                    return;
                }
                return;
            }
            if (((p037n0.s) list.get(i2)).b()) {
                if (this.f402h == 2) {
                    p046r0.r rVar2 = (p046r0.r) this.f403i;
                    if (rVar2 == null) {
                        throw new IllegalStateException("layoutCoordinates not set".toString());
                    }
                    long jM2 = rVar2.m(0L);
                    MotionEvent motionEventA2 = iVar.a();
                    if (motionEventA2 == null) {
                        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
                    }
                    int action2 = motionEventA2.getAction();
                    motionEventA2.setAction(3);
                    motionEventA2.offsetLocation(-p003b0.c.d(jM2), -p003b0.c.e(jM2));
                    vVar.j().k(motionEventA2);
                    motionEventA2.offsetLocation(p003b0.c.d(jM2), p003b0.c.e(jM2));
                    motionEventA2.setAction(action2);
                }
                this.f402h = 3;
                return;
            }
            i2++;
        }
    }

    public C0562h f(int i2) {
        d(i2);
        C0562h c0562h = (C0562h) this.f404j;
        if (c0562h != null) {
            int i3 = c0562h.f6997b;
            int i4 = c0562h.a;
            if (i2 < i3 + i4 && i4 <= i2) {
                return c0562h;
            }
        }
        L.d dVar = (L.d) this.f403i;
        C0562h c0562h2 = (C0562h) dVar.f2161h[S1.a.k(i2, dVar)];
        this.f404j = c0562h2;
        return c0562h2;
    }

    public C0023l() {
        this.f403i = new L.d(new C0562h[16]);
    }
}
