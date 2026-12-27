package p027k;

import E1.c;
import E1.e;
import E1.g;
import F1.k;
import J.C0114d;
import J.r;
import R.a;
import S1.b;
import V.o;
import p030l.k0;
import p050s1.m;

/* JADX INFO: renamed from: k.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0362h extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k0 f5056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f5057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f5058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V.c f5059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f5060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f5061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f5062o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0362h(k0 k0Var, o oVar, c cVar, V.c cVar2, c cVar3, a aVar, int i2) {
        super(2);
        this.f5056i = k0Var;
        this.f5057j = oVar;
        this.f5058k = cVar;
        this.f5059l = cVar2;
        this.f5060m = cVar3;
        this.f5061n = aVar;
        this.f5062o = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f5062o | 1);
        V.c cVar = this.f5059l;
        a aVar = (a) this.f5061n;
        b.g(this.f5056i, this.f5057j, this.f5058k, cVar, this.f5060m, aVar, (r) obj, iW);
        return m.a;
    }
}
