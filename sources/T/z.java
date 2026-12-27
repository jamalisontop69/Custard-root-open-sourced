package T;

import J.C0114d;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class z implements List, G1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f2933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2936k;

    public z(q qVar, int i2, int i3) {
        this.f2933h = qVar;
        this.f2934i = i2;
        this.f2935j = qVar.e();
        this.f2936k = i3 - i2;
    }

    public final void a() {
        if (this.f2933h.e() != this.f2935j) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i2 = this.f2934i + this.f2936k;
        q qVar = this.f2933h;
        qVar.add(i2, obj);
        this.f2936k++;
        this.f2935j = qVar.e();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f2936k, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f2936k > 0) {
            a();
            int i2 = this.f2936k;
            int i3 = this.f2934i;
            q qVar = this.f2933h;
            qVar.g(i3, i2 + i3);
            this.f2936k = 0;
            this.f2935j = qVar.e();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        a();
        r.a(i2, this.f2936k);
        return this.f2933h.get(this.f2934i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i2 = this.f2936k;
        int i3 = this.f2934i;
        Iterator it = K1.j.T(i3, i2 + i3).iterator();
        while (it.hasNext()) {
            int iA = ((I1.c) it).a();
            if (F1.j.a(obj, this.f2933h.get(iA))) {
                return iA - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2936k == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i2 = this.f2936k;
        int i3 = this.f2934i;
        for (int i4 = (i2 + i3) - 1; i4 >= i3; i4--) {
            if (F1.j.a(obj, this.f2933h.get(i4))) {
                return i4 - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z2 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z2) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006e */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean retainAll(java.util.Collection r14) {
        /*
            r13 = this;
            r13.a()
            T.q r0 = r13.f2933h
            int r1 = r13.f2934i
            int r2 = r13.f2936k
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = T.r.a
            monitor-enter(r4)
            T.p r5 = r0.f2903h     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r5, r6)     // Catch: java.lang.Throwable -> L8d
            T.x r5 = T.n.i(r5)     // Catch: java.lang.Throwable -> L8d
            T.p r5 = (T.p) r5     // Catch: java.lang.Throwable -> L8d
            int r6 = r5.f2901d     // Catch: java.lang.Throwable -> L8d
            N.c r5 = r5.f2900c     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            F1.j.b(r5)
            N.g r7 = r5.e()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            N.c r7 = r7.c()
            boolean r5 = F1.j.a(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L74
            T.p r5 = r0.f2903h
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r5, r10)
            java.lang.Object r10 = T.n.f2890b
            monitor-enter(r10)
            T.g r11 = T.n.k()     // Catch: java.lang.Throwable -> L6e
            T.x r5 = T.n.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L6e
            T.p r5 = (T.p) r5     // Catch: java.lang.Throwable -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6e
            int r12 = r5.f2901d     // Catch: java.lang.Throwable -> L63
            if (r12 != r6) goto L65
            r5.f2900c = r7     // Catch: java.lang.Throwable -> L63
            int r12 = r12 + 1
            r5.f2901d = r12     // Catch: java.lang.Throwable -> L63
            int r6 = r5.f2902e     // Catch: java.lang.Throwable -> L63
            int r6 = r6 + r8
            r5.f2902e = r6     // Catch: java.lang.Throwable -> L63
            r5 = r8
            goto L66
        L63:
            r13 = move-exception
            goto L70
        L65:
            r5 = r9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r10)
            T.n.n(r11, r0)
            if (r5 == 0) goto Le
            goto L74
        L6e:
            r13 = move-exception
            goto L72
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r13     // Catch: java.lang.Throwable -> L6e
        L72:
            monitor-exit(r10)
            throw r13
        L74:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L88
            T.q r14 = r13.f2933h
            int r14 = r14.e()
            r13.f2935j = r14
            int r14 = r13.f2936k
            int r14 = r14 - r3
            r13.f2936k = r14
        L88:
            if (r3 <= 0) goto L8b
            goto L8c
        L8b:
            r8 = r9
        L8c:
            return r8
        L8d:
            r13 = move-exception
            monitor-exit(r4)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: T.z.retainAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        r.a(i2, this.f2936k);
        a();
        int i3 = i2 + this.f2934i;
        q qVar = this.f2933h;
        Object obj2 = qVar.set(i3, obj);
        this.f2935j = qVar.e();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2936k;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (!(i2 >= 0 && i2 <= i3 && i3 <= this.f2936k)) {
            C0114d.U("fromIndex or toIndex are out of bounds");
            throw null;
        }
        a();
        int i4 = this.f2934i;
        return new z(this.f2933h, i2 + i4, i3 + i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return F1.i.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        a();
        F1.s sVar = new F1.s();
        sVar.f803h = i2 - 1;
        return new y(sVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return F1.i.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        a();
        int i3 = i2 + this.f2934i;
        q qVar = this.f2933h;
        boolean zAddAll = qVar.addAll(i3, collection);
        if (zAddAll) {
            this.f2936k = collection.size() + this.f2936k;
            this.f2935j = qVar.e();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        a();
        int i3 = this.f2934i + i2;
        q qVar = this.f2933h;
        Object objRemove = qVar.remove(i3);
        this.f2936k--;
        this.f2935j = qVar.e();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        a();
        int i3 = this.f2934i + i2;
        q qVar = this.f2933h;
        qVar.add(i3, obj);
        this.f2936k++;
        this.f2935j = qVar.e();
    }
}
