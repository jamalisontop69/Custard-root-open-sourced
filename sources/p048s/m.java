package p048s;

import C.C0023l;
import E1.e;
import F1.k;
import J1.c;
import M1.InterfaceC0190y;
import O0.a;
import O0.j;
import R1.d;
import S0.h;
import T.g;
import T.r;
import V.f;
import V.o;
import java.util.ArrayList;
import java.util.List;
import p006c0.y;
import p039o.C0453m;
import p039o.N;
import p045r.InterfaceC0483f;
import p045r.InterfaceC0485h;
import p045r.J;
import p046r0.I;
import p046r0.Z;
import p051t.x;
import p053t1.l;
import p053t1.t;
import p053t1.u;
import p054u.B;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ J f6400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f6401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0485h f6402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0483f f6403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f6404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f6405o;
    public final /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f6406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f6407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f6408s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6409t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(x xVar, J j2, boolean z2, c cVar, InterfaceC0485h interfaceC0485h, InterfaceC0483f interfaceC0483f, boolean z3, int i2, d dVar, y yVar, V.e eVar, f fVar) {
        super(2);
        this.f6399i = 0;
        this.p = xVar;
        this.f6401k = true;
        this.f6400j = j2;
        this.f6404n = z2;
        this.f6406q = cVar;
        this.f6402l = interfaceC0485h;
        this.f6403m = interfaceC0483f;
        this.f6405o = i2;
        this.f6407r = dVar;
        this.f6408s = eVar;
        this.f6409t = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:280:0x0630  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        float fA;
        long jB;
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        p pVar;
        List list;
        int i7;
        int i8;
        ArrayList arrayList;
        boolean z2;
        List arrayList2;
        B b2;
        int i9;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Z z3;
        x xVar;
        o oVar;
        int[] iArr;
        p pVar2;
        float f2;
        p pVar3;
        Object obj3;
        int i10;
        Object obj4;
        int iMin;
        int i11;
        p pVar4;
        Object obj5;
        int i12;
        switch (this.f6399i) {
            case 0:
                B b3 = (B) obj;
                long j3 = ((a) obj2).a;
                x xVar2 = (x) this.p;
                xVar2.f6481s.getValue();
                boolean z4 = xVar2.f6465b || b3.f6933i.Y();
                N n2 = N.f5873i;
                N n3 = N.f5872h;
                boolean z5 = this.f6401k;
                h.r(j3, z5 ? n3 : n2);
                J j4 = this.f6400j;
                int iQ = z5 ? b3.f6933i.q(j4.a(b3.f6933i.getLayoutDirection())) : b3.f6933i.q(androidx.compose.foundation.layout.c.e(j4, b3.f6933i.getLayoutDirection()));
                int iQ2 = z5 ? b3.f6933i.q(j4.b(b3.f6933i.getLayoutDirection())) : b3.f6933i.q(androidx.compose.foundation.layout.c.d(j4, b3.f6933i.getLayoutDirection()));
                int iQ3 = b3.f6933i.q(j4.f6153b);
                Z z6 = b3.f6933i;
                int iQ4 = z6.q(j4.f6155d);
                int i13 = iQ3 + iQ4;
                int i14 = iQ + iQ2;
                int i15 = z5 ? i13 : i14;
                boolean z7 = this.f6404n;
                if (z5 && !z7) {
                    iQ2 = iQ3;
                } else if (z5 && z7) {
                    iQ2 = iQ4;
                } else if (!z5 && !z7) {
                    iQ2 = iQ;
                }
                int i16 = i15 - iQ2;
                long jK = p031l0.c.K(-i14, -i13, j3);
                j jVar = (j) ((E1.a) this.f6406q).b();
                c cVar = jVar.f6371c;
                int i17 = iQ2;
                int iH = a.h(jK);
                int iG = a.g(jK);
                cVar.a.h(iH);
                cVar.f6360b.h(iG);
                InterfaceC0483f interfaceC0483f = this.f6403m;
                InterfaceC0485h interfaceC0485h = this.f6402l;
                if (z5) {
                    if (interfaceC0485h == null) {
                        throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                    }
                    fA = interfaceC0485h.a();
                } else {
                    if (interfaceC0483f == null) {
                        throw new IllegalArgumentException("null horizontalAlignment when isVertical == false".toString());
                    }
                    fA = interfaceC0483f.a();
                }
                int iQ5 = z6.q(fA);
                int i18 = jVar.f6370b.A().f402h;
                int iG2 = z5 ? a.g(j3) - i13 : a.h(j3) - i14;
                if (!z7 || iG2 > 0) {
                    jB = H1.a.b(iQ, iQ3);
                } else {
                    if (!z5) {
                        iQ += iG2;
                    }
                    if (z5) {
                        iQ3 += iG2;
                    }
                    jB = H1.a.b(iQ, iQ3);
                }
                l lVar = new l(jK, jVar, b3, i18, iQ5, (V.e) this.f6408s, (f) this.f6409t, this.f6404n, i17, i16, jB, (x) this.p);
                g gVarC = r.c();
                E1.c cVarF = gVarC != null ? gVarC.f() : null;
                g gVarD = r.d(gVarC);
                try {
                    q qVar = xVar2.f6467d;
                    int iG3 = qVar.f6444b.g();
                    int iY = S1.a.y(iG3, qVar.f6447e, jVar);
                    if (iG3 != iY) {
                        qVar.f6444b.h(iY);
                        qVar.f6448f.a(iG3);
                    }
                    int iG4 = qVar.f6445c.g();
                    r.f(gVarC, gVarD, cVarF);
                    List listM = h.m(jVar, xVar2.f6480r, xVar2.f6478o);
                    float fFloatValue = (z6.Y() || !z4) ? xVar2.f6471h : ((Number) xVar2.f6485w.f5279i.getValue()).floatValue();
                    boolean zY = z6.Y();
                    o oVar2 = xVar2.f6466c;
                    if (i17 < 0) {
                        throw new IllegalArgumentException("invalid beforeContentPadding".toString());
                    }
                    if (i16 < 0) {
                        throw new IllegalArgumentException("invalid afterContentPadding".toString());
                    }
                    t tVar = t.f6911h;
                    u uVar = u.f6912h;
                    androidx.compose.foundation.lazy.layout.a aVar = xVar2.f6477n;
                    InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f6407r;
                    if (i18 <= 0) {
                        int iJ = a.j(jK);
                        int i19 = a.i(jK);
                        aVar.c(iJ, i19, new ArrayList(), (C0023l) jVar.f6372d, lVar, zY, 1, z4, 0, 0);
                        if (!zY) {
                            aVar.b();
                            if (!j.a(0L, 0L)) {
                                iJ = p031l0.c.n(jK, (int) 0);
                                i19 = p031l0.c.m(jK, (int) 0);
                            }
                        }
                        I iX = z6.x(p031l0.c.n(j3, iJ + i14), p031l0.c.m(j3, i19 + i13), uVar, n.f6410j);
                        int i20 = -i17;
                        int i21 = iG2 + i16;
                        if (!z5) {
                            n3 = n2;
                        }
                        xVar = xVar2;
                        oVar = new o(null, 0, false, 0.0f, iX, 0.0f, false, (d) interfaceC0190y, b3, lVar.f6387c, tVar, i20, i21, 0, n3, i16, iQ5);
                        z3 = z6;
                    } else {
                        int i22 = iG4;
                        int i23 = iG2;
                        if (iY >= i18) {
                            iY = i18 - 1;
                            i22 = 0;
                        }
                        int iRound = Math.round(fFloatValue);
                        int i24 = i22 - iRound;
                        if (iY == 0 && i24 < 0) {
                            iRound += i24;
                            i24 = 0;
                        }
                        p053t1.j jVar2 = new p053t1.j();
                        int i25 = -i17;
                        int i26 = iY;
                        int i27 = i25 + (iQ5 < 0 ? iQ5 : 0);
                        int i28 = i24 + i27;
                        int iMax = 0;
                        while (true) {
                            j2 = lVar.f6387c;
                            if (i28 < 0 && i26 > 0) {
                                androidx.compose.foundation.lazy.layout.a aVar2 = aVar;
                                int i29 = i26 - 1;
                                p pVarA = lVar.a(j2, i29);
                                jVar2.add(0, pVarA);
                                iMax = Math.max(iMax, pVarA.p);
                                i28 += pVarA.f6441o;
                                i26 = i29;
                                aVar = aVar2;
                            }
                        }
                        androidx.compose.foundation.lazy.layout.a aVar3 = aVar;
                        if (i28 < i27) {
                            iRound += i28;
                            i28 = i27;
                        }
                        int i30 = iRound;
                        int i31 = i28 - i27;
                        int i32 = i23 + i16;
                        int i33 = iMax;
                        int i34 = i32 >= 0 ? i32 : 0;
                        int i35 = i31;
                        int i36 = -i31;
                        int i37 = i26;
                        int i38 = 0;
                        boolean z8 = false;
                        while (i38 < jVar2.f6909j) {
                            if (i36 >= i34) {
                                jVar2.b(i38);
                                z8 = true;
                            } else {
                                i37++;
                                i36 += ((p) jVar2.get(i38)).f6441o;
                                i38++;
                            }
                        }
                        int iMax2 = i33;
                        boolean z9 = z8;
                        int i39 = i37;
                        while (i39 < i18 && (i36 < i34 || i36 <= 0 || jVar2.isEmpty())) {
                            int i40 = i34;
                            p pVarA2 = lVar.a(j2, i39);
                            List list2 = listM;
                            int i41 = pVarA2.f6441o;
                            int i42 = i36 + i41;
                            if (i42 <= i27) {
                                i12 = i42;
                                if (i39 != i18 - 1) {
                                    i35 -= i41;
                                    i26 = i39 + 1;
                                    z9 = true;
                                }
                                i39++;
                                i34 = i40;
                                listM = list2;
                                i36 = i12;
                            } else {
                                i12 = i42;
                            }
                            int iMax3 = Math.max(iMax2, pVarA2.p);
                            jVar2.c(pVarA2);
                            iMax2 = iMax3;
                            i39++;
                            i34 = i40;
                            listM = list2;
                            i36 = i12;
                        }
                        List list3 = listM;
                        if (i36 < i23) {
                            int i43 = i23 - i36;
                            i36 += i43;
                            i5 = i35 - i43;
                            while (i5 < i17 && i26 > 0) {
                                int i44 = i26 - 1;
                                int i45 = i39;
                                p pVarA3 = lVar.a(j2, i44);
                                jVar2.add(0, pVarA3);
                                iMax2 = Math.max(iMax2, pVarA3.p);
                                i5 += pVarA3.f6441o;
                                i26 = i44;
                                i39 = i45;
                            }
                            i2 = i39;
                            i3 = i30;
                            int i46 = i3 + i43;
                            if (i5 < 0) {
                                i36 += i5;
                                i4 = i46 + i5;
                                i5 = 0;
                            } else {
                                i4 = i46;
                            }
                        } else {
                            i2 = i39;
                            i3 = i30;
                            i4 = i3;
                            i5 = i35;
                        }
                        int i47 = iMax2;
                        float f3 = (Integer.signum(Math.round(fFloatValue)) != Integer.signum(i4) || Math.abs(Math.round(fFloatValue)) < Math.abs(i4)) ? fFloatValue : i4;
                        float f4 = fFloatValue - f3;
                        float f5 = (!zY || i4 <= i3 || f4 > 0.0f) ? 0.0f : (i4 - i3) + f4;
                        if (i5 < 0) {
                            throw new IllegalArgumentException("negative currentFirstItemScrollOffset".toString());
                        }
                        int i48 = -i5;
                        p pVar5 = (p) jVar2.first();
                        if (i17 > 0 || iQ5 < 0) {
                            int i49 = jVar2.f6909j;
                            int i50 = 0;
                            while (true) {
                                if (i50 < i49) {
                                    int i51 = ((p) jVar2.get(i50)).f6441o;
                                    if (i5 != 0 && i51 <= i5) {
                                        if (i50 != p053t1.m.Z(jVar2)) {
                                            i5 -= i51;
                                            i50++;
                                            pVar5 = (p) jVar2.get(i50);
                                        }
                                    }
                                }
                            }
                            i6 = i5;
                            pVar = pVar5;
                        } else {
                            pVar = pVar5;
                            i6 = i5;
                        }
                        int i52 = this.f6405o;
                        int iMax4 = Math.max(0, i26 - i52);
                        int i53 = i26 - 1;
                        List arrayList5 = null;
                        if (iMax4 <= i53) {
                            while (true) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(lVar.a(j2, i53));
                                if (i53 != iMax4) {
                                    i53--;
                                }
                            }
                        }
                        int size = list3.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                int i54 = size - 1;
                                list = list3;
                                int iIntValue = ((Number) list.get(size)).intValue();
                                if (iIntValue < iMax4) {
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(lVar.a(j2, iIntValue));
                                }
                                if (i54 >= 0) {
                                    list3 = list;
                                    size = i54;
                                }
                            }
                        } else {
                            list = list3;
                        }
                        if (arrayList5 == null) {
                            arrayList5 = tVar;
                        }
                        int iMax5 = i47;
                        int i55 = 0;
                        for (int size2 = arrayList5.size(); i55 < size2; size2 = size2) {
                            iMax5 = Math.max(iMax5, ((p) arrayList5.get(i55)).p);
                            i55++;
                        }
                        int i56 = ((p) l.p0(jVar2)).a + i52;
                        int i57 = i18 - 1;
                        int iMin2 = Math.min(i56, i57);
                        int i58 = ((p) l.p0(jVar2)).a + 1;
                        if (i58 <= iMin2) {
                            ArrayList arrayList6 = null;
                            while (true) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                i7 = i36;
                                i8 = iMax5;
                                arrayList = arrayList6;
                                arrayList.add(lVar.a(j2, i58));
                                if (i58 != iMin2) {
                                    i58++;
                                    arrayList6 = arrayList;
                                    iMax5 = i8;
                                    i36 = i7;
                                }
                            }
                        } else {
                            i7 = i36;
                            i8 = iMax5;
                            arrayList = null;
                        }
                        if (!zY || oVar2 == null) {
                            arrayList5 = arrayList5;
                            i23 = i23;
                            z2 = zY;
                            arrayList2 = arrayList;
                        } else {
                            List list4 = oVar2.f6421j;
                            if (!list4.isEmpty()) {
                                ArrayList arrayList7 = arrayList;
                                z2 = zY;
                                int size3 = list4.size() - 1;
                                while (true) {
                                    if (-1 >= size3) {
                                        pVar2 = null;
                                    } else if (((p) list4.get(size3)).a <= iMin2 || (size3 != 0 && ((p) list4.get(size3 - 1)).a > iMin2)) {
                                        size3--;
                                    } else {
                                        pVar2 = (p) list4.get(size3);
                                    }
                                }
                                p pVar6 = (p) l.p0(list4);
                                if (pVar2 == null || (i11 = pVar2.a) > (iMin = Math.min(pVar6.a, i57))) {
                                    arrayList5 = arrayList5;
                                    i23 = i23;
                                    arrayList2 = arrayList7;
                                } else {
                                    int i59 = i11;
                                    arrayList2 = arrayList7;
                                    while (true) {
                                        if (arrayList2 != null) {
                                            int size4 = arrayList2.size();
                                            int i60 = 0;
                                            while (true) {
                                                if (i60 < size4) {
                                                    obj5 = arrayList2.get(i60);
                                                    int i61 = size4;
                                                    if (((p) obj5).a != i59) {
                                                        i60++;
                                                        size4 = i61;
                                                    }
                                                } else {
                                                    obj5 = null;
                                                }
                                            }
                                            pVar4 = (p) obj5;
                                        } else {
                                            pVar4 = null;
                                        }
                                        if (pVar4 == null) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(lVar.a(j2, i59));
                                        }
                                        if (i59 != iMin) {
                                            i59++;
                                            arrayList5 = arrayList5;
                                            i23 = i23;
                                        }
                                    }
                                }
                                float f6 = ((oVar2.f6423l - pVar6.f6439m) - pVar6.f6440n) - f3;
                                if (f6 > 0.0f) {
                                    int i62 = pVar6.a + 1;
                                    int i63 = 0;
                                    while (i62 < i18 && i63 < f6) {
                                        if (i62 <= iMin2) {
                                            int iA = jVar2.a();
                                            int i64 = 0;
                                            while (true) {
                                                if (i64 < iA) {
                                                    obj4 = jVar2.get(i64);
                                                    f2 = f6;
                                                    if (((p) obj4).a != i62) {
                                                        i64++;
                                                        f6 = f2;
                                                    }
                                                } else {
                                                    f2 = f6;
                                                    obj4 = null;
                                                }
                                            }
                                            pVar3 = (p) obj4;
                                        } else {
                                            f2 = f6;
                                            if (arrayList2 != null) {
                                                int size5 = arrayList2.size();
                                                int i65 = 0;
                                                while (true) {
                                                    if (i65 < size5) {
                                                        obj3 = arrayList2.get(i65);
                                                        if (((p) obj3).a != i62) {
                                                            i65++;
                                                        }
                                                    } else {
                                                        obj3 = null;
                                                    }
                                                }
                                                pVar3 = (p) obj3;
                                            } else {
                                                pVar3 = null;
                                            }
                                        }
                                        if (pVar3 != null) {
                                            i62++;
                                            i10 = pVar3.f6441o;
                                        } else {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(lVar.a(j2, i62));
                                            i62++;
                                            i10 = ((p) l.p0(arrayList2)).f6441o;
                                        }
                                        i63 += i10;
                                        f6 = f2;
                                    }
                                }
                            } else {
                                arrayList5 = arrayList5;
                                i23 = i23;
                                z2 = zY;
                                arrayList2 = arrayList;
                            }
                        }
                        if (arrayList2 != null && ((p) l.p0(arrayList2)).a > iMin2) {
                            iMin2 = ((p) l.p0(arrayList2)).a;
                        }
                        int size6 = list.size();
                        for (int i66 = 0; i66 < size6; i66++) {
                            int iIntValue2 = ((Number) list.get(i66)).intValue();
                            if (iIntValue2 > iMin2) {
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(lVar.a(j2, iIntValue2));
                            }
                        }
                        if (arrayList2 == null) {
                            arrayList2 = tVar;
                        }
                        int size7 = arrayList2.size();
                        int iMax6 = i8;
                        for (int i67 = 0; i67 < size7; i67++) {
                            iMax6 = Math.max(iMax6, ((p) arrayList2.get(i67)).p);
                        }
                        boolean z10 = F1.j.a(pVar, jVar2.first()) && arrayList5.isEmpty() && arrayList2.isEmpty();
                        int iN = p031l0.c.n(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x06b2: INVOKE (r0v23 'iN' int) = 
                              (r41v1 ?? I:??[long, double])
                              (wrap int:?: TERNARY null = ((r10v0 'z5' boolean) != false) ? (r1v54 'iMax6' int) : (r53v1 'i7' int))
                             STATIC call: l0.c.n(long, int):int A[DECLARE_VAR, MD:(long, int):int (m)] in method: s.m.i(java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r41v1 ??
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 2470
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p048s.m.i(java.lang.Object, java.lang.Object):java.lang.Object");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public m(p051t.a aVar, o oVar, x xVar, J j2, boolean z2, InterfaceC0485h interfaceC0485h, InterfaceC0483f interfaceC0483f, C0453m c0453m, boolean z3, E1.c cVar, int i2) {
                        super(2);
                        this.f6399i = 1;
                        this.p = aVar;
                        this.f6406q = oVar;
                        this.f6407r = xVar;
                        this.f6400j = j2;
                        this.f6401k = z2;
                        this.f6402l = interfaceC0485h;
                        this.f6403m = interfaceC0483f;
                        this.f6408s = c0453m;
                        this.f6404n = z3;
                        this.f6409t = cVar;
                        this.f6405o = i2;
                    }
                }
