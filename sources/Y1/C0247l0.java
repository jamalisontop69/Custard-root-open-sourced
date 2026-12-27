package Y1;

import G.AbstractC0088n0;
import G.AbstractC0090p;
import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import android.os.Build;
import androidx.compose.foundation.layout.FillElement;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0247l0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f3704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.a f3706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J.W0 f3707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f3708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f3709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.a f3710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.a f3711o;
    public final /* synthetic */ E1.a p;

    public C0247l0(boolean z2, boolean z3, E1.a aVar, J.W0 w2, boolean z4, long j2, E1.a aVar2, E1.a aVar3, E1.a aVar4) {
        this.f3704h = z2;
        this.f3705i = z3;
        this.f3706j = aVar;
        this.f3707k = w2;
        this.f3708l = z4;
        this.f3709m = j2;
        this.f3710n = aVar2;
        this.f3711o = aVar3;
        this.p = aVar4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0399  */
    /* JADX WARN: Code duplicated, block: B:102:0x039c  */
    /* JADX WARN: Code duplicated, block: B:105:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x0413  */
    /* JADX WARN: Code duplicated, block: B:109:0x041a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0420  */
    /* JADX WARN: Code duplicated, block: B:115:0x043d  */
    /* JADX WARN: Code duplicated, block: B:119:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:121:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:123:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:124:0x0513  */
    /* JADX WARN: Code duplicated, block: B:126:0x0531  */
    /* JADX WARN: Code duplicated, block: B:128:0x0538  */
    /* JADX WARN: Code duplicated, block: B:129:0x053c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0557  */
    /* JADX WARN: Code duplicated, block: B:137:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x033a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0343  */
    /* JADX WARN: Code duplicated, block: B:91:0x0346 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0348  */
    /* JADX WARN: Code duplicated, block: B:93:0x034b  */
    /* JADX WARN: Code duplicated, block: B:96:0x038b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0392 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0394  */
    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z2;
        C0536h c0536h;
        C0536h c0536h2;
        C0536h c0536h3;
        boolean z3;
        C0536h c0536h4;
        V.l lVar;
        boolean z4;
        C0542n c0542n;
        C0536h c0536h5;
        boolean z5;
        J.X0 x2;
        V.l lVar2;
        C0542n c0542n2;
        boolean z6;
        C0536h c0536h6;
        String str;
        String str2;
        V.e eVar;
        E1.a aVar;
        J.r rVar;
        C0499w c0499wA;
        int i2;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD;
        p063x.d dVar;
        boolean z7;
        C0499w c0499wA2;
        int i3;
        InterfaceC0142r0 interfaceC0142r0N2;
        V.o oVarD2;
        boolean z8;
        boolean z9;
        androidx.compose.foundation.layout.b bVar = (androidx.compose.foundation.layout.b) obj;
        J.r rVar2 = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e(bVar, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar2.g(bVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && rVar2.A()) {
            rVar2.P();
        } else {
            V.f fVar = V.b.f3030r;
            C0484g c0484gG = AbstractC0488k.g(14);
            V.l lVar3 = V.l.f3043b;
            FillElement fillElement = androidx.compose.foundation.layout.d.a;
            p045r.O oA = p045r.N.a(c0484gG, fVar, rVar2, 54);
            int i4 = rVar2.f1964P;
            InterfaceC0142r0 interfaceC0142r0N3 = rVar2.n();
            V.o oVarD3 = V.a.d(rVar2, fillElement);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n3 = C0537i.f6845b;
            boolean z10 = rVar2.a instanceof InterfaceC0116e;
            if (!z10) {
                C0114d.H();
                throw null;
            }
            rVar2.Y();
            if (rVar2.f1963O) {
                rVar2.m(c0542n3);
            } else {
                rVar2.h0();
            }
            C0536h c0536h7 = C0537i.f6848e;
            C0114d.T(c0536h7, rVar2, oA);
            C0536h c0536h8 = C0537i.f6847d;
            C0114d.T(c0536h8, rVar2, interfaceC0142r0N3);
            C0536h c0536h9 = C0537i.f6849f;
            if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar2, i4, c0536h9);
            }
            C0536h c0536h10 = C0537i.f6846c;
            C0114d.T(c0536h10, rVar2, oVarD3);
            rVar2.U(-1846834753);
            int iCompare = Float.compare(bVar.b(), 470);
            boolean z11 = this.f3704h;
            boolean z12 = this.f3705i;
            boolean z13 = this.f3708l;
            if (iCompare >= 0) {
                V.o oVarA = androidx.compose.foundation.a.a(S1.a.r(androidx.compose.foundation.layout.d.g(lVar3, 72), p063x.e.a), ((C0316s) this.f3707k.getValue()).a, p006c0.I.a);
                p046r0.H hE = AbstractC0492o.e(V.b.f3025l, false);
                int i5 = rVar2.f1964P;
                InterfaceC0142r0 interfaceC0142r0N4 = rVar2.n();
                V.o oVarD4 = V.a.d(rVar2, oVarA);
                if (!z10) {
                    C0114d.H();
                    throw null;
                }
                rVar2.Y();
                if (rVar2.f1963O) {
                    rVar2.m(c0542n3);
                } else {
                    rVar2.h0();
                }
                C0114d.T(c0536h7, rVar2, hE);
                C0114d.T(c0536h8, rVar2, interfaceC0142r0N4);
                if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i5))) {
                    B.j.m(i5, rVar2, i5, c0536h9);
                }
                C0114d.T(c0536h10, rVar2, oVarD4);
                if (z11) {
                    rVar2.U(1110761205);
                    lVar = lVar3;
                    z2 = z11;
                    c0536h4 = c0536h10;
                    z8 = false;
                    z9 = true;
                    c0536h = c0536h9;
                    c0536h2 = c0536h8;
                    c0536h3 = c0536h7;
                    z3 = z10;
                    c0542n = c0542n3;
                    G.L.a(K1.j.C(), "Rooted", androidx.compose.foundation.layout.d.g(lVar, 48), F.a, rVar2, 3504, 0);
                    rVar2.r(false);
                } else {
                    z2 = z11;
                    c0536h = c0536h9;
                    c0536h2 = c0536h8;
                    c0536h3 = c0536h7;
                    z3 = z10;
                    c0542n = c0542n3;
                    lVar = lVar3;
                    c0536h4 = c0536h10;
                    z8 = false;
                    if (z12) {
                        rVar2.U(1110770778);
                        G.L.a(K1.j.D(), "Root failed", androidx.compose.foundation.layout.d.g(lVar, 48), F.f3358b, rVar2, 3504, 0);
                        rVar2.r(false);
                        z9 = true;
                    } else {
                        z12 = z12;
                        if (z13) {
                            rVar2.U(74456483);
                            z4 = false;
                            AbstractC0088n0.a(androidx.compose.foundation.layout.d.g(lVar, 48), e1.d(), 5, 0L, 0, rVar2, 390);
                            rVar2.r(false);
                        } else {
                            z4 = false;
                            rVar2.U(1110788256);
                            F.d(((C0316s) e1.f3605m.getValue()).a, ((C0316s) e1.f3603k.getValue()).a, androidx.compose.foundation.layout.d.g(lVar, 44), rVar2, 384);
                            rVar2.r(false);
                        }
                        z9 = true;
                    }
                    rVar2.r(z9);
                }
                c0536h4 = c0536h4;
                z4 = z8;
                rVar2.r(z9);
            } else {
                z2 = z11;
                c0536h = c0536h9;
                c0536h2 = c0536h8;
                c0536h3 = c0536h7;
                z3 = z10;
                c0536h4 = c0536h10;
                lVar = lVar3;
                z12 = z12;
                z4 = false;
                c0542n = c0542n3;
            }
            rVar2.r(z4);
            V.o oVarA2 = p045r.P.a(1.0f);
            C0499w c0499wA3 = AbstractC0497u.a(AbstractC0488k.g(4), V.b.f3031s, rVar2, 6);
            int i6 = rVar2.f1964P;
            InterfaceC0142r0 interfaceC0142r0N5 = rVar2.n();
            V.o oVarD5 = V.a.d(rVar2, oVarA2);
            if (!z3) {
                C0114d.H();
                throw null;
            }
            rVar2.Y();
            if (rVar2.f1963O) {
                rVar2.m(c0542n);
            } else {
                rVar2.h0();
            }
            C0536h c0536h11 = c0536h3;
            C0114d.T(c0536h11, rVar2, c0499wA3);
            C0536h c0536h12 = c0536h2;
            C0114d.T(c0536h12, rVar2, interfaceC0142r0N5);
            if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i6))) {
                c0536h5 = c0536h;
                B.j.m(i6, rVar2, i6, c0536h5);
            } else {
                c0536h5 = c0536h;
            }
            C0536h c0536h13 = c0536h4;
            C0114d.T(c0536h13, rVar2, oVarD5);
            String str3 = Build.DEVICE;
            F1.j.d(str3, "DEVICE");
            String string = L1.i.r0(str3).toString();
            String str4 = Build.PRODUCT;
            F1.j.d(str4, "PRODUCT");
            String string2 = L1.i.r0(str4).toString();
            String str5 = Build.MODEL;
            F1.j.d(str5, "MODEL");
            String string3 = L1.i.r0(str5).toString();
            if (string2.length() > string.length()) {
                z5 = true;
                if (L1.p.U(string2, 0, string, 0, string.length(), true)) {
                    string = string2;
                }
                J.X0 x3 = G.N0.a;
                C0.K k2 = ((G.M0) rVar2.l(x3)).f942n;
                x2 = AbstractC0098y.a;
                lVar2 = lVar;
                c0542n2 = c0542n;
                z6 = z12;
                c0536h6 = c0536h5;
                G.G0.b(string, null, ((C0096w) rVar2.l(x2)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar2, 0, 0, 65530);
                if (z2) {
                    str = "rooted";
                } else if (z6) {
                    str = "root failed";
                } else if (z13) {
                    str = "rooting...";
                } else {
                    str = "not rooted";
                }
                G.G0.b(str, null, this.f3709m, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x3)).f933e, rVar2, 196608, 0, 65498);
                if (z2) {
                    str2 = "all set, a reboot returns things to normal";
                } else if (z6) {
                    str2 = "something went wrong, try again";
                } else if (z13) {
                    str2 = "working on it, this takes a moment";
                } else {
                    str2 = "tap root to get started";
                }
                G.G0.b(str2, null, ((C0096w) rVar2.l(x2)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x3)).f940l, rVar2, 0, 0, 65530);
                rVar2.r(true);
                eVar = V.b.f3032t;
                aVar = this.f3711o;
                if (z2) {
                    rVar2.U(-1414335266);
                    c0499wA2 = AbstractC0497u.a(AbstractC0488k.g(8), eVar, rVar2, 54);
                    i3 = rVar2.f1964P;
                    interfaceC0142r0N2 = rVar2.n();
                    oVarD2 = V.a.d(rVar2, lVar2);
                    if (z3) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n2);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(c0536h11, rVar2, c0499wA2);
                    C0114d.T(c0536h12, rVar2, interfaceC0142r0N2);
                    if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar2, i3, c0536h6);
                    }
                    C0114d.T(c0536h13, rVar2, oVarD2);
                    p063x.d dVar2 = p063x.e.a;
                    float f2 = 20;
                    p045r.J jA = androidx.compose.foundation.layout.c.a(f2, 2);
                    p045r.J j2 = AbstractC0090p.a;
                    G.p0.b(this.f3710n, androidx.compose.foundation.layout.d.b(lVar2, 42), false, dVar2, AbstractC0090p.a(((C0316s) e1.f3595c.getValue()).a, ((C0096w) rVar2.l(x2)).f1278b, 0L, 0L, rVar2, 12), null, null, jA, null, M.f3420d, rVar2, 817889328, 356);
                    G.p0.e(aVar, androidx.compose.foundation.layout.d.b(lVar2, 38), false, dVar2, null, null, null, androidx.compose.foundation.layout.c.a(f2, 2), null, M.f3421e, rVar2, 817889328, 372);
                    rVar2.r(true);
                    rVar2.r(false);
                    z7 = true;
                    rVar = rVar2;
                } else if (z6) {
                    rVar2.U(-1412240255);
                    rVar = rVar2;
                    G.p0.b(this.f3706j, androidx.compose.foundation.layout.d.b(lVar2, 42), false, p063x.e.a, null, null, null, androidx.compose.foundation.layout.c.a(26, 2), null, M.f3422f, rVar2, 817889328, 372);
                    rVar.r(false);
                    z7 = true;
                } else {
                    rVar = rVar2;
                    rVar.U(-1411719579);
                    c0499wA = AbstractC0497u.a(AbstractC0488k.g(8), eVar, rVar, 54);
                    i2 = rVar.f1964P;
                    interfaceC0142r0N = rVar.n();
                    oVarD = V.a.d(rVar, lVar2);
                    if (z3) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n2);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h11, rVar, c0499wA);
                    C0114d.T(c0536h12, rVar, interfaceC0142r0N);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                        B.j.m(i2, rVar, i2, c0536h6);
                    }
                    C0114d.T(c0536h13, rVar, oVarD);
                    dVar = p063x.e.a;
                    p045r.J jA2 = androidx.compose.foundation.layout.c.a(30, 2);
                    p045r.J j3 = AbstractC0090p.a;
                    G.p0.b(aVar, androidx.compose.foundation.layout.d.b(lVar2, 46), !z13, dVar, AbstractC0090p.a(((C0316s) e1.f3595c.getValue()).a, ((C0096w) rVar.l(x2)).f1278b, 0L, 0L, rVar, 12), null, null, jA2, null, R.f.b(-1146310501, new C0245k0(z13), rVar), rVar, 817889328, 352);
                    rVar.U(1110991716);
                    if (z13) {
                        G.p0.e(this.p, androidx.compose.foundation.layout.d.b(lVar2, 36), false, dVar, null, null, null, null, null, M.f3423g, rVar, 805306416, 500);
                    }
                    rVar.r(false);
                    z7 = true;
                    rVar.r(true);
                    rVar.r(false);
                }
                rVar.r(z7);
            } else {
                z5 = true;
            }
            if ((L1.i.g0(string3) ^ z5) && !string3.equalsIgnoreCase(string)) {
                string = string3 + " (" + string + ")";
            } else if (!(!L1.i.g0(string))) {
                string = "unknown";
            }
            J.X0 x4 = G.N0.a;
            C0.K k3 = ((G.M0) rVar2.l(x4)).f942n;
            x2 = AbstractC0098y.a;
            lVar2 = lVar;
            c0542n2 = c0542n;
            z6 = z12;
            c0536h6 = c0536h5;
            G.G0.b(string, null, ((C0096w) rVar2.l(x2)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k3, rVar2, 0, 0, 65530);
            if (z2) {
                str = "rooted";
            } else if (z6) {
                str = "root failed";
            } else if (z13) {
                str = "rooting...";
            } else {
                str = "not rooted";
            }
            G.G0.b(str, null, this.f3709m, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x4)).f933e, rVar2, 196608, 0, 65498);
            if (z2) {
                str2 = "all set, a reboot returns things to normal";
            } else if (z6) {
                str2 = "something went wrong, try again";
            } else if (z13) {
                str2 = "working on it, this takes a moment";
            } else {
                str2 = "tap root to get started";
            }
            G.G0.b(str2, null, ((C0096w) rVar2.l(x2)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(x4)).f940l, rVar2, 0, 0, 65530);
            rVar2.r(true);
            eVar = V.b.f3032t;
            aVar = this.f3711o;
            if (z2) {
                rVar2.U(-1414335266);
                c0499wA2 = AbstractC0497u.a(AbstractC0488k.g(8), eVar, rVar2, 54);
                i3 = rVar2.f1964P;
                interfaceC0142r0N2 = rVar2.n();
                oVarD2 = V.a.d(rVar2, lVar2);
                if (z3) {
                    C0114d.H();
                    throw null;
                }
                rVar2.Y();
                if (rVar2.f1963O) {
                    rVar2.m(c0542n2);
                } else {
                    rVar2.h0();
                }
                C0114d.T(c0536h11, rVar2, c0499wA2);
                C0114d.T(c0536h12, rVar2, interfaceC0142r0N2);
                if (rVar2.f1963O) {
                    B.j.m(i3, rVar2, i3, c0536h6);
                } else {
                    B.j.m(i3, rVar2, i3, c0536h6);
                }
                C0114d.T(c0536h13, rVar2, oVarD2);
                p063x.d dVar3 = p063x.e.a;
                float f3 = 20;
                p045r.J jA3 = androidx.compose.foundation.layout.c.a(f3, 2);
                p045r.J j4 = AbstractC0090p.a;
                G.p0.b(this.f3710n, androidx.compose.foundation.layout.d.b(lVar2, 42), false, dVar3, AbstractC0090p.a(((C0316s) e1.f3595c.getValue()).a, ((C0096w) rVar2.l(x2)).f1278b, 0L, 0L, rVar2, 12), null, null, jA3, null, M.f3420d, rVar2, 817889328, 356);
                G.p0.e(aVar, androidx.compose.foundation.layout.d.b(lVar2, 38), false, dVar3, null, null, null, androidx.compose.foundation.layout.c.a(f3, 2), null, M.f3421e, rVar2, 817889328, 372);
                rVar2.r(true);
                rVar2.r(false);
                z7 = true;
                rVar = rVar2;
            } else if (z6) {
                rVar2.U(-1412240255);
                rVar = rVar2;
                G.p0.b(this.f3706j, androidx.compose.foundation.layout.d.b(lVar2, 42), false, p063x.e.a, null, null, null, androidx.compose.foundation.layout.c.a(26, 2), null, M.f3422f, rVar2, 817889328, 372);
                rVar.r(false);
                z7 = true;
            } else {
                rVar = rVar2;
                rVar.U(-1411719579);
                c0499wA = AbstractC0497u.a(AbstractC0488k.g(8), eVar, rVar, 54);
                i2 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, lVar2);
                if (z3) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n2);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h11, rVar, c0499wA);
                C0114d.T(c0536h12, rVar, interfaceC0142r0N);
                if (rVar.f1963O) {
                    B.j.m(i2, rVar, i2, c0536h6);
                } else {
                    B.j.m(i2, rVar, i2, c0536h6);
                }
                C0114d.T(c0536h13, rVar, oVarD);
                dVar = p063x.e.a;
                p045r.J jA4 = androidx.compose.foundation.layout.c.a(30, 2);
                p045r.J j5 = AbstractC0090p.a;
                G.p0.b(aVar, androidx.compose.foundation.layout.d.b(lVar2, 46), !z13, dVar, AbstractC0090p.a(((C0316s) e1.f3595c.getValue()).a, ((C0096w) rVar.l(x2)).f1278b, 0L, 0L, rVar, 12), null, null, jA4, null, R.f.b(-1146310501, new C0245k0(z13), rVar), rVar, 817889328, 352);
                rVar.U(1110991716);
                if (z13) {
                    G.p0.e(this.p, androidx.compose.foundation.layout.d.b(lVar2, 36), false, dVar, null, null, null, null, null, M.f3423g, rVar, 805306416, 500);
                }
                rVar.r(false);
                z7 = true;
                rVar.r(true);
                rVar.r(false);
            }
            rVar.r(z7);
        }
        return p050s1.m.a;
    }
}
