package Y1;

import J.C0114d;

/* JADX INFO: renamed from: Y1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0240i implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3662j;

    public /* synthetic */ C0240i(int i2, int i3, Object obj) {
        this.f3660h = i3;
        this.f3662j = obj;
        this.f3661i = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        Integer num = (Integer) obj2;
        switch (this.f3660h) {
            case 0:
                num.intValue();
                S1.b.a((V1.H) this.f3662j, rVar, C0114d.W(this.f3661i | 1));
                break;
            case 1:
                num.intValue();
                S1.a.j((E1.a) this.f3662j, rVar, C0114d.W(this.f3661i | 1));
                break;
            case 2:
                num.intValue();
                S1.b.u((String) this.f3662j, rVar, C0114d.W(this.f3661i | 1));
                break;
            default:
                num.getClass();
                e1.b((R.a) ((E1.e) this.f3662j), rVar, C0114d.W(this.f3661i | 1));
                break;
        }
        return p050s1.m.a;
    }
}
