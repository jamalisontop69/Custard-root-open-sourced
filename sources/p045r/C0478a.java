package p045r;

import B.j;
import J.C0114d;
import J.C0135n0;
import J.Z;
import O0.b;
import O0.k;
import X0.c;
import p007c1.P;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0478a implements V {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0135n0 f6191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f6192d;

    public C0478a(String str, int i2) {
        this.a = i2;
        this.f6190b = str;
        c cVar = c.f3277e;
        Z z2 = Z.f1892m;
        this.f6191c = C0114d.M(cVar, z2);
        this.f6192d = C0114d.M(Boolean.TRUE, z2);
    }

    @Override // p045r.V
    public final int a(b bVar) {
        return e().f3278b;
    }

    @Override // p045r.V
    public final int b(b bVar, k kVar) {
        return e().f3279c;
    }

    @Override // p045r.V
    public final int c(b bVar) {
        return e().f3280d;
    }

    @Override // p045r.V
    public final int d(b bVar, k kVar) {
        return e().a;
    }

    public final c e() {
        return (c) this.f6191c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0478a) {
            return this.a == ((C0478a) obj).a;
        }
        return false;
    }

    public final void f(P p, int i2) {
        int i3 = this.a;
        if (i2 == 0 || (i2 & i3) != 0) {
            this.f6191c.setValue(p.a.f(i3));
            this.f6192d.setValue(Boolean.valueOf(p.a.o(i3)));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6190b);
        sb.append('(');
        sb.append(e().a);
        sb.append(", ");
        sb.append(e().f3278b);
        sb.append(", ");
        sb.append(e().f3279c);
        sb.append(", ");
        return j.i(sb, e().f3280d, ')');
    }
}
