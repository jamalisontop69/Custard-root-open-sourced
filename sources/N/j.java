package N;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c implements M.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f2315i = new j(new Object[0]);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f2316h;

    public j(Object[] objArr) {
        this.f2316h = objArr;
    }

    @Override // p053t1.b
    public final int a() {
        return this.f2316h.length;
    }

    @Override // N.c
    public final c b(int i2, Object obj) {
        Object[] objArr = this.f2316h;
        K1.j.m(i2, objArr.length);
        if (i2 == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            p053t1.k.Y(objArr, objArr2, 0, i2, 6);
            p053t1.k.W(objArr, objArr2, i2 + 1, i2, objArr.length);
            objArr2[i2] = obj;
            return new j(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        F1.j.d(objArrCopyOf, "copyOf(this, size)");
        p053t1.k.W(objArr, objArrCopyOf, i2 + 1, i2, objArr.length - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new f(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // N.c
    public final c c(Object obj) {
        Object[] objArr = this.f2316h;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new f(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new j(objArrCopyOf);
    }

    @Override // N.c
    public final c d(Collection collection) {
        Object[] objArr = this.f2316h;
        if (collection.size() + objArr.length > 32) {
            g gVarE = e();
            gVarE.addAll(collection);
            return gVarE.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new j(objArrCopyOf);
    }

    @Override // N.c
    public final g e() {
        return new g(this, null, this.f2316h, 0);
    }

    @Override // N.c
    public final c f(b bVar) {
        Object[] objArr = this.f2316h;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z2 = false;
        for (int i2 = 0; i2 < length2; i2++) {
            Object obj = objArr[i2];
            if (((Boolean) bVar.k(obj)).booleanValue()) {
                if (!z2) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    F1.j.d(objArrCopyOf, "copyOf(this, size)");
                    z2 = true;
                    length = i2;
                }
            } else if (z2) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f2315i : new j(p053t1.k.Z(objArrCopyOf, 0, length));
    }

    @Override // N.c
    public final c g(int i2) {
        Object[] objArr = this.f2316h;
        K1.j.l(i2, objArr.length);
        if (objArr.length == 1) {
            return f2315i;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
        p053t1.k.W(objArr, objArrCopyOf, i2, i2 + 1, objArr.length);
        return new j(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        K1.j.l(i2, a());
        return this.f2316h[i2];
    }

    @Override // N.c
    public final c h(int i2, Object obj) {
        K1.j.l(i2, a());
        Object[] objArr = this.f2316h;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        F1.j.d(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i2] = obj;
        return new j(objArrCopyOf);
    }

    @Override // p053t1.e, java.util.List
    public final int indexOf(Object obj) {
        return p053t1.k.d0(this.f2316h, obj);
    }

    @Override // p053t1.e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f2316h;
        F1.j.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i2 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i2 < 0) {
                    return -1;
                }
                length = i2;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i3 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i3 < 0) {
                    return -1;
                }
                length2 = i3;
            }
        }
    }

    @Override // p053t1.e, java.util.List
    public final ListIterator listIterator(int i2) {
        K1.j.m(i2, a());
        return new d(this.f2316h, i2, a());
    }
}
