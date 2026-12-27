package p066y;

import C.Y;
import E1.c;
import F1.k;
import I0.A;
import I0.m;
import I0.t;
import I0.z;
import M1.InterfaceC0190y;
import p000a0.s;

/* JADX INFO: renamed from: y.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0649u extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f7814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f7815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f7816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A f7817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z f7818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f7819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f7820o;
    public final /* synthetic */ Y p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f7821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p057v.c f7822r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0649u(T t2, boolean z2, boolean z3, A a, z zVar, m mVar, t tVar, Y y2, InterfaceC0190y interfaceC0190y, p057v.c cVar) {
        super(1);
        this.f7814i = t2;
        this.f7815j = z2;
        this.f7816k = z3;
        this.f7817l = a;
        this.f7818m = zVar;
        this.f7819n = mVar;
        this.f7820o = tVar;
        this.p = y2;
        this.f7821q = interfaceC0190y;
        this.f7822r = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        r0 r0VarD;
        s sVar = (s) obj;
        T t2 = this.f7814i;
        if (t2.b() != sVar.a()) {
            t2.f7555f.setValue(Boolean.valueOf(sVar.a()));
            if (t2.b() && this.f7815j && !this.f7816k) {
                O.j(this.f7817l, t2, this.f7818m, this.f7819n, this.f7820o);
            } else {
                O.g(t2);
            }
            if (sVar.a() && (r0VarD = t2.d()) != null) {
                M1.A.p(this.f7821q, null, null, new C0648t(this.f7822r, this.f7818m, this.f7814i, r0VarD, this.f7820o, null), 3);
            }
            if (!sVar.a()) {
                this.p.g(null);
            }
        }
        return p050s1.m.a;
    }
}
