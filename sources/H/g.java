package H;

import C.C0034x;
import C.I;
import G.AbstractC0064b0;
import J.C0114d;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import java.util.ArrayList;
import p039o.C0463r0;
import p039o.C0469u0;
import p045r.AbstractC0492o;
import p045r.InterfaceC0483f;
import p045r.J;
import p046r0.H;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p055u0.AbstractC0596i0;
import p055u0.C0618u;
import p055u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class g extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1371l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i2) {
        super(2);
        this.f1368i = i2;
        this.f1369j = obj;
        this.f1370k = obj2;
        this.f1371l = obj3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        p050s1.m mVar = p050s1.m.a;
        int i2 = 2;
        int i3 = 3;
        Object obj3 = this.f1371l;
        Object obj4 = this.f1370k;
        Object obj5 = this.f1369j;
        switch (this.f1368i) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    V.o oVarC = androidx.compose.ui.layout.a.c(V.l.f3043b, "Container");
                    f fVar = new f(0, 0, InterfaceC0119f0.class, (InterfaceC0119f0) obj5, "value", "getValue()Ljava/lang/Object;");
                    float f2 = AbstractC0064b0.a;
                    V.o oVarC2 = androidx.compose.ui.draw.a.c(oVarC, new C0034x(fVar, i2, (J) obj4));
                    H hE = AbstractC0492o.e(V.b.f3021h, true);
                    int i4 = rVar.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                    V.o oVarD = V.a.d(rVar, oVarC2);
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
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                        B.j.m(i4, rVar, i4, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD);
                    ((E1.e) obj3).i(rVar, 0);
                    rVar.r(true);
                }
                return mVar;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    p036n.c cVar = (p036n.c) obj5;
                    p036n.p.a(cVar, (V.o) obj4, R.f.b(1156688164, new I(i3, (C0034x) ((E1.c) obj3), cVar), rVar2), rVar2, 384);
                }
                return mVar;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                F1.r rVar3 = (F1.r) obj5;
                C0469u0 c0469u0 = (C0469u0) obj4;
                long jG = c0469u0.g(c0469u0.c(fFloatValue - rVar3.f802h));
                C0469u0 c0469u1 = ((C0463r0) obj3).a;
                rVar3.f802h += c0469u0.c(c0469u0.f(C0469u0.a(c0469u1, c0469u1.f6069h, jG, 1)));
                return mVar;
            case 3:
                O0.b bVar = (O0.b) obj;
                long j2 = ((O0.a) obj2).a;
                if (O0.a.h(j2) == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.".toString());
                }
                O0.k kVar = O0.k.f2388h;
                J j3 = (J) obj4;
                int iH = O0.a.h(j2) - bVar.q(androidx.compose.foundation.layout.c.d(j3, kVar) + androidx.compose.foundation.layout.c.e(j3, kVar));
                InterfaceC0483f interfaceC0483f = (InterfaceC0483f) obj3;
                int iQ = bVar.q(interfaceC0483f.a());
                int i5 = ((p051t.a) obj5).a;
                int i6 = iH - ((i5 - 1) * iQ);
                int i7 = i6 / i5;
                int i8 = i6 % i5;
                ArrayList arrayList = new ArrayList(i5);
                int i9 = 0;
                while (i9 < i5) {
                    arrayList.add(Integer.valueOf((i9 < i8 ? 1 : 0) + i7));
                    i9++;
                }
                int[] iArrV0 = p053t1.l.v0(arrayList);
                int[] iArr = new int[iArrV0.length];
                interfaceC0483f.c(bVar, iH, iArrV0, kVar, iArr);
                return new p051t.q(iArrV0, iArr);
            default:
                J.r rVar4 = (J.r) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && rVar4.A()) {
                    rVar4.P();
                } else {
                    AbstractC0596i0.a((C0618u) obj5, (Z) obj4, (E1.e) obj3, rVar4, 0);
                }
                return mVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(J j2, p051t.a aVar, InterfaceC0483f interfaceC0483f) {
        super(2);
        this.f1368i = 3;
        this.f1370k = j2;
        this.f1369j = aVar;
        this.f1371l = interfaceC0483f;
    }
}
