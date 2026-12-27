package G;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.X0;
import androidx.compose.material3.MinimumInteractiveModifier;
import p033m.C0416t;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V.o f1321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f1322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f1323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f1324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0416t f1325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p044q.j f1326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f1327o;
    public final /* synthetic */ E1.a p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f1328q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ E1.e f1329r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(V.o oVar, p006c0.N n2, long j2, float f2, C0416t c0416t, p044q.j jVar, boolean z2, E1.a aVar, float f3, R.a aVar2) {
        super(2);
        this.f1321i = oVar;
        this.f1322j = n2;
        this.f1323k = j2;
        this.f1324l = f2;
        this.f1325m = c0416t;
        this.f1326n = jVar;
        this.f1327o = z2;
        this.p = aVar;
        this.f1328q = f3;
        this.f1329r = aVar2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            X0 x2 = M.a;
            V.o oVarC = androidx.compose.foundation.a.c(y0.c(this.f1321i.g(MinimumInteractiveModifier.f4140b), this.f1322j, y0.d(this.f1323k, this.f1324l, rVar), this.f1325m, ((O0.b) rVar.l(AbstractC0596i0.f7264f)).t0(this.f1328q)), this.f1326n, q0.a(0.0f, rVar, 0, 7), this.f1327o, null, this.p, 24);
            p046r0.H hE = AbstractC0492o.e(V.b.f3021h, true);
            int i2 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarC);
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
            C0114d.T(C0537i.f6848e, rVar, hE);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                B.j.m(i2, rVar, i2, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            this.f1329r.i(rVar, 0);
            rVar.r(true);
        }
        return p050s1.m.a;
    }
}
