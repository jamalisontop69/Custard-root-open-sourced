package J;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements p062w1.h, Q0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ Z f1888i = new Z(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Z f1889j = new Z(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Z f1890k = new Z(2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Z f1891l = new Z(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Z f1892m = new Z(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1893h;

    public /* synthetic */ Z(int i2) {
        this.f1893h = i2;
    }

    public static final void b(Z z2) {
        P1.K k2;
        Object obj;
        P.b bVar;
        P1.K k3 = D0.f1754v;
        do {
            k2 = D0.f1754v;
            obj = (M.c) k2.getValue();
            bVar = (P.b) obj;
            O.c cVarA = bVar.f2437j;
            P.a aVar = (P.a) cVarA.get(z2);
            if (aVar != null) {
                int iHashCode = z2 != null ? z2.hashCode() : 0;
                O.n nVar = cVarA.f2351h;
                O.n nVarV = nVar.v(iHashCode, 0, z2);
                if (nVar != nVarV) {
                    cVarA = nVarV == null ? O.c.f2350j : new O.c(nVarV, cVarA.f2352i - 1);
                }
                Q.b bVar2 = Q.b.a;
                Object obj2 = aVar.a;
                boolean z3 = obj2 != bVar2;
                Object obj3 = aVar.f2433b;
                if (z3) {
                    Object obj4 = cVarA.get(obj2);
                    F1.j.b(obj4);
                    cVarA = cVarA.a(obj2, new P.a(((P.a) obj4).a, obj3));
                }
                if (obj3 != bVar2) {
                    Object obj5 = cVarA.get(obj3);
                    F1.j.b(obj5);
                    cVarA = cVarA.a(obj3, new P.a(obj2, ((P.a) obj5).f2433b));
                }
                Object obj6 = obj2 != bVar2 ? bVar.f2435h : obj3;
                if (obj3 != bVar2) {
                    obj2 = bVar.f2436i;
                }
                bVar = new P.b(obj6, obj2, cVarA);
            }
            if (obj == bVar) {
                return;
            }
            R1.t tVar = Q1.c.f2542b;
            if (obj == null) {
                obj = tVar;
            }
        } while (!k2.j(obj, bVar));
    }

    @Override // J.Q0
    public boolean a(Object obj, Object obj2) {
        switch (this.f1893h) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return F1.j.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f1893h) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
