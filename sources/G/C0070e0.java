package G;

import java.util.List;
import java.util.NoSuchElementException;
import p046r0.InterfaceC0517o;

/* JADX INFO: renamed from: G.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0070e0 implements p046r0.H {
    public final E1.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p045r.J f1105d;

    public C0070e0(E1.c cVar, boolean z2, float f2, p045r.J j2) {
        this.a = cVar;
        this.f1103b = z2;
        this.f1104c = f2;
        this.f1105d = j2;
    }

    @Override // p046r0.H
    public final int a(InterfaceC0517o interfaceC0517o, List list, int i2) {
        return b(interfaceC0517o, list, i2, C0066c0.f1066j);
    }

    public final int b(InterfaceC0517o interfaceC0517o, List list, int i2, E1.e eVar) {
        Object obj;
        int iR;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int i3;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (F1.j.a(H.q.d((p046r0.G) obj), "Leading")) {
                break;
            }
            i4++;
        }
        p046r0.G g2 = (p046r0.G) obj;
        if (g2 != null) {
            iR = i2 == Integer.MAX_VALUE ? i2 : i2 - g2.R(Integer.MAX_VALUE);
            iIntValue = ((Number) eVar.i(g2, Integer.valueOf(i2))).intValue();
        } else {
            iR = i2;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i5);
            if (F1.j.a(H.q.d((p046r0.G) obj2), "Trailing")) {
                break;
            }
            i5++;
        }
        p046r0.G g3 = (p046r0.G) obj2;
        if (g3 != null) {
            int iR2 = g3.R(Integer.MAX_VALUE);
            if (iR != Integer.MAX_VALUE) {
                iR -= iR2;
            }
            iIntValue2 = ((Number) eVar.i(g3, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i6);
            if (F1.j.a(H.q.d((p046r0.G) obj3), "Label")) {
                break;
            }
            i6++;
        }
        Object obj8 = (p046r0.G) obj3;
        int iIntValue4 = obj8 != null ? ((Number) eVar.i(obj8, Integer.valueOf(H1.a.L(this.f1104c, iR, i2)))).intValue() : 0;
        int size4 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i7);
            if (F1.j.a(H.q.d((p046r0.G) obj4), "Prefix")) {
                break;
            }
            i7++;
        }
        p046r0.G g4 = (p046r0.G) obj4;
        if (g4 != null) {
            iIntValue3 = ((Number) eVar.i(g4, Integer.valueOf(iR))).intValue();
            int iR3 = g4.R(Integer.MAX_VALUE);
            if (iR != Integer.MAX_VALUE) {
                iR -= iR3;
            }
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i8);
            if (F1.j.a(H.q.d((p046r0.G) obj5), "Suffix")) {
                break;
            }
            i8++;
        }
        p046r0.G g5 = (p046r0.G) obj5;
        if (g5 != null) {
            int iIntValue5 = ((Number) eVar.i(g5, Integer.valueOf(iR))).intValue();
            int iR4 = g5.R(Integer.MAX_VALUE);
            if (iR != Integer.MAX_VALUE) {
                iR -= iR4;
            }
            i3 = iIntValue5;
        } else {
            i3 = 0;
        }
        int size6 = list.size();
        for (int i9 = 0; i9 < size6; i9++) {
            Object obj9 = list.get(i9);
            if (F1.j.a(H.q.d((p046r0.G) obj9), "TextField")) {
                int iIntValue6 = ((Number) eVar.i(obj9, Integer.valueOf(iR))).intValue();
                int size7 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i10);
                    if (F1.j.a(H.q.d((p046r0.G) obj6), "Hint")) {
                        break;
                    }
                    i10++;
                }
                Object obj10 = (p046r0.G) obj6;
                int iIntValue7 = obj10 != null ? ((Number) eVar.i(obj10, Integer.valueOf(iR))).intValue() : 0;
                int size8 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i11);
                    if (F1.j.a(H.q.d((p046r0.G) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i11++;
                }
                Object obj12 = (p046r0.G) obj7;
                return AbstractC0064b0.c(iIntValue, iIntValue2, iIntValue3, i3, iIntValue6, iIntValue4, iIntValue7, obj12 != null ? ((Number) eVar.i(obj12, Integer.valueOf(i2))).intValue() : 0, this.f1104c, H.q.a, interfaceC0517o.g(), this.f1105d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // p046r0.H
    public final int c(InterfaceC0517o interfaceC0517o, List list, int i2) {
        return e(interfaceC0517o, list, i2, C0066c0.f1069m);
    }

    @Override // p046r0.H
    public final p046r0.I d(p046r0.J j2, List list, long j3) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        p045r.J j4 = this.f1105d;
        int iQ = j2.q(j4.f6155d);
        long jA = O0.a.a(j3, 0, 0, 0, 0, 10);
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj), "Leading")) {
                break;
            }
            i2++;
        }
        p046r0.G g2 = (p046r0.G) obj;
        p046r0.P pE = g2 != null ? g2.e(jA) : null;
        int iF = H.q.f(pE);
        int iMax = Math.max(0, H.q.e(pE));
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        p046r0.G g3 = (p046r0.G) obj2;
        p046r0.P pE2 = g3 != null ? g3.e(p031l0.c.L(jA, -iF, 0, 2)) : null;
        int iF2 = H.q.f(pE2) + iF;
        int iMax2 = Math.max(iMax, H.q.e(pE2));
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj3), "Prefix")) {
                break;
            }
            i4++;
        }
        p046r0.G g4 = (p046r0.G) obj3;
        p046r0.P pE3 = g4 != null ? g4.e(p031l0.c.L(jA, -iF2, 0, 2)) : null;
        int iF3 = H.q.f(pE3) + iF2;
        int iMax3 = Math.max(iMax2, H.q.e(pE3));
        int size4 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            int i6 = size4;
            if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj4), "Suffix")) {
                break;
            }
            i5++;
            size4 = i6;
        }
        p046r0.G g5 = (p046r0.G) obj4;
        p046r0.P pE4 = g5 != null ? g5.e(p031l0.c.L(jA, -iF3, 0, 2)) : null;
        int iF4 = H.q.f(pE4) + iF3;
        int iMax4 = Math.max(iMax3, H.q.e(pE4));
        int iQ2 = j2.q(j4.b(j2.getLayoutDirection())) + j2.q(j4.a(j2.getLayoutDirection()));
        int i7 = -iF4;
        int iL = H1.a.L(this.f1104c, i7 - iQ2, -iQ2);
        int i8 = -iQ;
        p046r0.P p = pE4;
        long jK = p031l0.c.K(iL, i8, jA);
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            Object obj8 = list.get(i9);
            int i10 = size5;
            if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj8), "Label")) {
                obj5 = obj8;
                break;
            }
            i9++;
            size5 = i10;
        }
        p046r0.G g6 = (p046r0.G) obj5;
        p046r0.P pE5 = g6 != null ? g6.e(jK) : null;
        this.a.k(new p003b0.f(pE5 != null ? S1.b.y(pE5.f6274h, pE5.f6275i) : 0L));
        int size6 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i11);
            int i12 = size6;
            if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj6), "Supporting")) {
                break;
            }
            i11++;
            size6 = i12;
        }
        p046r0.G g7 = (p046r0.G) obj6;
        int iV = g7 != null ? g7.V(O0.a.j(j3)) : 0;
        int iMax5 = Math.max(H.q.e(pE5) / 2, j2.q(j4.f6153b));
        long jA2 = O0.a.a(p031l0.c.K(i7, (i8 - iMax5) - iV, j3), 0, 0, 0, 0, 11);
        int size7 = list.size();
        int i13 = 0;
        while (i13 < size7) {
            int i14 = size7;
            p046r0.G g8 = (p046r0.G) list.get(i13);
            int i15 = i13;
            if (F1.j.a(androidx.compose.ui.layout.a.a(g8), "TextField")) {
                p046r0.P pE6 = g8.e(jA2);
                long jA3 = O0.a.a(jA2, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i16);
                    int i17 = size8;
                    if (F1.j.a(androidx.compose.ui.layout.a.a((p046r0.G) obj7), "Hint")) {
                        break;
                    }
                    i16++;
                    size8 = i17;
                }
                p046r0.G g9 = (p046r0.G) obj7;
                p046r0.P pE7 = g9 != null ? g9.e(jA3) : null;
                int iMax6 = Math.max(iMax4, Math.max(H.q.e(pE6), H.q.e(pE7)) + iMax5 + iQ);
                int iD = AbstractC0064b0.d(H.q.f(pE), H.q.f(pE2), H.q.f(pE3), H.q.f(p), pE6.f6274h, H.q.f(pE5), H.q.f(pE7), this.f1104c, j3, j2.g(), this.f1105d);
                p046r0.P pE8 = g7 != null ? g7.e(O0.a.a(p031l0.c.L(jA, 0, -iMax6, 1), 0, iD, 0, 0, 9)) : null;
                int iE = H.q.e(pE8);
                int iC = AbstractC0064b0.c(H.q.e(pE), H.q.e(pE2), H.q.e(pE3), H.q.e(p), pE6.f6275i, H.q.e(pE5), H.q.e(pE7), H.q.e(pE8), this.f1104c, j3, j2.g(), this.f1105d);
                int i18 = iC - iE;
                int size9 = list.size();
                for (int i19 = 0; i19 < size9; i19++) {
                    p046r0.G g10 = (p046r0.G) list.get(i19);
                    if (F1.j.a(androidx.compose.ui.layout.a.a(g10), "Container")) {
                        return j2.x(iD, iC, p053t1.u.f6912h, new C0068d0(iC, iD, pE, pE2, pE3, p, pE6, pE5, pE7, g10.e(p031l0.c.a(iD != Integer.MAX_VALUE ? iD : 0, iD, i18 != Integer.MAX_VALUE ? i18 : 0, i18)), pE8, this, j2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i13 = i15 + 1;
            size7 = i14;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int e(InterfaceC0517o interfaceC0517o, List list, int i2, E1.e eVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj7 = list.get(i3);
            if (F1.j.a(H.q.d((p046r0.G) obj7), "TextField")) {
                int iIntValue = ((Number) eVar.i(obj7, Integer.valueOf(i2))).intValue();
                int size2 = list.size();
                int i4 = 0;
                while (true) {
                    obj = null;
                    if (i4 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i4);
                    if (F1.j.a(H.q.d((p046r0.G) obj2), "Label")) {
                        break;
                    }
                    i4++;
                }
                p046r0.G g2 = (p046r0.G) obj2;
                int iIntValue2 = g2 != null ? ((Number) eVar.i(g2, Integer.valueOf(i2))).intValue() : 0;
                int size3 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i5);
                    if (F1.j.a(H.q.d((p046r0.G) obj3), "Trailing")) {
                        break;
                    }
                    i5++;
                }
                p046r0.G g3 = (p046r0.G) obj3;
                int iIntValue3 = g3 != null ? ((Number) eVar.i(g3, Integer.valueOf(i2))).intValue() : 0;
                int size4 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i6);
                    if (F1.j.a(H.q.d((p046r0.G) obj4), "Leading")) {
                        break;
                    }
                    i6++;
                }
                p046r0.G g4 = (p046r0.G) obj4;
                int iIntValue4 = g4 != null ? ((Number) eVar.i(g4, Integer.valueOf(i2))).intValue() : 0;
                int size5 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i7);
                    if (F1.j.a(H.q.d((p046r0.G) obj5), "Prefix")) {
                        break;
                    }
                    i7++;
                }
                p046r0.G g5 = (p046r0.G) obj5;
                int iIntValue5 = g5 != null ? ((Number) eVar.i(g5, Integer.valueOf(i2))).intValue() : 0;
                int size6 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (F1.j.a(H.q.d((p046r0.G) obj6), "Suffix")) {
                        break;
                    }
                    i8++;
                }
                p046r0.G g6 = (p046r0.G) obj6;
                int iIntValue6 = g6 != null ? ((Number) eVar.i(g6, Integer.valueOf(i2))).intValue() : 0;
                int size7 = list.size();
                for (int i9 = 0; i9 < size7; i9++) {
                    Object obj8 = list.get(i9);
                    if (F1.j.a(H.q.d((p046r0.G) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                p046r0.G g7 = (p046r0.G) obj;
                return AbstractC0064b0.d(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, g7 != null ? ((Number) eVar.i(g7, Integer.valueOf(i2))).intValue() : 0, this.f1104c, H.q.a, interfaceC0517o.g(), this.f1105d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // p046r0.H
    public final int f(InterfaceC0517o interfaceC0517o, List list, int i2) {
        return b(interfaceC0517o, list, i2, C0066c0.f1068l);
    }

    @Override // p046r0.H
    public final int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
        return e(interfaceC0517o, list, i2, C0066c0.f1067k);
    }
}
