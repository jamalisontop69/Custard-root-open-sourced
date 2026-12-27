package R0;

import A.F;
import C0.C0043g;
import C0.G;
import F1.u;
import I0.z;
import J.InterfaceC0119f0;
import J.W0;
import M1.A;
import M1.C0183q;
import M1.Y;
import S0.C0204a;
import android.graphics.Canvas;
import android.view.DragEvent;
import androidx.lifecycle.InterfaceC0293t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import p000a0.t;
import p006c0.AbstractC0301c;
import p006c0.AbstractC0313o;
import p006c0.C0305g;
import p006c0.C0316s;
import p006c0.InterfaceC0315q;
import p006c0.K;
import p006c0.M;
import p006c0.S;
import p027k.C0370p;
import p027k.H;
import p027k.I;
import p027k.x;
import p039o.C0449k;
import p039o.C0463r0;
import p039o.C0469u0;
import p046r0.J;
import p046r0.O;
import p046r0.P;
import p052t0.AbstractC0534f;
import p052t0.D;
import p052t0.f0;
import p052t0.o0;
import p052t0.p0;
import p055u0.C0618u;
import p055u0.ViewOnDragListenerC0606n0;
import p066y.T;
import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f2620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2622l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(s sVar, D d2, s sVar2) {
        super(1);
        this.f2619i = 0;
        this.f2620j = sVar;
        this.f2622l = d2;
        this.f2621k = sVar2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        boolean zBooleanValue;
        switch (this.f2619i) {
            case 0:
                InterfaceC0315q interfaceC0315qD = ((p010e0.d) obj).B().d();
                k kVar = (k) this.f2620j;
                if (kVar.getView().getVisibility() != 8) {
                    kVar.f2637B = true;
                    f0 f0Var = ((D) this.f2622l).p;
                    C0618u c0618u = f0Var instanceof C0618u ? (C0618u) f0Var : null;
                    if (c0618u != null) {
                        Canvas canvasA = AbstractC0301c.a(interfaceC0315qD);
                        c0618u.getAndroidViewsHandler$ui_release().getClass();
                        ((k) this.f2621k).draw(canvasA);
                    }
                    kVar.f2637B = false;
                }
                return p050s1.m.a;
            case 1:
                C0183q c0183qA = R1.a.a((E1.c) this.f2620j, this.f2621k, null);
                if (c0183qA != null) {
                    A.k(c0183qA, (p062w1.i) this.f2622l);
                }
                return p050s1.m.a;
            case 2:
                S.h hVar = (S.h) this.f2620j;
                LinkedHashMap linkedHashMap = hVar.f2748b;
                Object obj2 = this.f2621k;
                if (!(!linkedHashMap.containsKey(obj2))) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                hVar.a.remove(obj2);
                LinkedHashMap linkedHashMap2 = hVar.f2748b;
                S.f fVar = (S.f) this.f2622l;
                linkedHashMap2.put(obj2, fVar);
                return new S.g(fVar, hVar, obj2);
            case 3:
                p0 p0Var = (p0) obj;
                Y.d dVar = (Y.d) p0Var;
                if (((ViewOnDragListenerC0606n0) ((C0618u) AbstractC0534f.u((Y.d) this.f2621k)).getDragAndDropManager()).f7297b.contains(dVar)) {
                    DragEvent dragEvent = (DragEvent) ((F) this.f2622l).f23i;
                    if (S1.a.l(dVar, S1.b.v(dragEvent.getX(), dragEvent.getY()))) {
                        ((u) this.f2620j).f805h = p0Var;
                        return o0.f6861j;
                    }
                }
                return o0.f6859h;
            case 4:
                t tVar = (t) obj;
                if (F1.j.a(tVar, (t) this.f2620j)) {
                    zBooleanValue = false;
                } else {
                    if (F1.j.a(tVar, ((androidx.compose.ui.focus.b) this.f2621k).f4172f)) {
                        throw new IllegalStateException("Focus search landed at the root.".toString());
                    }
                    zBooleanValue = ((Boolean) ((E1.c) this.f2622l).k(tVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 5:
                p002b.A a = (p002b.A) this.f2620j;
                InterfaceC0293t interfaceC0293t = (InterfaceC0293t) this.f2621k;
                p005c.c cVar = (p005c.c) this.f2622l;
                a.a(interfaceC0293t, cVar);
                return new C0204a(cVar, 3);
            case 6:
                return new S.g((T.q) this.f2620j, this.f2621k, (C0370p) this.f2622l);
            case 7:
                K k2 = (K) obj;
                W0 w2 = (W0) this.f2620j;
                k2.a(w2 != null ? ((Number) w2.getValue()).floatValue() : 1.0f);
                W0 w3 = (W0) this.f2621k;
                k2.e(w3 != null ? ((Number) w3.getValue()).floatValue() : 1.0f);
                k2.f(w3 != null ? ((Number) w3.getValue()).floatValue() : 1.0f);
                W0 w4 = (W0) this.f2622l;
                k2.m(w4 != null ? ((S) w4.getValue()).a : S.f4429b);
                return p050s1.m.a;
            case 8:
                int iOrdinal = ((x) obj).ordinal();
                S s2 = null;
                H h2 = (H) this.f2621k;
                I i2 = (I) this.f2622l;
                if (iOrdinal == 0) {
                    h2.a.getClass();
                    i2.a.getClass();
                } else if (iOrdinal == 1) {
                    s2 = (S) this.f2620j;
                } else {
                    if (iOrdinal != 2) {
                        throw new C0183q();
                    }
                    i2.a.getClass();
                    h2.a.getClass();
                }
                return new S(s2 != null ? s2.a : S.f4429b);
            case 9:
                float fFloatValue = ((Number) obj).floatValue();
                C0449k c0449k = (C0449k) this.f2620j;
                float f2 = c0449k.f5996w ? 1.0f : -1.0f;
                C0469u0 c0469u0 = c0449k.f5995v;
                long jD = c0469u0.d(c0469u0.g(f2 * fFloatValue));
                C0469u0 c0469u1 = ((C0463r0) this.f2622l).a;
                float f3 = c0469u0.f(c0469u0.d(C0469u0.a(c0469u1, c0469u1.f6069h, jD, 1))) * f2;
                if (Math.abs(f3) < Math.abs(fFloatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + f3 + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    ((Y) this.f2621k).a(cancellationException);
                }
                return p050s1.m.a;
            case 10:
                O o2 = (O) obj;
                p045r.I i3 = (p045r.I) this.f2620j;
                boolean z2 = i3.f6152y;
                P p = (P) this.f2621k;
                J j2 = (J) this.f2622l;
                if (z2) {
                    O.f(o2, p, j2.q(i3.f6148u), j2.q(i3.f6149v));
                } else {
                    O.d(o2, p, j2.q(i3.f6148u), j2.q(i3.f6149v));
                }
                return p050s1.m.a;
            case 11:
                p045r.K k3 = (p045r.K) this.f2622l;
                p045r.J j3 = k3.f6156u;
                J j4 = (J) this.f2621k;
                O.d((O) obj, (P) this.f2620j, j4.q(j3.a(j4.getLayoutDirection())), j4.q(k3.f6156u.f6153b));
                return p050s1.m.a;
            case 12:
                O o3 = (O) obj;
                List list = (List) this.f2620j;
                int size = list.size();
                int i4 = 0;
                while (true) {
                    p048s.p pVar = (p048s.p) this.f2621k;
                    if (i4 >= size) {
                        if (pVar != null) {
                            pVar.g(o3);
                        }
                        ((InterfaceC0119f0) this.f2622l).getValue();
                        return p050s1.m.a;
                    }
                    p048s.p pVar2 = (p048s.p) list.get(i4);
                    if (pVar2 != pVar) {
                        pVar2.g(o3);
                    }
                    i4++;
                }
                break;
            case 13:
                z zVar = (z) obj;
                ((InterfaceC0119f0) this.f2621k).setValue(zVar);
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) this.f2622l;
                boolean z3 = !F1.j.a((String) interfaceC0119f0.getValue(), zVar.a.a);
                C0043g c0043g = zVar.a;
                interfaceC0119f0.setValue(c0043g.a);
                if (z3) {
                    ((E1.c) this.f2620j).k(c0043g.a);
                }
                return p050s1.m.a;
            case 14:
                p010e0.d dVar2 = (p010e0.d) obj;
                T t2 = (T) this.f2620j;
                r0 r0VarD = t2.d();
                if (r0VarD != null) {
                    InterfaceC0315q interfaceC0315qD2 = dVar2.B().d();
                    long j5 = ((C0.J) t2.f7572x.getValue()).a;
                    long j6 = ((C0.J) t2.f7573y.getValue()).a;
                    long j7 = t2.f7571w;
                    boolean zB = C0.J.b(j5);
                    I0.t tVar2 = (I0.t) this.f2622l;
                    C0.H h3 = r0VarD.a;
                    C0305g c0305g = t2.f7570v;
                    if (!zB) {
                        c0305g.e(j7);
                        int iA = tVar2.a(C0.J.e(j5));
                        int iA2 = tVar2.a(C0.J.d(j5));
                        if (iA != iA2) {
                            interfaceC0315qD2.m(h3.j(iA, iA2), c0305g);
                        }
                    } else if (C0.J.b(j6)) {
                        z zVar2 = (z) this.f2621k;
                        if (!C0.J.b(zVar2.f1717b)) {
                            c0305g.e(j7);
                            long j8 = zVar2.f1717b;
                            int iA3 = tVar2.a(C0.J.e(j8));
                            int iA4 = tVar2.a(C0.J.d(j8));
                            if (iA3 != iA4) {
                                interfaceC0315qD2.m(h3.j(iA3, iA4), c0305g);
                            }
                        }
                    } else {
                        long jB = h3.a.f506b.b();
                        C0316s c0316s = new C0316s(jB);
                        if (jB == 16) {
                            c0316s = null;
                        }
                        long j9 = c0316s != null ? c0316s.a : C0316s.f4444b;
                        c0305g.e(C0316s.b(C0316s.d(j9) * 0.2f, j9));
                        int iA5 = tVar2.a(C0.J.e(j6));
                        int iA6 = tVar2.a(C0.J.d(j6));
                        if (iA5 != iA6) {
                            interfaceC0315qD2.m(h3.j(iA5, iA6), c0305g);
                        }
                    }
                    long j10 = h3.f516c;
                    float f4 = (int) (j10 >> 32);
                    C0.o oVar = h3.f515b;
                    boolean z4 = f4 < oVar.f564d || oVar.f563c || ((float) ((int) (j10 & 4294967295L))) < oVar.f565e;
                    G g2 = h3.a;
                    boolean z5 = z4 && !p031l0.c.t(g2.f510f, 3);
                    if (z5) {
                        long j11 = h3.f516c;
                        p003b0.d dVarG = S0.h.g(0L, S1.b.y((int) (j11 >> 32), (int) (j11 & 4294967295L)));
                        interfaceC0315qD2.k();
                        InterfaceC0315q.e(interfaceC0315qD2, dVarG);
                    }
                    C0.D d2 = g2.f506b.a;
                    N0.j jVar = d2.f499m;
                    N0.m mVar = d2.a;
                    if (jVar == null) {
                        jVar = N0.j.f2329b;
                    }
                    N0.j jVar2 = jVar;
                    M m2 = d2.f500n;
                    if (m2 == null) {
                        m2 = M.f4411d;
                    }
                    M m3 = m2;
                    p010e0.e eVar = d2.p;
                    if (eVar == null) {
                        eVar = p010e0.g.a;
                    }
                    p010e0.e eVar2 = eVar;
                    try {
                        AbstractC0313o abstractC0313oB = mVar.b();
                        N0.l lVar = N0.l.a;
                        if (abstractC0313oB != null) {
                            C0.o.h(h3.f515b, interfaceC0315qD2, abstractC0313oB, mVar != lVar ? mVar.c() : 1.0f, m3, jVar2, eVar2);
                        } else {
                            C0.o.g(h3.f515b, interfaceC0315qD2, mVar != lVar ? mVar.a() : C0316s.f4444b, m3, jVar2, eVar2);
                        }
                    } finally {
                        if (z5) {
                            interfaceC0315qD2.c();
                        }
                    }
                }
                return p050s1.m.a;
            default:
                I0.F f5 = (I0.F) ((u) this.f2622l).f805h;
                z zVarO = ((A.z) this.f2620j).o((List) obj);
                if (f5 != null) {
                    f5.a(null, zVarO);
                }
                ((E1.c) this.f2621k).k(zVarO);
                return p050s1.m.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i2) {
        super(1);
        this.f2619i = i2;
        this.f2620j = obj;
        this.f2621k = obj2;
        this.f2622l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ArrayList arrayList, p048s.p pVar, boolean z2, InterfaceC0119f0 interfaceC0119f0) {
        super(1);
        this.f2619i = 12;
        this.f2620j = arrayList;
        this.f2621k = pVar;
        this.f2622l = interfaceC0119f0;
    }
}
