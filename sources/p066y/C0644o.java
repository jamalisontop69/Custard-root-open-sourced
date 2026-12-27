package p066y;

import C.Y;
import E1.c;
import E1.e;
import F1.j;
import F1.k;
import I0.t;
import I0.z;
import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.r;
import O0.b;
import V.a;
import V.l;
import V.o;
import p050s1.m;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: y.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0644o extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Y f7728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T f7729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f7730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f7731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f7732m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f7733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f7734o;
    public final /* synthetic */ b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f7735q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0644o(Y y2, T t2, boolean z2, boolean z3, c cVar, z zVar, t tVar, b bVar, int i2) {
        super(2);
        this.f7728i = y2;
        this.f7729j = t2;
        this.f7730k = z2;
        this.f7731l = z3;
        this.f7732m = cVar;
        this.f7733n = zVar;
        this.f7734o = tVar;
        this.p = bVar;
        this.f7735q = i2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        boolean z2;
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            C0643n c0643n = new C0643n(this.f7729j, this.f7732m, this.f7733n, this.f7734o, this.p, this.f7735q);
            l lVar = l.f3043b;
            int i2 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            o oVarD = a.d(rVar, lVar);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, c0643n);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i2))) {
                B.j.m(i2, rVar, i2, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            rVar.r(true);
            T t2 = this.f7729j;
            H hA = t2.a();
            H h2 = H.f7523h;
            boolean z3 = this.f7730k;
            if (hA != h2 && t2.c() != null) {
                p046r0.r rVarC = t2.c();
                j.b(rVarC);
                z2 = rVarC.M() && z3;
            }
            Y y2 = this.f7728i;
            O.f(y2, z2, rVar, 0);
            if (t2.a() == H.f7525j && !this.f7731l && z3) {
                rVar.U(-2032274);
                O.e(y2, rVar, 0);
                rVar.r(false);
            } else {
                rVar.U(-1955394);
                rVar.r(false);
            }
        }
        return m.a;
    }
}
