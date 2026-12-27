package p019h0;

import F1.j;
import G1.a;
import O.g;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F extends H implements Iterable, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f4678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f4679m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f4680n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f4681o;
    public final List p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f4682q;

    public F(String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, List list, List list2) {
        this.f4674h = str;
        this.f4675i = f2;
        this.f4676j = f3;
        this.f4677k = f4;
        this.f4678l = f5;
        this.f4679m = f6;
        this.f4680n = f7;
        this.f4681o = f8;
        this.p = list;
        this.f4682q = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof F)) {
            F f2 = (F) obj;
            return j.a(this.f4674h, f2.f4674h) && this.f4675i == f2.f4675i && this.f4676j == f2.f4676j && this.f4677k == f2.f4677k && this.f4678l == f2.f4678l && this.f4679m == f2.f4679m && this.f4680n == f2.f4680n && this.f4681o == f2.f4681o && j.a(this.p, f2.p) && j.a(this.f4682q, f2.f4682q);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4682q.hashCode() + ((this.p.hashCode() + B.j.a(this.f4681o, B.j.a(this.f4680n, B.j.a(this.f4679m, B.j.a(this.f4678l, B.j.a(this.f4677k, B.j.a(this.f4676j, B.j.a(this.f4675i, this.f4674h.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this);
    }
}
