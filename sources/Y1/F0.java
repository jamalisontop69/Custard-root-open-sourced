package Y1;

import J.C0132m;
import M1.C0183q;
import java.util.List;
import java.util.Locale;
import p006c0.C0316s;
import p019h0.C0340e;
import p019h0.C0341f;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends F1.k implements E1.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f3362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V.o f3363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.c f3364l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F0(List list, V.o oVar, E1.c cVar, int i2) {
        super(4);
        this.f3361i = i2;
        this.f3362j = list;
        this.f3363k = oVar;
        this.f3364l = cVar;
    }

    @Override // E1.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        int i3;
        C0341f c0341fZ;
        boolean z2;
        int i4;
        int i5;
        p050s1.m mVar = p050s1.m.a;
        J.Z z3 = C0132m.a;
        E1.c cVar = this.f3364l;
        List list = this.f3362j;
        switch (this.f3361i) {
            case 0:
                p051t.h hVar = (p051t.h) obj;
                int iIntValue = ((Number) obj2).intValue();
                J.r rVar = (J.r) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (rVar.g(hVar) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= rVar.e(iIntValue) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && rVar.A()) {
                    rVar.P();
                } else {
                    C0266v0 c0266v0 = (C0266v0) list.get(iIntValue);
                    rVar.U(-1737007933);
                    String str = c0266v0.a;
                    rVar.U(-2134236633);
                    boolean zG = rVar.g(cVar) | rVar.i(c0266v0);
                    Object objK = rVar.K();
                    if (zG || objK == z3) {
                        objK = new E0(1, cVar, c0266v0);
                        rVar.e0(objK);
                    }
                    rVar.r(false);
                    A1.a(str, c0266v0.f3826b, this.f3363k, null, (E1.a) objK, rVar, 0, 8);
                    rVar.r(false);
                }
                return mVar;
            case 1:
                p051t.h hVar2 = (p051t.h) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                J.r rVar2 = (J.r) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i3 = iIntValue4 | (rVar2.g(hVar2) ? 4 : 2);
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= rVar2.e(iIntValue3) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && rVar2.A()) {
                    rVar2.P();
                } else {
                    p050s1.k kVar = (p050s1.k) list.get(iIntValue3);
                    rVar2.U(-1738040419);
                    EnumC0268w0 enumC0268w0 = (EnumC0268w0) kVar.f6506h;
                    String str2 = (String) kVar.f6507i;
                    String str3 = (String) kVar.f6508j;
                    int iOrdinal = enumC0268w0.ordinal();
                    if (iOrdinal == 0) {
                        c0341fZ = H1.a.z();
                    } else if (iOrdinal == 1) {
                        c0341fZ = p031l0.c.A();
                    } else if (iOrdinal == 2) {
                        c0341fZ = K1.j.f2149g;
                        if (c0341fZ == null) {
                            C0340e c0340e = new C0340e("Rounded.SystemUpdate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i6 = p019h0.G.a;
                            p006c0.P p = new p006c0.P(C0316s.f4444b);
                            J.V0 v2 = new J.V0(1);
                            v2.h(17.0f, 1.01f);
                            v2.f(7.0f, 1.0f);
                            v2.c(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            v2.l(18.0f);
                            v2.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            v2.e(10.0f);
                            v2.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            v2.f(19.0f, 3.0f);
                            v2.c(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
                            v2.a();
                            v2.h(17.0f, 19.0f);
                            v2.f(7.0f, 19.0f);
                            v2.f(7.0f, 5.0f);
                            v2.e(10.0f);
                            v2.l(14.0f);
                            v2.a();
                            v2.h(14.79f, 13.0f);
                            v2.f(13.0f, 13.0f);
                            v2.f(13.0f, 9.0f);
                            v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                            v2.j(-1.0f, 0.45f, -1.0f, 1.0f);
                            v2.l(4.0f);
                            v2.f(9.21f, 13.0f);
                            v2.c(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
                            v2.g(2.79f, 2.79f);
                            v2.c(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
                            v2.g(2.79f, -2.79f);
                            v2.c(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
                            v2.a();
                            C0340e.a(c0340e, v2.f1883h, p);
                            c0341fZ = c0340e.b();
                            K1.j.f2149g = c0341fZ;
                        }
                    } else if (iOrdinal == 3) {
                        c0341fZ = H1.a.C();
                    } else if (iOrdinal == 4) {
                        c0341fZ = p031l0.c.f5368f;
                        if (c0341fZ == null) {
                            C0340e c0340e2 = new C0340e("Rounded.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i7 = p019h0.G.a;
                            p006c0.P p2 = new p006c0.P(C0316s.f4444b);
                            J.V0 v3 = new J.V0(1);
                            v3.h(12.0f, 2.0f);
                            v3.b(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                            v3.j(4.48f, 10.0f, 10.0f, 10.0f);
                            v3.j(10.0f, -4.48f, 10.0f, -10.0f);
                            v3.i(17.52f, 2.0f, 12.0f, 2.0f);
                            v3.a();
                            v3.h(12.0f, 17.0f);
                            v3.c(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                            v3.l(-4.0f);
                            v3.c(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                            v3.j(1.0f, 0.45f, 1.0f, 1.0f);
                            v3.l(4.0f);
                            v3.c(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                            v3.a();
                            v3.h(13.0f, 9.0f);
                            v3.e(-2.0f);
                            v3.f(11.0f, 7.0f);
                            v3.e(2.0f);
                            v3.l(2.0f);
                            v3.a();
                            C0340e.a(c0340e2, v3.f1883h, p2);
                            c0341fZ = c0340e2.b();
                            p031l0.c.f5368f = c0341fZ;
                        }
                    } else {
                        if (iOrdinal != 5) {
                            throw new C0183q();
                        }
                        c0341fZ = H1.a.w();
                    }
                    C0341f c0341f = c0341fZ;
                    rVar2.U(-2134252858);
                    boolean zG2 = rVar2.g(cVar) | rVar2.g(enumC0268w0);
                    Object objK2 = rVar2.K();
                    if (zG2 || objK2 == z3) {
                        z2 = false;
                        objK2 = new E0(0, cVar, enumC0268w0);
                        rVar2.e0(objK2);
                    } else {
                        z2 = false;
                    }
                    rVar2.r(z2);
                    A1.a(str2, str3, this.f3363k, c0341f, (E1.a) objK2, rVar2, 0, 0);
                    rVar2.r(false);
                }
                return mVar;
            case 2:
                p051t.h hVar3 = (p051t.h) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                J.r rVar3 = (J.r) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i4 = iIntValue6 | (rVar3.g(hVar3) ? 4 : 2);
                } else {
                    i4 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i4 |= rVar3.e(iIntValue5) ? 32 : 16;
                }
                if ((i4 & 147) == 146 && rVar3.A()) {
                    rVar3.P();
                } else {
                    V1.L l2 = (V1.L) list.get(iIntValue5);
                    rVar3.U(-1447095646);
                    String lowerCase = l2.f3097b.toLowerCase(Locale.ROOT);
                    F1.j.d(lowerCase, "toLowerCase(...)");
                    rVar3.U(1892988872);
                    boolean zG3 = rVar3.g(cVar) | rVar3.g(l2);
                    Object objK3 = rVar3.K();
                    if (zG3 || objK3 == z3) {
                        objK3 = new E0(3, cVar, l2);
                        rVar3.e0(objK3);
                    }
                    rVar3.r(false);
                    A1.a(lowerCase, l2.f3098c, this.f3363k, null, (E1.a) objK3, rVar3, 0, 8);
                    rVar3.r(false);
                }
                return mVar;
            default:
                p051t.h hVar4 = (p051t.h) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                J.r rVar4 = (J.r) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i5 = iIntValue8 | (rVar4.g(hVar4) ? 4 : 2);
                } else {
                    i5 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i5 |= rVar4.e(iIntValue7) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && rVar4.A()) {
                    rVar4.P();
                } else {
                    V1.J j2 = (V1.J) list.get(iIntValue7);
                    rVar4.U(-1447628195);
                    String lowerCase2 = j2.f3091b.toLowerCase(Locale.ROOT);
                    F1.j.d(lowerCase2, "toLowerCase(...)");
                    rVar4.U(1892971693);
                    boolean zG4 = rVar4.g(cVar) | rVar4.i(j2);
                    Object objK4 = rVar4.K();
                    if (zG4 || objK4 == z3) {
                        objK4 = new E0(2, cVar, j2);
                        rVar4.e0(objK4);
                    }
                    rVar4.r(false);
                    A1.a(lowerCase2, j2.f3092c, this.f3363k, null, (E1.a) objK4, rVar4, 0, 8);
                    rVar4.r(false);
                }
                return mVar;
        }
    }
}
