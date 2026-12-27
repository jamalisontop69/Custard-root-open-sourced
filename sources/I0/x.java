package I0;

import C0.C0043g;

/* JADX INFO: loaded from: classes.dex */
public final class x implements i {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1715b;

    public x(String str, int i2) {
        this.a = new C0043g(str, null, 6);
        this.f1715b = i2;
    }

    @Override // I0.i
    public final void a(j jVar) {
        int i2 = jVar.f1696d;
        boolean z2 = i2 != -1;
        C0043g c0043g = this.a;
        if (z2) {
            jVar.d(i2, jVar.f1697e, c0043g.a);
            String str = c0043g.a;
            if (str.length() > 0) {
                jVar.e(i2, str.length() + i2);
            }
        } else {
            int i3 = jVar.f1694b;
            jVar.d(i3, jVar.f1695c, c0043g.a);
            String str2 = c0043g.a;
            if (str2.length() > 0) {
                jVar.e(i3, str2.length() + i3);
            }
        }
        int i4 = jVar.f1694b;
        int i5 = jVar.f1695c;
        int i6 = i4 == i5 ? i5 : -1;
        int i7 = this.f1715b;
        int iT = K1.j.t(i7 > 0 ? (i6 + i7) - 1 : (i6 + i7) - c0043g.a.length(), 0, jVar.a.b());
        jVar.f(iT, iT);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return F1.j.a(this.a.a, xVar.a.a) && this.f1715b == xVar.f1715b;
    }

    public final int hashCode() {
        return (this.a.a.hashCode() * 31) + this.f1715b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.a.a);
        sb.append("', newCursorPosition=");
        return B.j.i(sb, this.f1715b, ')');
    }
}
