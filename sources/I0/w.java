package I0;

/* JADX INFO: loaded from: classes.dex */
public final class w implements i {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1714b;

    public w(int i2, int i3) {
        this.a = i2;
        this.f1714b = i3;
    }

    @Override // I0.i
    public final void a(j jVar) {
        if (jVar.f1696d != -1) {
            jVar.f1696d = -1;
            jVar.f1697e = -1;
        }
        E0.d dVar = jVar.a;
        int iT = K1.j.t(this.a, 0, dVar.b());
        int iT2 = K1.j.t(this.f1714b, 0, dVar.b());
        if (iT != iT2) {
            if (iT < iT2) {
                jVar.e(iT, iT2);
            } else {
                jVar.e(iT2, iT);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.a == wVar.a && this.f1714b == wVar.f1714b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.f1714b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.a);
        sb.append(", end=");
        return B.j.i(sb, this.f1714b, ')');
    }
}
