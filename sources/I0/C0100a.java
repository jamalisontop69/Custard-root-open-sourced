package I0;

import C0.C0043g;

/* JADX INFO: renamed from: I0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0100a implements i {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1668b;

    public C0100a(C0043g c0043g, int i2) {
        this.a = c0043g;
        this.f1668b = i2;
    }

    @Override // I0.i
    public final void a(j jVar) {
        int i2 = jVar.f1696d;
        boolean z2 = i2 != -1;
        C0043g c0043g = this.a;
        if (z2) {
            jVar.d(i2, jVar.f1697e, c0043g.a);
        } else {
            jVar.d(jVar.f1694b, jVar.f1695c, c0043g.a);
        }
        int i3 = jVar.f1694b;
        int i4 = jVar.f1695c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.f1668b;
        int iT = K1.j.t(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - c0043g.a.length(), 0, jVar.a.b());
        jVar.f(iT, iT);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0100a)) {
            return false;
        }
        C0100a c0100a = (C0100a) obj;
        return F1.j.a(this.a.a, c0100a.a.a) && this.f1668b == c0100a.f1668b;
    }

    public final int hashCode() {
        return (this.a.a.hashCode() * 31) + this.f1668b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.a.a);
        sb.append("', newCursorPosition=");
        return B.j.i(sb, this.f1668b, ')');
    }

    public C0100a(String str, int i2) {
        this(new C0043g(str, null, 6), i2);
    }
}
