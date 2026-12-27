package T;

import G.C0078i0;
import J.C0114d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class q implements v, List, RandomAccess, G1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f2903h;

    public q() {
        N.j jVar = N.j.f2315i;
        p pVar = new p(jVar);
        if (n.a.c() != null) {
            p pVar2 = new p(jVar);
            pVar2.a = 1;
            pVar.f2930b = pVar2;
        }
        this.f2903h = pVar;
    }

    @Override // T.v
    public final x a() {
        return this.f2903h;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean add(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.r.a
            monitor-enter(r0)
            T.p r1 = r9.f2903h     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r2)     // Catch: java.lang.Throwable -> L5c
            T.x r1 = T.n.i(r1)     // Catch: java.lang.Throwable -> L5c
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f2901d     // Catch: java.lang.Throwable -> L5c
            N.c r1 = r1.f2900c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            F1.j.b(r1)
            N.c r3 = r1.c(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            T.p r1 = r9.f2903h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r5)
            java.lang.Object r5 = T.n.f2890b
            monitor-enter(r5)
            T.g r6 = T.n.k()     // Catch: java.lang.Throwable -> L56
            T.x r1 = T.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f2901d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f2900c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f2902e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f2902e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f2901d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r9 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            T.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r9 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r9
        L5c:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: T.q.add(java.lang.Object):boolean");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return f(new C0078i0(i2, collection));
    }

    @Override // T.v
    public final void b(x xVar) {
        xVar.f2930b = this.f2903h;
        this.f2903h = (p) xVar;
    }

    public final p c() {
        p pVar = this.f2903h;
        F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (p) n.t(pVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        g gVarK;
        p pVar = this.f2903h;
        F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (n.f2890b) {
            gVarK = n.k();
            p pVar2 = (p) n.w(pVar, this, gVarK);
            synchronized (r.a) {
                pVar2.f2900c = N.j.f2315i;
                pVar2.f2901d++;
                pVar2.f2902e++;
            }
        }
        n.n(gVarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return c().f2900c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return c().f2900c.containsAll(collection);
    }

    public final int e() {
        p pVar = this.f2903h;
        F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((p) n.i(pVar)).f2902e;
    }

    public final boolean f(E1.c cVar) {
        int i2;
        N.c cVar2;
        Object objK;
        g gVarK;
        boolean z2;
        do {
            Object obj = r.a;
            synchronized (obj) {
                p pVar = this.f2903h;
                F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i2 = pVar2.f2901d;
                cVar2 = pVar2.f2900c;
            }
            F1.j.b(cVar2);
            N.g gVarE = cVar2.e();
            objK = cVar.k(gVarE);
            N.c cVarC = gVarE.c();
            if (F1.j.a(cVarC, cVar2)) {
                break;
            }
            p pVar3 = this.f2903h;
            F1.j.c(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f2890b) {
                gVarK = n.k();
                p pVar4 = (p) n.w(pVar3, this, gVarK);
                synchronized (obj) {
                    int i3 = pVar4.f2901d;
                    if (i3 == i2) {
                        pVar4.f2900c = cVarC;
                        pVar4.f2901d = i3 + 1;
                        z2 = true;
                        pVar4.f2902e++;
                    } else {
                        z2 = false;
                    }
                }
            }
            n.n(gVarK, this);
        } while (!z2);
        return ((Boolean) objK).booleanValue();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(int r8, int r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = T.r.a
            monitor-enter(r0)
            T.p r1 = r7.f2903h     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r2)     // Catch: java.lang.Throwable -> L65
            T.x r1 = T.n.i(r1)     // Catch: java.lang.Throwable -> L65
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L65
            int r2 = r1.f2901d     // Catch: java.lang.Throwable -> L65
            N.c r1 = r1.f2900c     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            F1.j.b(r1)
            N.g r3 = r1.e()
            java.util.List r4 = r3.subList(r8, r9)
            r4.clear()
            N.c r3 = r3.c()
            boolean r1 = F1.j.a(r3, r1)
            if (r1 != 0) goto L64
            T.p r1 = r7.f2903h
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r4)
            java.lang.Object r4 = T.n.f2890b
            monitor-enter(r4)
            T.g r5 = T.n.k()     // Catch: java.lang.Throwable -> L5e
            T.x r1 = T.n.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L5e
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L5e
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5e
            int r6 = r1.f2901d     // Catch: java.lang.Throwable -> L53
            if (r6 != r2) goto L55
            r1.f2900c = r3     // Catch: java.lang.Throwable -> L53
            int r6 = r6 + 1
            r1.f2901d = r6     // Catch: java.lang.Throwable -> L53
            int r2 = r1.f2902e     // Catch: java.lang.Throwable -> L53
            r3 = 1
            int r2 = r2 + r3
            r1.f2902e = r2     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            r7 = move-exception
            goto L60
        L55:
            r3 = 0
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r4)
            T.n.n(r5, r7)
            if (r3 == 0) goto L0
            goto L64
        L5e:
            r7 = move-exception
            goto L62
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            throw r7     // Catch: java.lang.Throwable -> L5e
        L62:
            monitor-exit(r4)
            throw r7
        L64:
            return
        L65:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: T.q.g(int, int):void");
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return c().f2900c.get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return c().f2900c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return c().f2900c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return c().f2900c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new u(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        int i3;
        N.c cVar;
        g gVarK;
        boolean z2;
        Object obj = get(i2);
        do {
            Object obj2 = r.a;
            synchronized (obj2) {
                p pVar = this.f2903h;
                F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i3 = pVar2.f2901d;
                cVar = pVar2.f2900c;
            }
            F1.j.b(cVar);
            N.c cVarG = cVar.g(i2);
            if (F1.j.a(cVarG, cVar)) {
                break;
            }
            p pVar3 = this.f2903h;
            F1.j.c(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f2890b) {
                gVarK = n.k();
                p pVar4 = (p) n.w(pVar3, this, gVarK);
                synchronized (obj2) {
                    int i4 = pVar4.f2901d;
                    if (i4 == i3) {
                        pVar4.f2900c = cVarG;
                        z2 = true;
                        pVar4.f2902e++;
                        pVar4.f2901d = i4 + 1;
                    } else {
                        z2 = false;
                    }
                }
            }
            n.n(gVarK, this);
        } while (!z2);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005c */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean removeAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.r.a
            monitor-enter(r0)
            T.p r1 = r9.f2903h     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r2)     // Catch: java.lang.Throwable -> L62
            T.x r1 = T.n.i(r1)     // Catch: java.lang.Throwable -> L62
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L62
            int r2 = r1.f2901d     // Catch: java.lang.Throwable -> L62
            N.c r1 = r1.f2900c     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            F1.j.b(r1)
            N.b r3 = new N.b
            r4 = 0
            r3.<init>(r4, r10)
            N.c r3 = r1.f(r3)
            boolean r1 = F1.j.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2a
            goto L5b
        L2a:
            T.p r1 = r9.f2903h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r5)
            java.lang.Object r5 = T.n.f2890b
            monitor-enter(r5)
            T.g r6 = T.n.k()     // Catch: java.lang.Throwable -> L5c
            T.x r1 = T.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5c
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r1.f2901d     // Catch: java.lang.Throwable -> L51
            r8 = 1
            if (r7 != r2) goto L53
            r1.f2900c = r3     // Catch: java.lang.Throwable -> L51
            int r2 = r1.f2902e     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r8
            r1.f2902e = r2     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + 1
            r1.f2901d = r7     // Catch: java.lang.Throwable -> L51
            r4 = r8
            goto L53
        L51:
            r9 = move-exception
            goto L5e
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            T.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5b:
            return r4
        L5c:
            r9 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r9
        L62:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: T.q.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return f(new N.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        int i3;
        N.c cVar;
        g gVarK;
        boolean z2;
        Object obj2 = get(i2);
        do {
            Object obj3 = r.a;
            synchronized (obj3) {
                p pVar = this.f2903h;
                F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i3 = pVar2.f2901d;
                cVar = pVar2.f2900c;
            }
            F1.j.b(cVar);
            N.c cVarH = cVar.h(i2, obj);
            if (cVarH.equals(cVar)) {
                break;
            }
            p pVar3 = this.f2903h;
            F1.j.c(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f2890b) {
                gVarK = n.k();
                p pVar4 = (p) n.w(pVar3, this, gVarK);
                synchronized (obj3) {
                    int i4 = pVar4.f2901d;
                    if (i4 == i3) {
                        pVar4.f2900c = cVarH;
                        pVar4.f2901d = i4 + 1;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            n.n(gVarK, this);
        } while (!z2);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return c().f2900c.a();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (i2 >= 0 && i2 <= i3 && i3 <= size()) {
            return new z(this, i2, i3);
        }
        C0114d.U("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return F1.i.a(this);
    }

    public final String toString() {
        p pVar = this.f2903h;
        F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((p) n.i(pVar)).f2900c + ")@" + hashCode();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean addAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = T.r.a
            monitor-enter(r0)
            T.p r1 = r9.f2903h     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r2)     // Catch: java.lang.Throwable -> L5c
            T.x r1 = T.n.i(r1)     // Catch: java.lang.Throwable -> L5c
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f2901d     // Catch: java.lang.Throwable -> L5c
            N.c r1 = r1.f2900c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            F1.j.b(r1)
            N.c r3 = r1.d(r10)
            boolean r1 = F1.j.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            T.p r1 = r9.f2903h
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r5)
            java.lang.Object r5 = T.n.f2890b
            monitor-enter(r5)
            T.g r6 = T.n.k()     // Catch: java.lang.Throwable -> L56
            T.x r1 = T.n.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f2901d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f2900c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f2902e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f2902e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f2901d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r9 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            T.n.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r9 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r9
        L5c:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: T.q.addAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new u(this, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return F1.i.b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = T.r.a
            monitor-enter(r0)
            T.p r1 = r7.f2903h     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r2)     // Catch: java.lang.Throwable -> L5a
            T.x r1 = T.n.i(r1)     // Catch: java.lang.Throwable -> L5a
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f2901d     // Catch: java.lang.Throwable -> L5a
            N.c r1 = r1.f2900c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            F1.j.b(r1)
            N.c r3 = r1.b(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            T.p r1 = r7.f2903h
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            F1.j.c(r1, r4)
            java.lang.Object r4 = T.n.f2890b
            monitor-enter(r4)
            T.g r5 = T.n.k()     // Catch: java.lang.Throwable -> L54
            T.x r1 = T.n.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            T.p r1 = (T.p) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f2901d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.f2900c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f2902e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f2902e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f2901d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r7 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            T.n.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r7 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r7     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r7
        L5a:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: T.q.add(int, java.lang.Object):void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2;
        N.c cVar;
        boolean z2;
        g gVarK;
        do {
            Object obj2 = r.a;
            synchronized (obj2) {
                p pVar = this.f2903h;
                F1.j.c(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) n.i(pVar);
                i2 = pVar2.f2901d;
                cVar = pVar2.f2900c;
            }
            F1.j.b(cVar);
            int iIndexOf = cVar.indexOf(obj);
            N.c cVarG = iIndexOf != -1 ? cVar.g(iIndexOf) : cVar;
            z2 = false;
            if (F1.j.a(cVarG, cVar)) {
                return false;
            }
            p pVar3 = this.f2903h;
            F1.j.c(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f2890b) {
                try {
                    gVarK = n.k();
                    p pVar4 = (p) n.w(pVar3, this, gVarK);
                    synchronized (obj2) {
                        try {
                            int i3 = pVar4.f2901d;
                            if (i3 == i2) {
                                pVar4.f2900c = cVarG;
                                pVar4.f2902e++;
                                pVar4.f2901d = i3 + 1;
                                z2 = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            n.n(gVarK, this);
        } while (!z2);
        return true;
    }
}
