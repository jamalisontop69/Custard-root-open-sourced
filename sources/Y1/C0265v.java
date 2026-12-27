package Y1;

import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import java.util.Locale;
import p006c0.C0316s;
import p045r.AbstractC0480c;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0265v implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f3825j;

    public /* synthetic */ C0265v(int i2, long j2, Object obj) {
        this.f3823h = i2;
        this.f3825j = j2;
        this.f3824i = obj;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f3823h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    V.o oVarG = androidx.compose.foundation.layout.c.g(V.l.f3043b, 10);
                    p045r.O oA = p045r.N.a(AbstractC0488k.a, V.b.f3030r, rVar, 48);
                    int i2 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, oVarG);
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
                    C0114d.T(C0537i.f6848e, rVar, oA);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                        B.j.m(i2, rVar, i2, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    long j2 = this.f3825j;
                    F.b(j2, null, rVar, 0);
                    AbstractC0480c.b(rVar, androidx.compose.foundation.layout.d.j(6));
                    G.G0.b((String) this.f3824i, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65530);
                    rVar.r(true);
                }
                return p050s1.m.a;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    C0.K k2 = ((G.M0) rVar2.l(G.N0.a)).f943o;
                    G.G0.b((String) this.f3824i, androidx.compose.foundation.layout.c.h(V.l.f3043b, 10, 4), this.f3825j, 0L, null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, k2, rVar2, 196656, 0, 65496);
                }
                return p050s1.m.a;
            default:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    V.l lVar = V.l.f3043b;
                    float f2 = 10;
                    V.o oVarH = androidx.compose.foundation.layout.c.h(androidx.compose.foundation.layout.d.a, 4, f2);
                    C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.g(6), V.b.f3032t, rVar3, 54);
                    int i3 = rVar3.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N2 = rVar3.n();
                    V.o oVarD2 = V.a.d(rVar3, oVarH);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n2 = C0537i.f6845b;
                    boolean z2 = rVar3.a instanceof InterfaceC0116e;
                    if (!z2) {
                        C0114d.H();
                        throw null;
                    }
                    rVar3.Y();
                    if (rVar3.f1963O) {
                        rVar3.m(c0542n2);
                    } else {
                        rVar3.h0();
                    }
                    C0536h c0536h2 = C0537i.f6848e;
                    C0114d.T(c0536h2, rVar3, c0499wA);
                    C0536h c0536h3 = C0537i.f6847d;
                    C0114d.T(c0536h3, rVar3, interfaceC0142r0N2);
                    C0536h c0536h4 = C0537i.f6849f;
                    if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar3, i3, c0536h4);
                    }
                    C0536h c0536h5 = C0537i.f6846c;
                    C0114d.T(c0536h5, rVar3, oVarD2);
                    V.o oVarR = S1.a.r(androidx.compose.foundation.layout.d.g(lVar, 32), p063x.e.a(f2));
                    long j3 = this.f3825j;
                    V.o oVarA = androidx.compose.foundation.a.a(oVarR, C0316s.b(0.12f, j3), p006c0.I.a);
                    p046r0.H hE = AbstractC0492o.e(V.b.f3025l, false);
                    int i4 = rVar3.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N3 = rVar3.n();
                    V.o oVarD3 = V.a.d(rVar3, oVarA);
                    if (!z2) {
                        C0114d.H();
                        throw null;
                    }
                    rVar3.Y();
                    if (rVar3.f1963O) {
                        rVar3.m(c0542n2);
                    } else {
                        rVar3.h0();
                    }
                    C0114d.T(c0536h2, rVar3, hE);
                    C0114d.T(c0536h3, rVar3, interfaceC0142r0N3);
                    if (rVar3.f1963O || !F1.j.a(rVar3.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar3, i4, c0536h4);
                    }
                    C0114d.T(c0536h5, rVar3, oVarD3);
                    N0 n2 = (N0) this.f3824i;
                    G.L.a(n2.f3433c, null, androidx.compose.foundation.layout.d.g(lVar, 18), j3, rVar3, 432, 0);
                    rVar3.r(true);
                    String string = n2.f3432b;
                    if (string.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(string.charAt(0));
                        F1.j.c(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        F1.j.d(upperCase, "toUpperCase(...)");
                        sb.append((Object) upperCase);
                        String strSubstring = string.substring(1);
                        F1.j.d(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        string = sb.toString();
                    }
                    G.G0.b(string, null, ((C0096w) rVar3.l(AbstractC0098y.a)).f1292q, 0L, null, H0.l.f1435k, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((G.M0) rVar3.l(G.N0.a)).f943o, rVar3, 196608, 3120, 55258);
                    rVar3.r(true);
                }
                return p050s1.m.a;
        }
    }

    public C0265v(String str, long j2) {
        this.f3823h = 1;
        this.f3824i = str;
        this.f3825j = j2;
    }
}
