package C0;

import M1.C0183q;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class A extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final A f451j = new A(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final A f452k = new A(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final A f453l = new A(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final A f454m = new A(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final A f455n = new A(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final A f456o = new A(1, 5);
    public static final A p = new A(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final A f457q = new A(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final A f458r = new A(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final A f459s = new A(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final A f460t = new A(1, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final A f461u = new A(1, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final A f462v = new A(1, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final A f463w = new A(1, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final A f464x = new A(1, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final A f465y = new A(1, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final A f466z = new A(1, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final A f448A = new A(1, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final A f449B = new A(1, 18);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final A f450C = new A(1, 19);
    public static final A D = new A(1, 20);
    public static final A E = new A(1, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(int i2, int i3) {
        super(i2);
        this.f467i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        int i2 = 0;
        List list = null;
        d = null;
        D d2 = null;
        mVar = null;
        O0.m mVar = null;
        m = null;
        p006c0.M m2 = null;
        oVar = null;
        N0.o oVar = null;
        i = null;
        I i3 = null;
        i = null;
        I i4 = null;
        c0047k = null;
        C0047k c0047k = null;
        c0048l = null;
        C0048l c0048l = null;
        l = null;
        L l2 = null;
        m = null;
        M m3 = null;
        d = null;
        D d3 = null;
        uVar = null;
        u uVar = null;
        list = null;
        switch (this.f467i) {
            case 0:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                A.z zVar = C.a;
                Boolean bool = Boolean.FALSE;
                List list3 = (F1.j.a(obj2, bool) || obj2 == null) ? null : (List) ((E1.c) zVar.f89j).k(obj2);
                Object obj3 = list2.get(2);
                List list4 = (F1.j.a(obj3, bool) || obj3 == null) ? null : (List) ((E1.c) zVar.f89j).k(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                F1.j.b(str);
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!F1.j.a(obj5, bool) && obj5 != null) {
                    list = (List) ((E1.c) zVar.f89j).k(obj5);
                }
                return new C0043g(str, list3, list4, list);
            case 1:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i2 < size) {
                    Object obj6 = list5.get(i2);
                    C0041e c0041e = (F1.j.a(obj6, Boolean.FALSE) || obj6 == null) ? null : (C0041e) ((E1.c) C.f470b.f89j).k(obj6);
                    F1.j.b(c0041e);
                    arrayList.add(c0041e);
                    i2++;
                }
                return arrayList;
            case 2:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC0045i enumC0045i = obj7 != null ? (EnumC0045i) obj7 : null;
                F1.j.b(enumC0045i);
                Object obj8 = list6.get(2);
                Integer num = obj8 != null ? (Integer) obj8 : null;
                F1.j.b(num);
                int iIntValue = num.intValue();
                Object obj9 = list6.get(3);
                Integer num2 = obj9 != null ? (Integer) obj9 : null;
                F1.j.b(num2);
                int iIntValue2 = num2.intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                F1.j.b(str2);
                switch (enumC0045i.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        A.z zVar2 = C.f475g;
                        if (!F1.j.a(obj11, Boolean.FALSE) && obj11 != null) {
                            uVar = (u) ((E1.c) zVar2.f89j).k(obj11);
                        }
                        F1.j.b(uVar);
                        return new C0041e(uVar, iIntValue, iIntValue2, str2);
                    case 1:
                        Object obj12 = list6.get(1);
                        A.z zVar3 = C.f476h;
                        if (!F1.j.a(obj12, Boolean.FALSE) && obj12 != null) {
                            d3 = (D) ((E1.c) zVar3.f89j).k(obj12);
                        }
                        F1.j.b(d3);
                        return new C0041e(d3, iIntValue, iIntValue2, str2);
                    case 2:
                        Object obj13 = list6.get(1);
                        A.z zVar4 = C.f471c;
                        if (!F1.j.a(obj13, Boolean.FALSE) && obj13 != null) {
                            m3 = (M) ((E1.c) zVar4.f89j).k(obj13);
                        }
                        F1.j.b(m3);
                        return new C0041e(m3, iIntValue, iIntValue2, str2);
                    case 3:
                        Object obj14 = list6.get(1);
                        A.z zVar5 = C.f472d;
                        if (!F1.j.a(obj14, Boolean.FALSE) && obj14 != null) {
                            l2 = (L) ((E1.c) zVar5.f89j).k(obj14);
                        }
                        F1.j.b(l2);
                        return new C0041e(l2, iIntValue, iIntValue2, str2);
                    case 4:
                        Object obj15 = list6.get(1);
                        A.z zVar6 = C.f473e;
                        if (!F1.j.a(obj15, Boolean.FALSE) && obj15 != null) {
                            c0048l = (C0048l) ((E1.c) zVar6.f89j).k(obj15);
                        }
                        F1.j.b(c0048l);
                        return new C0041e(c0048l, iIntValue, iIntValue2, str2);
                    case 5:
                        Object obj16 = list6.get(1);
                        A.z zVar7 = C.f474f;
                        if (!F1.j.a(obj16, Boolean.FALSE) && obj16 != null) {
                            c0047k = (C0047k) ((E1.c) zVar7.f89j).k(obj16);
                        }
                        F1.j.b(c0047k);
                        return new C0041e(c0047k, iIntValue, iIntValue2, str2);
                    case 6:
                        Object obj17 = list6.get(1);
                        String str3 = obj17 != null ? (String) obj17 : null;
                        F1.j.b(str3);
                        return new C0041e(str3, iIntValue, iIntValue2, str2);
                    default:
                        throw new C0183q();
                }
            case 3:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.Float");
                return new N0.a(((Float) obj).floatValue());
            case 4:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str4 = obj18 != null ? (String) obj18 : null;
                F1.j.b(str4);
                Object obj19 = list7.get(1);
                A.z zVar8 = C.f477i;
                if (!F1.j.a(obj19, Boolean.FALSE) && obj19 != null) {
                    i4 = (I) ((E1.c) zVar8.f89j).k(obj19);
                }
                return new C0047k(str4, i4);
            case 5:
                if (F1.j.a(obj, Boolean.FALSE)) {
                    return new C0316s(C0316s.f4449g);
                }
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C0316s(p006c0.I.c(((Integer) obj).intValue()));
            case 6:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new H0.l(((Integer) obj).intValue());
            case 7:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str5 = obj20 != null ? (String) obj20 : null;
                F1.j.b(str5);
                Object obj21 = list8.get(1);
                A.z zVar9 = C.f477i;
                if (!F1.j.a(obj21, Boolean.FALSE) && obj21 != null) {
                    i3 = (I) ((E1.c) zVar9.f89j).k(obj21);
                }
                return new C0048l(str5, i3);
            case 8:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i2 < size2) {
                    Object obj22 = list9.get(i2);
                    J0.a aVar = (F1.j.a(obj22, Boolean.FALSE) || obj22 == null) ? null : (J0.a) ((E1.c) C.f487t.f89j).k(obj22);
                    F1.j.b(aVar);
                    arrayList2.add(aVar);
                    i2++;
                }
                return new J0.b(arrayList2);
            case 9:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) obj;
                J0.c.a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str6);
                if (F1.j.a(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str6 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new J0.a(localeForLanguageTag);
            case 10:
                if (F1.j.a(obj, Boolean.FALSE)) {
                    return new p003b0.c(9205357640488583168L);
                }
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                Float f2 = obj23 != null ? (Float) obj23 : null;
                F1.j.b(f2);
                float fFloatValue = f2.floatValue();
                Object obj24 = list10.get(1);
                Float f3 = obj24 != null ? (Float) obj24 : null;
                F1.j.b(f3);
                return new p003b0.c(S1.b.v(fFloatValue, f3.floatValue()));
            case 11:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                N0.i iVar = obj25 != null ? (N0.i) obj25 : null;
                F1.j.b(iVar);
                Object obj26 = list11.get(1);
                N0.k kVar = obj26 != null ? (N0.k) obj26 : null;
                F1.j.b(kVar);
                Object obj27 = list11.get(2);
                O0.n[] nVarArr = O0.m.f2391b;
                B b2 = C.f484q;
                Boolean bool2 = Boolean.FALSE;
                O0.m mVar2 = ((!F1.j.a(obj27, bool2) || (b2 instanceof B)) && obj27 != null) ? (O0.m) b2.f469i.k(obj27) : null;
                F1.j.b(mVar2);
                Object obj28 = list11.get(3);
                N0.o oVar2 = N0.o.f2334c;
                A.z zVar10 = C.f480l;
                if (!F1.j.a(obj28, bool2) && obj28 != null) {
                    oVar = (N0.o) ((E1.c) zVar10.f89j).k(obj28);
                }
                return new u(iVar.a, kVar.a, mVar2.a, oVar, null, null, 0, Integer.MIN_VALUE, null);
            case 12:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i5 = C0316s.f4450h;
                B b3 = C.p;
                Boolean bool3 = Boolean.FALSE;
                C0316s c0316s = ((!F1.j.a(obj29, bool3) || (b3 instanceof B)) && obj29 != null) ? (C0316s) b3.f469i.k(obj29) : null;
                F1.j.b(c0316s);
                Object obj30 = list12.get(1);
                B b4 = C.f485r;
                p003b0.c cVar = ((!F1.j.a(obj30, bool3) || (b4 instanceof B)) && obj30 != null) ? (p003b0.c) b4.f469i.k(obj30) : null;
                F1.j.b(cVar);
                Object obj31 = list12.get(2);
                Float f4 = obj31 != null ? (Float) obj31 : null;
                F1.j.b(f4);
                return new p006c0.M(c0316s.a, cVar.a, f4.floatValue());
            case 13:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i6 = C0316s.f4450h;
                B b5 = C.p;
                Boolean bool4 = Boolean.FALSE;
                C0316s c0316s2 = ((!F1.j.a(obj32, bool4) || (b5 instanceof B)) && obj32 != null) ? (C0316s) b5.f469i.k(obj32) : null;
                F1.j.b(c0316s2);
                Object obj33 = list13.get(1);
                O0.n[] nVarArr2 = O0.m.f2391b;
                B b6 = C.f484q;
                O0.m mVar3 = ((!F1.j.a(obj33, bool4) || (b6 instanceof B)) && obj33 != null) ? (O0.m) b6.f469i.k(obj33) : null;
                F1.j.b(mVar3);
                Object obj34 = list13.get(2);
                H0.l lVar = H0.l.f1433i;
                H0.l lVar2 = (F1.j.a(obj34, bool4) || obj34 == null) ? null : (H0.l) ((E1.c) C.f481m.f89j).k(obj34);
                Object obj35 = list13.get(3);
                H0.j jVar = obj35 != null ? (H0.j) obj35 : null;
                Object obj36 = list13.get(4);
                H0.k kVar2 = obj36 != null ? (H0.k) obj36 : null;
                Object obj37 = list13.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                O0.m mVar4 = ((!F1.j.a(obj38, bool4) || (b6 instanceof B)) && obj38 != null) ? (O0.m) b6.f469i.k(obj38) : null;
                F1.j.b(mVar4);
                Object obj39 = list13.get(8);
                N0.a aVar2 = (F1.j.a(obj39, bool4) || obj39 == null) ? null : (N0.a) ((E1.c) C.f482n.f89j).k(obj39);
                Object obj40 = list13.get(9);
                N0.n nVar = (F1.j.a(obj40, bool4) || obj40 == null) ? null : (N0.n) ((E1.c) C.f479k.f89j).k(obj40);
                Object obj41 = list13.get(10);
                J0.b bVar = J0.b.f2046j;
                J0.b bVar2 = (F1.j.a(obj41, bool4) || obj41 == null) ? null : (J0.b) ((E1.c) C.f486s.f89j).k(obj41);
                Object obj42 = list13.get(11);
                C0316s c0316s3 = ((!F1.j.a(obj42, bool4) || (b5 instanceof B)) && obj42 != null) ? (C0316s) b5.f469i.k(obj42) : null;
                F1.j.b(c0316s3);
                Object obj43 = list13.get(12);
                N0.j jVar2 = (F1.j.a(obj43, bool4) || obj43 == null) ? null : (N0.j) ((E1.c) C.f478j.f89j).k(obj43);
                Object obj44 = list13.get(13);
                p006c0.M m4 = p006c0.M.f4411d;
                A.z zVar11 = C.f483o;
                if (!F1.j.a(obj44, bool4) && obj44 != null) {
                    m2 = (p006c0.M) ((E1.c) zVar11.f89j).k(obj44);
                }
                return new D(c0316s2.a, mVar3.a, lVar2, jVar, kVar2, null, str7, mVar4.a, aVar2, nVar, bVar2, c0316s3.a, jVar2, m2, 49184);
            case 14:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new N0.j(((Integer) obj).intValue());
            case 15:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list14 = (List) obj;
                return new N0.n(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 16:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                O0.n[] nVarArr3 = O0.m.f2391b;
                B b7 = C.f484q;
                Boolean bool5 = Boolean.FALSE;
                O0.m mVar5 = ((!F1.j.a(obj45, bool5) || (b7 instanceof B)) && obj45 != null) ? (O0.m) b7.f469i.k(obj45) : null;
                F1.j.b(mVar5);
                Object obj46 = list15.get(1);
                if ((!F1.j.a(obj46, bool5) || (b7 instanceof B)) && obj46 != null) {
                    mVar = (O0.m) b7.f469i.k(obj46);
                }
                F1.j.b(mVar);
                return new N0.o(mVar5.a, mVar.a);
            case 17:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                A.z zVar12 = C.f476h;
                Boolean bool6 = Boolean.FALSE;
                D d4 = (F1.j.a(obj47, bool6) || obj47 == null) ? null : (D) ((E1.c) zVar12.f89j).k(obj47);
                Object obj48 = list16.get(1);
                D d5 = (F1.j.a(obj48, bool6) || obj48 == null) ? null : (D) ((E1.c) zVar12.f89j).k(obj48);
                Object obj49 = list16.get(2);
                D d6 = (F1.j.a(obj49, bool6) || obj49 == null) ? null : (D) ((E1.c) zVar12.f89j).k(obj49);
                Object obj50 = list16.get(3);
                if (!F1.j.a(obj50, bool6) && obj50 != null) {
                    d2 = (D) ((E1.c) zVar12.f89j).k(obj50);
                }
                return new I(d4, d5, d6, d2);
            case 18:
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                Integer num3 = obj51 != null ? (Integer) obj51 : null;
                F1.j.b(num3);
                int iIntValue3 = num3.intValue();
                Object obj52 = list17.get(1);
                Integer num4 = obj52 != null ? (Integer) obj52 : null;
                F1.j.b(num4);
                return new J(H1.a.c(iIntValue3, num4.intValue()));
            case 19:
                if (F1.j.a(obj, Boolean.FALSE)) {
                    return new O0.m(O0.m.f2392c);
                }
                F1.j.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                Float f5 = obj53 != null ? (Float) obj53 : null;
                F1.j.b(f5);
                float fFloatValue2 = f5.floatValue();
                Object obj54 = list18.get(1);
                O0.n nVar2 = obj54 != null ? (O0.n) obj54 : null;
                F1.j.b(nVar2);
                return new O0.m(p031l0.c.M(fFloatValue2, nVar2.a));
            case 20:
                String str8 = obj != null ? (String) obj : null;
                F1.j.b(str8);
                return new L(str8);
            default:
                String str9 = obj != null ? (String) obj : null;
                F1.j.b(str9);
                return new M(str9);
        }
    }
}
