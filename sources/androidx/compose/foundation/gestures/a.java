package androidx.compose.foundation.gestures;

import F1.r;
import S0.h;
import V.o;
import p003b0.c;
import p033m.a0;
import p033m.h0;
import p039o.C0430a0;
import p039o.C0453m;
import p039o.C0469u0;
import p039o.InterfaceC0435d;
import p039o.InterfaceC0456n0;
import p039o.N;
import p039o.W;
import p039o.X;
import p039o.Y;
import p039o.Z;
import p044q.j;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final X a = new X();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final W f4042b = new W();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y f4043c = new Y();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(C0469u0 c0469u0, long j2, d dVar) {
        Z z2;
        r rVar;
        if (dVar instanceof Z) {
            z2 = (Z) dVar;
            int i2 = z2.f5943n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z2.f5943n = i2 - Integer.MIN_VALUE;
            } else {
                z2 = new Z(dVar);
            }
        } else {
            z2 = new Z(dVar);
        }
        Object obj = z2.f5942m;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = z2.f5943n;
        if (i3 == 0) {
            h.R(obj);
            rVar = new r();
            a0 a0Var = a0.f5448h;
            C0430a0 c0430a0 = new C0430a0(c0469u0, j2, rVar, null);
            z2.f5940k = c0469u0;
            z2.f5941l = rVar;
            z2.f5943n = 1;
            if (c0469u0.e(a0Var, c0430a0, z2) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r rVar2 = z2.f5941l;
            C0469u0 c0469u1 = z2.f5940k;
            h.R(obj);
            rVar = rVar2;
            c0469u0 = c0469u1;
        }
        return new c(c0469u0.g(rVar.f802h));
    }

    public static final o b(o oVar, InterfaceC0456n0 interfaceC0456n0, N n2, h0 h0Var, boolean z2, boolean z3, C0453m c0453m, j jVar, InterfaceC0435d interfaceC0435d) {
        return oVar.g(new ScrollableElement(h0Var, interfaceC0435d, c0453m, n2, interfaceC0456n0, jVar, z2, z3));
    }
}
