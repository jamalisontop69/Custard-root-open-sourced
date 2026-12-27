package V1;

import J.C0132m;
import J.InterfaceC0119f0;
import J.Z;
import M1.C0183q;
import Y1.A1;
import Y1.C0266v0;
import Y1.EnumC0268w0;
import Y1.M0;
import Y1.Q;
import android.content.Context;

/* JADX INFO: renamed from: V1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0220l implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W1.r f3127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3134o;

    public C0220l(W1.r rVar, Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5) {
        this.f3127h = rVar;
        this.f3128i = context;
        this.f3129j = interfaceC0119f0;
        this.f3130k = interfaceC0119f1;
        this.f3131l = interfaceC0119f2;
        this.f3132m = interfaceC0119f3;
        this.f3133n = interfaceC0119f4;
        this.f3134o = interfaceC0119f5;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        Q q2 = (Q) obj;
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e(q2, "d");
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar.g(q2) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            int iOrdinal = q2.ordinal();
            Z z2 = C0132m.a;
            InterfaceC0119f0 interfaceC0119f0 = this.f3130k;
            Context context = this.f3128i;
            if (iOrdinal == 0) {
                rVar.U(1724141337);
                H h2 = (H) interfaceC0119f0.getValue();
                rVar.U(1724145923);
                boolean zI = rVar.i(context);
                Object objK = rVar.K();
                if (zI || objK == z2) {
                    objK = new C0218j(context, interfaceC0119f0, 1);
                    rVar.e0(objK);
                }
                E1.c cVar = (E1.c) objK;
                rVar.r(false);
                rVar.U(1724148100);
                boolean zI2 = rVar.i(context);
                Object objK2 = rVar.K();
                if (zI2 || objK2 == z2) {
                    objK2 = new C0215g(context, 1);
                    rVar.e0(objK2);
                }
                E1.a aVar = (E1.a) objK2;
                rVar.r(false);
                rVar.U(1724150176);
                InterfaceC0119f0 interfaceC0119f1 = this.f3129j;
                boolean zG = rVar.g(interfaceC0119f1);
                Object objK3 = rVar.K();
                if (zG || objK3 == z2) {
                    objK3 = new C0213e(interfaceC0119f1, 5);
                    rVar.e0(objK3);
                }
                rVar.r(false);
                S1.b.x(this.f3127h, h2, cVar, aVar, (E1.a) objK3, rVar, 0);
                rVar.r(false);
            } else if (iOrdinal == 1) {
                rVar.U(1724153298);
                InterfaceC0119f0 interfaceC0119f2 = this.f3131l;
                J j2 = (J) interfaceC0119f2.getValue();
                rVar.U(1724156611);
                Object objK4 = rVar.K();
                if (objK4 == z2) {
                    objK4 = new C0214f(interfaceC0119f2, 2);
                    rVar.e0(objK4);
                }
                E1.c cVar2 = (E1.c) objK4;
                rVar.r(false);
                InterfaceC0119f0 interfaceC0119f3 = this.f3132m;
                L l2 = (L) interfaceC0119f3.getValue();
                rVar.U(1724160126);
                Object objK5 = rVar.K();
                if (objK5 == z2) {
                    objK5 = new C0214f(interfaceC0119f3, 3);
                    rVar.e0(objK5);
                }
                E1.c cVar3 = (E1.c) objK5;
                rVar.r(false);
                H h3 = (H) interfaceC0119f0.getValue();
                rVar.U(1724163811);
                boolean zI3 = rVar.i(context);
                Object objK6 = rVar.K();
                if (zI3 || objK6 == z2) {
                    objK6 = new C0218j(context, interfaceC0119f0, 2);
                    rVar.e0(objK6);
                }
                rVar.r(false);
                A1.e(j2, cVar2, l2, cVar3, h3, (E1.c) objK6, rVar, 3120);
                rVar.r(false);
            } else if (iOrdinal == 2) {
                rVar.U(1724166805);
                S0.h.h(androidx.compose.foundation.layout.d.f4069c, rVar, 6);
                rVar.r(false);
            } else if (iOrdinal == 3) {
                rVar.U(1724171760);
                H h4 = (H) interfaceC0119f0.getValue();
                rVar.U(1724174723);
                boolean zI4 = rVar.i(context);
                Object objK7 = rVar.K();
                if (zI4 || objK7 == z2) {
                    objK7 = new C0218j(context, interfaceC0119f0, 3);
                    rVar.e0(objK7);
                }
                E1.c cVar4 = (E1.c) objK7;
                rVar.r(false);
                InterfaceC0119f0 interfaceC0119f4 = this.f3133n;
                EnumC0268w0 enumC0268w0 = (EnumC0268w0) interfaceC0119f4.getValue();
                rVar.U(1724178434);
                Object objK8 = rVar.K();
                if (objK8 == z2) {
                    objK8 = new C0214f(interfaceC0119f4, 4);
                    rVar.e0(objK8);
                }
                E1.c cVar5 = (E1.c) objK8;
                rVar.r(false);
                InterfaceC0119f0 interfaceC0119f5 = this.f3134o;
                C0266v0 c0266v0 = (C0266v0) interfaceC0119f5.getValue();
                rVar.U(1724182211);
                Object objK9 = rVar.K();
                if (objK9 == z2) {
                    objK9 = new C0214f(interfaceC0119f5, 5);
                    rVar.e0(objK9);
                }
                rVar.r(false);
                M0.c(h4, cVar4, enumC0268w0, cVar5, c0266v0, (E1.c) objK9, rVar, 199680);
                rVar.r(false);
            } else {
                if (iOrdinal != 4) {
                    rVar.U(1724140942);
                    rVar.r(false);
                    throw new C0183q();
                }
                rVar.U(1724184971);
                S1.b.a((H) interfaceC0119f0.getValue(), rVar, 0);
                rVar.r(false);
            }
        }
        return p050s1.m.a;
    }
}
