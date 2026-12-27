package Y1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f3349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3350j;

    public /* synthetic */ D0(List list, int i2, int i3) {
        this.f3348h = i3;
        this.f3349i = list;
        this.f3350j = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        p051t.s sVar = (p051t.s) obj;
        switch (this.f3348h) {
            case 0:
                p050s1.k kVar = (p050s1.k) obj2;
                F1.j.e(sVar, "$this$items");
                F1.j.e(kVar, "it");
                List list = this.f3349i;
                return new p051t.b(S1.a.f((list.size() % this.f3350j == 0 || !kVar.equals(p053t1.l.p0(list))) ? 1 : p051t.s.f6598b));
            case 1:
                C0266v0 c0266v0 = (C0266v0) obj2;
                F1.j.e(sVar, "$this$items");
                F1.j.e(c0266v0, "it");
                List list2 = this.f3349i;
                return new p051t.b(S1.a.f((list2.size() % this.f3350j == 0 || !c0266v0.equals(p053t1.l.p0(list2))) ? 1 : p051t.s.f6598b));
            case 2:
                C0272y0 c0272y0 = (C0272y0) obj2;
                F1.j.e(sVar, "$this$items");
                F1.j.e(c0272y0, "it");
                List list3 = this.f3349i;
                return new p051t.b(S1.a.f((list3.size() % this.f3350j == 0 || !c0272y0.equals(p053t1.l.p0(list3))) ? 1 : p051t.s.f6598b));
            case 3:
                V1.J j2 = (V1.J) obj2;
                F1.j.e(sVar, "$this$items");
                F1.j.e(j2, "it");
                List list4 = this.f3349i;
                return new p051t.b(S1.a.f((list4.size() % this.f3350j == 0 || !j2.equals(p053t1.l.p0(list4))) ? 1 : p051t.s.f6598b));
            case 4:
                V1.L l2 = (V1.L) obj2;
                F1.j.e(sVar, "$this$items");
                F1.j.e(l2, "it");
                List list5 = this.f3349i;
                return new p051t.b(S1.a.f((list5.size() % this.f3350j == 0 || !l2.equals(p053t1.l.p0(list5))) ? 1 : p051t.s.f6598b));
            default:
                V1.I i2 = (V1.I) obj2;
                F1.j.e(sVar, "$this$items");
                F1.j.e(i2, "it");
                List list6 = this.f3349i;
                return new p051t.b(S1.a.f((list6.size() % this.f3350j == 0 || !i2.equals(p053t1.l.p0(list6))) ? 1 : p051t.s.f6598b));
        }
    }
}
