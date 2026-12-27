package Y1;

import G.AbstractC0098y;
import G.C0096w;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import java.util.ListIterator;
import p006c0.C0316s;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0227b0 implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3566i;

    public /* synthetic */ C0227b0(Object obj, int i2) {
        this.f3565h = i2;
        this.f3566i = obj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        String str;
        String str2 = null;
        p050s1.m mVar = p050s1.m.a;
        Object obj3 = this.f3566i;
        switch (this.f3565h) {
            case 0:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    ((E1.e) obj3).i(rVar, 0);
                }
                return mVar;
            case 1:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    int i2 = ((V1.H) obj3).f3079e;
                    if (i2 > 0) {
                        str = "A crash was detected - root-on-boot is stalled this boot (" + i2 + " in a row); two in a row turns it off";
                    } else {
                        str = "If a run takes the kernel down, the next boot skips root - two crashes in a row turn it off until you re-enable it";
                    }
                    G.G0.b(str, androidx.compose.foundation.layout.c.h(V.l.f3043b, 10, 7), ((C0096w) rVar2.l(AbstractC0098y.a)).f1294s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar2.l(G.N0.a)).f943o, rVar2, 48, 0, 65528);
                }
                return mVar;
            case 2:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    rVar3.U(1847840624);
                    W1.r rVar4 = (W1.r) obj3;
                    boolean zI = rVar3.i(rVar4);
                    Object objK = rVar3.K();
                    if (zI || objK == C0132m.a) {
                        objK = new Y(rVar4, 2);
                        rVar3.e0(objK);
                    }
                    rVar3.r(false);
                    G.p0.f((E1.a) objK, null, false, null, null, null, null, null, null, M.f3418b, rVar3, 805306368, 510);
                }
                return mVar;
            case 3:
                J.r rVar5 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar5.A()) {
                    rVar5.P();
                } else {
                    V.o oVarG = androidx.compose.foundation.layout.c.g(S1.b.a0(androidx.compose.foundation.layout.d.a, (p033m.n0) obj3), 10);
                    C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, V.b.f3031s, rVar5, 0);
                    int i3 = rVar5.f1964P;
                    InterfaceC0142r0 interfaceC0142r0N = rVar5.n();
                    V.o oVarD = V.a.d(rVar5, oVarG);
                    InterfaceC0538j.f6850e.getClass();
                    C0542n c0542n = C0537i.f6845b;
                    if (!(rVar5.a instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar5.Y();
                    if (rVar5.f1963O) {
                        rVar5.m(c0542n);
                    } else {
                        rVar5.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar5, c0499wA);
                    C0114d.T(C0537i.f6847d, rVar5, interfaceC0142r0N);
                    C0536h c0536h = C0537i.f6849f;
                    if (rVar5.f1963O || !F1.j.a(rVar5.K(), Integer.valueOf(i3))) {
                        B.j.m(i3, rVar5, i3, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar5, oVarD);
                    rVar5.U(1474313206);
                    T.q qVar = AbstractC0264u0.f3811b;
                    boolean zIsEmpty = qVar.isEmpty();
                    H0.n nVar = H0.r.f1442c;
                    if (zIsEmpty) {
                        G.G0.b("type a command, it runs as uid 0 over adb", null, e1.e(), p031l0.c.D(15), null, null, nVar, 0L, null, null, p031l0.c.D(21), 0, false, 0, 0, null, null, rVar5, 3078, 6, 129970);
                    }
                    rVar5.r(false);
                    rVar5.U(1474326633);
                    ListIterator listIterator = qVar.listIterator();
                    while (true) {
                        T.u uVar = (T.u) listIterator;
                        if (uVar.hasNext()) {
                            p050s1.f fVar = (p050s1.f) uVar.next();
                            int iIntValue = ((Number) fVar.f6499h).intValue();
                            String str3 = (String) fVar.f6500i;
                            if (iIntValue == 0) {
                                str3 = "❯ " + str3;
                            } else if (iIntValue == 2) {
                                str3 = "! " + str3;
                            }
                            G.G0.b(str3, null, iIntValue == 2 ? ((C0316s) e1.f3606n.getValue()).a : e1.e(), p031l0.c.D(15), null, null, nVar, 0L, null, null, p031l0.c.D(21), 0, false, 0, 0, null, null, rVar5, 3072, 6, 129970);
                        } else {
                            rVar5.r(false);
                            rVar5.r(true);
                        }
                    }
                }
                return mVar;
            default:
                String str4 = (String) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    if (str4 == null) {
                        str2 = "su did not answer - tap ROOT on the main screen";
                    } else {
                        str2 = L1.i.g0(str4) ^ true ? str4 : null;
                        if (str2 == null) {
                            str2 = "su did not answer - tap ROOT on the main screen";
                        }
                    }
                }
                float f2 = A1.a;
                ((InterfaceC0119f0) obj3).setValue(str2);
                return mVar;
        }
    }
}
