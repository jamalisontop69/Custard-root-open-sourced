package O0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P0.a f2382j;

    public d(float f2, float f3, P0.a aVar) {
        this.f2380h = f2;
        this.f2381i = f3;
        this.f2382j = aVar;
    }

    @Override // O0.b
    public final float E() {
        return this.f2381i;
    }

    @Override // O0.b
    public final float Z(long j2) {
        if (n.a(m.b(j2), 4294967296L)) {
            return this.f2382j.a(m.c(j2));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f2380h, dVar.f2380h) == 0 && Float.compare(this.f2381i, dVar.f2381i) == 0 && F1.j.a(this.f2382j, dVar.f2382j);
    }

    @Override // O0.b
    public final float g() {
        return this.f2380h;
    }

    public final int hashCode() {
        return this.f2382j.hashCode() + B.j.a(this.f2381i, Float.hashCode(this.f2380h) * 31, 31);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return p031l0.c.M(this.f2382j.b(f2), 4294967296L);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f2380h + ", fontScale=" + this.f2381i + ", converter=" + this.f2382j + ')';
    }
}
