package C;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import p045r.AbstractC0480c;
import p045r.C0479b;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: C.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0014c extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V.o f358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0025n f359l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0014c(long j2, boolean z2, V.o oVar, InterfaceC0025n interfaceC0025n) {
        super(2);
        this.f356i = j2;
        this.f357j = z2;
        this.f358k = oVar;
        this.f359l = interfaceC0025n;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            long j2 = this.f356i;
            J.Z z2 = C0132m.a;
            InterfaceC0025n interfaceC0025n = this.f359l;
            boolean z3 = this.f357j;
            if (j2 != 9205357640488583168L) {
                rVar.U(-837727128);
                C0479b c0479b = z3 ? AbstractC0480c.f6201b : AbstractC0480c.a;
                V.o oVarF = androidx.compose.foundation.layout.d.f(this.f358k, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), 0.0f, 0.0f, 12);
                p045r.O oA = p045r.N.a(c0479b, V.b.f3029q, rVar, 0);
                int i2 = rVar.f1964P;
                InterfaceC0142r0 interfaceC0142r0N = rVar.n();
                V.o oVarD = V.a.d(rVar, oVarF);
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
                V.l lVar = V.l.f3043b;
                boolean zI = rVar.i(interfaceC0025n);
                Object objK = rVar.K();
                if (zI || objK == z2) {
                    objK = new C0013b(interfaceC0025n, 0);
                    rVar.e0(objK);
                }
                K1.j.f(lVar, (E1.a) objK, z3, rVar, 6);
                rVar.r(true);
                rVar.r(false);
            } else {
                rVar.U(-836867312);
                boolean zI2 = rVar.i(interfaceC0025n);
                Object objK2 = rVar.K();
                if (zI2 || objK2 == z2) {
                    objK2 = new C0013b(interfaceC0025n, 1);
                    rVar.e0(objK2);
                }
                K1.j.f(this.f358k, (E1.a) objK2, z3, rVar, 0);
                rVar.r(false);
            }
        }
        return p050s1.m.a;
    }
}
