package J;

import C0.C0043g;
import I0.C0100a;
import java.util.List;
import p030l.AbstractC0382j;
import p066y.C0634e;

/* JADX INFO: renamed from: J.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0150v0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2007l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0150v0(int i2, int i3, Object obj, Object obj2) {
        super(1);
        this.f2004i = i3;
        this.f2006k = obj;
        this.f2005j = i2;
        this.f2007l = obj2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:276:0x05b1  */
    @Override // E1.c
    public final Object k(Object obj) {
        InterfaceC0143s interfaceC0143s;
        long[] jArr;
        int i2;
        InterfaceC0143s interfaceC0143s2;
        long[] jArr2;
        int i3;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        C0.H h2;
        C0.H h3;
        p066y.r0 r0Var;
        p066y.r0 r0Var2;
        C0.H h4;
        C0.H h5;
        p066y.r0 r0Var3;
        p066y.r0 r0Var4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        A.z zVar;
        int i4 = 19;
        p050s1.m mVar = p050s1.m.a;
        Object obj2 = this.f2007l;
        Object obj3 = this.f2006k;
        int i5 = 0;
        int i6 = this.f2005j;
        int i7 = 1;
        switch (this.f2004i) {
            case 0:
                InterfaceC0143s interfaceC0143s3 = (InterfaceC0143s) obj;
                C0152w0 c0152w0 = (C0152w0) obj3;
                if (c0152w0.f2030e == i6) {
                    p021i.v vVar = (p021i.v) obj2;
                    if (F1.j.a(vVar, c0152w0.f2031f) && (interfaceC0143s3 instanceof C0151w)) {
                        long[] jArr3 = vVar.a;
                        int length = jArr3.length - 2;
                        if (length >= 0) {
                            int i8 = 0;
                            while (true) {
                                long j2 = jArr3[i8];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i9 = 8;
                                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                                    int i11 = i5;
                                    while (i11 < i10) {
                                        if ((255 & j2) < 128) {
                                            int i12 = (i8 << 3) + i11;
                                            Object obj4 = vVar.f4950b[i12];
                                            boolean z2 = vVar.f4951c[i12] != i6;
                                            if (z2) {
                                                C0151w c0151w = (C0151w) interfaceC0143s3;
                                                interfaceC0143s2 = interfaceC0143s3;
                                                c0151w.f2015n.z(obj4, c0152w0);
                                                if (obj4 instanceof I) {
                                                    I i13 = (I) obj4;
                                                    jArr2 = jArr3;
                                                    if (!((p021i.y) c0151w.f2015n.f23i).b(i13)) {
                                                        c0151w.f2017q.A(i13);
                                                    }
                                                    p021i.y yVar = c0152w0.f2032g;
                                                    if (yVar != null) {
                                                        yVar.g(obj4);
                                                    }
                                                }
                                                if (z2) {
                                                    vVar.e(i12);
                                                }
                                                i3 = 8;
                                            } else {
                                                interfaceC0143s2 = interfaceC0143s3;
                                            }
                                            jArr2 = jArr3;
                                            if (z2) {
                                                vVar.e(i12);
                                            }
                                            i3 = 8;
                                        } else {
                                            interfaceC0143s2 = interfaceC0143s3;
                                            jArr2 = jArr3;
                                            i3 = i9;
                                        }
                                        j2 >>= i3;
                                        i11++;
                                        i9 = i3;
                                        i7 = 1;
                                        jArr3 = jArr2;
                                        interfaceC0143s3 = interfaceC0143s2;
                                    }
                                    interfaceC0143s = interfaceC0143s3;
                                    jArr = jArr3;
                                    i2 = i7;
                                    if (i10 != i9) {
                                        break;
                                    }
                                } else {
                                    interfaceC0143s = interfaceC0143s3;
                                    jArr = jArr3;
                                    i2 = i7;
                                }
                                if (i8 != length) {
                                    i8 += i2;
                                    interfaceC0143s3 = interfaceC0143s;
                                    i7 = i2;
                                    jArr3 = jArr;
                                    i5 = 0;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                p046r0.O o2 = (p046r0.O) obj;
                p033m.o0 o0Var = (p033m.o0) obj3;
                int iT = K1.j.t(o0Var.f5535u.f(), 0, i6);
                int i14 = o0Var.f5536v ? iT - i6 : -iT;
                boolean z3 = o0Var.f5537w;
                int i15 = z3 ? 0 : i14;
                if (!z3) {
                    i14 = 0;
                }
                G.O o3 = new G.O((p046r0.P) obj2, i15, i14, i7);
                o2.a = true;
                o3.k(o2);
                o2.a = false;
                break;
            default:
                C.U u2 = (C.U) obj;
                I0.z zVar2 = null;
                p066y.f0 f0Var = (p066y.f0) obj3;
                switch (AbstractC0382j.c(i6)) {
                    case 0:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (C0.J.b(u2.f317f)) {
                                u2.i();
                            } else if (!u2.f()) {
                                int iD = C0.J.d(u2.f317f);
                                u2.p(iD, iD);
                            } else {
                                int iE = C0.J.e(u2.f317f);
                                u2.p(iE, iE);
                            }
                        }
                        break;
                    case 1:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (C0.J.b(u2.f317f)) {
                                u2.l();
                            } else if (!u2.f()) {
                                int iE2 = C0.J.e(u2.f317f);
                                u2.p(iE2, iE2);
                            } else {
                                int iD2 = C0.J.d(u2.f317f);
                                u2.p(iD2, iD2);
                            }
                        }
                        break;
                    case 2:
                        C.g0 g0Var = u2.f316e;
                        g0Var.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (!u2.f()) {
                                g0Var.a = null;
                                if (u2.f318g.a.length() > 0 && (numE = u2.e()) != null) {
                                    int iIntValue = numE.intValue();
                                    u2.p(iIntValue, iIntValue);
                                }
                            } else {
                                g0Var.a = null;
                                if (u2.f318g.a.length() > 0 && (numD = u2.d()) != null) {
                                    int iIntValue2 = numD.intValue();
                                    u2.p(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case 3:
                        C.g0 g0Var2 = u2.f316e;
                        g0Var2.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (!u2.f()) {
                                g0Var2.a = null;
                                if (u2.f318g.a.length() > 0 && (numD2 = u2.d()) != null) {
                                    int iIntValue3 = numD2.intValue();
                                    u2.p(iIntValue3, iIntValue3);
                                }
                            } else {
                                g0Var2.a = null;
                                if (u2.f318g.a.length() > 0 && (numE2 = u2.e()) != null) {
                                    int iIntValue4 = numE2.intValue();
                                    u2.p(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        u2.j();
                        break;
                    case 5:
                        u2.k();
                        break;
                    case 6:
                        u2.n();
                        break;
                    case 7:
                        u2.m();
                        break;
                    case 8:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (!u2.f()) {
                                u2.m();
                            } else {
                                u2.n();
                            }
                        }
                        break;
                    case 9:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (!u2.f()) {
                                u2.n();
                            } else {
                                u2.m();
                            }
                        }
                        break;
                    case 10:
                        if (u2.f318g.a.length() > 0 && (h2 = u2.f314c) != null) {
                            int iG = u2.g(h2, -1);
                            u2.p(iG, iG);
                        }
                        break;
                    case 11:
                        if (u2.f318g.a.length() > 0 && (h3 = u2.f314c) != null) {
                            int iG2 = u2.g(h3, 1);
                            u2.p(iG2, iG2);
                        }
                        break;
                    case 12:
                        if (u2.f318g.a.length() > 0 && (r0Var = u2.f320i) != null) {
                            int iH = u2.h(r0Var, -1);
                            u2.p(iH, iH);
                        }
                        break;
                    case 13:
                        if (u2.f318g.a.length() > 0 && (r0Var2 = u2.f320i) != null) {
                            int iH2 = u2.h(r0Var2, 1);
                            u2.p(iH2, iH2);
                        }
                        break;
                    case 14:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            u2.p(0, 0);
                        }
                        break;
                    case 15:
                        u2.f316e.a = null;
                        C0043g c0043g = u2.f318g;
                        if (c0043g.a.length() > 0) {
                            int length2 = c0043g.a.length();
                            u2.p(length2, length2);
                        }
                        break;
                    case 16:
                        f0Var.f7661b.d(false);
                        break;
                    case 17:
                        f0Var.f7661b.n();
                        break;
                    case 18:
                        f0Var.f7661b.f();
                        break;
                    case 19:
                        List listA = u2.a(C0634e.f7636n);
                        if (listA != null) {
                            f0Var.a(listA);
                        }
                        break;
                    case 20:
                        List listA2 = u2.a(C0634e.f7637o);
                        if (listA2 != null) {
                            f0Var.a(listA2);
                        }
                        break;
                    case 21:
                        List listA3 = u2.a(C0634e.p);
                        if (listA3 != null) {
                            f0Var.a(listA3);
                        }
                        break;
                    case 22:
                        List listA4 = u2.a(C0634e.f7638q);
                        if (listA4 != null) {
                            f0Var.a(listA4);
                        }
                        break;
                    case 23:
                        List listA5 = u2.a(C0634e.f7639r);
                        if (listA5 != null) {
                            f0Var.a(listA5);
                        }
                        break;
                    case 24:
                        List listA6 = u2.a(C0634e.f7640s);
                        if (listA6 != null) {
                            f0Var.a(listA6);
                        }
                        break;
                    case 25:
                        u2.f316e.a = null;
                        C0043g c0043g2 = u2.f318g;
                        if (c0043g2.a.length() > 0) {
                            u2.p(0, c0043g2.a.length());
                        }
                        break;
                    case 26:
                        u2.i();
                        u2.o();
                        break;
                    case 27:
                        u2.l();
                        u2.o();
                        break;
                    case 28:
                        if (u2.f318g.a.length() > 0 && (h4 = u2.f314c) != null) {
                            int iG3 = u2.g(h4, -1);
                            u2.p(iG3, iG3);
                        }
                        u2.o();
                        break;
                    case 29:
                        if (u2.f318g.a.length() > 0 && (h5 = u2.f314c) != null) {
                            int iG4 = u2.g(h5, 1);
                            u2.p(iG4, iG4);
                        }
                        u2.o();
                        break;
                    case 30:
                        if (u2.f318g.a.length() > 0 && (r0Var3 = u2.f320i) != null) {
                            int iH3 = u2.h(r0Var3, -1);
                            u2.p(iH3, iH3);
                        }
                        u2.o();
                        break;
                    case 31:
                        if (u2.f318g.a.length() > 0 && (r0Var4 = u2.f320i) != null) {
                            int iH4 = u2.h(r0Var4, 1);
                            u2.p(iH4, iH4);
                        }
                        u2.o();
                        break;
                    case 32:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            u2.p(0, 0);
                        }
                        u2.o();
                        break;
                    case 33:
                        u2.f316e.a = null;
                        C0043g c0043g3 = u2.f318g;
                        if (c0043g3.a.length() > 0) {
                            int length3 = c0043g3.a.length();
                            u2.p(length3, length3);
                        }
                        u2.o();
                        break;
                    case 34:
                        C.g0 g0Var3 = u2.f316e;
                        g0Var3.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (u2.f()) {
                                g0Var3.a = null;
                                if (u2.f318g.a.length() > 0 && (numE3 = u2.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    u2.p(iIntValue5, iIntValue5);
                                }
                            } else {
                                g0Var3.a = null;
                                if (u2.f318g.a.length() > 0 && (numD3 = u2.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    u2.p(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        u2.o();
                        break;
                    case 35:
                        C.g0 g0Var4 = u2.f316e;
                        g0Var4.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (u2.f()) {
                                g0Var4.a = null;
                                if (u2.f318g.a.length() > 0 && (numD4 = u2.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    u2.p(iIntValue7, iIntValue7);
                                }
                            } else {
                                g0Var4.a = null;
                                if (u2.f318g.a.length() > 0 && (numE4 = u2.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    u2.p(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        u2.o();
                        break;
                    case 36:
                        u2.j();
                        u2.o();
                        break;
                    case 37:
                        u2.k();
                        u2.o();
                        break;
                    case 38:
                        u2.n();
                        u2.o();
                        break;
                    case 39:
                        u2.m();
                        u2.o();
                        break;
                    case 40:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (u2.f()) {
                                u2.n();
                            } else {
                                u2.m();
                            }
                        }
                        u2.o();
                        break;
                    case 41:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            if (u2.f()) {
                                u2.m();
                            } else {
                                u2.n();
                            }
                        }
                        u2.o();
                        break;
                    case 42:
                        u2.f316e.a = null;
                        if (u2.f318g.a.length() > 0) {
                            long j3 = u2.f317f;
                            int i16 = C0.J.f524c;
                            int i17 = (int) (j3 & 4294967295L);
                            u2.p(i17, i17);
                        }
                        break;
                    case 43:
                        if (!f0Var.f7664e) {
                            f0Var.a(S1.a.F(new C0100a("\n", 1)));
                        } else {
                            f0Var.a.f7569u.k(new I0.l(f0Var.f7671l));
                        }
                        break;
                    case 44:
                        if (!f0Var.f7664e) {
                            f0Var.a(S1.a.F(new C0100a("\t", 1)));
                        } else {
                            ((F1.q) obj2).f801h = false;
                        }
                        break;
                    case 45:
                        p066y.s0 s0Var = f0Var.f7667h;
                        if (s0Var != null) {
                            s0Var.a(I0.z.a(u2.f319h, u2.f318g, u2.f317f, 4));
                        }
                        p066y.s0 s0Var2 = f0Var.f7667h;
                        if (s0Var2 != null) {
                            A.z zVar3 = s0Var2.f7803b;
                            if (zVar3 != null && (zVar = (A.z) zVar3.f88i) != null) {
                                s0Var2.f7803b = zVar;
                                s0Var2.f7805d -= ((I0.z) zVar3.f89j).a.a.length();
                                s0Var2.f7804c = new A.z(s0Var2.f7804c, i4, (I0.z) zVar3.f89j);
                                zVar2 = (I0.z) zVar.f89j;
                            }
                            if (zVar2 != null) {
                                f0Var.f7670k.k(zVar2);
                            }
                        }
                        break;
                    case 46:
                        p066y.s0 s0Var3 = f0Var.f7667h;
                        if (s0Var3 != null) {
                            A.z zVar4 = s0Var3.f7804c;
                            if (zVar4 != null) {
                                s0Var3.f7804c = (A.z) zVar4.f88i;
                                I0.z zVar5 = (I0.z) zVar4.f89j;
                                s0Var3.f7803b = new A.z(s0Var3.f7803b, i4, zVar5);
                                s0Var3.f7805d = zVar5.a.a.length() + s0Var3.f7805d;
                                zVar2 = (I0.z) zVar4.f89j;
                            }
                            if (zVar2 != null) {
                                f0Var.f7670k.k(zVar2);
                            }
                        }
                        break;
                }
                break;
        }
        return mVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0150v0(int i2, p066y.f0 f0Var, F1.q qVar) {
        super(1);
        this.f2004i = 2;
        this.f2005j = i2;
        this.f2006k = f0Var;
        this.f2007l = qVar;
    }
}
