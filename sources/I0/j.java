package I0;

import C.C0026o;
import C0.C0043g;
import C0.J;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final E0.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1697e;

    public j(C0043g c0043g, long j2) {
        String str = c0043g.a;
        E0.d dVar = new E0.d();
        dVar.f667d = str;
        dVar.f665b = -1;
        dVar.f666c = -1;
        this.a = dVar;
        this.f1694b = J.e(j2);
        this.f1695c = J.d(j2);
        this.f1696d = -1;
        this.f1697e = -1;
        int iE = J.e(j2);
        int iD = J.d(j2);
        String str2 = c0043g.a;
        if (iE < 0 || iE > str2.length()) {
            StringBuilder sbJ = B.j.j(iE, "start (", ") offset is outside of text region ");
            sbJ.append(str2.length());
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        if (iD < 0 || iD > str2.length()) {
            StringBuilder sbJ2 = B.j.j(iD, "end (", ") offset is outside of text region ");
            sbJ2.append(str2.length());
            throw new IndexOutOfBoundsException(sbJ2.toString());
        }
        if (iE > iD) {
            throw new IllegalArgumentException(B.j.g("Do not set reversed range: ", iE, " > ", iD));
        }
    }

    public final void a(int i2, int i3) {
        long jC = H1.a.c(i2, i3);
        this.a.g(i2, i3, "");
        long jU = K1.j.U(H1.a.c(this.f1694b, this.f1695c), jC);
        h(J.e(jU));
        g(J.d(jU));
        int i4 = this.f1696d;
        if (i4 != -1) {
            long jU2 = K1.j.U(H1.a.c(i4, this.f1697e), jC);
            if (J.b(jU2)) {
                this.f1696d = -1;
                this.f1697e = -1;
            } else {
                this.f1696d = J.e(jU2);
                this.f1697e = J.d(jU2);
            }
        }
    }

    public final char b(int i2) {
        E0.d dVar = this.a;
        C0026o c0026o = (C0026o) dVar.f668e;
        if (c0026o != null && i2 >= dVar.f665b) {
            int iB = c0026o.f407b - c0026o.b();
            int i3 = dVar.f665b;
            if (i2 >= iB + i3) {
                return ((String) dVar.f667d).charAt(i2 - ((iB - dVar.f666c) + i3));
            }
            int i4 = i2 - i3;
            int i5 = c0026o.f408c;
            return i4 < i5 ? ((char[]) c0026o.f410e)[i4] : ((char[]) c0026o.f410e)[(i4 - i5) + c0026o.f409d];
        }
        return ((String) dVar.f667d).charAt(i2);
    }

    public final J c() {
        int i2 = this.f1696d;
        if (i2 != -1) {
            return new J(H1.a.c(i2, this.f1697e));
        }
        return null;
    }

    public final void d(int i2, int i3, String str) {
        E0.d dVar = this.a;
        if (i2 < 0 || i2 > dVar.b()) {
            StringBuilder sbJ = B.j.j(i2, "start (", ") offset is outside of text region ");
            sbJ.append(dVar.b());
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        if (i3 < 0 || i3 > dVar.b()) {
            StringBuilder sbJ2 = B.j.j(i3, "end (", ") offset is outside of text region ");
            sbJ2.append(dVar.b());
            throw new IndexOutOfBoundsException(sbJ2.toString());
        }
        if (i2 > i3) {
            throw new IllegalArgumentException(B.j.g("Do not set reversed range: ", i2, " > ", i3));
        }
        dVar.g(i2, i3, str);
        h(str.length() + i2);
        g(str.length() + i2);
        this.f1696d = -1;
        this.f1697e = -1;
    }

    public final void e(int i2, int i3) {
        E0.d dVar = this.a;
        if (i2 < 0 || i2 > dVar.b()) {
            StringBuilder sbJ = B.j.j(i2, "start (", ") offset is outside of text region ");
            sbJ.append(dVar.b());
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        if (i3 < 0 || i3 > dVar.b()) {
            StringBuilder sbJ2 = B.j.j(i3, "end (", ") offset is outside of text region ");
            sbJ2.append(dVar.b());
            throw new IndexOutOfBoundsException(sbJ2.toString());
        }
        if (i2 >= i3) {
            throw new IllegalArgumentException(B.j.g("Do not set reversed or empty range: ", i2, " > ", i3));
        }
        this.f1696d = i2;
        this.f1697e = i3;
    }

    public final void f(int i2, int i3) {
        E0.d dVar = this.a;
        if (i2 < 0 || i2 > dVar.b()) {
            StringBuilder sbJ = B.j.j(i2, "start (", ") offset is outside of text region ");
            sbJ.append(dVar.b());
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        if (i3 < 0 || i3 > dVar.b()) {
            StringBuilder sbJ2 = B.j.j(i3, "end (", ") offset is outside of text region ");
            sbJ2.append(dVar.b());
            throw new IndexOutOfBoundsException(sbJ2.toString());
        }
        if (i2 > i3) {
            throw new IllegalArgumentException(B.j.g("Do not set reversed range: ", i2, " > ", i3));
        }
        h(i2);
        g(i3);
    }

    public final void g(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(B.j.f("Cannot set selectionEnd to a negative value: ", i2).toString());
        }
        this.f1695c = i2;
    }

    public final void h(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(B.j.f("Cannot set selectionStart to a negative value: ", i2).toString());
        }
        this.f1694b = i2;
    }

    public final String toString() {
        return this.a.toString();
    }
}
