package p048s;

import E1.c;
import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import S1.a;
import V.o;
import p039o.C0453m;
import p045r.InterfaceC0485h;
import p045r.J;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f6351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ x f6352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J f6353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f6354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0485h f6355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V.e f6356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0453m f6357o;
    public final /* synthetic */ boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f6358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f6359r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o oVar, x xVar, J j2, boolean z2, InterfaceC0485h interfaceC0485h, V.e eVar, C0453m c0453m, boolean z3, c cVar, int i2) {
        super(2);
        this.f6351i = oVar;
        this.f6352j = xVar;
        this.f6353k = j2;
        this.f6354l = z2;
        this.f6355m = interfaceC0485h;
        this.f6356n = eVar;
        this.f6357o = c0453m;
        this.p = z3;
        this.f6358q = cVar;
        this.f6359r = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f6359r | 1);
        V.e eVar = this.f6356n;
        C0453m c0453m = this.f6357o;
        a.h(this.f6351i, this.f6352j, this.f6353k, this.f6354l, this.f6355m, eVar, c0453m, this.p, this.f6358q, (r) obj, iW);
        return m.a;
    }
}
