package androidx.compose.material3;

import A0.f;
import E1.c;
import E1.e;
import G.A0;
import G.M;
import G.q0;
import G.u0;
import G.z0;
import I.l;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.X0;
import J.r;
import V.b;
import V.o;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.d;
import p006c0.C0316s;
import p006c0.N;
import p006c0.P;
import p030l.A;
import p030l.S;
import p030l.n0;
import p044q.j;
import p045r.AbstractC0492o;
import p046r0.H;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f4143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f4144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f4145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f4146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S f4147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n0 f4148g;

    static {
        float f2 = l.f1553b;
        a = f2;
        f4143b = l.f1558g;
        f4144c = l.f1557f;
        float f3 = l.f1555d;
        f4145d = f3;
        f4146e = (f3 - f2) / 2;
        f4147f = new S();
        f4148g = new n0(100, (A) null, 6);
    }

    public static final void a(boolean z2, c cVar, o oVar, e eVar, boolean z3, z0 z0Var, j jVar, r rVar, int i2) {
        int i3;
        e eVar2;
        j jVar2;
        j jVar3;
        o oVarA;
        e eVar3;
        rVar.W(1580463220);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i4 |= rVar.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= rVar.g(z0Var) ? 131072 : 65536;
        }
        int i5 = i4 | 1572864;
        if ((599187 & i5) == 599186 && rVar.A()) {
            rVar.P();
            eVar3 = eVar;
            jVar2 = jVar;
        } else {
            rVar.R();
            if ((i2 & 1) == 0 || rVar.z()) {
                eVar2 = null;
                jVar2 = null;
            } else {
                rVar.P();
                eVar2 = eVar;
                jVar2 = jVar;
            }
            rVar.s();
            rVar.U(783532531);
            if (jVar2 == null) {
                Object objK = rVar.K();
                if (objK == C0132m.a) {
                    objK = new j();
                    rVar.e0(objK);
                }
                jVar3 = (j) objK;
            } else {
                jVar3 = jVar2;
            }
            rVar.r(false);
            if (cVar != null) {
                X0 x2 = M.a;
                oVarA = androidx.compose.foundation.selection.c.a(MinimumInteractiveModifier.f4140b, z2, jVar3, z3, new f(2), cVar);
            } else {
                oVarA = V.l.f3043b;
            }
            o oVarE = d.e(d.m(oVar.g(oVarA)), f4144c, f4145d);
            float f2 = l.a;
            int i6 = i5 << 3;
            int i7 = i5 >> 6;
            b(oVarE, z2, z3, z0Var, eVar2, jVar3, u0.a(5, rVar), rVar, (i6 & 57344) | (i6 & 112) | (i7 & 896) | (i7 & 7168));
            eVar3 = eVar2;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new A0(z2, cVar, oVar, eVar3, z3, z0Var, jVar2, i2);
        }
    }

    public static final void b(o oVar, boolean z2, boolean z3, z0 z0Var, e eVar, j jVar, N n2, r rVar, int i2) {
        int i3;
        long j2;
        long j3;
        int i4;
        long j4;
        long j5;
        rVar.W(-1594099146);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.g(z0Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.i(eVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.g(jVar) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= rVar.g(n2) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && rVar.A()) {
            rVar.P();
        } else {
            if (z3) {
                j2 = z2 ? z0Var.f1331b : z0Var.f1335f;
            } else {
                j2 = z2 ? z0Var.f1339j : z0Var.f1343n;
            }
            if (z3) {
                j3 = z2 ? z0Var.a : z0Var.f1334e;
            } else {
                j3 = z2 ? z0Var.f1338i : z0Var.f1342m;
            }
            float f2 = l.a;
            N nA = u0.a(5, rVar);
            float f3 = l.f1556e;
            if (z3) {
                i4 = i3;
                j4 = z2 ? z0Var.f1332c : z0Var.f1336g;
            } else {
                i4 = i3;
                j4 = z2 ? z0Var.f1340k : z0Var.f1344o;
            }
            o oVarA = androidx.compose.foundation.a.a(oVar.g(new BorderModifierNodeElement(f3, new P(j4), nA)), j2, nA);
            H hE = AbstractC0492o.e(b.f3021h, false);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            o oVarD = V.a.d(rVar, oVarA);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            boolean z4 = rVar.a instanceof InterfaceC0116e;
            if (!z4) {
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
            C0114d.T(c0536h, rVar, hE);
            C0536h c0536h2 = C0537i.f6847d;
            C0114d.T(c0536h2, rVar, interfaceC0142r0N);
            C0536h c0536h3 = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h3);
            }
            C0536h c0536h4 = C0537i.f6846c;
            C0114d.T(c0536h4, rVar, oVarD);
            o oVarA2 = androidx.compose.foundation.a.a(androidx.compose.foundation.d.a(androidx.compose.foundation.layout.a.a.a(b.f3024k).g(new ThumbElement(jVar, z2)), jVar, q0.a(l.f1554c / 2, rVar, 54, 4)), j3, n2);
            H hE2 = AbstractC0492o.e(b.f3025l, false);
            int i6 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
            o oVarD2 = V.a.d(rVar, oVarA2);
            if (!z4) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(c0536h, rVar, hE2);
            C0114d.T(c0536h2, rVar, interfaceC0142r0N2);
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i6))) {
                B.j.m(i6, rVar, i6, c0536h3);
            }
            C0114d.T(c0536h4, rVar, oVarD2);
            rVar.U(1163457794);
            if (eVar != null) {
                if (z3) {
                    j5 = z2 ? z0Var.f1333d : z0Var.f1337h;
                } else {
                    j5 = z2 ? z0Var.f1341l : z0Var.p;
                }
                C0114d.a(G.A.a.a(new C0316s(j5)), eVar, rVar, ((i4 >> 9) & 112) | 8);
            }
            rVar.r(false);
            rVar.r(true);
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new A0(oVar, z2, z3, z0Var, eVar, jVar, n2, i2);
        }
    }
}
