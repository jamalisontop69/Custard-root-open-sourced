package I0;

import C0.C0043g;
import C0.J;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f1718c;

    static {
        A.z zVar = S.o.a;
    }

    public z(C0043g c0043g, long j2, J j3) {
        J j4;
        this.a = c0043g;
        this.f1717b = H1.a.o(j2, c0043g.a.length());
        if (j3 != null) {
            j4 = new J(H1.a.o(j3.a, c0043g.a.length()));
        } else {
            j4 = null;
        }
        this.f1718c = j4;
    }

    public static z a(z zVar, C0043g c0043g, long j2, int i2) {
        if ((i2 & 1) != 0) {
            c0043g = zVar.a;
        }
        if ((i2 & 2) != 0) {
            j2 = zVar.f1717b;
        }
        J j3 = (i2 & 4) != 0 ? zVar.f1718c : null;
        zVar.getClass();
        return new z(c0043g, j2, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return J.a(this.f1717b, zVar.f1717b) && F1.j.a(this.f1718c, zVar.f1718c) && F1.j.a(this.a, zVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i2 = J.f524c;
        int iB = B.j.b(iHashCode, 31, this.f1717b);
        J j2 = this.f1718c;
        return iB + (j2 != null ? Long.hashCode(j2.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) J.g(this.f1717b)) + ", composition=" + this.f1718c + ')';
    }

    public z(String str, long j2, int i2) {
        this(new C0043g((i2 & 1) != 0 ? "" : str, null, 6), (i2 & 2) != 0 ? J.f523b : j2, (J) null);
    }
}
