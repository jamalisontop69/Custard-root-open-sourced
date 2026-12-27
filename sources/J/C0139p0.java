package J;

import C.C0034x;
import M1.C0173g;
import android.view.Choreographer;
import p039o.C0436d0;

/* JADX INFO: renamed from: J.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0139p0 implements InterfaceC0109a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f1940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1941j;

    public C0139p0(Choreographer choreographer, p055u0.Y y2) {
        this.f1939h = 1;
        this.f1940i = choreographer;
        this.f1941j = y2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    @Override // J.InterfaceC0109a0
    public final Object A(E1.c cVar, p062w1.d dVar) {
        C0137o0 c0137o0;
        boolean z2;
        Object objQ;
        switch (this.f1939h) {
            case 0:
                if (dVar instanceof C0137o0) {
                    c0137o0 = (C0137o0) dVar;
                    int i2 = c0137o0.f1937o;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0137o0.f1937o = i2 - Integer.MIN_VALUE;
                    } else {
                        c0137o0 = new C0137o0(this, dVar);
                    }
                } else {
                    c0137o0 = new C0137o0(this, dVar);
                }
                Object objA = c0137o0.f1935m;
                p065x1.a aVar = p065x1.a.f7495h;
                int i3 = c0137o0.f1937o;
                if (i3 != 0) {
                    if (i3 == 1) {
                        cVar = c0137o0.f1934l;
                        this = c0137o0.f1933k;
                        S0.h.R(objA);
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        S0.h.R(objA);
                    }
                    return objA;
                }
                S0.h.R(objA);
                V v2 = (V) this.f1941j;
                c0137o0.f1933k = this;
                c0137o0.f1934l = cVar;
                c0137o0.f1937o = 1;
                synchronized (v2.a) {
                    z2 = v2.f1882d;
                }
                if (z2) {
                    objQ = p050s1.m.a;
                } else {
                    C0173g c0173g = new C0173g(1, p056u1.c.e(c0137o0));
                    c0173g.s();
                    synchronized (v2.a) {
                        v2.f1880b.add(c0173g);
                    }
                    c0173g.u(new C0034x(v2, 9, c0173g));
                    objQ = c0173g.q();
                    if (objQ != aVar) {
                        objQ = p050s1.m.a;
                    }
                }
                if (objQ == aVar) {
                    return aVar;
                }
                InterfaceC0109a0 interfaceC0109a0 = (InterfaceC0109a0) this.f1940i;
                c0137o0.f1933k = null;
                c0137o0.f1934l = null;
                c0137o0.f1937o = 2;
                objA = interfaceC0109a0.A(cVar, c0137o0);
                if (objA == aVar) {
                    return aVar;
                }
                return objA;
            default:
                p055u0.Y y2 = (p055u0.Y) this.f1941j;
                if (y2 == null) {
                    p062w1.g gVarN = dVar.v().n(p062w1.e.f7485h);
                    y2 = gVarN instanceof p055u0.Y ? (p055u0.Y) gVarN : null;
                }
                C0173g c0173g2 = new C0173g(1, p056u1.c.e(dVar));
                c0173g2.s();
                E e2 = new E(c0173g2, this, cVar);
                if (y2 == null || !F1.j.a(y2.f7197j, (Choreographer) this.f1940i)) {
                    ((Choreographer) this.f1940i).postFrameCallback(e2);
                    c0173g2.u(new C0436d0(this, 11, e2));
                } else {
                    synchronized (y2.f7199l) {
                        y2.f7201n.add(e2);
                        if (!y2.f7203q) {
                            y2.f7203q = true;
                            y2.f7197j.postFrameCallback(y2.f7204r);
                        }
                        break;
                    }
                    c0173g2.u(new C0436d0(y2, 10, e2));
                }
                return c0173g2.q();
        }
    }

    @Override // p062w1.i
    public final p062w1.i j(p062w1.i iVar) {
        switch (this.f1939h) {
            case 0:
                break;
        }
        return p058v0.a.d(this, iVar);
    }

    @Override // p062w1.i
    public final p062w1.g n(p062w1.h hVar) {
        switch (this.f1939h) {
            case 0:
                break;
        }
        return p058v0.a.b(this, hVar);
    }

    @Override // p062w1.i
    public final p062w1.i q(p062w1.h hVar) {
        switch (this.f1939h) {
            case 0:
                break;
        }
        return p058v0.a.c(this, hVar);
    }

    @Override // p062w1.i
    public final Object u(Object obj, E1.e eVar) {
        switch (this.f1939h) {
            case 0:
                break;
        }
        return eVar.i(obj, this);
    }

    public C0139p0(InterfaceC0109a0 interfaceC0109a0) {
        this.f1939h = 0;
        this.f1940i = interfaceC0109a0;
        this.f1941j = new V();
    }
}
