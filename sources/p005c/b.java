package p005c;

import C.Y;
import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import S1.a;
import p050s1.m;
import p066y.O;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4379i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4382l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Y y2, boolean z2, int i2) {
        super(2);
        this.f4382l = y2;
        this.f4380j = z2;
        this.f4381k = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = this.f4379i;
        r rVar = (r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                a.a(this.f4380j, (E1.a) this.f4382l, rVar, this.f4381k | 1);
                break;
            default:
                O.f((Y) this.f4382l, this.f4380j, rVar, C0114d.W(this.f4381k | 1));
                break;
        }
        return m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z2, E1.a aVar, int i2) {
        super(2);
        this.f4380j = z2;
        this.f4382l = aVar;
        this.f4381k = i2;
    }
}
