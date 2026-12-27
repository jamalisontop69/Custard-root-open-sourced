package J;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class K0 implements Iterable, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J0 f1822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1824j;

    public K0(J0 j2, int i2, int i3) {
        this.f1822h = j2;
        this.f1823i = i2;
        this.f1824j = i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2;
        ArrayList arrayList;
        int iS;
        J0 j2 = this.f1822h;
        if (j2.f1819n != this.f1824j) {
            throw new ConcurrentModificationException();
        }
        HashMap map = j2.p;
        C0112c c0112c = null;
        int i3 = this.f1823i;
        if (map != null) {
            if (!(!j2.f1818m)) {
                C0114d.w("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i3 >= 0 && i3 < (i2 = j2.f1814i) && (iS = C0114d.S((arrayList = j2.f1820o), i3, i2)) >= 0) {
                c0112c = (C0112c) arrayList.get(iS);
            }
            if (c0112c != null) {
            }
        }
        return new O(j2, i3 + 1, C0114d.j(j2.f1813h, i3) + i3);
    }
}
