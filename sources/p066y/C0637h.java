package p066y;

import C0.K;
import E1.c;
import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import V.o;
import p006c0.InterfaceC0317t;
import p050s1.m;

/* JADX INFO: renamed from: y.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0637h extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f7680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f7681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f7682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f7683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f7684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f7685n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7686o;
    public final /* synthetic */ int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0317t f7687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f7688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7689s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0637h(String str, o oVar, K k2, c cVar, int i2, boolean z2, int i3, int i4, InterfaceC0317t interfaceC0317t, int i5, int i6) {
        super(2);
        this.f7680i = str;
        this.f7681j = oVar;
        this.f7682k = k2;
        this.f7683l = cVar;
        this.f7684m = i2;
        this.f7685n = z2;
        this.f7686o = i3;
        this.p = i4;
        this.f7687q = interfaceC0317t;
        this.f7688r = i5;
        this.f7689s = i6;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f7688r | 1);
        int i2 = this.p;
        InterfaceC0317t interfaceC0317t = this.f7687q;
        O.a(this.f7680i, this.f7681j, this.f7682k, this.f7683l, this.f7684m, this.f7685n, this.f7686o, i2, interfaceC0317t, (r) obj, iW, this.f7689s);
        return m.a;
    }
}
