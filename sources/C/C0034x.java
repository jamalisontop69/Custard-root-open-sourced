package C;

import G.AbstractC0062a0;
import G.AbstractC0064b0;
import G.C0;
import I0.C0100a;
import I0.C0105f;
import I0.C0106g;
import I0.C0107h;
import J.C0111b0;
import J.C0120g;
import J.C0122h;
import J.C0135n0;
import J.C0151w;
import J.D0;
import J.EnumC0154x0;
import J.W0;
import J.X0;
import M1.EnumC0191z;
import M1.InterfaceC0172f;
import M1.InterfaceC0190y;
import Y1.C0250n;
import android.content.ClipDescription;
import android.graphics.Typeface;
import java.util.concurrent.CancellationException;
import p006c0.AbstractC0313o;
import p006c0.C0312n;
import p006c0.InterfaceC0317t;
import p027k.C0369o;
import p027k.C0370p;
import p030l.AbstractC0377e;
import p030l.C0384l;
import p030l.j0;
import p030l.k0;
import p030l.o0;
import p030l.p0;
import p039o.C0443h;
import p039o.C0454m0;
import p039o.C0468u;
import p052t0.AbstractC0534f;
import p055u0.AbstractC0596i0;
import p055u0.C0593h;
import p055u0.InterfaceC0588e0;
import p055u0.M0;
import p066y.C0639j;

/* JADX INFO: renamed from: C.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0034x extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f438k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0034x(H.g gVar) {
        super(1);
        this.f436i = 20;
        o0 o0Var = p0.a;
        this.f437j = gVar;
        this.f438k = o0Var;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x043c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x043d  */
    /* JADX WARN: Code duplicated, block: B:216:0x05ab  */
    @Override // E1.c
    public final Object k(Object obj) {
        boolean z2;
        InterfaceC0588e0 interfaceC0588e0;
        Typeface typefaceH;
        String strConcat;
        switch (this.f436i) {
            case 0:
                p037n0.s sVar = (p037n0.s) obj;
                if (((A.F) this.f437j).u(sVar.f5717c, (r) this.f438k)) {
                    sVar.a();
                }
                return p050s1.m.a;
            case 1:
                p036n.j jVar = (p036n.j) obj;
                Y y2 = (Y) this.f437j;
                r rVar = y2.f329f;
                boolean z3 = !C0.J.b(y2.l().f1717b);
                C0135n0 c0135n0 = y2.f334k;
                boolean z4 = z3 && ((Boolean) c0135n0.getValue()).booleanValue();
                C0639j c0639j = new C0639j(1);
                p036n.o oVar = (p036n.o) this.f438k;
                p036n.j.b(jVar, c0639j, z4, new c0(oVar, y2, 0));
                p036n.j.b(jVar, new C0639j(2), z3, new c0(oVar, y2, 1));
                if (!((Boolean) c0135n0.getValue()).booleanValue() || (interfaceC0588e0 = y2.f330g) == null) {
                    z2 = false;
                } else {
                    ClipDescription primaryClipDescription = ((C0593h) interfaceC0588e0).a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                p036n.j.b(jVar, new C0639j(3), z2, new c0(oVar, y2, 2));
                p036n.j.b(jVar, new C0639j(4), C0.J.c(y2.l().f1717b) != y2.l().a.a.length(), new c0(oVar, y2, 3));
                return p050s1.m.a;
            case 2:
                p052t0.F f2 = (p052t0.F) obj;
                long j2 = ((p003b0.f) ((E1.a) this.f437j).b()).a;
                float fD = p003b0.f.d(j2);
                if (fD > 0.0f) {
                    float fT0 = f2.t0(AbstractC0064b0.a);
                    float fT1 = f2.t0(((p045r.J) this.f438k).a(f2.getLayoutDirection())) - fT0;
                    float f3 = 2;
                    float fD2 = (fT0 * f3) + fD + fT1;
                    O0.k layoutDirection = f2.getLayoutDirection();
                    int[] iArr = AbstractC0062a0.a;
                    int i2 = iArr[layoutDirection.ordinal()];
                    p010e0.b bVar = f2.f6678h;
                    float fD3 = i2 == 1 ? p003b0.f.d(bVar.c()) - fD2 : K1.j.p(fT1, 0.0f);
                    if (iArr[f2.getLayoutDirection().ordinal()] == 1) {
                        fD2 = p003b0.f.d(bVar.c()) - K1.j.p(fT1, 0.0f);
                    }
                    float f4 = fD2;
                    float fB = p003b0.f.b(j2);
                    float f5 = (-fB) / f3;
                    float f6 = fB / f3;
                    I0.n nVar = bVar.f4586i;
                    long jH = nVar.h();
                    nVar.d().k();
                    try {
                        ((I0.n) ((A.F) nVar.a).f23i).d().p(fD3, f5, f4, f6, 0);
                        f2.a();
                    } finally {
                        nVar.d().c();
                        nVar.p(jH);
                    }
                } else {
                    f2.a();
                }
                return p050s1.m.a;
            case 3:
                p006c0.I.m((p010e0.d) obj, (p006c0.F) this.f437j, ((InterfaceC0317t) this.f438k).a());
                return p050s1.m.a;
            case 4:
                Z.c cVar = (Z.c) obj;
                return cVar.a(new C0111b0(3, new C0034x(((p006c0.N) this.f437j).c(cVar.f3904h.c(), cVar.f3904h.getLayoutDirection(), cVar), 3, (C0) ((InterfaceC0317t) this.f438k))));
            case 5:
                H0.f fVar = (H0.f) this.f437j;
                fVar.f1430d.getClass();
                H0.s sVar2 = (H0.s) this.f438k;
                H0.r rVar2 = sVar2.a;
                A.F f7 = fVar.f1431e;
                f7.getClass();
                H0.r rVar3 = sVar2.a;
                boolean z5 = rVar3 == null ? true : rVar3 instanceof H0.c;
                H0.a aVar = (H0.a) f7.f23i;
                H0.t tVar = null;
                int i3 = sVar2.f1444c;
                H0.l lVar = sVar2.f1443b;
                if (!z5) {
                    if (rVar3 instanceof H0.n) {
                        aVar.getClass();
                        typefaceH = H0.a.h(((H0.n) rVar3).f1439d, lVar, i3);
                    }
                    if (tVar != null) {
                        return tVar;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                aVar.getClass();
                typefaceH = H0.a.h(null, lVar, i3);
                tVar = new H0.t(typefaceH, true);
                if (tVar != null) {
                    return tVar;
                }
                throw new IllegalStateException("Could not load font");
            case 6:
                H0.t tVar2 = (H0.t) obj;
                A.z zVar = (A.z) this.f437j;
                H0.a aVar2 = (H0.a) zVar.f88i;
                H0.s sVar3 = (H0.s) this.f438k;
                synchronized (aVar2) {
                    try {
                        if (tVar2.a()) {
                            ((G0.b) zVar.f89j).b(sVar3, tVar2);
                        } else {
                            ((G0.b) zVar.f89j).c(sVar3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return p050s1.m.a;
            case 7:
                I0.i iVar = (I0.i) obj;
                String str = ((I0.i) this.f437j) == iVar ? " > " : "   ";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                ((A.z) this.f438k).getClass();
                if (iVar instanceof C0100a) {
                    StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    C0100a c0100a = (C0100a) iVar;
                    sb2.append(c0100a.a.a.length());
                    sb2.append(", newCursorPosition=");
                    strConcat = B.j.i(sb2, c0100a.f1668b, ')');
                } else if (iVar instanceof I0.x) {
                    StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
                    I0.x xVar = (I0.x) iVar;
                    sb3.append(xVar.a.a.length());
                    sb3.append(", newCursorPosition=");
                    strConcat = B.j.i(sb3, xVar.f1715b, ')');
                } else if ((iVar instanceof I0.w) || (iVar instanceof C0106g) || (iVar instanceof C0107h) || (iVar instanceof I0.y)) {
                    strConcat = iVar.toString();
                } else if (iVar instanceof I0.k) {
                    ((I0.k) iVar).getClass();
                    strConcat = "FinishComposingTextCommand()";
                } else if (iVar instanceof C0105f) {
                    ((C0105f) iVar).getClass();
                    strConcat = "DeleteAllCommand()";
                } else {
                    String strB = F1.v.a(iVar.getClass()).b();
                    if (strB == null) {
                        strB = "{anonymous EditCommand}";
                    }
                    strConcat = "Unknown EditCommand: ".concat(strB);
                }
                sb.append(strConcat);
                return sb.toString();
            case 8:
                C0122h c0122h = (C0122h) this.f437j;
                Object obj2 = c0122h.f1912i;
                C0120g c0120g = (C0120g) this.f438k;
                synchronized (obj2) {
                    c0122h.f1914k.remove(c0120g);
                    if (c0122h.f1914k.isEmpty()) {
                        c0122h.f1916m.set(0);
                    }
                    break;
                }
                return p050s1.m.a;
            case 9:
                J.V v2 = (J.V) this.f437j;
                Object obj3 = v2.a;
                InterfaceC0172f interfaceC0172f = (InterfaceC0172f) this.f438k;
                synchronized (obj3) {
                    v2.f1880b.remove(interfaceC0172f);
                }
                return p050s1.m.a;
            case 10:
                Throwable th2 = (Throwable) obj;
                D0 d2 = (D0) this.f437j;
                Object obj4 = d2.f1756b;
                Throwable th3 = (Throwable) this.f438k;
                synchronized (obj4) {
                    if (th3 == null) {
                        th3 = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                S1.a.o(th3, th2);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    d2.f1758d = th3;
                    P1.K k2 = d2.f1771r;
                    EnumC0154x0 enumC0154x0 = EnumC0154x0.f2034h;
                    k2.getClass();
                    k2.j(null, enumC0154x0);
                }
                return p050s1.m.a;
            case 11:
                ((C0151w) this.f437j).A(obj);
                p021i.B b2 = (p021i.B) this.f438k;
                if (b2 != null) {
                    b2.a(obj);
                }
                return p050s1.m.a;
            case 12:
                ((N1.d) this.f437j).f2342j.removeCallbacks((Runnable) this.f438k);
                return p050s1.m.a;
            case 13:
                ((p052t0.D) this.f437j).Z(((V.o) obj).g((V.o) this.f438k));
                return p050s1.m.a;
            case 14:
                S0.z zVar2 = (S0.z) this.f437j;
                zVar2.setPositionProvider((S0.B) this.f438k);
                zVar2.l();
                return new S0.j();
            case 15:
                p046r0.O.i((p046r0.O) obj, (p046r0.P) this.f437j, ((C0312n) this.f438k).f4442u);
                return p050s1.m.a;
            case 16:
                p046r0.O.i((p046r0.O) obj, (p046r0.P) this.f437j, ((p006c0.O) this.f438k).f4422K);
                return p050s1.m.a;
            case 17:
                p046r0.O o2 = (p046r0.O) obj;
                float fG = ((p027k.w) this.f438k).f5086c.g();
                o2.getClass();
                long jB = H1.a.b(0, 0);
                p046r0.P p = (p046r0.P) this.f437j;
                p046r0.O.a(o2, p);
                p.c0(O0.h.c(jB, p.f6278l), fG, null);
                return p050s1.m.a;
            case 18:
                p030l.f0 f0Var = (p030l.f0) obj;
                C0370p c0370p = (C0370p) this.f437j;
                W0 w2 = (W0) c0370p.f5077d.e(f0Var.a());
                long j3 = w2 != null ? ((O0.j) w2.getValue()).a : 0L;
                W0 w3 = (W0) c0370p.f5077d.e(f0Var.c());
                long j4 = w3 != null ? ((O0.j) w3.getValue()).a : 0L;
                p027k.O o3 = (p027k.O) ((C0369o) this.f438k).f5073c.getValue();
                if (o3 != null) {
                    p030l.C c2 = (p030l.C) o3.f5022b.i(new O0.j(j3), new O0.j(j4));
                    if (c2 != null) {
                        return c2;
                    }
                }
                return AbstractC0377e.l(0.0f, null, 7);
            case 19:
                p030l.K k3 = (p030l.K) this.f437j;
                L.d dVar = k3.a;
                p030l.H h2 = (p030l.H) this.f438k;
                dVar.b(h2);
                k3.f5122b.setValue(Boolean.TRUE);
                return new C0250n(k3, 1, h2);
            case 20:
                C0384l c0384l = (C0384l) obj;
                ((E1.e) this.f437j).i(c0384l.f5272e.getValue(), ((o0) this.f438k).f5286b.k(c0384l.f5273f));
                return p050s1.m.a;
            case 21:
                M1.A.p((InterfaceC0190y) this.f437j, null, EnumC0191z.f2288k, new p030l.i0((k0) this.f438k, null), 1);
                return new j0();
            case 22:
                k0 k0Var = (k0) this.f437j;
                T.q qVar = k0Var.f5267j;
                k0 k0Var2 = (k0) this.f438k;
                qVar.add(k0Var2);
                return new C0250n(k0Var, 2, k0Var2);
            case 23:
                return new C0250n((k0) this.f437j, 3, (p030l.e0) this.f438k);
            case 24:
                k0 k0Var3 = (k0) this.f437j;
                T.q qVar2 = k0Var3.f5266i;
                p030l.h0 h0Var = (p030l.h0) this.f438k;
                qVar2.add(h0Var);
                return new C0250n(k0Var3, 4, h0Var);
            case 25:
                p052t0.F f8 = (p052t0.F) obj;
                f8.a();
                p010e0.d.n(f8, ((p006c0.C) this.f437j).a, (AbstractC0313o) this.f438k, 0.0f, null, 60);
                return p050s1.m.a;
            case 26:
                p052t0.F f9 = (p052t0.F) obj;
                f9.a();
                p010e0.d.n(f9, (p006c0.G) this.f437j, (AbstractC0313o) this.f438k, 0.0f, null, 60);
                return p050s1.m.a;
            case 27:
                ((p044q.j) this.f437j).b((p044q.i) this.f438k);
                return p050s1.m.a;
            case 28:
                ((p037n0.h) this.f437j).a.m((C0443h) this.f438k);
                return p050s1.m.a;
            default:
                p040o0.b bVar2 = (p040o0.b) this.f437j;
                S1.a.n(bVar2, (p037n0.s) obj);
                X0 x2 = AbstractC0596i0.f7274q;
                C0454m0 c0454m0 = (C0454m0) this.f438k;
                float f10 = ((M0) AbstractC0534f.i(c0454m0, x2)).f();
                long jD = H1.a.d(f10, f10);
                if (O0.o.b(jD) <= 0.0f || O0.o.c(jD) <= 0.0f) {
                    S1.b.Y("maximumVelocity should be a positive value. You specified=" + ((Object) O0.o.f(jD)));
                    throw null;
                }
                float fB2 = O0.o.b(jD);
                p020h1.q qVar3 = bVar2.a;
                float fB3 = qVar3.b(fB2);
                float fC = O0.o.c(jD);
                p020h1.q qVar4 = bVar2.f6102b;
                long jD2 = H1.a.d(fB3, qVar4.b(fC));
                p040o0.a[] aVarArr = (p040o0.a[]) qVar3.f4861e;
                p053t1.k.a0(aVarArr, 0, aVarArr.length);
                qVar3.f4860d = 0;
                p040o0.a[] aVarArr2 = (p040o0.a[]) qVar4.f4861e;
                p053t1.k.a0(aVarArr2, 0, aVarArr2.length);
                qVar4.f4860d = 0;
                bVar2.f6103c = 0L;
                O1.g gVar = c0454m0.f6013A;
                if (gVar != null) {
                    gVar.y(new C0468u(H1.a.d(Float.isNaN(O0.o.b(jD2)) ? 0.0f : O0.o.b(jD2), Float.isNaN(O0.o.c(jD2)) ? 0.0f : O0.o.c(jD2))));
                }
                return p050s1.m.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0034x(Object obj, int i2, Object obj2) {
        super(1);
        this.f436i = i2;
        this.f437j = obj;
        this.f438k = obj2;
    }
}
