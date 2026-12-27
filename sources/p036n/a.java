package p036n;

import C.C0034x;
import E1.c;
import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import V.o;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f5614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.a f5615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f5616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f5617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5618n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(o oVar, E1.a aVar, o oVar2, C0034x c0034x, int i2, int i3) {
        super(2);
        this.f5613i = i3;
        this.f5614j = oVar;
        this.f5615k = aVar;
        this.f5616l = oVar2;
        this.f5617m = c0034x;
        this.f5618n = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f5613i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f5618n | 1);
                E1.a aVar = this.f5615k;
                C0034x c0034x = (C0034x) this.f5617m;
                S1.a.c(this.f5614j, aVar, this.f5616l, c0034x, (r) obj, iW);
                break;
            default:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f5618n | 1);
                E1.a aVar2 = this.f5615k;
                C0034x c0034x2 = (C0034x) this.f5617m;
                S1.a.c(this.f5614j, aVar2, this.f5616l, c0034x2, (r) obj, iW2);
                break;
        }
        return m.a;
    }
}
