package V;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3037c;

    public g(float f2, float f3) {
        this.f3036b = f2;
        this.f3037c = f3;
    }

    @Override // V.c
    public final long a(long j2, long j3, O0.k kVar) {
        float f2 = (((int) (j3 >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f3 = (((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        O0.k kVar2 = O0.k.f2388h;
        float f4 = this.f3036b;
        if (kVar != kVar2) {
            f4 *= -1;
        }
        float f5 = 1;
        return H1.a.b(Math.round((f4 + f5) * f2), Math.round((f5 + this.f3037c) * f3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f3036b, gVar.f3036b) == 0 && Float.compare(this.f3037c, gVar.f3037c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3037c) + (Float.hashCode(this.f3036b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f3036b);
        sb.append(", verticalBias=");
        return B.j.h(sb, this.f3037c, ')');
    }
}
