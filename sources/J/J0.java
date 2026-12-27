package J;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class J0 implements Iterable, G1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1814i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1819n;
    public HashMap p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p021i.q f1821q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f1813h = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f1815j = new Object[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1820o = new ArrayList();

    public final int a(C0112c c0112c) {
        if (!(!this.f1818m)) {
            C0114d.w("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c0112c.a()) {
            return c0112c.a;
        }
        C0114d.U("Anchor refers to a group that was removed");
        throw null;
    }

    public final void b() {
        this.p = new HashMap();
    }

    public final I0 c() {
        if (this.f1818m) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.f1817l++;
        return new I0(this);
    }

    public final L0 d() {
        if (!(!this.f1818m)) {
            C0114d.w("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (!(this.f1817l <= 0)) {
            C0114d.w("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f1818m = true;
        this.f1819n++;
        return new L0(this);
    }

    public final boolean e(C0112c c0112c) {
        int iS;
        return c0112c.a() && (iS = C0114d.S(this.f1820o, c0112c.a, this.f1814i)) >= 0 && F1.j.a(this.f1820o.get(iS), c0112c);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new O(this, 0, this.f1814i);
    }
}
