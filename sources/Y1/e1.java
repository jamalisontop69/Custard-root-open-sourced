package Y1;

import J.C0114d;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import java.util.Iterator;
import java.util.List;
import p006c0.C0316s;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {
    public static final List a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0135n0 f3594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0135n0 f3595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0135n0 f3596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0135n0 f3597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0135n0 f3598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0135n0 f3599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0135n0 f3600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0135n0 f3601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0135n0 f3602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0135n0 f3603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0135n0 f3604l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0135n0 f3605m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0135n0 f3606n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0135n0 f3607o;
    public static final G.M0 p;

    static {
        List listA0 = p053t1.m.a0(new f1("tiramisu", "Tiramisu", p006c0.I.d(4279308569L), p006c0.I.d(4279045396L), p006c0.I.d(4279966503L), p006c0.I.d(4280821816L), p006c0.I.d(4282400850L), p006c0.I.d(4294949256L), p006c0.I.d(4294222189L), p006c0.I.d(4282527275L), p006c0.I.d(4281735433L), p006c0.I.d(4294955898L), p006c0.I.d(4287416575L), p006c0.I.d(4294938242L), p006c0.I.d(4290887630L)), new f1("midnight", "Midnight", p006c0.I.d(4278914842L), p006c0.I.d(4279046688L), p006c0.I.d(4279376430L), p006c0.I.d(4279771970L), p006c0.I.d(4280166986L), p006c0.I.d(4288395519L), p006c0.I.d(4284382404L), p006c0.I.d(4279969351L), p006c0.I.d(4278849577L), p006c0.I.d(4290234357L), p006c0.I.d(4285510624L), p006c0.I.d(4293158751L), p006c0.I.d(4290364126L)), new f1("oled", "OLED", p006c0.I.d(4278190080L), p006c0.I.d(4278190080L), p006c0.I.d(4278848010L), p006c0.I.d(4279505940L), p006c0.I.d(4280032284L), p006c0.I.d(4286572739L), p006c0.I.d(4282359420L), p006c0.I.d(4279118625L), p006c0.I.d(4278457358L), p006c0.I.d(4292343271L), p006c0.I.d(4285510624L), p006c0.I.d(4293158751L), p006c0.I.d(4289246638L)), new f1("ocean", "Ocean", p006c0.I.d(4278850582L), p006c0.I.d(4278982425L), p006c0.I.d(4279246883L), p006c0.I.d(4279643184L), p006c0.I.d(4280039228L), p006c0.I.d(4286568658L), p006c0.I.d(4283079317L), p006c0.I.d(4279382582L), p006c0.I.d(4278591519L), p006c0.I.d(4289259227L), p006c0.I.d(4285510624L), p006c0.I.d(4293158751L), p006c0.I.d(4289907143L)), new f1("sunset", "Sunset", p006c0.I.d(4279700756L), p006c0.I.d(4279832342L), p006c0.I.d(4280357657L), p006c0.I.d(4281080352L), p006c0.I.d(4281803304L), p006c0.I.d(4294944928L), p006c0.I.d(4291588712L), p006c0.I.d(4281998626L), p006c0.I.d(4281011209L), p006c0.I.d(4294953374L), p006c0.I.d(4288395519L), p006c0.I.d(4294933362L), p006c0.I.d(4293116864L)), new f1("forest", "Forest", p006c0.I.d(4279046924L), p006c0.I.d(4279178766L), p006c0.I.d(4279507987L), p006c0.I.d(4280035354L), p006c0.I.d(4280562465L), p006c0.I.d(4290044046L), p006c0.I.d(4286358876L), p006c0.I.d(4280234778L), p006c0.I.d(4279377930L), p006c0.I.d(4292931784L), p006c0.I.d(4285510624L), p006c0.I.d(4293158751L), p006c0.I.d(4291089084L)));
        a = listA0;
        C0316s c0316s = new C0316s(((f1) listA0.get(0)).f3626h);
        J.Z z2 = J.Z.f1892m;
        f3594b = C0114d.M(c0316s, z2);
        f3595c = C0114d.M(new C0316s(((f1) listA0.get(0)).f3627i), z2);
        f3596d = C0114d.M(new C0316s(((f1) listA0.get(0)).f3628j), z2);
        f3597e = C0114d.M(new C0316s(((f1) listA0.get(0)).f3621c), z2);
        f3598f = C0114d.M(new C0316s(((f1) listA0.get(0)).f3623e), z2);
        f3599g = C0114d.M(new C0316s(((f1) listA0.get(0)).f3624f), z2);
        f3600h = C0114d.M(new C0316s(((f1) listA0.get(0)).f3625g), z2);
        f3601i = C0114d.M(new C0316s(p006c0.I.d(4294571775L)), z2);
        f3602j = C0114d.M(new C0316s(((f1) listA0.get(0)).f3633o), z2);
        f3603k = C0114d.M(new C0316s(((f1) listA0.get(0)).f3622d), z2);
        f3604l = C0114d.M(new C0316s(((f1) listA0.get(0)).f3624f), z2);
        f3605m = C0114d.M(new C0316s(((f1) listA0.get(0)).f3630l), z2);
        f3606n = C0114d.M(new C0316s(((f1) listA0.get(0)).f3632n), z2);
        f3607o = C0114d.M(new C0316s(((f1) listA0.get(0)).f3631m), z2);
        C0.K k2 = I.o.f1632d;
        C0.K k3 = I.o.f1633e;
        C0.K k4 = I.o.f1634f;
        C0.K k5 = I.o.f1635g;
        C0.K k6 = I.o.f1636h;
        C0.K k7 = I.o.f1637i;
        C0.K k8 = I.o.f1641m;
        C0.K k9 = I.o.f1642n;
        C0.K k10 = I.o.f1643o;
        C0.K k11 = I.o.a;
        C0.K k12 = I.o.f1630b;
        C0.K k13 = I.o.f1631c;
        C0.K k14 = I.o.f1638j;
        C0.K k15 = I.o.f1639k;
        C0.K k16 = I.o.f1640l;
        p = new G.M0(k2, k3, k4, k5, C0.K.a(k6, 0L, p031l0.c.D(26), null, null, p031l0.c.C(-0.6d), p031l0.c.D(31), null, null, 16646013), k7, C0.K.a(k8, 0L, 0L, H0.l.f1437m, null, p031l0.c.C(-0.5d), 0L, null, null, 16777083), k9, C0.K.a(k10, 0L, p031l0.c.D(16), null, null, p031l0.c.D(0), p031l0.c.D(21), null, null, 16646013), k11, k12, C0.K.a(k13, 0L, p031l0.c.D(13), null, null, p031l0.c.D(0), p031l0.c.D(18), null, null, 16646013), k14, k15, C0.K.a(k16, 0L, p031l0.c.D(12), null, null, p031l0.c.C(0.2d), p031l0.c.D(16), null, null, 16646013));
    }

    public static final void a(V.o oVar, R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(1364191675);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            boolean zA = F1.j.a((String) g1.a.getValue(), "oled");
            V.o oVarA = androidx.compose.foundation.a.a(oVar, ((C0316s) f3597e.getValue()).a, p006c0.I.a);
            rVar.U(1376896773);
            boolean zH = rVar.h(zA);
            Object objK = rVar.K();
            if (zH || objK == C0132m.a) {
                objK = new R0(1, zA);
                rVar.e0(objK);
            }
            rVar.r(false);
            V.o oVarB = androidx.compose.ui.draw.a.b(oVarA, (E1.c) objK);
            int i4 = (i3 << 6) & 7168;
            p046r0.H hE = AbstractC0492o.e(V.b.f3021h, false);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarB);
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
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            aVar.g(androidx.compose.foundation.layout.a.a, rVar, Integer.valueOf(((i4 >> 6) & 112) | 6));
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new W(oVar, aVar, i2, 2);
        }
    }

    public static final void b(R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(761616022);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            C0114d.a(G.A.a.a(new C0316s(e())), R.f.b(2271702, new C0246l(g((String) g1.a.getValue()), 5, aVar), rVar), rVar, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0240i(i2, 3, aVar);
        }
    }

    public static final void c(String str) {
        f1 f1VarG = g(str);
        C0135n0 c0135n0 = g1.a;
        String str2 = f1VarG.a;
        F1.j.e(str2, "<set-?>");
        g1.a.setValue(str2);
        f3594b.setValue(new C0316s(f1VarG.f3626h));
        f3595c.setValue(new C0316s(f1VarG.f3627i));
        f3596d.setValue(new C0316s(f1VarG.f3628j));
        f3597e.setValue(new C0316s(f1VarG.f3621c));
        f3598f.setValue(new C0316s(f1VarG.f3623e));
        long j2 = f1VarG.f3624f;
        f3599g.setValue(new C0316s(j2));
        f3600h.setValue(new C0316s(f1VarG.f3625g));
        f3601i.setValue(new C0316s(p006c0.I.d(4294571775L)));
        f3602j.setValue(new C0316s(f1VarG.f3633o));
        f3603k.setValue(new C0316s(f1VarG.f3622d));
        f3604l.setValue(new C0316s(j2));
        f3605m.setValue(new C0316s(f1VarG.f3630l));
        f3606n.setValue(new C0316s(f1VarG.f3632n));
        f3607o.setValue(new C0316s(f1VarG.f3631m));
    }

    public static final long d() {
        return ((C0316s) f3594b.getValue()).a;
    }

    public static final long e() {
        return ((C0316s) f3601i.getValue()).a;
    }

    public static final long f() {
        return ((C0316s) f3602j.getValue()).a;
    }

    public static final f1 g(String str) {
        Object next;
        F1.j.e(str, "id");
        List list = a;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!F1.j.a(((f1) next).a, str));
        f1 f1Var = (f1) next;
        return f1Var == null ? (f1) list.get(0) : f1Var;
    }
}
