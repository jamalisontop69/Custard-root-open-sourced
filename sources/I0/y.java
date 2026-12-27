package I0;

/* JADX INFO: loaded from: classes.dex */
public final class y implements i {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1716b;

    public y(int i2, int i3) {
        this.a = i2;
        this.f1716b = i3;
    }

    @Override // I0.i
    public final void a(j jVar) {
        int iT = K1.j.t(this.a, 0, jVar.a.b());
        int iT2 = K1.j.t(this.f1716b, 0, jVar.a.b());
        if (iT < iT2) {
            jVar.f(iT, iT2);
        } else {
            jVar.f(iT2, iT);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.a == yVar.a && this.f1716b == yVar.f1716b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.f1716b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return B.j.i(sb, this.f1716b, ')');
    }
}
