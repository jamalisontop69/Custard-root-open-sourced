package I0;

/* JADX INFO: renamed from: I0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0106g implements i {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1692b;

    public C0106g(int i2, int i3) {
        this.a = i2;
        this.f1692b = i3;
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i3 + " respectively.").toString());
        }
    }

    @Override // I0.i
    public final void a(j jVar) {
        int i2 = jVar.f1695c;
        int i3 = this.f1692b;
        int iB = i2 + i3;
        int i4 = (i2 ^ iB) & (i3 ^ iB);
        E0.d dVar = jVar.a;
        if (i4 < 0) {
            iB = dVar.b();
        }
        jVar.a(jVar.f1695c, Math.min(iB, dVar.b()));
        int i5 = jVar.f1694b;
        int i6 = this.a;
        int i7 = i5 - i6;
        if (((i6 ^ i5) & (i5 ^ i7)) < 0) {
            i7 = 0;
        }
        jVar.a(Math.max(0, i7), jVar.f1694b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0106g)) {
            return false;
        }
        C0106g c0106g = (C0106g) obj;
        return this.a == c0106g.a && this.f1692b == c0106g.f1692b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.f1692b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return B.j.i(sb, this.f1692b, ')');
    }
}
