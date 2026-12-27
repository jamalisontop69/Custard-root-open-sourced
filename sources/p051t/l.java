package p051t;

import C.C0023l;
import E1.a;
import E1.e;
import F1.j;
import F1.k;
import I1.b;
import J1.c;
import R1.d;
import S0.h;
import T.g;
import T.r;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p006c0.y;
import p039o.C0436d0;
import p039o.N;
import p045r.InterfaceC0483f;
import p045r.InterfaceC0485h;
import p045r.J;
import p046r0.I;
import p046r0.Z;
import p048s.q;
import p053t1.m;
import p053t1.t;
import p053t1.u;
import p054u.B;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x f6548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f6549j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J f6550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f6551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a f6552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c f6553n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0485h f6554o;
    public final /* synthetic */ InterfaceC0483f p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(x xVar, J j2, boolean z2, c cVar, c cVar2, InterfaceC0485h interfaceC0485h, InterfaceC0483f interfaceC0483f, d dVar, y yVar) {
        super(2);
        this.f6548i = xVar;
        this.f6550k = j2;
        this.f6551l = z2;
        this.f6552m = cVar;
        this.f6553n = cVar2;
        this.f6554o = interfaceC0485h;
        this.p = interfaceC0483f;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0382  */
    /* JADX WARN: Code duplicated, block: B:182:0x042b  */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        q qVar;
        float fA;
        long jB;
        int iC;
        int iG;
        int i2;
        Z z2;
        int i3;
        int i4;
        int i5;
        t tVar;
        int i6;
        long j2;
        int iN;
        int i7;
        x xVar;
        ArrayList arrayList;
        n nVar;
        int[] iArr;
        b bVarC0;
        j jVar;
        o[] oVarArr;
        B b2 = (B) obj;
        long j3 = ((O0.a) obj2).a;
        x xVar2 = this.f6548i;
        xVar2.f6631q.getValue();
        N n2 = N.f5873i;
        N n3 = N.f5872h;
        boolean z3 = this.f6549j;
        h.r(j3, z3 ? n3 : n2);
        J j4 = this.f6550k;
        int iQ = z3 ? b2.f6933i.q(j4.a(b2.f6933i.getLayoutDirection())) : b2.f6933i.q(androidx.compose.foundation.layout.c.e(j4, b2.f6933i.getLayoutDirection()));
        int iQ2 = z3 ? b2.f6933i.q(j4.b(b2.f6933i.getLayoutDirection())) : b2.f6933i.q(androidx.compose.foundation.layout.c.d(j4, b2.f6933i.getLayoutDirection()));
        int iQ3 = b2.f6933i.q(j4.f6153b);
        Z z4 = b2.f6933i;
        int iQ4 = z4.q(j4.f6155d);
        int i8 = iQ3 + iQ4;
        int i9 = iQ + iQ2;
        int i10 = z3 ? i8 : i9;
        boolean z5 = this.f6551l;
        if (z3 && !z5) {
            iQ2 = iQ3;
        } else if (z3 && z5) {
            iQ2 = iQ4;
        } else if (!z3 && !z5) {
            iQ2 = iQ;
        }
        int i11 = i10 - iQ2;
        int i12 = iQ2;
        long jK = p031l0.c.K(-i9, -i8, j3);
        g gVar = (g) this.f6552m.b();
        t tVar2 = gVar.f6519b.a;
        c cVar = this.f6553n;
        if (cVar.f6513d != null && O0.a.b(cVar.f6511b, j3) && cVar.f6512c == z4.g()) {
            q qVar2 = cVar.f6513d;
            j.b(qVar2);
            qVar = qVar2;
        } else {
            cVar.f6511b = j3;
            cVar.f6512c = z4.g();
            q qVar3 = (q) cVar.a.i(b2, new O0.a(j3));
            cVar.f6513d = qVar3;
            qVar = qVar3;
        }
        int length = qVar.a.length;
        if (length != tVar2.f6606i) {
            tVar2.f6606i = length;
            ArrayList arrayList2 = tVar2.f6599b;
            arrayList2.clear();
            arrayList2.add(new r(0, 0));
            tVar2.f6600c = 0;
            tVar2.f6601d = 0;
            tVar2.f6602e = 0;
            tVar2.f6603f = -1;
            tVar2.f6604g.clear();
        }
        InterfaceC0483f interfaceC0483f = this.p;
        InterfaceC0485h interfaceC0485h = this.f6554o;
        if (z3) {
            if (interfaceC0485h == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
            }
            fA = interfaceC0485h.a();
        } else {
            if (interfaceC0483f == null) {
                throw new IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
            }
            fA = interfaceC0483f.a();
        }
        int iQ5 = z4.q(fA);
        int i13 = gVar.f6519b.A().f402h;
        int iG2 = z3 ? O0.a.g(j3) - i8 : O0.a.h(j3) - i9;
        if (!z5 || iG2 > 0) {
            tVar2 = tVar2;
            jB = H1.a.b(iQ, iQ3);
        } else {
            if (!z3) {
                iQ += iG2;
            }
            jB = H1.a.b(iQ, z3 ? iQ3 + iG2 : iQ3);
        }
        long j5 = jB;
        boolean z6 = this.f6551l;
        x xVar3 = this.f6548i;
        t tVar3 = tVar2;
        j jVar2 = jVar;
        Z z7 = z4;
        j jVar3 = new j(gVar, b2, iQ5, xVar3, z6, i12, i11, j5);
        k kVar = new k(qVar, i13, iQ5, jVar2, tVar3);
        C0436d0 c0436d0 = new C0436d0(tVar3, 3, kVar);
        g gVarC = r.c();
        E1.c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = r.d(gVarC);
        try {
            q qVar4 = xVar3.f6617b;
            int iG3 = qVar4.f6444b.g();
            int iY = S1.a.y(iG3, qVar4.f6447e, gVar);
            if (iG3 != iY) {
                qVar4.f6444b.h(iY);
                qVar4.f6448f.a(iG3);
            }
            int i14 = i13;
            if (iY < i14 || i14 <= 0) {
                iC = tVar3.c(iY);
                iG = qVar4.f6445c.g();
            } else {
                iC = tVar3.c(i14 - 1);
                iG = 0;
            }
            r.f(gVarC, gVarD, cVarF);
            List listM = h.m(gVar, xVar2.f6630o, xVar2.f6627l);
            float f2 = xVar2.f6620e;
            if (i12 < 0) {
                throw new IllegalArgumentException("negative beforeContentPadding".toString());
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("negative afterContentPadding".toString());
            }
            t tVar4 = t.f6911h;
            u uVar = u.f6912h;
            k kVar2 = kVar;
            List list = listM;
            androidx.compose.foundation.lazy.layout.a aVar = xVar2.f6626k;
            if (i14 <= 0) {
                int iJ = O0.a.j(jK);
                int i15 = O0.a.i(jK);
                aVar.c(iJ, i15, new ArrayList(), (C0023l) gVar.f6520c, jVar2, false, length, false, 0, 0);
                aVar.b();
                if (!O0.j.a(0L, 0L)) {
                    int iN2 = p031l0.c.n(jK, (int) 0);
                    i15 = p031l0.c.m(jK, (int) 0);
                    iJ = iN2;
                }
                nVar = new n(null, 0, false, 0.0f, z7.x(p031l0.c.n(j3, iJ + i9), p031l0.c.m(j3, i15 + i8), uVar, m.f6555j), false, length, c0436d0, tVar4, -i12, iG2 + i11, 0, z3 ? n3 : n2, i11, iQ5);
                xVar = xVar2;
            } else {
                int iRound = Math.round(f2);
                int i16 = iG - iRound;
                if (iC == 0 && i16 < 0) {
                    iRound += i16;
                    i16 = 0;
                }
                p053t1.j jVar4 = new p053t1.j();
                int i17 = -i12;
                androidx.compose.foundation.lazy.layout.a aVar2 = aVar;
                int i18 = i17 + (iQ5 < 0 ? iQ5 : 0);
                int i19 = i16 + i18;
                while (i19 < 0 && iC > 0) {
                    int i20 = iC - 1;
                    u uVar2 = uVar;
                    int i21 = i17;
                    k kVar3 = kVar2;
                    p pVarB = kVar3.b(i20);
                    jVar4.add(0, pVarB);
                    i19 += pVarB.f6595h;
                    iC = i20;
                    kVar2 = kVar3;
                    uVar = uVar2;
                    i17 = i21;
                }
                u uVar3 = uVar;
                int i22 = i17;
                k kVar4 = kVar2;
                if (i19 < i18) {
                    iRound += i19;
                    i19 = i18;
                }
                int i23 = i19 - i18;
                int i24 = iG2 + i11;
                int i25 = iC;
                int i26 = i24 < 0 ? 0 : i24;
                int i27 = -i23;
                int i28 = i25;
                int i29 = i23;
                int i30 = 0;
                boolean z8 = false;
                while (i30 < jVar4.f6909j) {
                    if (i27 >= i26) {
                        jVar4.b(i30);
                        z8 = true;
                    } else {
                        i28++;
                        i27 += ((p) jVar4.get(i30)).f6595h;
                        i30++;
                    }
                }
                int i31 = i25;
                int i32 = i28;
                while (true) {
                    if (i32 >= i14 || (i27 >= i26 && i27 > 0 && !jVar4.isEmpty())) {
                        i2 = i31;
                        z2 = z7;
                        break;
                    }
                    i2 = i31;
                    p pVarB2 = kVar4.b(i32);
                    int i33 = i26;
                    o[] oVarArr2 = pVarB2.f6589b;
                    z2 = z7;
                    if (oVarArr2.length == 0) {
                        break;
                    }
                    int i34 = pVarB2.f6595h;
                    i27 += i34;
                    int i35 = i18;
                    if (i27 > i18) {
                        jVar4.c(pVarB2);
                        i31 = i2;
                    } else {
                        if (oVarArr2.length == 0) {
                            throw new NoSuchElementException("Array is empty.");
                        }
                        if (oVarArr2[oVarArr2.length - 1].a != i14 - 1) {
                            i29 -= i34;
                            i31 = i32 + 1;
                            z8 = true;
                        } else {
                            jVar4.c(pVarB2);
                            i31 = i2;
                        }
                    }
                    i32++;
                    i26 = i33;
                    i18 = i35;
                    z7 = z2;
                }
                int i36 = iG2;
                if (i27 < i36) {
                    int i37 = i36 - i27;
                    int i38 = i27 + i37;
                    int i39 = i2;
                    i4 = i29 - i37;
                    while (i4 < i12 && i39 > 0) {
                        int i40 = i39 - 1;
                        p pVarB3 = kVar4.b(i40);
                        jVar4.add(0, pVarB3);
                        i4 += pVarB3.f6595h;
                        i39 = i40;
                    }
                    iRound += i37;
                    if (i4 < 0) {
                        iRound += i4;
                        i3 = i38 + i4;
                        i4 = 0;
                    } else {
                        i3 = i38;
                    }
                } else {
                    i3 = i27;
                    i4 = i29;
                }
                float f3 = (Integer.signum(Math.round(f2)) != Integer.signum(iRound) || Math.abs(Math.round(f2)) < Math.abs(iRound)) ? f2 : iRound;
                if (i4 < 0) {
                    throw new IllegalArgumentException("negative initial offset".toString());
                }
                int i41 = -i4;
                p pVar = (p) jVar4.first();
                o[] oVarArr3 = pVar.f6589b;
                o oVar = oVarArr3.length == 0 ? null : oVarArr3[0];
                int i42 = oVar != null ? oVar.a : 0;
                p pVar2 = (p) (jVar4.isEmpty() ? null : jVar4.f6908i[jVar4.i(m.Z(jVar4) + jVar4.f6907h)]);
                if (pVar2 == null || (oVarArr = pVar2.f6589b) == null) {
                    i5 = 0;
                } else {
                    o oVar2 = oVarArr.length == 0 ? null : oVarArr[oVarArr.length - 1];
                    if (oVar2 != null) {
                        i5 = oVar2.a;
                    } else {
                        i5 = 0;
                    }
                }
                int size = list.size();
                p pVar3 = pVar;
                float f4 = f3;
                int i43 = 0;
                ArrayList arrayList3 = null;
                while (true) {
                    tVar = kVar4.f6545f;
                    if (i43 >= size) {
                        break;
                    }
                    int i44 = size;
                    List list2 = list;
                    long j6 = j3;
                    int iIntValue = ((Number) list2.get(i43)).intValue();
                    if (iIntValue < 0 || iIntValue >= i42) {
                        jVar = jVar2;
                    } else {
                        int i45 = tVar.f6606i;
                        int iE = tVar.e(iIntValue);
                        jVar = jVar2;
                        o oVarA = jVar.a(iIntValue, kVar4.a(0, iE), 0, iE, jVar.f6533c);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        ArrayList arrayList4 = arrayList3;
                        arrayList4.add(oVarA);
                        arrayList3 = arrayList4;
                    }
                    i43++;
                    jVar2 = jVar;
                    i42 = i42;
                    j3 = j6;
                    list = list2;
                    size = i44;
                }
                long j7 = j3;
                List list3 = list;
                j jVar5 = jVar2;
                int i46 = i42;
                List list4 = arrayList3 == null ? tVar4 : arrayList3;
                int size2 = list3.size();
                int i47 = 0;
                ArrayList arrayList5 = null;
                while (i47 < size2) {
                    List list5 = list3;
                    int iIntValue2 = ((Number) list3.get(i47)).intValue();
                    int i48 = size2;
                    if (i5 + 1 <= iIntValue2 && iIntValue2 < i14) {
                        int i49 = tVar.f6606i;
                        int iE2 = tVar.e(iIntValue2);
                        o oVarA2 = jVar5.a(iIntValue2, kVar4.a(0, iE2), 0, iE2, jVar5.f6533c);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        arrayList5.add(oVarA2);
                    }
                    i47++;
                    size2 = i48;
                    list3 = list5;
                    i5 = i5;
                }
                int i50 = i5;
                List list6 = arrayList5 == null ? tVar4 : arrayList5;
                if (i12 > 0 || iQ5 < 0) {
                    int i51 = jVar4.f6909j;
                    int i52 = i4;
                    int i53 = 0;
                    while (i53 < i51) {
                        int i54 = ((p) jVar4.get(i53)).f6595h;
                        if (i52 == 0 || i54 > i52 || i53 == m.Z(jVar4)) {
                            break;
                        }
                        i52 -= i54;
                        i53++;
                        pVar3 = (p) jVar4.get(i53);
                    }
                    i6 = i52;
                } else {
                    i6 = i4;
                }
                if (z3) {
                    iN = O0.a.h(jK);
                    j2 = jK;
                } else {
                    j2 = jK;
                    iN = p031l0.c.n(j2, i3);
                }
                int iM = z3 ? p031l0.c.m(j2, i3) : O0.a.g(j2);
                int i55 = z3 ? iM : iN;
                boolean z9 = i3 < Math.min(i55, i36);
                if (z9 && i41 != 0) {
                    throw new IllegalStateException("non-zero firstLineScrollOffset".toString());
                }
                int iA = jVar4.a();
                int i56 = iM;
                long j8 = j2;
                int length2 = 0;
                for (int i57 = 0; i57 < iA; i57++) {
                    length2 += ((p) jVar4.get(i57)).f6589b.length;
                }
                ArrayList arrayList6 = new ArrayList(length2);
                if (!z9) {
                    i14 = i14;
                    uVar3 = uVar3;
                    aVar2 = aVar2;
                    i50 = i50;
                    j8 = j8;
                    arrayList6 = arrayList6;
                    i36 = i36;
                    i56 = i56;
                    int size3 = list4.size() - 1;
                    if (size3 >= 0) {
                        int i58 = i41;
                        while (true) {
                            int i59 = size3 - 1;
                            o oVar3 = (o) list4.get(size3);
                            i58 -= oVar3.f6584n;
                            oVar3.g(i58, 0, iN, i56);
                            arrayList6.add(oVar3);
                            if (i59 < 0) {
                                break;
                            }
                            size3 = i59;
                        }
                    }
                    int iA2 = jVar4.a();
                    int i60 = i41;
                    int i61 = 0;
                    while (i61 < iA2) {
                        p pVar4 = (p) jVar4.get(i61);
                        o[] oVarArrA = pVar4.a(i60, iN, i56);
                        int i62 = iA2;
                        int i63 = 0;
                        for (int length3 = oVarArrA.length; i63 < length3; length3 = length3) {
                            arrayList6.add(oVarArrA[i63]);
                            i63++;
                        }
                        i60 += pVar4.f6595h;
                        i61++;
                        iA2 = i62;
                    }
                    int size4 = list6.size();
                    for (int i64 = 0; i64 < size4; i64++) {
                        o oVar4 = (o) list6.get(i64);
                        oVar4.g(i60, 0, iN, i56);
                        arrayList6.add(oVar4);
                        i60 += oVar4.f6584n;
                    }
                } else {
                    if (!list4.isEmpty() || !list6.isEmpty()) {
                        throw new IllegalArgumentException("no items".toString());
                    }
                    int iA3 = jVar4.a();
                    int[] iArr2 = new int[iA3];
                    for (int i65 = 0; i65 < iA3; i65++) {
                        iArr2[i65] = ((p) jVar4.get(!z5 ? i65 : (iA3 - i65) - 1)).f6594g;
                    }
                    int[] iArr3 = new int[iA3];
                    for (int i66 = 0; i66 < iA3; i66++) {
                        iArr3[i66] = 0;
                    }
                    if (z3) {
                        if (interfaceC0485h == null) {
                            throw new IllegalArgumentException("null verticalArrangement".toString());
                        }
                        interfaceC0485h.b(b2, i55, iArr2, iArr3);
                        iArr = iArr3;
                    } else {
                        if (interfaceC0483f == null) {
                            throw new IllegalArgumentException("null horizontalArrangement".toString());
                        }
                        iArr = iArr3;
                        interfaceC0483f.c(b2, i55, iArr2, O0.k.f2388h, iArr);
                    }
                    if (z5) {
                        I1.d dVarC0 = p053t1.k.c0(iArr);
                        bVarC0 = new b(dVarC0.f1721i, dVarC0.f1720h, -dVarC0.f1722j);
                    } else {
                        bVarC0 = p053t1.k.c0(iArr);
                    }
                    int i67 = bVarC0.f1720h;
                    int i68 = bVarC0.f1721i;
                    int i69 = bVarC0.f1722j;
                    if ((i69 > 0 && i67 <= i68) || (i69 < 0 && i68 <= i67)) {
                        while (true) {
                            int i70 = iArr[i67];
                            p pVar5 = (p) jVar4.get(!z5 ? i67 : (iA3 - i67) - 1);
                            if (z5) {
                                i70 = (i55 - i70) - pVar5.f6594g;
                            }
                            o[] oVarArrA2 = pVar5.a(i70, iN, i56);
                            int i71 = 0;
                            for (int length4 = oVarArrA2.length; i71 < length4; length4 = length4) {
                                arrayList6.add(oVarArrA2[i71]);
                                i71++;
                            }
                            if (i67 == i68) {
                                break;
                            }
                            i67 += i69;
                        }
                    }
                }
                aVar2.c(iN, i56, arrayList6, (C0023l) jVar5.a.f6520c, jVar5, false, length, false, i6, i3);
                aVar2.b();
                if (O0.j.a(0L, 0L)) {
                    i7 = i56;
                } else {
                    int i72 = z3 ? i56 : iN;
                    long j9 = j8;
                    iN = p031l0.c.n(j9, Math.max(iN, (int) 0));
                    int iM2 = p031l0.c.m(j9, Math.max(i56, (int) 0));
                    int i73 = z3 ? iM2 : iN;
                    if (i73 != i72) {
                        int size5 = arrayList6.size();
                        for (int i74 = 0; i74 < size5; i74++) {
                            ((o) arrayList6.get(i74)).f6585o = i73;
                        }
                    }
                    i7 = iM2;
                }
                int i75 = i50;
                boolean z10 = i75 != i14 + (-1) || i3 > i36;
                xVar = xVar2;
                I iX = z2.x(p031l0.c.n(j7, iN + i9), p031l0.c.m(j7, i7 + i8), uVar3, new C0436d0(arrayList6, 4, xVar.p));
                if (list4.isEmpty() && list6.isEmpty()) {
                    arrayList = arrayList6;
                } else {
                    ArrayList arrayList7 = new ArrayList(arrayList6.size());
                    int size6 = arrayList6.size();
                    int i76 = 0;
                    while (i76 < size6) {
                        Object obj3 = arrayList6.get(i76);
                        int i77 = ((o) obj3).a;
                        int i78 = i46;
                        if (i78 <= i77 && i77 <= i75) {
                            arrayList7.add(obj3);
                        }
                        i76++;
                        i46 = i78;
                    }
                    arrayList = arrayList7;
                }
                nVar = new n(pVar3, i6, z10, f4, iX, z8, length, c0436d0, arrayList, i22, i24, i14, z3 ? n3 : n2, i11, iQ5);
            }
            xVar.f(nVar, false);
            return nVar;
        } catch (Throwable th) {
            r.f(gVarC, gVarD, cVarF);
            throw th;
        }
    }
}
