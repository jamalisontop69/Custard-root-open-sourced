package K;

import C.C0026o;
import J.C0114d;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class H extends H1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2057j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2059l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2062o;
    public int p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public G[] f2056i = new G[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f2058k = new int[16];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object[] f2060m = new Object[16];

    public static final int S(H h2, int i2) {
        h2.getClass();
        if (i2 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i2);
    }

    public final void T() {
        this.f2057j = 0;
        this.f2059l = 0;
        p053t1.k.a0(this.f2060m, 0, this.f2061n);
        this.f2061n = 0;
    }

    public final void U(InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        H h2;
        int i2;
        if (W()) {
            C0026o c0026o = new C0026o(this);
            do {
                h2 = (H) c0026o.f410e;
                G g2 = h2.f2056i[c0026o.f407b];
                F1.j.b(g2);
                g2.a(c0026o, interfaceC0116e, l2, c0149v);
                int i3 = c0026o.f407b;
                if (i3 >= h2.f2057j) {
                    break;
                }
                G g3 = h2.f2056i[i3];
                F1.j.b(g3);
                c0026o.f408c += g3.a;
                c0026o.f409d += g3.f2055b;
                i2 = c0026o.f407b + 1;
                c0026o.f407b = i2;
            } while (i2 < h2.f2057j);
        }
        T();
    }

    public final boolean V() {
        return this.f2057j == 0;
    }

    public final boolean W() {
        return this.f2057j != 0;
    }

    public final G X() {
        G g2 = this.f2056i[this.f2057j - 1];
        F1.j.b(g2);
        return g2;
    }

    public final void Y(G g2) {
        int i2 = g2.a;
        int i3 = g2.f2055b;
        if (i2 == 0 && i3 == 0) {
            Z(g2);
            return;
        }
        C0114d.U("Cannot push " + g2 + " without arguments because it expects " + i2 + " ints and " + i3 + " objects.");
        throw null;
    }

    public final void Z(G g2) {
        this.f2062o = 0;
        this.p = 0;
        int i2 = this.f2057j;
        G[] gArr = this.f2056i;
        if (i2 == gArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(gArr, i2 + (i2 > 1024 ? 1024 : i2));
            F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f2056i = (G[]) objArrCopyOf;
        }
        int i3 = this.f2059l + g2.a;
        int[] iArr = this.f2058k;
        int length = iArr.length;
        if (i3 > length) {
            int i4 = length + (length > 1024 ? 1024 : length);
            if (i4 >= i3) {
                i3 = i4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i3);
            F1.j.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2058k = iArrCopyOf;
        }
        int i5 = this.f2061n;
        int i6 = g2.f2055b;
        int i7 = i5 + i6;
        Object[] objArr = this.f2060m;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i7);
            F1.j.d(objArrCopyOf2, "copyOf(this, newSize)");
            this.f2060m = objArrCopyOf2;
        }
        G[] gArr2 = this.f2056i;
        int i9 = this.f2057j;
        this.f2057j = i9 + 1;
        gArr2[i9] = g2;
        this.f2059l += g2.a;
        this.f2061n += i6;
    }
}
