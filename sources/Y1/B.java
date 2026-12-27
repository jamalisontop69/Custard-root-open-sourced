package Y1;

import J.C0114d;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3327l;

    public /* synthetic */ B(Object obj, Object obj2, E1.a aVar, int i2, int i3) {
        this.f3323h = i3;
        this.f3326k = obj;
        this.f3327l = obj2;
        this.f3324i = aVar;
        this.f3325j = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        Integer num = (Integer) obj2;
        switch (this.f3323h) {
            case 0:
                num.getClass();
                int iW = C0114d.W(this.f3325j | 1);
                F.a((List) this.f3326k, (V.o) this.f3327l, (E1.a) this.f3324i, rVar, iW);
                break;
            case 1:
                num.intValue();
                S1.b.l((V1.H) this.f3326k, (E1.c) this.f3327l, (E1.a) this.f3324i, rVar, C0114d.W(this.f3325j | 1));
                break;
            case 2:
                num.getClass();
                int iW2 = C0114d.W(this.f3325j | 1);
                S1.b.t((W1.r) this.f3326k, (E1.a) this.f3324i, (V.o) this.f3327l, rVar, iW2);
                break;
            default:
                num.getClass();
                int iW3 = C0114d.W(this.f3325j | 1);
                AbstractC0225a1.a((String) this.f3326k, (String) this.f3324i, (V.o) this.f3327l, rVar, iW3);
                break;
        }
        return p050s1.m.a;
    }

    public /* synthetic */ B(Object obj, Object obj2, V.o oVar, int i2, int i3) {
        this.f3323h = i3;
        this.f3326k = obj;
        this.f3324i = obj2;
        this.f3327l = oVar;
        this.f3325j = i2;
    }
}
