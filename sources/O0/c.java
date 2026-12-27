package O0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2379i;

    public c(float f2, float f3) {
        this.f2378h = f2;
        this.f2379i = f3;
    }

    @Override // O0.b
    public final float E() {
        return this.f2379i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f2378h, cVar.f2378h) == 0 && Float.compare(this.f2379i, cVar.f2379i) == 0;
    }

    @Override // O0.b
    public final float g() {
        return this.f2378h;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2379i) + (Float.hashCode(this.f2378h) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f2378h);
        sb.append(", fontScale=");
        return B.j.h(sb, this.f2379i, ')');
    }
}
