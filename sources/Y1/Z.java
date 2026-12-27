package Y1;

import J.C0114d;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p050s1.c f3533n;

    public /* synthetic */ Z(Object obj, Object obj2, Object obj3, Object obj4, p050s1.c cVar, int i2, int i3) {
        this.f3527h = i3;
        this.f3529j = obj;
        this.f3530k = obj2;
        this.f3531l = obj3;
        this.f3532m = obj4;
        this.f3533n = cVar;
        this.f3528i = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3527h) {
            case 0:
                ((Integer) obj2).getClass();
                int iW = C0114d.W(this.f3528i | 1);
                E1.a aVar = (E1.a) this.f3532m;
                E1.a aVar2 = (E1.a) this.f3533n;
                S1.b.x((W1.r) this.f3529j, (V1.H) this.f3530k, (E1.c) this.f3531l, aVar, aVar2, (J.r) obj, iW);
                break;
            default:
                ((Integer) obj2).getClass();
                int iW2 = C0114d.W(this.f3528i | 1);
                V.o oVar = (V.o) this.f3532m;
                E1.e eVar = (E1.e) this.f3533n;
                A1.d((V1.I) this.f3529j, (SharedPreferences) this.f3530k, (Context) this.f3531l, oVar, eVar, (J.r) obj, iW2);
                break;
        }
        return p050s1.m.a;
    }
}
