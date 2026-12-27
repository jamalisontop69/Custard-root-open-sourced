package p030l;

import C.d0;
import E1.a;
import E1.c;
import E1.e;
import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.W0;
import J.Z;
import J.r;
import O1.g;
import O1.j;
import S1.b;
import java.util.Map;

/* JADX INFO: renamed from: l.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0380h {
    public static final /* synthetic */ int a = 0;

    static {
        Map map = x0.a;
        b.y(0.5f, 0.5f);
        b.v(0.5f, 0.5f);
    }

    public static final W0 a(Object obj, o0 o0Var, InterfaceC0385m interfaceC0385m, String str, c cVar, r rVar, int i2) {
        Object obj2 = C0132m.a;
        Object objK = rVar.K();
        if (objK == obj2) {
            objK = C0114d.M(null, Z.f1892m);
            rVar.e0(objK);
        }
        InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
        Object objK2 = rVar.K();
        if (objK2 == obj2) {
            objK2 = new C0376d(obj, o0Var, null);
            rVar.e0(objK2);
        }
        C0376d c0376d = (C0376d) objK2;
        InterfaceC0119f0 interfaceC0119f0P = C0114d.P(cVar, rVar);
        InterfaceC0119f0 interfaceC0119f0P2 = C0114d.P(interfaceC0385m, rVar);
        Object objK3 = rVar.K();
        if (objK3 == obj2) {
            objK3 = j.a(-1, 6, null);
            rVar.e0(objK3);
        }
        g gVar = (g) objK3;
        boolean zI = ((((i2 & 14) ^ 6) > 4 && rVar.i(obj)) || (6 & i2) == 4) | rVar.i(gVar);
        Object objK4 = rVar.K();
        if (zI || objK4 == obj2) {
            objK4 = new d0(gVar, 4, obj);
            rVar.e0(objK4);
        }
        C0114d.g((a) objK4, rVar);
        boolean zI2 = rVar.i(gVar) | rVar.i(c0376d) | rVar.g(interfaceC0119f0P2) | rVar.g(interfaceC0119f0P);
        Object objK5 = rVar.K();
        if (zI2 || objK5 == obj2) {
            objK5 = new C0379g(gVar, c0376d, interfaceC0119f0P2, interfaceC0119f0P, null);
            rVar.e0(objK5);
        }
        C0114d.e((e) objK5, rVar, gVar);
        W0 w2 = (W0) interfaceC0119f0.getValue();
        return w2 == null ? c0376d.f5210c : w2;
    }
}
