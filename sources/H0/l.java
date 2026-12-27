package H0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f1433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f1434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l f1435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l f1436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l f1437m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1438h;

    static {
        l lVar = new l(100);
        l lVar2 = new l(200);
        l lVar3 = new l(300);
        l lVar4 = new l(400);
        l lVar5 = new l(500);
        l lVar6 = new l(600);
        f1433i = lVar6;
        l lVar7 = new l(700);
        l lVar8 = new l(800);
        l lVar9 = new l(900);
        f1434j = lVar4;
        f1435k = lVar5;
        f1436l = lVar6;
        f1437m = lVar7;
        p053t1.m.a0(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9);
    }

    public l(int i2) {
        this.f1438h = i2;
        if (1 > i2 || i2 >= 1001) {
            throw new IllegalArgumentException(B.j.f("Font weight can be in range [1, 1000]. Current value: ", i2).toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return F1.j.f(this.f1438h, ((l) obj).f1438h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f1438h == ((l) obj).f1438h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1438h;
    }

    public final String toString() {
        return B.j.i(new StringBuilder("FontWeight(weight="), this.f1438h, ')');
    }
}
