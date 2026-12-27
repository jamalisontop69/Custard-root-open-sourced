package J;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: J.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0136o extends AbstractC0145t {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f1929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f1930e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f1931f = C0114d.M(R.d.f2603k, Z.f1890k);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f1932g;

    public C0136o(r rVar, int i2, boolean z2, boolean z3, C0157z c0157z) {
        this.f1932g = rVar;
        this.a = i2;
        this.f1927b = z2;
        this.f1928c = z3;
    }

    @Override // J.AbstractC0145t
    public final void a(C0151w c0151w, R.a aVar) {
        this.f1932g.f1965b.a(c0151w, aVar);
    }

    @Override // J.AbstractC0145t
    public final void b() {
        this.f1932g.f1988z--;
    }

    @Override // J.AbstractC0145t
    public final boolean c() {
        return this.f1932g.f1965b.c();
    }

    @Override // J.AbstractC0145t
    public final boolean d() {
        return this.f1927b;
    }

    @Override // J.AbstractC0145t
    public final boolean e() {
        return this.f1928c;
    }

    @Override // J.AbstractC0145t
    public final InterfaceC0142r0 f() {
        return (InterfaceC0142r0) this.f1931f.getValue();
    }

    @Override // J.AbstractC0145t
    public final int g() {
        return this.a;
    }

    @Override // J.AbstractC0145t
    public final p062w1.i h() {
        return this.f1932g.f1965b.h();
    }

    @Override // J.AbstractC0145t
    public final void i(C0151w c0151w) {
        r rVar = this.f1932g;
        rVar.f1965b.i(rVar.f1970g);
        rVar.f1965b.i(c0151w);
    }

    @Override // J.AbstractC0145t
    public final AbstractC0113c0 j(AbstractC0115d0 abstractC0115d0) {
        return this.f1932g.f1965b.j(abstractC0115d0);
    }

    @Override // J.AbstractC0145t
    public final void k(Set set) {
        HashSet hashSet = this.f1929d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f1929d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // J.AbstractC0145t
    public final void l(r rVar) {
        this.f1930e.add(rVar);
    }

    @Override // J.AbstractC0145t
    public final void m(C0151w c0151w) {
        this.f1932g.f1965b.m(c0151w);
    }

    @Override // J.AbstractC0145t
    public final void n() {
        this.f1932g.f1988z++;
    }

    @Override // J.AbstractC0145t
    public final void o(r rVar) {
        HashSet<Set> hashSet = this.f1929d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                F1.j.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(rVar.f1966c);
            }
        }
        F1.x.a(this.f1930e).remove(rVar);
    }

    @Override // J.AbstractC0145t
    public final void p(C0151w c0151w) {
        this.f1932g.f1965b.p(c0151w);
    }

    public final void q() {
        LinkedHashSet<r> linkedHashSet = this.f1930e;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.f1929d;
            if (hashSet != null) {
                for (r rVar : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(rVar.f1966c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
