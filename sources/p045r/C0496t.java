package p045r;

import E1.e;
import E1.f;
import F1.k;
import J.C0114d;
import J.r;
import R.a;
import V.c;
import V.o;
import p050s1.m;

/* JADX INFO: renamed from: r.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0496t extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f6236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f6237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f6238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f6239l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6240m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0496t(o oVar, c cVar, boolean z2, a aVar, int i2) {
        super(2);
        this.f6236i = oVar;
        this.f6237j = cVar;
        this.f6238k = z2;
        this.f6239l = aVar;
        this.f6240m = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f6240m | 1);
        c cVar = this.f6237j;
        a aVar = (a) this.f6239l;
        AbstractC0480c.a(this.f6236i, cVar, this.f6238k, aVar, (r) obj, iW);
        return m.a;
    }
}
