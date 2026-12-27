package S0;

import java.util.ArrayList;
import java.util.List;
import p046r0.G;
import p046r0.H;
import p046r0.I;
import p046r0.J;
import p046r0.P;

/* JADX INFO: loaded from: classes.dex */
public final class g implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f2780b = new g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f2781c = new g(1);
    public final /* synthetic */ int a;

    public /* synthetic */ g(int i2) {
        this.a = i2;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        Object obj;
        int iMax;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(((G) list.get(i2)).e(j3));
                }
                int i3 = 1;
                Object obj2 = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i4 = ((P) obj).f6274h;
                    int iZ = p053t1.m.Z(arrayList);
                    if (1 <= iZ) {
                        int i5 = 1;
                        while (true) {
                            Object obj3 = arrayList.get(i5);
                            int i6 = ((P) obj3).f6274h;
                            if (i4 < i6) {
                                obj = obj3;
                                i4 = i6;
                            }
                            if (i5 != iZ) {
                                i5++;
                            }
                        }
                    }
                }
                P p = (P) obj;
                int iJ = p != null ? p.f6274h : O0.a.j(j3);
                if (!arrayList.isEmpty()) {
                    Object obj4 = arrayList.get(0);
                    int i7 = ((P) obj4).f6275i;
                    int iZ2 = p053t1.m.Z(arrayList);
                    if (1 <= iZ2) {
                        while (true) {
                            Object obj5 = arrayList.get(i3);
                            int i8 = ((P) obj5).f6275i;
                            if (i7 < i8) {
                                obj4 = obj5;
                                i7 = i8;
                            }
                            if (i3 != iZ2) {
                                i3++;
                            }
                        }
                    }
                    obj2 = obj4;
                }
                P p2 = (P) obj2;
                return j2.x(iJ, p2 != null ? p2.f6275i : O0.a.i(j3), p053t1.u.f6912h, new C.P(1, arrayList));
            default:
                int size2 = list.size();
                p053t1.u uVar = p053t1.u.f6912h;
                int i9 = 0;
                if (size2 == 0) {
                    return j2.x(0, 0, uVar, d.f2771n);
                }
                if (size2 == 1) {
                    P pE = ((G) list.get(0)).e(j3);
                    return j2.x(pE.f6274h, pE.f6275i, uVar, new B.h(pE, 2));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    arrayList2.add(((G) list.get(i10)).e(j3));
                }
                int iZ3 = p053t1.m.Z(arrayList2);
                if (iZ3 >= 0) {
                    int iMax2 = 0;
                    iMax = 0;
                    while (true) {
                        P p3 = (P) arrayList2.get(i9);
                        iMax2 = Math.max(iMax2, p3.f6274h);
                        iMax = Math.max(iMax, p3.f6275i);
                        if (i9 != iZ3) {
                            i9++;
                        } else {
                            i9 = iMax2;
                        }
                    }
                } else {
                    iMax = 0;
                }
                return j2.x(i9, iMax, uVar, new C.P(2, arrayList2));
        }
    }
}
