package p027k;

import I1.d;
import K1.j;
import java.util.List;
import java.util.NoSuchElementException;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p053t1.m;
import p053t1.u;

/* JADX INFO: renamed from: k.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0365k implements H {
    public final C0370p a;

    public C0365k(C0370p c0370p) {
        this.a = c0370p;
    }

    @Override // p046r0.H
    public final int a(InterfaceC0517o interfaceC0517o, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).f(i2));
            int iZ = m.Z(list);
            int i3 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i3)).f(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == iZ) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p046r0.H
    public final int c(InterfaceC0517o interfaceC0517o, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).s(i2));
            int iZ = m.Z(list);
            int i3 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i3)).s(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == iZ) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        P p;
        P p2;
        int i2;
        int i3;
        int size = list.size();
        P[] pArr = new P[size];
        int size2 = list.size();
        long j4 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            p = null;
            if (i5 >= size2) {
                break;
            }
            G g2 = (G) list.get(i5);
            Object objN = g2.N();
            C0367m c0367m = objN instanceof C0367m ? (C0367m) objN : null;
            if (c0367m != null && ((Boolean) c0367m.f5068b.getValue()).booleanValue()) {
                P pE = g2.e(j3);
                long jD = j.d(pE.f6274h, pE.f6275i);
                pArr[i5] = pE;
                j4 = jD;
            }
            i5++;
        }
        int size3 = list.size();
        for (int i6 = 0; i6 < size3; i6++) {
            G g3 = (G) list.get(i6);
            if (pArr[i6] == null) {
                pArr[i6] = g3.e(j3);
            }
        }
        if (j2.Y()) {
            i2 = (int) (j4 >> 32);
        } else {
            if (size == 0) {
                p2 = null;
            } else {
                p2 = pArr[0];
                int i7 = size - 1;
                if (i7 != 0) {
                    int i8 = p2 != null ? p2.f6274h : 0;
                    int i9 = new d(1, i7, 1).f1721i;
                    boolean z2 = 1 <= i9;
                    int i10 = z2 ? 1 : i9;
                    while (z2) {
                        if (i10 != i9) {
                            i10++;
                            z2 = z2;
                        } else {
                            if (!z2) {
                                throw new NoSuchElementException();
                            }
                            z2 = false;
                            i10 = i10;
                        }
                        P p3 = pArr[i10];
                        int i11 = p3 != null ? p3.f6274h : 0;
                        if (i8 < i11) {
                            p2 = p3;
                            i8 = i11;
                        }
                    }
                }
            }
            i2 = p2 != null ? p2.f6274h : 0;
        }
        if (j2.Y()) {
            i4 = (int) (4294967295L & j4);
        } else {
            if (size != 0) {
                p = pArr[0];
                int i12 = size - 1;
                if (i12 != 0) {
                    int i13 = p != null ? p.f6275i : 0;
                    int i14 = new d(1, i12, 1).f1721i;
                    boolean z3 = 1 <= i14;
                    int i15 = z3 ? 1 : i14;
                    while (z3) {
                        if (i15 != i14) {
                            i3 = i15 + 1;
                            z3 = z3;
                        } else {
                            if (!z3) {
                                throw new NoSuchElementException();
                            }
                            z3 = false;
                            i3 = i15;
                        }
                        P p4 = pArr[i15];
                        int i16 = p4 != null ? p4.f6275i : 0;
                        i15 = i3;
                        if (i13 < i16) {
                            p = p4;
                            i13 = i16;
                        }
                    }
                }
            }
            if (p != null) {
                i4 = p.f6275i;
            }
        }
        if (!j2.Y()) {
            this.a.f5076c.setValue(new O0.j(j.d(i2, i4)));
        }
        return j2.x(i2, i4, u.f6912h, new C0364j(pArr, this, i2, i4));
    }

    @Override // p046r0.H
    public final int f(InterfaceC0517o interfaceC0517o, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).V(i2));
            int iZ = m.Z(list);
            int i3 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i3)).V(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == iZ) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p046r0.H
    public final int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).R(i2));
            int iZ = m.Z(list);
            int i3 = 1;
            if (1 <= iZ) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i3)).R(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == iZ) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
