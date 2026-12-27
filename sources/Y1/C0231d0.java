package Y1;

import G.AbstractC0090p;
import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import M1.InterfaceC0190y;
import android.content.Context;
import p006c0.C0316s;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p045r.C0500x;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0231d0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3585l;

    public C0231d0(V1.H h2, E1.c cVar, Z1.c cVar2, Context context) {
        this.f3581h = 1;
        this.f3582i = h2;
        this.f3583j = cVar;
        this.f3585l = cVar2;
        this.f3584k = context;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0495  */
    /* JADX WARN: Code duplicated, block: B:116:0x049e  */
    /* JADX WARN: Code duplicated, block: B:117:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:125:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:127:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:128:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:133:0x0502  */
    /* JADX WARN: Code duplicated, block: B:138:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x05df  */
    /* JADX WARN: Code duplicated, block: B:144:0x0617  */
    /* JADX WARN: Code duplicated, block: B:146:0x061c  */
    /* JADX WARN: Code duplicated, block: B:54:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:56:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0320  */
    /* JADX WARN: Code duplicated, block: B:76:0x033c  */
    /* JADX WARN: Code duplicated, block: B:89:0x03f3  */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.Z z2;
        C0536h c0536h;
        p045r.O oA;
        int i2;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD;
        C0499w c0499wA;
        int i3;
        InterfaceC0142r0 interfaceC0142r0N2;
        V.o oVarD2;
        J.X0 x2;
        final V1.H h2;
        final E1.c cVar;
        final Context context;
        final W1.r rVar;
        boolean zG;
        Object objK;
        p050s1.m mVar;
        C0536h c0536h2;
        J.X0 x3;
        p045r.O oA2;
        int i4;
        InterfaceC0142r0 interfaceC0142r0N3;
        V.o oVarD3;
        Z1.c cVar2;
        Context context2;
        boolean zG2;
        Object objK2;
        boolean z3;
        Z1.c cVar3;
        boolean z4;
        J.X0 x4;
        C0135n0 c0135n0;
        p050s1.m mVar2 = p050s1.m.a;
        J.Z z5 = C0132m.a;
        Object obj3 = this.f3582i;
        Object obj4 = this.f3585l;
        Object obj5 = this.f3584k;
        Object obj6 = this.f3583j;
        V.l lVar = V.l.f3043b;
        switch (this.f3581h) {
            case 0:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    C0484g c0484gG = AbstractC0488k.g(6);
                    V.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.d.f4069c, 16);
                    V.e eVar = V.b.f3031s;
                    C0499w c0499wA2 = AbstractC0497u.a(c0484gG, eVar, rVar2, 6);
                    int i5 = rVar2.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N4 = rVar2.n();
                    V.o oVarD4 = V.a.d(rVar2, oVarG);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    boolean z6 = rVar2.a instanceof InterfaceC0116e;
                    if (!z6) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n);
                    } else {
                        rVar2.h0();
                    }
                    C0536h c0536h3 = C0537i.f6848e;
                    C0114d.T(c0536h3, rVar2, c0499wA2);
                    C0536h c0536h4 = C0537i.f6847d;
                    C0114d.T(c0536h4, rVar2, interfaceC0142r0N4);
                    C0536h c0536h5 = C0537i.f6849f;
                    if (rVar2.f1963O) {
                        z2 = z5;
                    } else {
                        z2 = z5;
                        if (!F1.j.a(rVar2.K(), Integer.valueOf(i5))) {
                        }
                        c0536h = C0537i.f6846c;
                        C0114d.T(c0536h, rVar2, oVarD4);
                        oA = p045r.N.a(AbstractC0488k.a, V.b.f3030r, rVar2, 48);
                        i2 = rVar2.f1964P;
                        interfaceC0142r0N = rVar2.n();
                        oVarD = V.a.d(rVar2, lVar);
                        if (z6) {
                            C0114d.H();
                            throw null;
                        }
                        rVar2.Y();
                        if (rVar2.f1963O) {
                            rVar2.m(c0542n);
                        } else {
                            rVar2.h0();
                        }
                        C0114d.T(c0536h3, rVar2, oA);
                        C0114d.T(c0536h4, rVar2, interfaceC0142r0N);
                        if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i2))) {
                            B.j.m(i2, rVar2, i2, c0536h5);
                        }
                        C0114d.T(c0536h, rVar2, oVarD);
                        V.o oVarA = p045r.P.a(1.0f);
                        c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, eVar, rVar2, 0);
                        i3 = rVar2.f1964P;
                        interfaceC0142r0N2 = rVar2.n();
                        oVarD2 = V.a.d(rVar2, oVarA);
                        if (z6) {
                            C0114d.H();
                            throw null;
                        }
                        rVar2.Y();
                        if (rVar2.f1963O) {
                            rVar2.m(c0542n);
                        } else {
                            rVar2.h0();
                        }
                        C0114d.T(c0536h3, rVar2, c0499wA);
                        C0114d.T(c0536h4, rVar2, interfaceC0142r0N2);
                        if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i3))) {
                            B.j.m(i3, rVar2, i3, c0536h5);
                        }
                        C0114d.T(c0536h, rVar2, oVarD2);
                        J.X0 x5 = G.N0.a;
                        G.G0.b("root on boot", null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x5)).f937i, rVar2, 196614, 0, 65502);
                        C0.K k2 = ((G.M0) rVar2.l(x5)).f940l;
                        x2 = AbstractC0098y.a;
                        G.G0.b("Runs once per boot, and again on the next one", null, ((C0096w) rVar2.l(x2)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar2, 6, 0, 65530);
                        rVar2.r(true);
                        h2 = (V1.H) obj3;
                        boolean z7 = h2.a;
                        rVar2.U(1961786821);
                        cVar = (E1.c) obj6;
                        context = (Context) obj5;
                        rVar = (W1.r) obj4;
                        zG = rVar2.g(cVar) | rVar2.g(h2) | rVar2.i(context) | rVar2.i(rVar);
                        objK = rVar2.K();
                        if (zG || objK == z2) {
                            final int i6 = 0;
                            objK = new E1.c() { // from class: Y1.c0
                                @Override // E1.c
                                public final Object k(Object obj7) {
                                    Boolean bool = (Boolean) obj7;
                                    switch (i6) {
                                        case 0:
                                            boolean zBooleanValue = bool.booleanValue();
                                            ((E1.c) cVar).k(V1.H.a((V1.H) h2, zBooleanValue, false, false, false, 0, null, false, 254));
                                            if (zBooleanValue) {
                                                new Thread(new W1.k((Context) context, (W1.r) rVar)).start();
                                            }
                                            break;
                                        default:
                                            boolean zBooleanValue2 = bool.booleanValue();
                                            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) h2;
                                            if (!((Boolean) interfaceC0119f0.getValue()).booleanValue()) {
                                                interfaceC0119f0.setValue(Boolean.TRUE);
                                                InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) context;
                                                interfaceC0119f1.setValue(null);
                                                M1.A.p((InterfaceC0190y) cVar, null, null, new C0241i0(zBooleanValue2, interfaceC0119f1, (InterfaceC0119f0) rVar, interfaceC0119f0, null), 3);
                                            }
                                            break;
                                    }
                                    return p050s1.m.a;
                                }
                            };
                            rVar2.e0(objK);
                        }
                        rVar2.r(false);
                        F.c(z7, (E1.c) objK, null, false, rVar2, 0, 12);
                        rVar2.r(true);
                        rVar2.U(-121709798);
                        if (h2.a) {
                            G.y0.a(null, p063x.e.a(12), ((C0096w) rVar2.l(x2)).f1270H, 0.0f, null, R.f.b(-1437619916, new C0227b0(h2, 1), rVar2), rVar2, 12582912, 121);
                        }
                        rVar2.r(false);
                        AbstractC0480c.b(rVar2, C0500x.a(lVar));
                        rVar2.r(true);
                    }
                    B.j.m(i5, rVar2, i5, c0536h5);
                    c0536h = C0537i.f6846c;
                    C0114d.T(c0536h, rVar2, oVarD4);
                    oA = p045r.N.a(AbstractC0488k.a, V.b.f3030r, rVar2, 48);
                    i2 = rVar2.f1964P;
                    interfaceC0142r0N = rVar2.n();
                    oVarD = V.a.d(rVar2, lVar);
                    if (z6) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(c0536h3, rVar2, oA);
                    C0114d.T(c0536h4, rVar2, interfaceC0142r0N);
                    if (rVar2.f1963O) {
                        B.j.m(i2, rVar2, i2, c0536h5);
                    } else {
                        B.j.m(i2, rVar2, i2, c0536h5);
                    }
                    C0114d.T(c0536h, rVar2, oVarD);
                    V.o oVarA2 = p045r.P.a(1.0f);
                    c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, eVar, rVar2, 0);
                    i3 = rVar2.f1964P;
                    interfaceC0142r0N2 = rVar2.n();
                    oVarD2 = V.a.d(rVar2, oVarA2);
                    if (z6) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(c0536h3, rVar2, c0499wA);
                    C0114d.T(c0536h4, rVar2, interfaceC0142r0N2);
                    if (rVar2.f1963O) {
                        B.j.m(i3, rVar2, i3, c0536h5);
                    } else {
                        B.j.m(i3, rVar2, i3, c0536h5);
                    }
                    C0114d.T(c0536h, rVar2, oVarD2);
                    J.X0 x6 = G.N0.a;
                    G.G0.b("root on boot", null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x6)).f937i, rVar2, 196614, 0, 65502);
                    C0.K k3 = ((G.M0) rVar2.l(x6)).f940l;
                    x2 = AbstractC0098y.a;
                    G.G0.b("Runs once per boot, and again on the next one", null, ((C0096w) rVar2.l(x2)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k3, rVar2, 6, 0, 65530);
                    rVar2.r(true);
                    h2 = (V1.H) obj3;
                    boolean z8 = h2.a;
                    rVar2.U(1961786821);
                    cVar = (E1.c) obj6;
                    context = (Context) obj5;
                    rVar = (W1.r) obj4;
                    zG = rVar2.g(cVar) | rVar2.g(h2) | rVar2.i(context) | rVar2.i(rVar);
                    objK = rVar2.K();
                    if (zG) {
                        final int i7 = 0;
                        objK = new E1.c() { // from class: Y1.c0
                            @Override // E1.c
                            public final Object k(Object obj7) {
                                Boolean bool = (Boolean) obj7;
                                switch (i7) {
                                    case 0:
                                        boolean zBooleanValue = bool.booleanValue();
                                        ((E1.c) cVar).k(V1.H.a((V1.H) h2, zBooleanValue, false, false, false, 0, null, false, 254));
                                        if (zBooleanValue) {
                                            new Thread(new W1.k((Context) context, (W1.r) rVar)).start();
                                        }
                                        break;
                                    default:
                                        boolean zBooleanValue2 = bool.booleanValue();
                                        InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) h2;
                                        if (!((Boolean) interfaceC0119f0.getValue()).booleanValue()) {
                                            interfaceC0119f0.setValue(Boolean.TRUE);
                                            InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) context;
                                            interfaceC0119f1.setValue(null);
                                            M1.A.p((InterfaceC0190y) cVar, null, null, new C0241i0(zBooleanValue2, interfaceC0119f1, (InterfaceC0119f0) rVar, interfaceC0119f0, null), 3);
                                        }
                                        break;
                                }
                                return p050s1.m.a;
                            }
                        };
                        rVar2.e0(objK);
                    } else {
                        final int i8 = 0;
                        objK = new E1.c() { // from class: Y1.c0
                            @Override // E1.c
                            public final Object k(Object obj7) {
                                Boolean bool = (Boolean) obj7;
                                switch (i8) {
                                    case 0:
                                        boolean zBooleanValue = bool.booleanValue();
                                        ((E1.c) cVar).k(V1.H.a((V1.H) h2, zBooleanValue, false, false, false, 0, null, false, 254));
                                        if (zBooleanValue) {
                                            new Thread(new W1.k((Context) context, (W1.r) rVar)).start();
                                        }
                                        break;
                                    default:
                                        boolean zBooleanValue2 = bool.booleanValue();
                                        InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) h2;
                                        if (!((Boolean) interfaceC0119f0.getValue()).booleanValue()) {
                                            interfaceC0119f0.setValue(Boolean.TRUE);
                                            InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) context;
                                            interfaceC0119f1.setValue(null);
                                            M1.A.p((InterfaceC0190y) cVar, null, null, new C0241i0(zBooleanValue2, interfaceC0119f1, (InterfaceC0119f0) rVar, interfaceC0119f0, null), 3);
                                        }
                                        break;
                                }
                                return p050s1.m.a;
                            }
                        };
                        rVar2.e0(objK);
                    }
                    rVar2.r(false);
                    F.c(z8, (E1.c) objK, null, false, rVar2, 0, 12);
                    rVar2.r(true);
                    rVar2.U(-121709798);
                    if (h2.a) {
                        G.y0.a(null, p063x.e.a(12), ((C0096w) rVar2.l(x2)).f1270H, 0.0f, null, R.f.b(-1437619916, new C0227b0(h2, 1), rVar2), rVar2, 12582912, 121);
                    }
                    rVar2.r(false);
                    AbstractC0480c.b(rVar2, C0500x.a(lVar));
                    rVar2.r(true);
                }
                return mVar2;
            case 1:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                    return mVar2;
                }
                V.o oVarA0 = S1.b.a0(lVar, S1.b.S(rVar3));
                C0499w c0499wA3 = AbstractC0497u.a(AbstractC0488k.g(14), V.b.f3031s, rVar3, 6);
                int i9 = rVar3.f1964P;
                InterfaceC0142r0 interfaceC0142r0N5 = rVar3.n();
                V.o oVarD5 = V.a.d(rVar3, oVarA0);
                InterfaceC0538j.f6850e.getClass();
                C0542n c0542n2 = C0537i.f6845b;
                boolean z9 = rVar3.a instanceof InterfaceC0116e;
                if (!z9) {
                    C0114d.H();
                    throw null;
                }
                rVar3.Y();
                if (rVar3.f1963O) {
                    rVar3.m(c0542n2);
                } else {
                    rVar3.h0();
                }
                C0536h c0536h6 = C0537i.f6848e;
                C0114d.T(c0536h6, rVar3, c0499wA3);
                C0536h c0536h7 = C0537i.f6847d;
                C0114d.T(c0536h7, rVar3, interfaceC0142r0N5);
                C0536h c0536h8 = C0537i.f6849f;
                if (!rVar3.f1963O) {
                    mVar = mVar2;
                    if (!F1.j.a(rVar3.K(), Integer.valueOf(i9))) {
                    }
                    c0536h2 = C0537i.f6846c;
                    C0114d.T(c0536h2, rVar3, oVarD5);
                    x3 = G.N0.a;
                    G.G0.b("Color theme", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(x3)).f937i, rVar3, 6, 0, 65534);
                    M0.d((V1.H) obj3, (E1.c) obj6, rVar3, 0);
                    G.G0.b("Updates", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(x3)).f937i, rVar3, 6, 0, 65534);
                    oA2 = p045r.N.a(AbstractC0488k.g(10), V.b.f3030r, rVar3, 54);
                    i4 = rVar3.f1964P;
                    interfaceC0142r0N3 = rVar3.n();
                    oVarD3 = V.a.d(rVar3, lVar);
                    if (z9) {
                        C0114d.H();
                        throw null;
                    }
                    rVar3.Y();
                    if (rVar3.f1963O) {
                        rVar3.m(c0542n2);
                    } else {
                        rVar3.h0();
                    }
                    C0114d.T(c0536h6, rVar3, oA2);
                    C0114d.T(c0536h7, rVar3, interfaceC0142r0N3);
                    if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar3, i4, c0536h8);
                    }
                    C0114d.T(c0536h2, rVar3, oVarD3);
                    rVar3.U(-441518698);
                    cVar2 = (Z1.c) obj4;
                    context2 = (Context) obj5;
                    zG2 = rVar3.g(cVar2) | rVar3.i(context2);
                    objK2 = rVar3.K();
                    if (!zG2 || objK2 == z5) {
                        z3 = false;
                        objK2 = new C0233e0(cVar2, context2, 0);
                        rVar3.e0(objK2);
                    } else {
                        z3 = false;
                    }
                    E1.a aVar = (E1.a) objK2;
                    rVar3.r(z3);
                    cVar3 = Z1.c.f3927l;
                    if (cVar2 != cVar3 || cVar2 == Z1.c.f3928m || cVar2 == Z1.c.f3924i) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    p045r.J j2 = AbstractC0090p.a;
                    long jD = e1.d();
                    x4 = AbstractC0098y.a;
                    G.p0.b(aVar, null, z4, null, AbstractC0090p.a(jD, ((C0096w) rVar3.l(x4)).f1278b, 0L, 0L, rVar3, 12), null, null, null, null, R.f.b(-537844205, new C0235f0(cVar2, 0), rVar3), rVar3, 805306368, 490);
                    rVar3.r(true);
                    rVar3.U(-1938194873);
                    C0135n0 c0135n1 = Z1.d.a;
                    c0135n0 = Z1.d.f3932c;
                    if ((!L1.i.g0((String) c0135n0.getValue())) && (cVar2 == Z1.c.f3926k || cVar2 == Z1.c.f3929n || cVar2 == cVar3)) {
                        G.G0.b((String) c0135n0.getValue(), null, ((C0096w) rVar3.l(x4)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(x3)).f943o, rVar3, 0, 0, 65530);
                    }
                    rVar3.r(false);
                    rVar3.r(true);
                    return mVar;
                }
                mVar = mVar2;
                B.j.m(i9, rVar3, i9, c0536h8);
                c0536h2 = C0537i.f6846c;
                C0114d.T(c0536h2, rVar3, oVarD5);
                x3 = G.N0.a;
                G.G0.b("Color theme", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(x3)).f937i, rVar3, 6, 0, 65534);
                M0.d((V1.H) obj3, (E1.c) obj6, rVar3, 0);
                G.G0.b("Updates", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(x3)).f937i, rVar3, 6, 0, 65534);
                oA2 = p045r.N.a(AbstractC0488k.g(10), V.b.f3030r, rVar3, 54);
                i4 = rVar3.f1964P;
                interfaceC0142r0N3 = rVar3.n();
                oVarD3 = V.a.d(rVar3, lVar);
                if (z9) {
                    C0114d.H();
                    throw null;
                }
                rVar3.Y();
                if (rVar3.f1963O) {
                    rVar3.m(c0542n2);
                } else {
                    rVar3.h0();
                }
                C0114d.T(c0536h6, rVar3, oA2);
                C0114d.T(c0536h7, rVar3, interfaceC0142r0N3);
                if (rVar3.f1963O) {
                    B.j.m(i4, rVar3, i4, c0536h8);
                } else {
                    B.j.m(i4, rVar3, i4, c0536h8);
                }
                C0114d.T(c0536h2, rVar3, oVarD3);
                rVar3.U(-441518698);
                cVar2 = (Z1.c) obj4;
                context2 = (Context) obj5;
                zG2 = rVar3.g(cVar2) | rVar3.i(context2);
                objK2 = rVar3.K();
                if (zG2) {
                    z3 = false;
                    objK2 = new C0233e0(cVar2, context2, 0);
                    rVar3.e0(objK2);
                } else {
                    z3 = false;
                    objK2 = new C0233e0(cVar2, context2, 0);
                    rVar3.e0(objK2);
                }
                E1.a aVar2 = (E1.a) objK2;
                rVar3.r(z3);
                cVar3 = Z1.c.f3927l;
                if (cVar2 != cVar3) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                p045r.J j3 = AbstractC0090p.a;
                long jD2 = e1.d();
                x4 = AbstractC0098y.a;
                G.p0.b(aVar2, null, z4, null, AbstractC0090p.a(jD2, ((C0096w) rVar3.l(x4)).f1278b, 0L, 0L, rVar3, 12), null, null, null, null, R.f.b(-537844205, new C0235f0(cVar2, 0), rVar3), rVar3, 805306368, 490);
                rVar3.r(true);
                rVar3.U(-1938194873);
                C0135n0 c0135n2 = Z1.d.a;
                c0135n0 = Z1.d.f3932c;
                if (!L1.i.g0((String) c0135n0.getValue())) {
                    G.G0.b((String) c0135n0.getValue(), null, ((C0096w) rVar3.l(x4)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar3.l(x3)).f943o, rVar3, 0, 0, 65530);
                }
                rVar3.r(false);
                rVar3.r(true);
                return mVar;
            default:
                J.r rVar4 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar4.A()) {
                    rVar4.P();
                } else {
                    C0484g c0484gG2 = AbstractC0488k.g(6);
                    V.o oVarG2 = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.d.f4069c, 16);
                    C0499w c0499wA4 = AbstractC0497u.a(c0484gG2, V.b.f3031s, rVar4, 6);
                    int i10 = rVar4.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N6 = rVar4.n();
                    V.o oVarD6 = V.a.d(rVar4, oVarG2);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n3 = C0537i.f6845b;
                    if (!(rVar4.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar4.Y();
                    if (rVar4.f1963O) {
                        rVar4.m(c0542n3);
                    } else {
                        rVar4.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar4, c0499wA4);
                    C0114d.T(C0537i.f6847d, rVar4, interfaceC0142r0N6);
                    C0536h c0536h9 = C0537i.f6849f;
                    if (rVar4.f1963O || !F1.j.a(rVar4.K(), Integer.valueOf(i10))) {
                        B.j.m(i10, rVar4, i10, c0536h9);
                    }
                    C0114d.T(C0537i.f6846c, rVar4, oVarD6);
                    J.X0 x7 = G.N0.a;
                    G.G0.b("launch frida", null, 0L, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar4.l(x7)).f937i, rVar4, 196614, 0, 65502);
                    G.G0.b("starts the injection helper as root on a nonstandard local port", null, ((C0096w) rVar4.l(AbstractC0098y.a)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar4.l(x7)).f940l, rVar4, 6, 0, 65530);
                    final InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) obj6;
                    String str = (String) interfaceC0119f0.getValue();
                    rVar4.U(-497644476);
                    if (str != null) {
                        G.G0.b(str, null, ((C0316s) e1.f3606n.getValue()).a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar4.l(x7)).f940l, rVar4, 0, 0, 65530);
                    }
                    rVar4.r(false);
                    AbstractC0480c.b(rVar4, C0500x.a(lVar));
                    final InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) obj5;
                    boolean zBooleanValue = ((Boolean) interfaceC0119f1.getValue()).booleanValue();
                    final InterfaceC0119f0 interfaceC0119f2 = (InterfaceC0119f0) obj4;
                    boolean z10 = !((Boolean) interfaceC0119f2.getValue()).booleanValue();
                    rVar4.U(-497631701);
                    InterfaceC0190y interfaceC0190y = (InterfaceC0190y) obj3;
                    boolean zI = rVar4.i(interfaceC0190y);
                    Object objK3 = rVar4.K();
                    if (zI || objK3 == z5) {
                        final R1.d dVar = (R1.d) interfaceC0190y;
                        final int i11 = 1;
                        objK3 = new E1.c() { // from class: Y1.c0
                            @Override // E1.c
                            public final Object k(Object obj7) {
                                Boolean bool = (Boolean) obj7;
                                switch (i11) {
                                    case 0:
                                        boolean zBooleanValue2 = bool.booleanValue();
                                        ((E1.c) dVar).k(V1.H.a((V1.H) interfaceC0119f2, zBooleanValue2, false, false, false, 0, null, false, 254));
                                        if (zBooleanValue2) {
                                            new Thread(new W1.k((Context) interfaceC0119f0, (W1.r) interfaceC0119f1)).start();
                                        }
                                        break;
                                    default:
                                        boolean zBooleanValue3 = bool.booleanValue();
                                        InterfaceC0119f0 interfaceC0119f3 = (InterfaceC0119f0) interfaceC0119f2;
                                        if (!((Boolean) interfaceC0119f3.getValue()).booleanValue()) {
                                            interfaceC0119f3.setValue(Boolean.TRUE);
                                            InterfaceC0119f0 interfaceC0119f4 = (InterfaceC0119f0) interfaceC0119f0;
                                            interfaceC0119f4.setValue(null);
                                            M1.A.p((InterfaceC0190y) dVar, null, null, new C0241i0(zBooleanValue3, interfaceC0119f4, (InterfaceC0119f0) interfaceC0119f1, interfaceC0119f3, null), 3);
                                        }
                                        break;
                                }
                                return p050s1.m.a;
                            }
                        };
                        rVar4.e0(objK3);
                    }
                    rVar4.r(false);
                    F.c(zBooleanValue, (E1.c) objK3, null, z10, rVar4, 0, 4);
                    rVar4.r(true);
                }
                return mVar2;
        }
    }

    public /* synthetic */ C0231d0(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f3581h = i2;
        this.f3582i = obj;
        this.f3583j = obj2;
        this.f3584k = obj3;
        this.f3585l = obj4;
    }
}
