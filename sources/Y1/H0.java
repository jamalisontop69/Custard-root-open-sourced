package Y1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.e f3393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f3394k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H0(E1.e eVar, List list, int i2) {
        super(2);
        this.f3392i = i2;
        this.f3393j = eVar;
        this.f3394k = list;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3392i) {
            case 0:
                Object obj3 = this.f3394k.get(((Number) obj2).intValue());
                return new p051t.b(((p051t.b) this.f3393j.i((p051t.s) obj, obj3)).a);
            case 1:
                Object obj4 = this.f3394k.get(((Number) obj2).intValue());
                return new p051t.b(((p051t.b) this.f3393j.i((p051t.s) obj, obj4)).a);
            case 2:
                Object obj5 = this.f3394k.get(((Number) obj2).intValue());
                return new p051t.b(((p051t.b) this.f3393j.i((p051t.s) obj, obj5)).a);
            case 3:
                Object obj6 = this.f3394k.get(((Number) obj2).intValue());
                return new p051t.b(((p051t.b) this.f3393j.i((p051t.s) obj, obj6)).a);
            case 4:
                Object obj7 = this.f3394k.get(((Number) obj2).intValue());
                return new p051t.b(((p051t.b) this.f3393j.i((p051t.s) obj, obj7)).a);
            default:
                Object obj8 = this.f3394k.get(((Number) obj2).intValue());
                return new p051t.b(((p051t.b) this.f3393j.i((p051t.s) obj, obj8)).a);
        }
    }
}
