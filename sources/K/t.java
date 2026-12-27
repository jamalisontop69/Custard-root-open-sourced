package K;

import C.C0026o;
import J.C0112c;
import J.C0114d;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f2097c = new t(1, 0, 2);

    @Override // K.G
    public final void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v) {
        C0112c c0112c;
        int iC;
        int iC2 = c0026o.c(0);
        if (!(l2.f1837n == 0)) {
            C0114d.w("Cannot move a group while inserting");
            throw null;
        }
        if (!(iC2 >= 0)) {
            C0114d.w("Parameter offset is out of bounds");
            throw null;
        }
        if (iC2 == 0) {
            return;
        }
        int i2 = l2.f1842t;
        int i3 = l2.f1844v;
        int i4 = l2.f1843u;
        int iJ = i2;
        while (iC2 > 0) {
            iJ += C0114d.j(l2.f1825b, l2.p(iJ));
            if (iJ > i4) {
                C0114d.w("Parameter offset is out of bounds");
                throw null;
            }
            iC2--;
        }
        int iJ2 = C0114d.j(l2.f1825b, l2.p(iJ));
        int iF = l2.f(l2.f1825b, l2.p(l2.f1842t));
        int iF2 = l2.f(l2.f1825b, l2.p(iJ));
        int i5 = iJ + iJ2;
        int iF3 = l2.f(l2.f1825b, l2.p(i5));
        int i6 = iF3 - iF2;
        l2.t(i6, Math.max(l2.f1842t - 1, 0));
        l2.s(iJ2);
        int[] iArr = l2.f1825b;
        int iP = l2.p(i5) * 5;
        p053t1.k.V(iArr, iArr, l2.p(i2) * 5, iP, (iJ2 * 5) + iP);
        if (i6 > 0) {
            Object[] objArr = l2.f1826c;
            p053t1.k.W(objArr, objArr, iF, l2.g(iF2 + i6), l2.g(iF3 + i6));
        }
        int i7 = iF2 + i6;
        int i8 = i7 - iF;
        int i9 = l2.f1834k;
        int i10 = l2.f1835l;
        int length = l2.f1826c.length;
        int i11 = l2.f1836m;
        int i12 = i2 + iJ2;
        int i13 = i2;
        while (i13 < i12) {
            int iP2 = l2.p(i13);
            int i14 = i12;
            int i15 = i8;
            iArr[(iP2 * 5) + 4] = L0.h(L0.h(l2.f(iArr, iP2) - i8, i11 < iP2 ? 0 : i9, i10, length), l2.f1834k, l2.f1835l, l2.f1826c.length);
            i13++;
            i12 = i14;
            i8 = i15;
            i9 = i9;
            i10 = i10;
        }
        int i16 = i5 + iJ2;
        int iN = l2.n();
        int iN2 = C0114d.n(l2.f1827d, i5, iN);
        ArrayList arrayList = new ArrayList();
        if (iN2 >= 0) {
            while (iN2 < l2.f1827d.size() && (iC = l2.c((c0112c = (C0112c) l2.f1827d.get(iN2)))) >= i5 && iC < i16) {
                arrayList.add(c0112c);
                l2.f1827d.remove(iN2);
            }
        }
        int i17 = i2 - i5;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            C0112c c0112c2 = (C0112c) arrayList.get(i18);
            int iC3 = l2.c(c0112c2) + i17;
            if (iC3 >= l2.f1830g) {
                c0112c2.a = -(iN - iC3);
            } else {
                c0112c2.a = iC3;
            }
            l2.f1827d.add(C0114d.n(l2.f1827d, iC3, iN), c0112c2);
        }
        if (!(!l2.D(i5, iJ2))) {
            C0114d.w("Unexpectedly removed anchors");
            throw null;
        }
        l2.l(i3, l2.f1843u, i2);
        if (i6 > 0) {
            l2.E(i7, i6, i5 - 1);
        }
    }

    @Override // K.G
    public final String b(int i2) {
        return p031l0.c.r(i2, 0) ? "offset" : super.b(i2);
    }
}
