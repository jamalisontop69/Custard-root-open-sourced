package I0;

/* JADX INFO: renamed from: I0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0107h implements i {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1693b;

    public C0107h(int i2, int i3) {
        this.a = i2;
        this.f1693b = i3;
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i3 + " respectively.").toString());
        }
    }

    @Override // I0.i
    public final void a(j jVar) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = i2 + 1;
            int i5 = jVar.f1694b;
            if (i5 <= i4) {
                i2 = i5;
                break;
            }
            i2 = (Character.isHighSurrogate(jVar.b((i5 - i4) + (-1))) && Character.isLowSurrogate(jVar.b(jVar.f1694b - i4))) ? i2 + 2 : i4;
        }
        int iB = 0;
        for (int i6 = 0; i6 < this.f1693b; i6++) {
            int i7 = iB + 1;
            int i8 = jVar.f1695c + i7;
            E0.d dVar = jVar.a;
            if (i8 >= dVar.b()) {
                iB = dVar.b() - jVar.f1695c;
                break;
            }
            iB = (Character.isHighSurrogate(jVar.b((jVar.f1695c + i7) + (-1))) && Character.isLowSurrogate(jVar.b(jVar.f1695c + i7))) ? iB + 2 : i7;
        }
        int i9 = jVar.f1695c;
        jVar.a(i9, iB + i9);
        int i10 = jVar.f1694b;
        jVar.a(i10 - i2, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0107h)) {
            return false;
        }
        C0107h c0107h = (C0107h) obj;
        return this.a == c0107h.a && this.f1693b == c0107h.f1693b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.f1693b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return B.j.i(sb, this.f1693b, ')');
    }
}
