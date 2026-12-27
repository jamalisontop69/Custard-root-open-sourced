package M1;

/* JADX INFO: renamed from: M1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0167a extends i0 implements p062w1.d, InterfaceC0190y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p062w1.i f2233j;

    public AbstractC0167a(p062w1.i iVar, boolean z2) {
        super(z2);
        U((Y) iVar.n(C0187v.f2280i));
        this.f2233j = iVar.j(this);
    }

    @Override // M1.i0
    public final String I() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // M1.i0
    public final void T(C0183q c0183q) {
        A.k(c0183q, this.f2233j);
    }

    @Override // M1.i0
    public final void b0(Object obj) {
        if (!(obj instanceof C0181o)) {
            i0(obj);
            return;
        }
        C0181o c0181o = (C0181o) obj;
        Throwable th = c0181o.a;
        c0181o.getClass();
        h0(th, C0181o.f2269b.get(c0181o) != 0);
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        Throwable thA = p050s1.i.a(obj);
        if (thA != null) {
            obj = new C0181o(thA, false);
        }
        Object objX = X(obj);
        if (objX == A.f2201e) {
            return;
        }
        E(objX);
    }

    public void h0(Throwable th, boolean z2) {
    }

    public void i0(Object obj) {
    }

    public final void j0(EnumC0191z enumC0191z, AbstractC0167a abstractC0167a, E1.e eVar) {
        Object objI;
        int iOrdinal = enumC0191z.ordinal();
        if (iOrdinal == 0) {
            S1.a.T(eVar, abstractC0167a, this);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                F1.j.e(eVar, "<this>");
                p056u1.c.e(p056u1.c.d(eVar, abstractC0167a, this)).d(p050s1.m.a);
                return;
            }
            if (iOrdinal != 3) {
                throw new C0183q();
            }
            try {
                p062w1.i iVar = this.f2233j;
                Object objL = R1.a.l(iVar, null);
                try {
                    if (eVar instanceof p068y1.a) {
                        F1.x.d(2, eVar);
                        objI = eVar.i(abstractC0167a, this);
                    } else {
                        objI = p056u1.c.f(eVar, abstractC0167a, this);
                    }
                    R1.a.g(iVar, objL);
                    if (objI != p065x1.a.f7495h) {
                        d(objI);
                    }
                } catch (Throwable th) {
                    R1.a.g(iVar, objL);
                    throw th;
                }
            } catch (Throwable th2) {
                d(S0.h.t(th2));
            }
        }
    }

    @Override // p062w1.d
    public final p062w1.i v() {
        return this.f2233j;
    }

    @Override // M1.InterfaceC0190y
    public final p062w1.i z() {
        return this.f2233j;
    }
}
