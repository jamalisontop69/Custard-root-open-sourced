package N0;

import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.L;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m {
    public final L a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2320b;

    public b(L l2, float f2) {
        this.a = l2;
        this.f2320b = f2;
    }

    @Override // N0.m
    public final long a() {
        int i2 = C0316s.f4450h;
        return C0316s.f4449g;
    }

    @Override // N0.m
    public final AbstractC0313o b() {
        return this.a;
    }

    @Override // N0.m
    public final float c() {
        return this.f2320b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return F1.j.a(this.a, bVar.a) && Float.compare(this.f2320b, bVar.f2320b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2320b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.a);
        sb.append(", alpha=");
        return B.j.h(sb, this.f2320b, ')');
    }
}
