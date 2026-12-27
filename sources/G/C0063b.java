package G;

import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.ArrayList;
import java.util.List;
import p045r.AbstractC0492o;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: G.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0063b extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.e f1061j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0063b(E1.e eVar, int i2) {
        super(2);
        this.f1060i = i2;
        this.f1061j = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        S.k kVar;
        switch (this.f1060i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    V.o oVarG = androidx.compose.foundation.layout.c.f(V.l.f3043b, AbstractC0085m.f1181f).g(new HorizontalAlignElement(V.b.f3032t));
                    p046r0.H hE = AbstractC0492o.e(V.b.f3021h, false);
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
                    C0114d.T(C0537i.f6848e, rVar, hE);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                        B.j.m(i2, rVar, i2, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    this.f1061j.i(rVar, 0);
                    rVar.r(true);
                }
                return p050s1.m.a;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    V.o oVarG2 = androidx.compose.foundation.layout.c.f(new LayoutWeightElement(K1.j.q(1.0f, Float.MAX_VALUE), false), AbstractC0085m.f1183h).g(new HorizontalAlignElement(V.b.f3031s));
                    p046r0.H hE2 = AbstractC0492o.e(V.b.f3021h, false);
                    int i3 = rVar2.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N2 = rVar2.n();
                    V.o oVarD2 = V.a.d(rVar2, oVarG2);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n2 = C0537i.f6845b;
                    if (!(rVar2.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar2.Y();
                    if (rVar2.f1963O) {
                        rVar2.m(c0542n2);
                    } else {
                        rVar2.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar2, hE2);
                    C0114d.T(C0537i.f6847d, rVar2, interfaceC0142r0N2);
                    C0536h c0536h2 = C0537i.f6849f;
                    if (rVar2.f1963O || !F1.j.a(rVar2.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar2, i3, c0536h2);
                    }
                    C0114d.T(C0537i.f6846c, rVar2, oVarD2);
                    this.f1061j.i(rVar2, 0);
                    rVar2.r(true);
                }
                return p050s1.m.a;
            default:
                S.b bVar = (S.b) obj;
                List list = (List) this.f1061j.i(bVar, obj2);
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj3 = list.get(i4);
                    if (obj3 != null && (kVar = bVar.f2730i) != null && !kVar.d(obj3)) {
                        throw new IllegalArgumentException("item can't be saved".toString());
                    }
                }
                if (!list.isEmpty()) {
                    return new ArrayList(list);
                }
                return null;
        }
    }
}
