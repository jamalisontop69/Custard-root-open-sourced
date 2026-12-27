package p027k;

import O0.j;
import java.util.ArrayList;
import java.util.List;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p046r0.P;
import p053t1.m;
import p053t1.u;

/* JADX INFO: renamed from: k.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0371q implements H {
    public final u a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5078b;

    public C0371q(u uVar) {
        this.a = uVar;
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
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((G) list.get(i2)).e(j3));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i3 = ((P) obj).f6274h;
            int iZ = m.Z(arrayList);
            if (1 <= iZ) {
                int i4 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i4);
                    int i5 = ((P) obj3).f6274h;
                    if (i3 < i5) {
                        obj = obj3;
                        i3 = i5;
                    }
                    if (i4 == iZ) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            obj = null;
        }
        P p = (P) obj;
        int i6 = p != null ? p.f6274h : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i7 = ((P) obj2).f6275i;
            int iZ2 = m.Z(arrayList);
            if (1 <= iZ2) {
                int i8 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i8);
                    int i9 = ((P) obj4).f6275i;
                    if (i7 < i9) {
                        obj2 = obj4;
                        i7 = i9;
                    }
                    if (i8 == iZ2) {
                        break;
                    }
                    i8++;
                }
            }
        }
        P p2 = (P) obj2;
        int i10 = p2 != null ? p2.f6275i : 0;
        boolean zY = j2.Y();
        u uVar = this.a;
        if (zY) {
            this.f5078b = true;
            uVar.a.setValue(new j(K1.j.d(i6, i10)));
        } else if (!this.f5078b) {
            uVar.a.setValue(new j(K1.j.d(i6, i10)));
        }
        return j2.x(i6, i10, u.f6912h, new C.P(11, arrayList));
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
