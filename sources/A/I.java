package A;

import C.C0034x;
import J.C0129k0;
import J.C0151w;
import J.D0;
import J.EnumC0154x0;
import J.W0;
import M1.C0183q;
import M1.InterfaceC0172f;
import M1.Y;
import S0.C0204a;
import android.graphics.Bitmap;
import android.view.Choreographer;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p006c0.AbstractC0313o;
import p006c0.C0304f;
import p006c0.C0307i;
import p006c0.C0310l;
import p006c0.C0311m;
import p006c0.C0316s;
import p006c0.InterfaceC0315q;
import p006c0.O;
import p006c0.P;
import p019h0.C0338c;
import p027k.C0370p;
import p030l.k0;
import p033m.C0413p;
import p033m.C0414q;
import p033m.C0415s;
import p033m.C0419w;
import p033m.n0;
import p039o.C0454m0;
import p039o.C0469u0;
import p039o.N;
import p046r0.C0516n;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0529a;
import p052t0.Z;
import p052t0.o0;

/* JADX INFO: loaded from: classes.dex */
public final class I extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f36i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f37j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Object obj, int i2) {
        super(1);
        this.f36i = i2;
        this.f37j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c2  */
    @Override // E1.c
    public final Object k(Object obj) {
        C0310l c0310l;
        int i2;
        boolean z2;
        float f2;
        p052t0.D d2;
        p051t.p pVar;
        int i3;
        int i4 = 4;
        float f3 = 0.0f;
        switch (this.f36i) {
            case 0:
                ((J) this.f37j).a((I0.i) obj);
                return p050s1.m.a;
            case 1:
                A0.s.d((A0.i) obj, ((A0.f) this.f37j).a);
                return p050s1.m.a;
            case 2:
                H0.s sVar = (H0.s) obj;
                return ((H0.f) this.f37j).a(new H0.s(null, sVar.f1443b, sVar.f1444c, sVar.f1445d, sVar.f1446e)).f1447h;
            case 3:
                J.F.f1779i.removeFrameCallback((Choreographer.FrameCallback) this.f37j);
                return p050s1.m.a;
            case 4:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                D0 d3 = (D0) this.f37j;
                synchronized (d3.f1756b) {
                    try {
                        Y y2 = d3.f1757c;
                        if (y2 != null) {
                            P1.K k2 = d3.f1771r;
                            EnumC0154x0 enumC0154x0 = EnumC0154x0.f2035i;
                            k2.getClass();
                            k2.j(null, enumC0154x0);
                            P1.K k3 = D0.f1754v;
                            y2.a(cancellationException);
                            d3.f1769o = null;
                            y2.s(new C0034x(d3, 10, th));
                        } else {
                            d3.f1758d = cancellationException;
                            P1.K k4 = d3.f1771r;
                            EnumC0154x0 enumC0154x1 = EnumC0154x0.f2034h;
                            k4.getClass();
                            k4.j(null, enumC0154x1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return p050s1.m.a;
            case 5:
                ((C0151w) this.f37j).z(obj);
                return p050s1.m.a;
            case 6:
                if (obj instanceof T.w) {
                    ((T.w) obj).f(4);
                }
                ((p021i.B) this.f37j).a(obj);
                return p050s1.m.a;
            case 7:
                I1.d dVar = (I1.d) obj;
                F1.j.e(dVar, "it");
                CharSequence charSequence = (CharSequence) this.f37j;
                F1.j.e(charSequence, "<this>");
                return charSequence.subSequence(dVar.f1720h, dVar.f1721i + 1).toString();
            case 8:
                ((p052t0.D) this.f37j).V((O0.b) obj);
                return p050s1.m.a;
            case 9:
                S.k kVar = ((S.h) this.f37j).f2749c;
                return Boolean.valueOf(kVar != null ? kVar.d(obj) : true);
            case 10:
                T.t tVar = (T.t) this.f37j;
                if (!tVar.f2921h) {
                    synchronized (tVar.f2919f) {
                        T.s sVar2 = tVar.f2922i;
                        F1.j.b(sVar2);
                        Object obj2 = sVar2.f2904b;
                        F1.j.b(obj2);
                        int i5 = sVar2.f2906d;
                        p021i.v vVar = sVar2.f2905c;
                        if (vVar == null) {
                            vVar = new p021i.v();
                            sVar2.f2905c = vVar;
                            sVar2.f2908f.i(obj2, vVar);
                        }
                        sVar2.c(obj, i5, obj2, vVar);
                    }
                }
                return p050s1.m.a;
            case 11:
                ((U1.h) this.f37j).b();
                return p050s1.m.a;
            case 12:
                Y.d dVar2 = (Y.d) obj;
                if (!dVar2.f3044h.f3055t) {
                    return o0.f6860i;
                }
                Y.d dVar3 = dVar2.f3313v;
                o0 o0Var = o0.f6859h;
                if (dVar3 != null) {
                    I i6 = new I((F) this.f37j, 12);
                    if (i6.k(dVar3) == o0Var) {
                        AbstractC0534f.x(dVar3, i6);
                    }
                }
                dVar2.f3313v = null;
                dVar2.f3312u = null;
                return o0Var;
            case 13:
                p006c0.K k5 = (p006c0.K) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.f37j;
                k5.h(k5.g() * shadowGraphicsLayerElement.f4158b);
                k5.i(shadowGraphicsLayerElement.f4159c);
                k5.d(shadowGraphicsLayerElement.f4160d);
                k5.b(shadowGraphicsLayerElement.f4161e);
                k5.k(shadowGraphicsLayerElement.f4162f);
                return p050s1.m.a;
            case 14:
                p006c0.K k6 = (p006c0.K) obj;
                O o2 = (O) this.f37j;
                k6.e(o2.f4423u);
                k6.f(o2.f4424v);
                k6.a(o2.f4425w);
                float f4 = o2.f4426x;
                if (k6.f4396l != f4) {
                    k6.f4392h |= 8;
                    k6.f4396l = f4;
                }
                float f5 = o2.f4427y;
                if (k6.f4397m != f5) {
                    k6.f4392h |= 16;
                    k6.f4397m = f5;
                }
                k6.h(o2.f4428z);
                float f6 = o2.f4414A;
                if (k6.f4400q != f6) {
                    k6.f4392h |= 256;
                    k6.f4400q = f6;
                }
                float f7 = o2.f4415B;
                if (k6.f4401r != f7) {
                    k6.f4392h |= 512;
                    k6.f4401r = f7;
                }
                float f8 = o2.f4416C;
                if (k6.f4402s != f8) {
                    k6.f4392h |= 1024;
                    k6.f4402s = f8;
                }
                float f9 = o2.D;
                if (k6.f4403t != f9) {
                    k6.f4392h |= 2048;
                    k6.f4403t = f9;
                }
                k6.m(o2.E);
                k6.i(o2.f4417F);
                k6.d(o2.f4418G);
                if (!F1.j.a(null, null)) {
                    k6.f4392h |= 131072;
                }
                k6.b(o2.f4419H);
                k6.k(o2.f4420I);
                int i7 = o2.f4421J;
                if (!p006c0.I.o(k6.f4407x, i7)) {
                    k6.f4392h |= 32768;
                    k6.f4407x = i7;
                }
                return p050s1.m.a;
            case 15:
                p019h0.C c2 = (p019h0.C) obj;
                C0338c c0338c = (C0338c) this.f37j;
                c0338c.g(c2);
                E1.c cVar = c0338c.f4715i;
                if (cVar != null) {
                    cVar.k(c2);
                }
                return p050s1.m.a;
            case 16:
                W0 w2 = (W0) ((C0370p) this.f37j).f5077d.e(obj);
                return new O0.j(w2 != null ? ((O0.j) w2.getValue()).a : 0L);
            case 17:
                p030l.r rVar = (p030l.r) obj;
                float f10 = rVar.f5298b;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                if (f10 > 1.0f) {
                    f10 = 1.0f;
                }
                float f11 = rVar.f5299c;
                if (f11 < -0.5f) {
                    f11 = -0.5f;
                }
                if (f11 > 0.5f) {
                    f11 = 0.5f;
                }
                float f12 = rVar.f5300d;
                float f13 = f12 >= -0.5f ? f12 : -0.5f;
                float f14 = f13 > 0.5f ? 0.5f : f13;
                float f15 = rVar.a;
                float f16 = f15 < 0.0f ? 0.0f : f15;
                return new C0316s(C0316s.a(p006c0.I.b(f10, f11, f14, f16 <= 1.0f ? f16 : 1.0f, p008d0.d.f4524t), (p008d0.c) this.f37j));
            case 18:
                return new C0204a((k0) this.f37j, i4);
            case 19:
                Z.c cVar2 = (Z.c) obj;
                C0415s c0415s = (C0415s) this.f37j;
                if (cVar2.g() * c0415s.f5556x < 0.0f || p003b0.f.c(cVar2.f3904h.c()) <= 0.0f) {
                    return cVar2.a(C0414q.f5541j);
                }
                float f17 = 2;
                float fMin = Math.min(O0.e.a(c0415s.f5556x, 0.0f) ? 1.0f : (float) Math.ceil(cVar2.g() * c0415s.f5556x), (float) Math.ceil(p003b0.f.c(cVar2.f3904h.c()) / f17));
                float f18 = fMin / f17;
                long jV = S1.b.v(f18, f18);
                long jY = S1.b.y(p003b0.f.d(cVar2.f3904h.c()) - fMin, p003b0.f.b(cVar2.f3904h.c()) - fMin);
                float f19 = fMin * f17;
                boolean z3 = f19 > p003b0.f.c(cVar2.f3904h.c());
                p006c0.F fC = c0415s.f5558z.c(cVar2.f3904h.c(), cVar2.f3904h.getLayoutDirection(), cVar2);
                if (!(fC instanceof p006c0.C)) {
                    if (!(fC instanceof p006c0.E)) {
                        if (!(fC instanceof p006c0.D)) {
                            throw new C0183q();
                        }
                        AbstractC0313o abstractC0313o = c0415s.f5557y;
                        long j2 = z3 ? 0L : jV;
                        if (z3) {
                            jY = cVar2.f3904h.c();
                        }
                        return cVar2.a(new p027k.D(abstractC0313o, j2, jY, z3 ? p010e0.g.a : new p010e0.h(fMin, 0.0f, 0, 0, 30), 1));
                    }
                    AbstractC0313o abstractC0313o2 = c0415s.f5557y;
                    p003b0.e eVar = ((p006c0.E) fC).a;
                    if (S1.a.D(eVar)) {
                        return cVar2.a(new p033m.r(z3, abstractC0313o2, eVar.f4372e, f18, fMin, jV, jY, new p010e0.h(fMin, 0.0f, 0, 0, 30)));
                    }
                    if (c0415s.f5555w == null) {
                        c0415s.f5555w = new C0413p();
                    }
                    C0413p c0413p = c0415s.f5555w;
                    F1.j.b(c0413p);
                    p006c0.G gH = c0413p.f5540d;
                    if (gH == null) {
                        gH = p006c0.I.h();
                        c0413p.f5540d = gH;
                    }
                    C0307i c0307i = (C0307i) gH;
                    c0307i.e();
                    p006c0.G.b(c0307i, eVar);
                    if (!z3) {
                        p006c0.G gH2 = p006c0.I.h();
                        p006c0.G.b(gH2, new p003b0.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, S0.h.Q(fMin, eVar.f4372e), S0.h.Q(fMin, eVar.f4373f), S0.h.Q(fMin, eVar.f4374g), S0.h.Q(fMin, eVar.f4375h)));
                        c0307i.d(c0307i, gH2, 0);
                    }
                    return cVar2.a(new C0034x(c0307i, 26, abstractC0313o2));
                }
                AbstractC0313o abstractC0313o3 = c0415s.f5557y;
                p006c0.C c3 = (p006c0.C) fC;
                if (z3) {
                    return cVar2.a(new C0034x(c3, 25, abstractC0313o3));
                }
                if (abstractC0313o3 instanceof P) {
                    long j3 = ((P) abstractC0313o3).a;
                    c0310l = new C0310l(j3, 5, C0311m.a.a(j3, 5));
                    i2 = 1;
                } else {
                    c0310l = null;
                    i2 = 0;
                }
                p006c0.G g2 = c3.a;
                p003b0.d dVarC = ((C0307i) g2).c();
                if (c0415s.f5555w == null) {
                    c0415s.f5555w = new C0413p();
                }
                C0413p c0413p2 = c0415s.f5555w;
                F1.j.b(c0413p2);
                p006c0.G gH3 = c0413p2.f5540d;
                if (gH3 == null) {
                    gH3 = p006c0.I.h();
                    c0413p2.f5540d = gH3;
                }
                C0307i c0307i2 = (C0307i) gH3;
                c0307i2.e();
                p006c0.G.a(gH3, dVarC);
                c0307i2.d(c0307i2, g2, 0);
                F1.u uVar = new F1.u();
                long jD = K1.j.d((int) Math.ceil(dVarC.d()), (int) Math.ceil(dVarC.c()));
                C0413p c0413p3 = c0415s.f5555w;
                F1.j.b(c0413p3);
                C0304f c0304fF = c0413p3.a;
                InterfaceC0315q interfaceC0315qA = c0413p3.f5538b;
                p006c0.A a = c0304fF != null ? new p006c0.A(c0304fF.a()) : null;
                if (a == null ? false : p006c0.A.a(a.a, 0)) {
                    z2 = true;
                } else {
                    p006c0.A a2 = c0304fF != null ? new p006c0.A(c0304fF.a()) : null;
                    if ((a2 instanceof p006c0.A) && i2 == a2.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (c0304fF == null || interfaceC0315qA == null) {
                    c0304fF = p006c0.I.f((int) (jD >> 32), (int) (4294967295L & jD), i2);
                    c0413p3.a = c0304fF;
                    interfaceC0315qA = p006c0.I.a(c0304fF);
                    c0413p3.f5538b = interfaceC0315qA;
                } else {
                    float fD = p003b0.f.d(cVar2.f3904h.c());
                    Bitmap bitmap = c0304fF.a;
                    if (fD > bitmap.getWidth() || p003b0.f.b(cVar2.f3904h.c()) > bitmap.getHeight() || !z2) {
                        c0304fF = p006c0.I.f((int) (jD >> 32), (int) (4294967295L & jD), i2);
                        c0413p3.a = c0304fF;
                        interfaceC0315qA = p006c0.I.a(c0304fF);
                        c0413p3.f5538b = interfaceC0315qA;
                    }
                }
                p010e0.b bVar = c0413p3.f5539c;
                if (bVar == null) {
                    bVar = new p010e0.b();
                    c0413p3.f5539c = bVar;
                }
                long jS = K1.j.S(jD);
                O0.k layoutDirection = cVar2.f3904h.getLayoutDirection();
                p010e0.a aVar = bVar.f4585h;
                O0.b bVar2 = aVar.a;
                O0.k kVar2 = aVar.f4582b;
                InterfaceC0315q interfaceC0315q = aVar.f4583c;
                long j4 = aVar.f4584d;
                aVar.a = cVar2;
                aVar.f4582b = layoutDirection;
                aVar.f4583c = interfaceC0315qA;
                aVar.f4584d = jS;
                interfaceC0315qA.k();
                p010e0.d.j0(bVar, C0316s.f4444b, 0L, jS, 58);
                float f20 = -dVarC.a;
                float f21 = -dVarC.f4366b;
                I0.n nVar = bVar.f4586i;
                ((F) nVar.a).E(f20, f21);
                try {
                    p010e0.d.n(bVar, c3.a, abstractC0313o3, 0.0f, new p010e0.h(f19, 0.0f, 0, 0, 30), 52);
                    float f22 = 1;
                    float fD2 = (p003b0.f.d(bVar.c()) + f22) / p003b0.f.d(bVar.c());
                    float fB = (p003b0.f.b(bVar.c()) + f22) / p003b0.f.b(bVar.c());
                    long jP = bVar.P();
                    long jH = nVar.h();
                    nVar.d().k();
                    C0304f c0304f = c0304fF;
                    try {
                        ((F) nVar.a).B(fD2, fB, jP);
                        p010e0.d.n(bVar, gH3, abstractC0313o3, 0.0f, null, 28);
                        nVar.d().c();
                        nVar.p(jH);
                        ((F) nVar.a).E(-f20, -f21);
                        interfaceC0315qA.c();
                        aVar.a = bVar2;
                        aVar.f4582b = kVar2;
                        aVar.f4583c = interfaceC0315q;
                        aVar.f4584d = j4;
                        c0304f.a.prepareToDraw();
                        uVar.f805h = c0304f;
                        return cVar2.a(new C0.n(dVarC, uVar, jD, c0310l));
                    } catch (Throwable th3) {
                        nVar.d().c();
                        nVar.p(jH);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    ((F) nVar.a).E(-f20, -f21);
                    throw th4;
                }
            case 20:
                long j5 = ((p003b0.c) obj).a;
                C0419w c0419w = (C0419w) this.f37j;
                if (c0419w.f5569A) {
                    c0419w.f5570B.b();
                }
                return p050s1.m.a;
            case 21:
                float fFloatValue = ((Number) obj).floatValue();
                n0 n0Var = (n0) this.f37j;
                float fG = n0Var.a.g() + fFloatValue + n0Var.f5523e;
                float fS = K1.j.s(fG, 0.0f, n0Var.f5522d.g());
                boolean z4 = !(fG == fS);
                C0129k0 c0129k0 = n0Var.a;
                float fG2 = fS - c0129k0.g();
                int iRound = Math.round(fG2);
                c0129k0.h(c0129k0.g() + iRound);
                n0Var.f5523e = fG2 - iRound;
                if (z4) {
                    fFloatValue = fG2;
                }
                return Float.valueOf(fFloatValue);
            case 22:
                ((p036n.o) this.f37j).a.setValue(new p036n.m(((p003b0.c) obj).a));
                return p050s1.m.a;
            case 23:
                Throwable th5 = (Throwable) obj;
                p037n0.D d4 = (p037n0.D) this.f37j;
                InterfaceC0172f interfaceC0172f = d4.f5671j;
                if (interfaceC0172f != null) {
                    interfaceC0172f.C(th5);
                }
                d4.f5671j = null;
                return p050s1.m.a;
            case 24:
                ((C0454m0) this.f37j).f6022L.f5999z = (p046r0.r) obj;
                return p050s1.m.a;
            case 25:
                long j6 = ((p003b0.c) obj).a;
                C0469u0 c0469u0 = (C0469u0) this.f37j;
                return new p003b0.c(C0469u0.a(c0469u0, c0469u0.f6069h, j6, c0469u0.f6068g));
            case 26:
                float f23 = -((Number) obj).floatValue();
                p048s.x xVar = (p048s.x) this.f37j;
                if ((f23 < 0.0f && !xVar.a()) || (f23 > 0.0f && !xVar.e())) {
                    f2 = 0.0f;
                } else {
                    if (Math.abs(xVar.f6471h) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + xVar.f6471h).toString());
                    }
                    float f24 = xVar.f6471h + f23;
                    xVar.f6471h = f24;
                    if (Math.abs(f24) > 0.5f) {
                        p048s.o oVar = (p048s.o) xVar.f6469f.getValue();
                        float f25 = xVar.f6471h;
                        int iRound2 = Math.round(f25);
                        p048s.o oVar2 = xVar.f6466c;
                        boolean zF = oVar.f(iRound2, !xVar.f6465b);
                        if (zF && oVar2 != null) {
                            zF = oVar2.f(iRound2, true);
                        }
                        if (zF) {
                            xVar.f(oVar, xVar.f6465b, true);
                            xVar.f6484v.setValue(p050s1.m.a);
                            xVar.h(f25 - xVar.f6471h, oVar);
                        } else {
                            p052t0.D d5 = xVar.f6474k;
                            if (d5 != null) {
                                d5.l();
                            }
                            xVar.h(f25 - xVar.f6471h, xVar.g());
                        }
                    }
                    if (Math.abs(xVar.f6471h) > 0.5f) {
                        f23 -= xVar.f6471h;
                        xVar.f6471h = 0.0f;
                    }
                    f2 = f23;
                }
                return Float.valueOf(-f2);
            case 27:
                float f26 = -((Number) obj).floatValue();
                p051t.x xVar2 = (p051t.x) this.f37j;
                if ((f26 >= 0.0f || xVar2.a()) && (f26 <= 0.0f || xVar2.e())) {
                    if (Math.abs(xVar2.f6620e) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + xVar2.f6620e).toString());
                    }
                    float f27 = xVar2.f6620e + f26;
                    xVar2.f6620e = f27;
                    if (Math.abs(f27) > 0.5f) {
                        p051t.n nVar2 = (p051t.n) xVar2.f6618c.getValue();
                        float f28 = xVar2.f6620e;
                        int iO = H1.a.O(f28);
                        if (nVar2.f6562e) {
                            d2 = xVar2.f6623h;
                            if (d2 != null) {
                                d2.l();
                            }
                            xVar2.h(f28 - xVar2.f6620e, xVar2.g());
                        } else {
                            List list = nVar2.f6564g;
                            if (list.isEmpty() || (pVar = nVar2.a) == null || (i3 = nVar2.f6559b - iO) < 0 || i3 >= pVar.f6595h) {
                                d2 = xVar2.f6623h;
                                if (d2 != null) {
                                    d2.l();
                                }
                                xVar2.h(f28 - xVar2.f6620e, xVar2.g());
                            } else {
                                p051t.o oVar3 = (p051t.o) p053t1.l.k0(list);
                                p051t.o oVar4 = (p051t.o) p053t1.l.p0(list);
                                oVar3.getClass();
                                oVar4.getClass();
                                int i8 = nVar2.f6566i;
                                int i9 = nVar2.f6565h;
                                N n2 = nVar2.f6568k;
                                if (iO >= 0 ? Math.min(i9 - S0.h.D(oVar3, n2), i8 - S0.h.D(oVar4, n2)) <= iO : Math.min((S0.h.D(oVar3, n2) + oVar3.f6584n) - i9, (S0.h.D(oVar4, n2) + oVar4.f6584n) - i8) <= (-iO)) {
                                    d2 = xVar2.f6623h;
                                    if (d2 != null) {
                                        d2.l();
                                    }
                                    xVar2.h(f28 - xVar2.f6620e, xVar2.g());
                                } else {
                                    nVar2.f6559b -= iO;
                                    int size = list.size();
                                    for (int i10 = 0; i10 < size; i10++) {
                                        p051t.o oVar5 = (p051t.o) list.get(i10);
                                        oVar5.getClass();
                                        long j7 = oVar5.f6586q;
                                        boolean z5 = oVar5.f6573c;
                                        oVar5.f6586q = H1.a.b(z5 ? (int) (j7 >> 32) : ((int) (j7 >> 32)) + iO, z5 ? ((int) (j7 & 4294967295L)) + iO : (int) (j7 & 4294967295L));
                                        int size2 = oVar5.f6577g.size();
                                        for (int i11 = 0; i11 < size2; i11++) {
                                            oVar5.f6580j.a(i11, oVar5.f6572b);
                                        }
                                    }
                                    nVar2.f6561d = iO;
                                    if (!nVar2.f6560c && iO > 0) {
                                        nVar2.f6560c = true;
                                    }
                                    xVar2.f(nVar2, true);
                                    xVar2.p.setValue(p050s1.m.a);
                                    xVar2.h(f28 - xVar2.f6620e, nVar2);
                                }
                            }
                        }
                    }
                    if (Math.abs(xVar2.f6620e) > 0.5f) {
                        f26 -= xVar2.f6620e;
                        xVar2.f6620e = 0.0f;
                    }
                    f3 = f26;
                }
                return Float.valueOf(-f3);
            case 28:
                InterfaceC0529a interfaceC0529a = (InterfaceC0529a) obj;
                if (interfaceC0529a.v()) {
                    if (interfaceC0529a.a().f6669b) {
                        interfaceC0529a.t();
                    }
                    Iterator it = interfaceC0529a.a().f6676i.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        p052t0.E e2 = (p052t0.E) this.f37j;
                        if (zHasNext) {
                            Map.Entry entry = (Map.Entry) it.next();
                            p052t0.E.a(e2, (C0516n) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC0529a.F());
                        } else {
                            Z z6 = interfaceC0529a.F().f6806v;
                            F1.j.b(z6);
                            while (!z6.equals(e2.a.F())) {
                                for (C0516n c0516n : e2.c(z6).keySet()) {
                                    p052t0.E.a(e2, c0516n, e2.d(z6, c0516n), z6);
                                }
                                z6 = z6.f6806v;
                                F1.j.b(z6);
                            }
                        }
                    }
                }
                return p050s1.m.a;
            default:
                ((L.d) this.f37j).b((V.m) obj);
                return Boolean.TRUE;
        }
    }
}
