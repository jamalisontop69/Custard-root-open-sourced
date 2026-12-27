package Y1;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import androidx.compose.foundation.layout.FillElement;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p006c0.C0316s;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0479b;
import p045r.C0499w;
import p045r.C0500x;
import p045r.InterfaceC0495s;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0267w implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Q f3832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f3834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.a f3835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f3836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f3837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.a f3838o;
    public final /* synthetic */ E1.f p;

    public /* synthetic */ C0267w(int i2, E1.a aVar, E1.a aVar2, E1.c cVar, R.a aVar3, Q q2, String str, String str2, boolean z2) {
        this.f3831h = i2;
        this.f3832i = q2;
        this.f3833j = cVar;
        this.f3834k = z2;
        this.f3835l = aVar;
        this.f3836m = str;
        this.f3837n = str2;
        this.f3838o = aVar2;
        this.p = aVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        Object obj4;
        J.r rVar;
        InterfaceC0116e interfaceC0116e;
        E1.c cVar;
        V.e eVar;
        p060w.a aVar;
        Q q2;
        ?? r15;
        E1.c cVar2;
        Object obj5;
        Object obj6;
        J.r rVar2;
        switch (this.f3831h) {
            case 0:
                androidx.compose.foundation.layout.b bVar = (androidx.compose.foundation.layout.b) obj;
                J.r rVar3 = (J.r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                F1.j.e(bVar, "$this$BoxWithConstraints");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= rVar3.g(bVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && rVar3.A()) {
                    rVar3.P();
                } else {
                    boolean z2 = Float.compare(bVar.b(), (float) 390) >= 0;
                    boolean z3 = Float.compare(bVar.b(), (float) 760) >= 0;
                    boolean z4 = Float.compare(bVar.b(), (float) 980) >= 0;
                    V.l lVar = V.l.f3043b;
                    FillElement fillElement = androidx.compose.foundation.layout.d.f4069c;
                    C0479b c0479b = AbstractC0488k.a;
                    V.f fVar = V.b.f3029q;
                    p045r.O oA = p045r.N.a(c0479b, fVar, rVar3, 0);
                    int i2 = rVar3.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar3.n();
                    V.o oVarD = V.a.d(rVar3, fillElement);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    InterfaceC0116e interfaceC0116e2 = rVar3.a;
                    if (!(interfaceC0116e2 instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar3.Y();
                    if (rVar3.f1963O) {
                        rVar3.m(c0542n);
                    } else {
                        rVar3.h0();
                    }
                    C0536h c0536h = C0537i.f6848e;
                    C0114d.T(c0536h, rVar3, oA);
                    C0536h c0536h2 = C0537i.f6847d;
                    C0114d.T(c0536h2, rVar3, interfaceC0142r0N);
                    C0536h c0536h3 = C0537i.f6849f;
                    if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i2))) {
                        B.j.m(i2, rVar3, i2, c0536h3);
                    }
                    C0536h c0536h4 = C0537i.f6846c;
                    C0114d.T(c0536h4, rVar3, oVarD);
                    rVar3.U(-1221509239);
                    V.e eVar2 = V.b.f3031s;
                    V.f fVar2 = V.b.f3030r;
                    Object obj7 = C0132m.a;
                    p060w.a aVar2 = p060w.a.f7469i;
                    H0.a aVar3 = p006c0.I.a;
                    V.f fVar3 = fVar;
                    Q q4 = this.f3832i;
                    E1.c cVar3 = this.f3833j;
                    if (z3) {
                        boolean z5 = z4;
                        V.o oVarG = androidx.compose.foundation.layout.c.g(S1.b.a0(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.j(z4 ? 184 : 94).g(androidx.compose.foundation.layout.d.f4068b), ((C0316s) e1.f3603k.getValue()).a, aVar3), S1.b.S(rVar3)), 10);
                        C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.g(6), V.b.f3032t, rVar3, 54);
                        int i3 = rVar3.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N2 = rVar3.n();
                        V.o oVarD2 = V.a.d(rVar3, oVarG);
                        if (!(interfaceC0116e2 instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar3.Y();
                        if (rVar3.f1963O) {
                            rVar3.m(c0542n);
                        } else {
                            rVar3.h0();
                        }
                        C0114d.T(c0536h, rVar3, c0499wA);
                        C0114d.T(c0536h2, rVar3, interfaceC0142r0N2);
                        if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i3))) {
                            B.j.m(i3, rVar3, i3, c0536h3);
                        }
                        C0114d.T(c0536h4, rVar3, oVarD2);
                        V.o oVarB = androidx.compose.foundation.layout.d.b(lVar, 56);
                        p045r.O oA2 = p045r.N.a(AbstractC0488k.g(9), fVar2, rVar3, 54);
                        int i4 = rVar3.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N3 = rVar3.n();
                        V.o oVarD3 = V.a.d(rVar3, oVarB);
                        if (!(interfaceC0116e2 instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar3.Y();
                        if (rVar3.f1963O) {
                            rVar3.m(c0542n);
                        } else {
                            rVar3.h0();
                        }
                        C0114d.T(c0536h, rVar3, oA2);
                        C0114d.T(c0536h2, rVar3, interfaceC0142r0N3);
                        if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i4))) {
                            B.j.m(i4, rVar3, i4, c0536h3);
                        }
                        C0114d.T(c0536h4, rVar3, oVarD3);
                        S0.h.b(0, rVar3);
                        rVar3.U(-837180866);
                        if (z5) {
                            obj6 = obj7;
                            G.G0.b("Tiramisu", null, 0L, p031l0.c.D(19), null, H0.l.f1437m, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar3, 199686, 0, 131030);
                            rVar2 = rVar3;
                        } else {
                            obj6 = obj7;
                            rVar2 = rVar3;
                        }
                        r15 = 0;
                        rVar2.r(false);
                        rVar2.r(true);
                        G.p0.c(null, 0.0f, C0316s.b(0.5f, ((C0316s) e1.f3600h.getValue()).a), rVar2, 0);
                        p060w.a aVar4 = aVar2;
                        V.o oVarA = A0.j.a(lVar, false, aVar4);
                        eVar = eVar2;
                        C0499w c0499wA2 = AbstractC0497u.a(AbstractC0488k.g(4), eVar, rVar2, 6);
                        int i5 = rVar2.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N4 = rVar2.n();
                        V.o oVarD4 = V.a.d(rVar2, oVarA);
                        InterfaceC0116e interfaceC0116e3 = interfaceC0116e2;
                        if (!(interfaceC0116e3 instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar2.Y();
                        if (rVar2.f1963O) {
                            rVar2.m(c0542n);
                        } else {
                            rVar2.h0();
                        }
                        C0114d.T(c0536h, rVar2, c0499wA2);
                        C0114d.T(c0536h2, rVar2, interfaceC0142r0N4);
                        if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i5))) {
                            B.j.m(i5, rVar2, i5, c0536h3);
                        }
                        C0114d.T(c0536h4, rVar2, oVarD4);
                        rVar2.U(-837169935);
                        Q.f3445k.getClass();
                        for (final Q q5 : Q.f3446l) {
                            Q q6 = q4;
                            boolean z6 = q5 == q6;
                            FillElement fillElement2 = androidx.compose.foundation.layout.d.a;
                            rVar2.U(737367169);
                            final E1.c cVar4 = cVar3;
                            boolean zG = rVar2.g(cVar4) | rVar2.g(q5);
                            Object objK = rVar2.K();
                            Object obj8 = obj6;
                            if (zG || objK == obj8) {
                                final int i6 = 0;
                                objK = new E1.a() { // from class: Y1.s
                                    @Override // E1.a
                                    public final Object b() {
                                        switch (i6) {
                                            case 0:
                                                cVar4.k(q5);
                                                break;
                                            default:
                                                cVar4.k(q5);
                                                break;
                                        }
                                        return p050s1.m.a;
                                    }
                                };
                                rVar2.e0(objK);
                            }
                            rVar2.r(false);
                            S0.h.f(q5, z6, z5, fillElement2, false, (E1.a) objK, rVar2, 3072, 16);
                            interfaceC0116e3 = interfaceC0116e3;
                            obj6 = obj8;
                            aVar4 = aVar4;
                            cVar3 = cVar4;
                            q4 = q6;
                        }
                        interfaceC0116e = interfaceC0116e3;
                        aVar = aVar4;
                        obj4 = obj6;
                        q2 = q4;
                        cVar = cVar3;
                        rVar2.r(false);
                        rVar2.r(true);
                        rVar2.r(true);
                        rVar = rVar2;
                    } else {
                        obj4 = obj7;
                        fVar2 = fVar2;
                        rVar = rVar3;
                        interfaceC0116e = interfaceC0116e2;
                        cVar = cVar3;
                        aVar3 = aVar3;
                        eVar = eVar2;
                        aVar = aVar2;
                        fVar3 = fVar3;
                        q2 = q4;
                        r15 = 0;
                    }
                    rVar.r(r15);
                    V.o oVarA2 = p045r.P.a(1.0f);
                    C0499w c0499wA3 = AbstractC0497u.a(AbstractC0488k.f6210c, eVar, rVar, r15);
                    int i7 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N5 = rVar.n();
                    V.o oVarD5 = V.a.d(rVar, oVarA2);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n2 = C0537i.f6845b;
                    if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n2);
                    } else {
                        rVar.h0();
                    }
                    C0536h c0536h5 = C0537i.f6848e;
                    C0114d.T(c0536h5, rVar, c0499wA3);
                    C0536h c0536h6 = C0537i.f6847d;
                    C0114d.T(c0536h6, rVar, interfaceC0142r0N5);
                    C0536h c0536h7 = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i7))) {
                        B.j.m(i7, rVar, i7, c0536h7);
                    }
                    C0536h c0536h8 = C0537i.f6846c;
                    C0114d.T(c0536h8, rVar, oVarD5);
                    FillElement fillElement3 = androidx.compose.foundation.layout.d.a;
                    V.o oVarD6 = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.c.k(fillElement3, 16, 0.0f, 8, 0.0f, 10), 58, 0.0f, 2);
                    p045r.O oA3 = p045r.N.a(AbstractC0488k.g(10), fVar2, rVar, 54);
                    int i8 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N6 = rVar.n();
                    V.o oVarD7 = V.a.d(rVar, oVarD6);
                    if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n2);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h5, rVar, oA3);
                    C0114d.T(c0536h6, rVar, interfaceC0142r0N6);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i8))) {
                        B.j.m(i8, rVar, i8, c0536h7);
                    }
                    C0114d.T(c0536h8, rVar, oVarD7);
                    if (this.f3834k) {
                        rVar.U(-181851306);
                        G.p0.d(this.f3835l, null, false, null, null, J.a, rVar, 196608, 30);
                        rVar.r(r15);
                    } else {
                        if (z3) {
                            rVar.U(-181612110);
                        } else {
                            rVar.U(-837142789);
                            S0.h.b(r15, rVar);
                        }
                        rVar.r(r15);
                    }
                    V.o oVarA3 = p045r.P.a(1.0f);
                    rVar.U(-837139011);
                    Object objK2 = rVar.K();
                    if (objK2 == obj4) {
                        objK2 = new V1.C(5);
                        rVar.e0(objK2);
                    }
                    rVar.r(r15);
                    InterfaceC0116e interfaceC0116e4 = interfaceC0116e;
                    Object obj9 = obj4;
                    p060w.a aVar5 = aVar;
                    G.G0.b(this.f3836m, A0.j.a(oVarA3, r15, (E1.c) objK2), 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((G.M0) rVar.l(G.N0.a)).f935g, rVar, 0, 3120, 55292);
                    rVar.U(-837131467);
                    String str = this.f3837n;
                    if (str != null) {
                        long jD = str.equals("Rooted") ? F.a : e1.d();
                        rVar.U(-837127161);
                        E1.c cVar5 = cVar;
                        boolean zG2 = rVar.g(cVar5);
                        Object objK3 = rVar.K();
                        if (zG2 || objK3 == obj9) {
                            objK3 = new X1.f(cVar5, 2);
                            rVar.e0(objK3);
                        }
                        rVar.r(false);
                        obj5 = obj9;
                        cVar2 = cVar5;
                        G.y0.b((E1.a) objK3, null, false, p063x.e.a(12), C0316s.b(0.1f, jD), 0L, 0.0f, null, null, R.f.b(-1372041146, new C0265v(0, jD, str), rVar), rVar, 0, 998);
                    } else {
                        cVar2 = cVar;
                        obj5 = obj9;
                    }
                    rVar.r(false);
                    G.p0.d(this.f3838o, null, false, null, null, J.f3404b, rVar, 196608, 30);
                    rVar.r(true);
                    V.o oVarA4 = C0500x.a(fillElement3);
                    V.g gVar = V.b.f3021h;
                    p046r0.H hE = AbstractC0492o.e(gVar, false);
                    int i9 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N7 = rVar.n();
                    V.o oVarD8 = V.a.d(rVar, oVarA4);
                    if (!(interfaceC0116e4 instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n2);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(c0536h5, rVar, hE);
                    C0114d.T(c0536h6, rVar, interfaceC0142r0N7);
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i9))) {
                        B.j.m(i9, rVar, i9, c0536h7);
                    }
                    C0114d.T(c0536h8, rVar, oVarD8);
                    rVar.U(-837092166);
                    for (final Q q7 : Q.f3452s) {
                        FillElement fillElement4 = androidx.compose.foundation.layout.d.f4069c;
                        rVar.U(737443901);
                        final Q q8 = q2;
                        boolean zG3 = rVar.g(q7) | rVar.g(q8);
                        Object objK4 = rVar.K();
                        Object obj10 = obj5;
                        if (zG3 || objK4 == obj10) {
                            objK4 = new E1.f() { // from class: Y1.t
                                @Override // E1.f
                                public final Object g(Object obj11, Object obj12, Object obj13) {
                                    p046r0.J j2 = (p046r0.J) obj11;
                                    p046r0.G g2 = (p046r0.G) obj12;
                                    F1.j.e(j2, "$this$layout");
                                    F1.j.e(g2, "child");
                                    final p046r0.P pE = g2.e(((O0.a) obj13).a);
                                    int i10 = pE.f6274h;
                                    int i11 = pE.f6275i;
                                    final Q q9 = q7;
                                    final Q q10 = q8;
                                    return j2.x(i10, i11, p053t1.u.f6912h, new E1.c() { // from class: Y1.u
                                        @Override // E1.c
                                        public final Object k(Object obj14) {
                                            p046r0.O o2 = (p046r0.O) obj14;
                                            F1.j.e(o2, "$this$layout");
                                            if (q9 == q10) {
                                                p046r0.O.f(o2, pE, 0, 0);
                                            }
                                            return p050s1.m.a;
                                        }
                                    });
                                }
                            };
                            rVar.e0(objK4);
                        }
                        rVar.r(false);
                        V.o oVarB2 = androidx.compose.ui.layout.a.b(fillElement4, (E1.f) objK4);
                        p046r0.H hE2 = AbstractC0492o.e(gVar, false);
                        int i10 = rVar.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N8 = rVar.n();
                        V.o oVarD9 = V.a.d(rVar, oVarB2);
                        InterfaceC0538j.f6850e.getClass();
                        C0542n c0542n3 = C0537i.f6845b;
                        if (!(interfaceC0116e4 instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar.Y();
                        if (rVar.f1963O) {
                            rVar.m(c0542n3);
                        } else {
                            rVar.h0();
                        }
                        C0114d.T(C0537i.f6848e, rVar, hE2);
                        C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N8);
                        C0536h c0536h9 = C0537i.f6849f;
                        if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i10))) {
                            B.j.m(i10, rVar, i10, c0536h9);
                        }
                        C0114d.T(C0537i.f6846c, rVar, oVarD9);
                        this.p.g(q7, rVar, 0);
                        rVar.r(true);
                        q2 = q8;
                        obj5 = obj10;
                    }
                    Q q9 = q2;
                    Object obj11 = obj5;
                    rVar.r(false);
                    rVar.r(true);
                    rVar.U(929167149);
                    if (!z3) {
                        V.o oVarG2 = androidx.compose.foundation.layout.c.g(A0.j.a(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.d.a, ((C0316s) e1.f3603k.getValue()).a, aVar3), false, aVar5), 5);
                        p045r.O oA4 = p045r.N.a(AbstractC0488k.g(2), fVar3, rVar, 6);
                        int i11 = rVar.f1964P;
                        InterfaceC0142r0 interfaceC0142r0N9 = rVar.n();
                        V.o oVarD10 = V.a.d(rVar, oVarG2);
                        InterfaceC0538j.f6850e.getClass();
                        C0542n c0542n4 = C0537i.f6845b;
                        if (!(interfaceC0116e4 instanceof InterfaceC0116e)) {
                            C0114d.H();
                            throw null;
                        }
                        rVar.Y();
                        if (rVar.f1963O) {
                            rVar.m(c0542n4);
                        } else {
                            rVar.h0();
                        }
                        C0114d.T(C0537i.f6848e, rVar, oA4);
                        C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N9);
                        C0536h c0536h10 = C0537i.f6849f;
                        if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i11))) {
                            B.j.m(i11, rVar, i11, c0536h10);
                        }
                        C0114d.T(C0537i.f6846c, rVar, oVarD10);
                        rVar.U(-837067886);
                        Q.f3445k.getClass();
                        for (final Q q10 : Q.f3446l) {
                            boolean z7 = q10 == q9;
                            V.o oVarA5 = p045r.P.a(1.0f);
                            rVar.U(737469249);
                            final E1.c cVar6 = cVar2;
                            boolean zG4 = rVar.g(cVar6) | rVar.g(q10);
                            Object objK5 = rVar.K();
                            if (zG4 || objK5 == obj11) {
                                final int i12 = 1;
                                objK5 = new E1.a() { // from class: Y1.s
                                    @Override // E1.a
                                    public final Object b() {
                                        switch (i12) {
                                            case 0:
                                                cVar6.k(q10);
                                                break;
                                            default:
                                                cVar6.k(q10);
                                                break;
                                        }
                                        return p050s1.m.a;
                                    }
                                };
                                rVar.e0(objK5);
                            }
                            rVar.r(false);
                            S0.h.f(q10, z7, false, oVarA5, z2, (E1.a) objK5, rVar, 384, 0);
                            cVar2 = cVar6;
                        }
                        rVar.r(false);
                        rVar.r(true);
                    }
                    rVar.r(false);
                    rVar.r(true);
                    rVar.r(true);
                }
                return p050s1.m.a;
            default:
                J.r rVar4 = (J.r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                F1.j.e((InterfaceC0495s) obj, "$this$TiraBackdrop");
                if ((iIntValue2 & 17) == 16 && rVar4.A()) {
                    rVar4.P();
                } else {
                    int i13 = 0;
                    AbstractC0480c.a(V.a.b(V.a.b(androidx.compose.foundation.layout.d.f4069c, new p045r.Z(3, 1)), new p045r.Z(3, 0)), null, false, R.f.b(1080382529, new C0267w(i13, this.f3835l, this.f3838o, this.f3833j, (R.a) this.p, this.f3832i, this.f3836m, this.f3837n, this.f3834k), rVar4), rVar4, 3072);
                }
                return p050s1.m.a;
        }
    }
}
