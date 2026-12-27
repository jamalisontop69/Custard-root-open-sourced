package L;

import F1.j;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f2161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f2162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2163j = 0;

    public d(Object[] objArr) {
        this.f2161h = objArr;
    }

    public final void a(int i2, Object obj) {
        i(this.f2163j + 1);
        Object[] objArr = this.f2161h;
        int i3 = this.f2163j;
        if (i2 != i3) {
            k.W(objArr, objArr, i2 + 1, i2, i3);
        }
        objArr[i2] = obj;
        this.f2163j++;
    }

    public final void b(Object obj) {
        i(this.f2163j + 1);
        Object[] objArr = this.f2161h;
        int i2 = this.f2163j;
        objArr[i2] = obj;
        this.f2163j = i2 + 1;
    }

    public final void c(int i2, d dVar) {
        if (dVar.k()) {
            return;
        }
        i(this.f2163j + dVar.f2163j);
        Object[] objArr = this.f2161h;
        int i3 = this.f2163j;
        if (i2 != i3) {
            k.W(objArr, objArr, dVar.f2163j + i2, i2, i3);
        }
        k.W(dVar.f2161h, objArr, i2, 0, dVar.f2163j);
        this.f2163j += dVar.f2163j;
    }

    public final void d(int i2, List list) {
        if (list.isEmpty()) {
            return;
        }
        i(list.size() + this.f2163j);
        Object[] objArr = this.f2161h;
        if (i2 != this.f2163j) {
            k.W(objArr, objArr, list.size() + i2, i2, this.f2163j);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i2 + i3] = list.get(i3);
        }
        this.f2163j = list.size() + this.f2163j;
    }

    public final boolean e(int i2, Collection collection) {
        int i3 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        i(collection.size() + this.f2163j);
        Object[] objArr = this.f2161h;
        if (i2 != this.f2163j) {
            k.W(objArr, objArr, collection.size() + i2, i2, this.f2163j);
        }
        for (Object obj : collection) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            objArr[i3 + i2] = obj;
            i3 = i4;
        }
        this.f2163j = collection.size() + this.f2163j;
        return true;
    }

    public final List f() {
        a aVar = this.f2162i;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f2162i = aVar2;
        return aVar2;
    }

    public final void g() {
        Object[] objArr = this.f2161h;
        int i2 = this.f2163j;
        while (true) {
            i2--;
            if (-1 >= i2) {
                this.f2163j = 0;
                return;
            }
            objArr[i2] = null;
        }
    }

    public final boolean h(Object obj) {
        int i2 = this.f2163j - 1;
        if (i2 >= 0) {
            for (int i3 = 0; !j.a(this.f2161h[i3], obj); i3++) {
                if (i3 != i2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void i(int i2) {
        Object[] objArr = this.f2161h;
        if (objArr.length < i2) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
            j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f2161h = objArrCopyOf;
        }
    }

    public final int j(Object obj) {
        int i2 = this.f2163j;
        if (i2 <= 0) {
            return -1;
        }
        Object[] objArr = this.f2161h;
        int i3 = 0;
        while (!j.a(obj, objArr[i3])) {
            i3++;
            if (i3 >= i2) {
                return -1;
            }
        }
        return i3;
    }

    public final boolean k() {
        return this.f2163j == 0;
    }

    public final boolean l() {
        return this.f2163j != 0;
    }

    public final boolean m(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        n(iJ);
        return true;
    }

    public final Object n(int i2) {
        Object[] objArr = this.f2161h;
        Object obj = objArr[i2];
        int i3 = this.f2163j;
        if (i2 != i3 - 1) {
            k.W(objArr, objArr, i2, i2 + 1, i3);
        }
        int i4 = this.f2163j - 1;
        this.f2163j = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void o(int i2, int i3) {
        if (i3 > i2) {
            int i4 = this.f2163j;
            if (i3 < i4) {
                Object[] objArr = this.f2161h;
                k.W(objArr, objArr, i2, i3, i4);
            }
            int i5 = this.f2163j;
            int i6 = i5 - (i3 - i2);
            int i7 = i5 - 1;
            if (i6 <= i7) {
                int i8 = i6;
                while (true) {
                    this.f2161h[i8] = null;
                    if (i8 == i7) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f2163j = i6;
        }
    }

    public final void p(Comparator comparator) {
        Object[] objArr = this.f2161h;
        int i2 = this.f2163j;
        j.e(objArr, "<this>");
        Arrays.sort(objArr, 0, i2, comparator);
    }
}
