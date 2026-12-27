package K;

import J.AbstractC0113c0;
import J.AbstractC0115d0;
import J.AbstractC0145t;
import J.C0112c;
import J.C0114d;
import J.Q;
import J.V0;
import java.util.ArrayList;

/* JADX INFO: renamed from: K.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0160b {
    public final J.r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0159a f2064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2065c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2069g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2074l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f2066d = new Q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2067e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V0 f2070h = new V0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2071i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2072j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2073k = -1;

    public C0160b(J.r rVar, C0159a c0159a) {
        this.a = rVar;
        this.f2064b = c0159a;
    }

    public final void a(ArrayList arrayList, R.b bVar) {
        C0159a c0159a = this.f2064b;
        c0159a.getClass();
        if (!arrayList.isEmpty()) {
            C0165g c0165g = C0165g.f2080c;
            H h2 = c0159a.f2063i;
            h2.Z(c0165g);
            p031l0.c.Q(h2, 1, arrayList);
            p031l0.c.Q(h2, 0, bVar);
            int i2 = h2.f2062o;
            int i3 = c0165g.a;
            int iS = H.S(h2, i3);
            int i4 = c0165g.f2055b;
            if (i2 == iS && h2.p == H.S(h2, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (((1 << i6) & h2.f2062o) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0165g.b(i6));
                    i5++;
                }
            }
            String string = sb.toString();
            StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                if (((1 << i8) & h2.p) != 0) {
                    if (i5 > 0) {
                        sbK.append(", ");
                    }
                    sbK.append(c0165g.c(i8));
                    i7++;
                }
            }
            String string2 = sbK.toString();
            F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0165g);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.p(sb2, i5, " int arguments (", string, ") and ");
            B.j.r(sb2, i7, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void b(AbstractC0113c0 abstractC0113c0, AbstractC0145t abstractC0145t, AbstractC0115d0 abstractC0115d0, AbstractC0115d0 abstractC0115d1) {
        C0159a c0159a = this.f2064b;
        c0159a.getClass();
        C0166h c0166h = C0166h.f2081c;
        H h2 = c0159a.f2063i;
        h2.Z(c0166h);
        p031l0.c.Q(h2, 0, abstractC0113c0);
        p031l0.c.Q(h2, 1, abstractC0145t);
        p031l0.c.Q(h2, 3, abstractC0115d1);
        p031l0.c.Q(h2, 2, abstractC0115d0);
        int i2 = h2.f2062o;
        int i3 = c0166h.a;
        int iS = H.S(h2, i3);
        int i4 = c0166h.f2055b;
        if (i2 == iS && h2.p == H.S(h2, i4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (((1 << i6) & h2.f2062o) != 0) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(c0166h.b(i6));
                i5++;
            }
        }
        String string = sb.toString();
        StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (((1 << i8) & h2.p) != 0) {
                if (i5 > 0) {
                    sbK.append(", ");
                }
                sbK.append(c0166h.c(i8));
                i7++;
            }
        }
        String string2 = sbK.toString();
        F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(c0166h);
        sb2.append(". Not all arguments were provided. Missing ");
        B.j.p(sb2, i5, " int arguments (", string, ") and ");
        B.j.r(sb2, i7, " object arguments (", string2, ").");
        throw null;
    }

    public final void c(R.b bVar, C0112c c0112c) {
        f();
        C0159a c0159a = this.f2064b;
        c0159a.getClass();
        j jVar = j.f2083c;
        H h2 = c0159a.f2063i;
        h2.Z(jVar);
        p031l0.c.Q(h2, 0, bVar);
        p031l0.c.Q(h2, 1, c0112c);
        int i2 = h2.f2062o;
        int i3 = jVar.a;
        int iS = H.S(h2, i3);
        int i4 = jVar.f2055b;
        if (i2 == iS && h2.p == H.S(h2, i4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (((1 << i6) & h2.f2062o) != 0) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(jVar.b(i6));
                i5++;
            }
        }
        String string = sb.toString();
        StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (((1 << i8) & h2.p) != 0) {
                if (i5 > 0) {
                    sbK.append(", ");
                }
                sbK.append(jVar.c(i8));
                i7++;
            }
        }
        String string2 = sbK.toString();
        F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(jVar);
        sb2.append(". Not all arguments were provided. Missing ");
        B.j.p(sb2, i5, " int arguments (", string, ") and ");
        B.j.r(sb2, i7, " object arguments (", string2, ").");
        throw null;
    }

    public final void d(C0159a c0159a, R.b bVar) {
        C0159a c0159a2 = this.f2064b;
        c0159a2.getClass();
        if (c0159a.f2063i.W()) {
            C0164f c0164f = C0164f.f2079c;
            H h2 = c0159a2.f2063i;
            h2.Z(c0164f);
            p031l0.c.Q(h2, 0, c0159a);
            p031l0.c.Q(h2, 1, bVar);
            int i2 = h2.f2062o;
            int i3 = c0164f.a;
            int iS = H.S(h2, i3);
            int i4 = c0164f.f2055b;
            if (i2 == iS && h2.p == H.S(h2, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (((1 << i6) & h2.f2062o) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0164f.b(i6));
                    i5++;
                }
            }
            String string = sb.toString();
            StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                if (((1 << i8) & h2.p) != 0) {
                    if (i5 > 0) {
                        sbK.append(", ");
                    }
                    sbK.append(c0164f.c(i8));
                    i7++;
                }
            }
            String string2 = sbK.toString();
            F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0164f);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.p(sb2, i5, " int arguments (", string, ") and ");
            B.j.r(sb2, i7, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void e() {
        g();
        V0 v2 = this.f2070h;
        if (!(!v2.f1883h.isEmpty())) {
            this.f2069g++;
        } else {
            ArrayList arrayList = v2.f1883h;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void f() {
        int i2 = this.f2069g;
        if (i2 > 0) {
            C0159a c0159a = this.f2064b;
            c0159a.getClass();
            E e2 = E.f2053c;
            H h2 = c0159a.f2063i;
            h2.Z(e2);
            p031l0.c.P(h2, 0, i2);
            int i3 = h2.f2062o;
            int i4 = e2.a;
            int iS = H.S(h2, i4);
            int i5 = e2.f2055b;
            if (i3 != iS || h2.p != H.S(h2, i5)) {
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i4; i7++) {
                    if (((1 << i7) & h2.f2062o) != 0) {
                        if (i6 > 0) {
                            sb.append(", ");
                        }
                        sb.append(e2.b(i7));
                        i6++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                int i8 = 0;
                int i9 = 0;
                while (i8 < i5) {
                    int i10 = i5;
                    if (((1 << i8) & h2.p) != 0) {
                        if (i6 > 0) {
                            sbK.append(", ");
                        }
                        sbK.append(e2.c(i8));
                        i9++;
                    }
                    i8++;
                    i5 = i10;
                }
                String string2 = sbK.toString();
                F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(e2);
                sb2.append(". Not all arguments were provided. Missing ");
                B.j.p(sb2, i6, " int arguments (", string, ") and ");
                B.j.r(sb2, i9, " object arguments (", string2, ").");
                throw null;
            }
            this.f2069g = 0;
        }
        V0 v2 = this.f2070h;
        if (!v2.f1883h.isEmpty()) {
            C0159a c0159a2 = this.f2064b;
            ArrayList arrayList = v2.f1883h;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = arrayList.get(i11);
            }
            c0159a2.getClass();
            if (!(size == 0)) {
                k kVar = k.f2084c;
                H h3 = c0159a2.f2063i;
                h3.Z(kVar);
                p031l0.c.Q(h3, 0, objArr);
                int i12 = h3.f2062o;
                int i13 = kVar.a;
                int iS2 = H.S(h3, i13);
                int i14 = kVar.f2055b;
                if (i12 != iS2 || h3.p != H.S(h3, i14)) {
                    StringBuilder sb3 = new StringBuilder();
                    int i15 = 0;
                    for (int i16 = 0; i16 < i13; i16++) {
                        if (((1 << i16) & h3.f2062o) != 0) {
                            if (i15 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(kVar.b(i16));
                            i15++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbK2 = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < i14) {
                        int i19 = i14;
                        if (((1 << i17) & h3.p) != 0) {
                            if (i15 > 0) {
                                sbK2.append(", ");
                            }
                            sbK2.append(kVar.c(i17));
                            i18++;
                        }
                        i17++;
                        i14 = i19;
                    }
                    String string4 = sbK2.toString();
                    F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(kVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb4, i15, " int arguments (", string3, ") and ");
                    B.j.r(sb4, i18, " object arguments (", string4, ").");
                    throw null;
                }
            }
            arrayList.clear();
        }
    }

    public final void g() {
        int i2 = this.f2074l;
        if (i2 > 0) {
            int i3 = this.f2071i;
            if (i3 >= 0) {
                f();
                C0159a c0159a = this.f2064b;
                c0159a.getClass();
                x xVar = x.f2101c;
                H h2 = c0159a.f2063i;
                h2.Z(xVar);
                p031l0.c.P(h2, 0, i3);
                p031l0.c.P(h2, 1, i2);
                int i4 = h2.f2062o;
                int i5 = xVar.a;
                int iS = H.S(h2, i5);
                int i6 = xVar.f2055b;
                if (i4 != iS || h2.p != H.S(h2, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    for (int i8 = 0; i8 < i5; i8++) {
                        if (((1 << i8) & h2.f2062o) != 0) {
                            if (i7 > 0) {
                                sb.append(", ");
                            }
                            sb.append(xVar.b(i8));
                            i7++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < i6) {
                        int i11 = i6;
                        if (((1 << i10) & h2.p) != 0) {
                            if (i7 > 0) {
                                sbK.append(", ");
                            }
                            sbK.append(xVar.c(i10));
                            i9++;
                        }
                        i10++;
                        i6 = i11;
                    }
                    String string2 = sbK.toString();
                    F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(xVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb2, i7, " int arguments (", string, ") and ");
                    B.j.r(sb2, i9, " object arguments (", string2, ").");
                    throw null;
                }
                this.f2071i = -1;
            } else {
                int i12 = this.f2073k;
                int i13 = this.f2072j;
                f();
                C0159a c0159a2 = this.f2064b;
                c0159a2.getClass();
                u uVar = u.f2098c;
                H h3 = c0159a2.f2063i;
                h3.Z(uVar);
                p031l0.c.P(h3, 1, i12);
                p031l0.c.P(h3, 0, i13);
                p031l0.c.P(h3, 2, i2);
                int i14 = h3.f2062o;
                int i15 = uVar.a;
                int iS2 = H.S(h3, i15);
                int i16 = uVar.f2055b;
                if (i14 != iS2 || h3.p != H.S(h3, i16)) {
                    StringBuilder sb3 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i15; i18++) {
                        if (((1 << i18) & h3.f2062o) != 0) {
                            if (i17 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(uVar.b(i18));
                            i17++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbK2 = B.j.k(string3, "StringBuilder().apply(builderAction).toString()");
                    int i19 = 0;
                    int i20 = 0;
                    while (i19 < i16) {
                        int i21 = i16;
                        if (((1 << i19) & h3.p) != 0) {
                            if (i17 > 0) {
                                sbK2.append(", ");
                            }
                            sbK2.append(uVar.c(i19));
                            i20++;
                        }
                        i19++;
                        i16 = i21;
                    }
                    String string4 = sbK2.toString();
                    F1.j.d(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(uVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    B.j.p(sb4, i17, " int arguments (", string3, ") and ");
                    B.j.r(sb4, i20, " object arguments (", string4, ").");
                    throw null;
                }
                this.f2072j = -1;
                this.f2073k = -1;
            }
            this.f2074l = 0;
        }
    }

    public final void h(boolean z2) {
        J.r rVar = this.a;
        int i2 = z2 ? rVar.f1954F.f1805i : rVar.f1954F.f1803g;
        int i3 = i2 - this.f2068f;
        if (!(i3 >= 0)) {
            C0114d.w("Tried to seek backward");
            throw null;
        }
        if (i3 > 0) {
            C0159a c0159a = this.f2064b;
            c0159a.getClass();
            C0162d c0162d = C0162d.f2077c;
            H h2 = c0159a.f2063i;
            h2.Z(c0162d);
            p031l0.c.P(h2, 0, i3);
            int i4 = h2.f2062o;
            int i5 = c0162d.a;
            int iS = H.S(h2, i5);
            int i6 = c0162d.f2055b;
            if (i4 == iS && h2.p == H.S(h2, i6)) {
                this.f2068f = i2;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                if (((1 << i8) & h2.f2062o) != 0) {
                    if (i7 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0162d.b(i8));
                    i7++;
                }
            }
            String string = sb.toString();
            StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                if (((1 << i10) & h2.p) != 0) {
                    if (i7 > 0) {
                        sbK.append(", ");
                    }
                    sbK.append(c0162d.c(i10));
                    i9++;
                }
            }
            String string2 = sbK.toString();
            F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0162d);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.p(sb2, i7, " int arguments (", string, ") and ");
            B.j.r(sb2, i9, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void i(int i2, int i3) {
        if (i3 > 0) {
            if (!(i2 >= 0)) {
                C0114d.w("Invalid remove index " + i2);
                throw null;
            }
            if (this.f2071i == i2) {
                this.f2074l += i3;
                return;
            }
            g();
            this.f2071i = i2;
            this.f2074l = i3;
        }
    }
}
