package H;

import C.InterfaceC0025n;
import C0.K;
import J.C0114d;
import p066y.AbstractC0633d;

/* JADX INFO: loaded from: classes.dex */
public final class d extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f1363m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(long j2, K k2, E1.e eVar, int i2, int i3) {
        super(2);
        this.f1359i = i3;
        this.f1360j = j2;
        this.f1361k = k2;
        this.f1362l = eVar;
        this.f1363m = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1359i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f1363m | 1);
                K k2 = (K) this.f1361k;
                E1.e eVar = (E1.e) this.f1362l;
                a.a(this.f1360j, k2, eVar, (J.r) obj, iW);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f1363m | 1);
                K k3 = (K) this.f1361k;
                E1.e eVar2 = (E1.e) this.f1362l;
                q.b(this.f1360j, k3, eVar2, (J.r) obj, iW2);
                break;
            default:
                ((Number) obj2).intValue();
                int iW3 = C0114d.W(this.f1363m | 1);
                long j2 = this.f1360j;
                AbstractC0633d.a((InterfaceC0025n) this.f1361k, (V.o) this.f1362l, j2, (J.r) obj, iW3);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InterfaceC0025n interfaceC0025n, V.o oVar, long j2, int i2) {
        super(2);
        this.f1359i = 2;
        this.f1361k = interfaceC0025n;
        this.f1362l = oVar;
        this.f1360j = j2;
        this.f1363m = i2;
    }
}
