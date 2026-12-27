package G;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: G.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0067d extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.e f1071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.e f1072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.e f1073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f1074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f1075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f1076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f1077o;
    public final /* synthetic */ E1.e p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0067d(E1.e eVar, E1.e eVar2, E1.e eVar3, long j2, long j3, long j4, long j5, R.a aVar) {
        super(2);
        this.f1071i = eVar;
        this.f1072j = eVar2;
        this.f1073k = eVar3;
        this.f1074l = j2;
        this.f1075m = j3;
        this.f1076n = j4;
        this.f1077o = j5;
        this.p = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = 1;
        int i3 = 0;
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            V.o oVarF = androidx.compose.foundation.layout.c.f(V.l.f3043b, AbstractC0085m.f1180e);
            C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, V.b.f3031s, rVar, 0);
            int i4 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarF);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            boolean z2 = rVar.a instanceof InterfaceC0116e;
            if (!z2) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0536h c0536h = C0537i.f6848e;
            C0114d.T(c0536h, rVar, c0499wA);
            C0536h c0536h2 = C0537i.f6847d;
            C0114d.T(c0536h2, rVar, interfaceC0142r0N);
            C0536h c0536h3 = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h3);
            }
            C0536h c0536h4 = C0537i.f6846c;
            C0114d.T(c0536h4, rVar, oVarD);
            rVar.U(-1924971291);
            E1.e eVar = this.f1071i;
            if (eVar != null) {
                C0114d.a(A.a.a(new C0316s(this.f1074l)), R.f.b(934657765, new C0063b(eVar, i3), rVar), rVar, 56);
            }
            rVar.r(false);
            rVar.U(-1924961479);
            E1.e eVar2 = this.f1072j;
            if (eVar2 != null) {
                H.a.a(this.f1075m, N0.a(I.c.f1498c, rVar), R.f.b(434448772, new C0065c(eVar, eVar2, i3), rVar), rVar, 384);
            }
            rVar.r(false);
            rVar.U(-1924936431);
            E1.e eVar3 = this.f1073k;
            if (eVar3 != null) {
                H.a.a(this.f1076n, N0.a(I.c.f1500e, rVar), R.f.b(-796843771, new C0063b(eVar3, i2), rVar), rVar, 384);
            }
            rVar.r(false);
            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(V.b.f3033u);
            p046r0.H hE = AbstractC0492o.e(V.b.f3021h, false);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
            V.o oVarD2 = V.a.d(rVar, horizontalAlignElement);
            if (!z2) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(c0536h, rVar, hE);
            C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h3);
            }
            C0114d.T(c0536h4, rVar, oVarD2);
            int i6 = I.c.a;
            H.a.a(this.f1077o, N0.a(10, rVar), this.p, rVar, 0);
            rVar.r(true);
            rVar.r(true);
        }
        return p050s1.m.a;
    }
}
