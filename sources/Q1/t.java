package Q1;

import C0.C0037a;
import M1.A;
import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p068y1.c implements InterfaceC0197f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC0197f f2581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p062w1.i f2582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p062w1.i f2584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p062w1.d f2585o;

    public t(InterfaceC0197f interfaceC0197f, p062w1.i iVar) {
        super(q.f2578h, p062w1.j.f7487h);
        this.f2581k = interfaceC0197f;
        this.f2582l = iVar;
        this.f2583m = ((Number) iVar.u(0, s.f2580i)).intValue();
    }

    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        try {
            Object objQ = q(dVar, obj);
            return objQ == p065x1.a.f7495h ? objQ : p050s1.m.a;
        } catch (Throwable th) {
            this.f2584n = new o(th, dVar.v());
            throw th;
        }
    }

    @Override // p068y1.a
    public final StackTraceElement n() {
        return null;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Throwable thA = p050s1.i.a(obj);
        if (thA != null) {
            this.f2584n = new o(thA, v());
        }
        p062w1.d dVar = this.f2585o;
        if (dVar != null) {
            dVar.d(obj);
        }
        return p065x1.a.f7495h;
    }

    public final Object q(p062w1.d dVar, Object obj) {
        p062w1.i iVarV = dVar.v();
        A.f(iVarV);
        p062w1.i iVar = this.f2584n;
        if (iVar != iVarV) {
            if (iVar instanceof o) {
                throw new IllegalStateException(L1.j.S("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((o) iVar).f2576h + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) iVarV.u(0, new C0037a(this, 4))).intValue() != this.f2583m) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f2582l + ",\n\t\tbut emission happened in " + iVarV + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f2584n = iVarV;
        }
        this.f2585o = dVar;
        E1.f fVar = v.a;
        InterfaceC0197f interfaceC0197f = this.f2581k;
        F1.j.c(interfaceC0197f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objG = fVar.g(interfaceC0197f, obj, this);
        if (!F1.j.a(objG, p065x1.a.f7495h)) {
            this.f2585o = null;
        }
        return objG;
    }

    @Override // p068y1.a, p068y1.d
    public final p068y1.d r() {
        p062w1.d dVar = this.f2585o;
        if (dVar instanceof p068y1.d) {
            return (p068y1.d) dVar;
        }
        return null;
    }

    @Override // p068y1.c, p062w1.d
    public final p062w1.i v() {
        p062w1.i iVar = this.f2584n;
        return iVar == null ? p062w1.j.f7487h : iVar;
    }
}
