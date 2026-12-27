package G;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import p033m.C0416t;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V.o f1302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f1303j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f1304k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f1305l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0416t f1306m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f1307n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.e f1308o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(V.o oVar, p006c0.N n2, long j2, float f2, C0416t c0416t, float f3, R.a aVar) {
        super(2);
        this.f1302i = oVar;
        this.f1303j = n2;
        this.f1304k = j2;
        this.f1305l = f2;
        this.f1306m = c0416t;
        this.f1307n = f3;
        this.f1308o = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        int iIntValue = ((Number) obj2).intValue() & 3;
        p050s1.m mVar = p050s1.m.a;
        if (iIntValue == 2 && rVar.A()) {
            rVar.P();
        } else {
            long jD = y0.d(this.f1304k, this.f1305l, rVar);
            float fT0 = ((O0.b) rVar.l(AbstractC0596i0.f7264f)).t0(this.f1307n);
            V.o oVarA = p037n0.z.a(A0.j.a(y0.c(this.f1302i, this.f1303j, jD, this.f1306m, fT0), false, C0093t.f1243m), mVar, new v0(2, null));
            p046r0.H hE = AbstractC0492o.e(V.b.f3021h, true);
            int i2 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarA);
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
            this.f1308o.i(rVar, 0);
            rVar.r(true);
        }
        return mVar;
    }
}
