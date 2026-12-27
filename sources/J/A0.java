package J;

import C0.C0037a;
import M1.InterfaceC0190y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p006c0.v f1729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f1731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D0 f1732o;
    public final /* synthetic */ E1.f p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0109a0 f1733q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(D0 d2, C0 c2, InterfaceC0109a0 interfaceC0109a0, p062w1.d dVar) {
        super(2, dVar);
        this.f1732o = d2;
        this.p = c2;
        this.f1733q = interfaceC0109a0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((A0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        A0 a2 = new A0(this.f1732o, (C0) this.p, this.f1733q, dVar);
        a2.f1731n = obj;
        return a2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0120 A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:56:0x011c, B:58:0x0120, B:61:0x0125), top: B:95:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0146 A[Catch: all -> 0x0149, TryCatch #4 {all -> 0x0149, blocks: (B:72:0x0142, B:74:0x0146, B:77:0x014b), top: B:102:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        P1.K k2;
        Object obj2;
        P.b bVar;
        M1.Y y2;
        Throwable th;
        p006c0.v vVar;
        List listX;
        D0 d2;
        D0 d3;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f1730m;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar = this.f1729l;
            y2 = (M1.Y) this.f1731n;
            try {
                S0.h.R(obj);
                vVar.b();
                d3 = this.f1732o;
                synchronized (d3.f1756b) {
                    try {
                        if (d3.f1757c == y2) {
                            d3.f1757c = null;
                        }
                        d3.u();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                P1.K k3 = D0.f1754v;
                Z.b(this.f1732o.f1774u);
                return p050s1.m.a;
            } catch (Throwable th3) {
                th = th3;
                vVar.b();
                d2 = this.f1732o;
                synchronized (d2.f1756b) {
                    try {
                        if (d2.f1757c == y2) {
                            d2.f1757c = null;
                        }
                        d2.u();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                P1.K k4 = D0.f1754v;
                Z.b(this.f1732o.f1774u);
                throw th;
            }
        }
        S0.h.R(obj);
        M1.Y yI = M1.A.i(((InterfaceC0190y) this.f1731n).z());
        D0 d4 = this.f1732o;
        synchronized (d4.f1756b) {
            Throwable th5 = d4.f1758d;
            if (th5 != null) {
                throw th5;
            }
            if (((EnumC0154x0) d4.f1771r.getValue()).compareTo(EnumC0154x0.f2035i) <= 0) {
                throw new IllegalStateException("Recomposer shut down".toString());
            }
            if (d4.f1757c != null) {
                throw new IllegalStateException("Recomposer already running".toString());
            }
            d4.f1757c = yI;
            d4.u();
        }
        C0037a c0037a = new C0037a(this.f1732o, 2);
        I0.n nVar = T.n.a;
        T.n.f(T.m.f2888k);
        synchronized (T.n.f2890b) {
            T.n.f2895g = p053t1.l.r0(T.n.f2895g, c0037a);
        }
        p006c0.v vVar2 = new p006c0.v(c0037a, 2);
        P1.K k5 = D0.f1754v;
        Z z2 = this.f1732o.f1774u;
        do {
            k2 = D0.f1754v;
            obj2 = (M.c) k2.getValue();
            bVar = (P.b) obj2;
            O.c cVar = bVar.f2437j;
            if (!cVar.containsKey(z2)) {
                boolean zIsEmpty = bVar.isEmpty();
                Q.b bVar2 = Q.b.a;
                if (zIsEmpty) {
                    bVar = new P.b(z2, z2, cVar.a(z2, new P.a(bVar2, bVar2)));
                } else {
                    Object obj3 = bVar.f2436i;
                    Object obj4 = cVar.get(obj3);
                    F1.j.b(obj4);
                    bVar = new P.b(bVar.f2435h, z2, cVar.a(obj3, new P.a(((P.a) obj4).a, z2)).a(z2, new P.a(obj3, bVar2)));
                }
            }
            if (obj2 == bVar) {
                break;
            }
            R1.t tVar = Q1.c.f2542b;
            if (obj2 == null) {
                obj2 = tVar;
            }
        } while (!k2.j(obj2, bVar));
        try {
            D0 d5 = this.f1732o;
            synchronized (d5.f1756b) {
                listX = d5.x();
            }
            int size = listX.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((C0151w) listX.get(i3)).r();
            }
            C0158z0 c0158z0 = new C0158z0((C0) this.p, this.f1733q, null);
            this.f1731n = yI;
            this.f1729l = vVar2;
            this.f1730m = 1;
            if (M1.A.d(c0158z0, this) == aVar) {
                return aVar;
            }
            y2 = yI;
            vVar = vVar2;
            vVar.b();
            d3 = this.f1732o;
            synchronized (d3.f1756b) {
                if (d3.f1757c == y2) {
                    d3.f1757c = null;
                }
                d3.u();
                P1.K k6 = D0.f1754v;
                Z.b(this.f1732o.f1774u);
                return p050s1.m.a;
            }
        } catch (Throwable th6) {
            y2 = yI;
            th = th6;
            vVar = vVar2;
            vVar.b();
            d2 = this.f1732o;
            synchronized (d2.f1756b) {
                if (d2.f1757c == y2) {
                    d2.f1757c = null;
                }
                d2.u();
                P1.K k7 = D0.f1754v;
                Z.b(this.f1732o.f1774u);
                throw th;
            }
        }
    }
}
