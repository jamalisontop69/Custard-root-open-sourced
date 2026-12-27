package p045r;

import E1.c;
import F1.k;
import p046r0.G;
import p046r0.J;
import p046r0.O;
import p046r0.P;
import p050s1.m;

/* JADX INFO: renamed from: r.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0493p extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f6223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f6224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J f6225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f6228n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0493p(P p, G g2, J j2, int i2, int i3, r rVar) {
        super(1);
        this.f6223i = p;
        this.f6224j = g2;
        this.f6225k = j2;
        this.f6226l = i2;
        this.f6227m = i3;
        this.f6228n = rVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        O0.k layoutDirection = this.f6225k.getLayoutDirection();
        V.c cVar = this.f6228n.a;
        AbstractC0492o.b((O) obj, this.f6223i, this.f6224j, layoutDirection, this.f6226l, this.f6227m, cVar);
        return m.a;
    }
}
