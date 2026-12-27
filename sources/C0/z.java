package C0;

import M1.C0183q;
import java.util.ArrayList;
import java.util.List;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class z extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f598j = new z(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z f599k = new z(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z f600l = new z(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z f601m = new z(2, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z f602n = new z(2, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z f603o = new z(2, 5);
    public static final z p = new z(2, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final z f604q = new z(2, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final z f605r = new z(2, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final z f606s = new z(2, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final z f607t = new z(2, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final z f608u = new z(2, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final z f609v = new z(2, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final z f610w = new z(2, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final z f611x = new z(2, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final z f612y = new z(2, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final z f613z = new z(2, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final z f595A = new z(2, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final z f596B = new z(2, 18);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final z f597C = new z(2, 19);
    public static final z D = new z(2, 20);
    public static final z E = new z(2, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i2, int i3) {
        super(i2);
        this.f614i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        EnumC0045i enumC0045i;
        int i2 = 0;
        switch (this.f614i) {
            case 0:
                S.b bVar = (S.b) obj;
                C0043g c0043g = (C0043g) obj2;
                String str = c0043g.a;
                A.z zVar = C.a;
                List listA = c0043g.a();
                A.z zVar2 = C.a;
                Object objA = C.a(listA, zVar2, bVar);
                Object obj3 = c0043g.f545c;
                if (obj3 == null) {
                    obj3 = p053t1.t.f6911h;
                }
                return p053t1.m.Y(str, objA, C.a(obj3, zVar2, bVar), C.a(c0043g.f546d, zVar2, bVar));
            case 1:
                S.b bVar2 = (S.b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                while (i2 < size) {
                    arrayList.add(C.a((C0041e) list.get(i2), C.f470b, bVar2));
                    i2++;
                }
                return arrayList;
            case 2:
                S.b bVar3 = (S.b) obj;
                C0041e c0041e = (C0041e) obj2;
                Object obj4 = c0041e.a;
                if (obj4 instanceof u) {
                    enumC0045i = EnumC0045i.f547h;
                } else if (obj4 instanceof D) {
                    enumC0045i = EnumC0045i.f548i;
                } else if (obj4 instanceof M) {
                    enumC0045i = EnumC0045i.f549j;
                } else if (obj4 instanceof L) {
                    enumC0045i = EnumC0045i.f550k;
                } else if (obj4 instanceof C0048l) {
                    enumC0045i = EnumC0045i.f551l;
                } else {
                    enumC0045i = obj4 instanceof C0047k ? EnumC0045i.f552m : EnumC0045i.f553n;
                }
                int iOrdinal = enumC0045i.ordinal();
                Object objA2 = c0041e.a;
                switch (iOrdinal) {
                    case 0:
                        F1.j.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objA2 = C.a((u) objA2, C.f475g, bVar3);
                        break;
                    case 1:
                        F1.j.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objA2 = C.a((D) objA2, C.f476h, bVar3);
                        break;
                    case 2:
                        F1.j.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objA2 = C.a((M) objA2, C.f471c, bVar3);
                        break;
                    case 3:
                        F1.j.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objA2 = C.a((L) objA2, C.f472d, bVar3);
                        break;
                    case 4:
                        F1.j.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objA2 = C.a((C0048l) objA2, C.f473e, bVar3);
                        break;
                    case 5:
                        F1.j.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objA2 = C.a((C0047k) objA2, C.f474f, bVar3);
                        break;
                    case 6:
                        A.z zVar3 = C.a;
                        break;
                    default:
                        throw new C0183q();
                }
                return p053t1.m.Y(enumC0045i, objA2, Integer.valueOf(c0041e.f541b), Integer.valueOf(c0041e.f542c), c0041e.f543d);
            case 3:
                return Float.valueOf(((N0.a) obj2).a);
            case 4:
                C0047k c0047k = (C0047k) obj2;
                return p053t1.m.Y(c0047k.a, C.a(c0047k.f555b, C.f477i, (S.b) obj));
            case 5:
                long j2 = ((C0316s) obj2).a;
                return j2 == 16 ? Boolean.FALSE : Integer.valueOf(p006c0.I.B(j2));
            case 6:
                return Integer.valueOf(((H0.l) obj2).f1438h);
            case 7:
                C0048l c0048l = (C0048l) obj2;
                return p053t1.m.Y(c0048l.a, C.a(c0048l.f556b, C.f477i, (S.b) obj));
            case 8:
                S.b bVar4 = (S.b) obj;
                List list2 = ((J0.b) obj2).f2047h;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i2 < size2) {
                    arrayList2.add(C.a((J0.a) list2.get(i2), C.f487t, bVar4));
                    i2++;
                }
                return arrayList2;
            case 9:
                return ((J0.a) obj2).a.toLanguageTag();
            case 10:
                long j3 = ((p003b0.c) obj2).a;
                if (p003b0.c.b(j3, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(p003b0.c.d(j3));
                A.z zVar4 = C.a;
                return p053t1.m.Y(fValueOf, Float.valueOf(p003b0.c.e(j3)));
            case 11:
                S.b bVar5 = (S.b) obj;
                u uVar = (u) obj2;
                N0.i iVar = new N0.i(uVar.a);
                A.z zVar5 = C.a;
                N0.k kVar = new N0.k(uVar.f583b);
                Object objA3 = C.a(new O0.m(uVar.f584c), C.f484q, bVar5);
                N0.o oVar = N0.o.f2334c;
                return p053t1.m.Y(iVar, kVar, objA3, C.a(uVar.f585d, C.f480l, bVar5));
            case 12:
                S.b bVar6 = (S.b) obj;
                p006c0.M m2 = (p006c0.M) obj2;
                return p053t1.m.Y(C.a(new C0316s(m2.a), C.p, bVar6), C.a(new p003b0.c(m2.f4412b), C.f485r, bVar6), Float.valueOf(m2.f4413c));
            case 13:
                S.b bVar7 = (S.b) obj;
                D d2 = (D) obj2;
                C0316s c0316s = new C0316s(d2.a.a());
                B b2 = C.p;
                Object objA4 = C.a(c0316s, b2, bVar7);
                O0.m mVar = new O0.m(d2.f488b);
                B b3 = C.f484q;
                Object objA5 = C.a(mVar, b3, bVar7);
                H0.l lVar = H0.l.f1433i;
                Object objA6 = C.a(d2.f489c, C.f481m, bVar7);
                Object objA7 = C.a(new O0.m(d2.f494h), b3, bVar7);
                Object objA8 = C.a(d2.f495i, C.f482n, bVar7);
                Object objA9 = C.a(d2.f496j, C.f479k, bVar7);
                J0.b bVar8 = J0.b.f2046j;
                Object objA10 = C.a(d2.f497k, C.f486s, bVar7);
                Object objA11 = C.a(new C0316s(d2.f498l), b2, bVar7);
                Object objA12 = C.a(d2.f499m, C.f478j, bVar7);
                p006c0.M m3 = p006c0.M.f4411d;
                return p053t1.m.Y(objA4, objA5, objA6, d2.f490d, d2.f491e, -1, d2.f493g, objA7, objA8, objA9, objA10, objA11, objA12, C.a(d2.f500n, C.f483o, bVar7));
            case 14:
                return Integer.valueOf(((N0.j) obj2).a);
            case 15:
                N0.n nVar = (N0.n) obj2;
                return p053t1.m.Y(Float.valueOf(nVar.a), Float.valueOf(nVar.f2333b));
            case 16:
                S.b bVar9 = (S.b) obj;
                N0.o oVar2 = (N0.o) obj2;
                O0.m mVar2 = new O0.m(oVar2.a);
                B b4 = C.f484q;
                return p053t1.m.Y(C.a(mVar2, b4, bVar9), C.a(new O0.m(oVar2.f2335b), b4, bVar9));
            case 17:
                S.b bVar10 = (S.b) obj;
                I i3 = (I) obj2;
                D d3 = i3.a;
                A.z zVar6 = C.f476h;
                return p053t1.m.Y(C.a(d3, zVar6, bVar10), C.a(i3.f520b, zVar6, bVar10), C.a(i3.f521c, zVar6, bVar10), C.a(i3.f522d, zVar6, bVar10));
            case 18:
                long j4 = ((J) obj2).a;
                int i4 = J.f524c;
                Integer numValueOf = Integer.valueOf((int) (j4 >> 32));
                A.z zVar7 = C.a;
                return p053t1.m.Y(numValueOf, Integer.valueOf((int) (j4 & 4294967295L)));
            case 19:
                long j5 = ((O0.m) obj2).a;
                if (O0.m.a(j5, O0.m.f2392c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(O0.m.c(j5));
                A.z zVar8 = C.a;
                return p053t1.m.Y(fValueOf2, new O0.n(O0.m.b(j5)));
            case 20:
                String str2 = ((L) obj2).a;
                A.z zVar9 = C.a;
                return str2;
            default:
                String str3 = ((M) obj2).a;
                A.z zVar10 = C.a;
                return str3;
        }
    }
}
