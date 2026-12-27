package R1;

import M1.K;
import M1.L;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2721b = AtomicIntegerFieldUpdater.newUpdater(w.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public K[] a;

    public final void a(K k2) {
        k2.e((L) this);
        K[] kArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2721b;
        if (kArr == null) {
            kArr = new K[4];
            this.a = kArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= kArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(kArr, atomicIntegerFieldUpdater.get(this) * 2);
            F1.j.d(objArrCopyOf, "copyOf(...)");
            kArr = (K[]) objArrCopyOf;
            this.a = kArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        kArr[i2] = k2;
        k2.f2216i = i2;
        c(i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final K b(int i2) {
        int i3;
        int i4;
        Object[] objArr;
        int i5;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        F1.j.b(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2721b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i2 < atomicIntegerFieldUpdater.get(this)) {
            d(i2, atomicIntegerFieldUpdater.get(this));
            int i6 = (i2 - 1) / 2;
            if (i2 > 0) {
                K k2 = objArr2[i2];
                F1.j.b(k2);
                Object obj2 = objArr2[i6];
                F1.j.b(obj2);
                if (k2.compareTo(obj2) < 0) {
                    d(i2, i6);
                    c(i6);
                } else {
                    while (true) {
                        i3 = i2 * 2;
                        i4 = i3 + 1;
                        if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        F1.j.b(objArr);
                        i5 = i3 + 2;
                        if (i5 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i5];
                            F1.j.b(comparable3);
                            obj = objArr[i4];
                            F1.j.b(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i5 = i4;
                            }
                        } else {
                            i5 = i4;
                        }
                        comparable = objArr[i2];
                        F1.j.b(comparable);
                        comparable2 = objArr[i5];
                        F1.j.b(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i2, i5);
                        i2 = i5;
                    }
                }
            } else {
                while (true) {
                    i3 = i2 * 2;
                    i4 = i3 + 1;
                    if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    F1.j.b(objArr);
                    i5 = i3 + 2;
                    if (i5 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i5];
                        F1.j.b(comparable3);
                        obj = objArr[i4];
                        F1.j.b(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i5 = i4;
                        }
                    } else {
                        i5 = i4;
                    }
                    comparable = objArr[i2];
                    F1.j.b(comparable);
                    comparable2 = objArr[i5];
                    F1.j.b(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i2, i5);
                    i2 = i5;
                }
            }
        }
        K k3 = objArr2[atomicIntegerFieldUpdater.get(this)];
        F1.j.b(k3);
        k3.e(null);
        k3.f2216i = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return k3;
    }

    public final void c(int i2) {
        while (i2 > 0) {
            K[] kArr = this.a;
            F1.j.b(kArr);
            int i3 = (i2 - 1) / 2;
            K k2 = kArr[i3];
            F1.j.b(k2);
            K k3 = kArr[i2];
            F1.j.b(k3);
            if (k2.compareTo(k3) <= 0) {
                return;
            }
            d(i2, i3);
            i2 = i3;
        }
    }

    public final void d(int i2, int i3) {
        K[] kArr = this.a;
        F1.j.b(kArr);
        K k2 = kArr[i3];
        F1.j.b(k2);
        K k3 = kArr[i2];
        F1.j.b(k3);
        kArr[i2] = k2;
        kArr[i3] = k3;
        k2.f2216i = i2;
        k3.f2216i = i3;
    }
}
