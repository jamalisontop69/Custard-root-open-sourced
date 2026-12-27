package I1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f1727k = new d(1, 0, 1);

    @Override // I1.b
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f1720h == dVar.f1720h) {
                    if (this.f1721i == dVar.f1721i) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // I1.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f1721i + (this.f1720h * 31);
    }

    @Override // I1.b
    public final boolean isEmpty() {
        return this.f1720h > this.f1721i;
    }

    @Override // I1.b
    public final String toString() {
        return this.f1720h + ".." + this.f1721i;
    }
}
