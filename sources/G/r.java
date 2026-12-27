package G;

import M1.InterfaceC0190y;
import p030l.C0376d;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0376d f1226m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f1227n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f1228o;
    public final /* synthetic */ C0092s p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p044q.i f1229q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0376d c0376d, float f2, boolean z2, C0092s c0092s, p044q.i iVar, p062w1.d dVar) {
        super(2, dVar);
        this.f1226m = c0376d;
        this.f1227n = f2;
        this.f1228o = z2;
        this.p = c0092s;
        this.f1229q = iVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((r) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new r(this.f1226m, this.f1227n, this.f1228o, this.p, this.f1229q, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d A[PHI: r3
  0x008d: PHI (r3v2 l.n0) = (r3v1 l.n0), (r3v1 l.n0), (r3v1 l.n0), (r3v3 l.n0), (r3v3 l.n0), (r3v3 l.n0), (r3v3 l.n0) binds: [B:44:0x00a6, B:47:0x00ab, B:53:0x00b7, B:30:0x008b, B:33:0x0091, B:36:0x0096, B:39:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        Object dVar;
        p030l.n0 n0Var;
        Object objE;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f1225l;
        p050s1.m mVar = p050s1.m.a;
        if (i2 == 0) {
            S0.h.R(obj);
            C0376d c0376d = this.f1226m;
            float f2 = ((O0.e) c0376d.f5212e.getValue()).f2383h;
            float f3 = this.f1227n;
            if (!O0.e.a(f2, f3)) {
                if (this.f1228o) {
                    float f4 = ((O0.e) c0376d.f5212e.getValue()).f2383h;
                    C0092s c0092s = this.p;
                    p030l.n0 n0Var2 = null;
                    if (O0.e.a(f4, c0092s.f1232b)) {
                        dVar = new p044q.l(0L);
                    } else if (O0.e.a(f4, c0092s.f1234d)) {
                        dVar = new p044q.g();
                    } else {
                        dVar = O0.e.a(f4, c0092s.f1233c) ? new p044q.d() : null;
                    }
                    this.f1225l = 2;
                    p030l.n0 n0Var3 = H.b.a;
                    p044q.i iVar = this.f1229q;
                    if (iVar != null) {
                        boolean z2 = iVar instanceof p044q.l;
                        n0Var = H.b.a;
                        if (z2 || (iVar instanceof p044q.b) || (iVar instanceof p044q.g) || (iVar instanceof p044q.d)) {
                            n0Var2 = n0Var;
                        }
                    } else if (dVar != null) {
                        boolean z3 = dVar instanceof p044q.l;
                        n0Var = H.b.f1353b;
                        if (z3 || (dVar instanceof p044q.b)) {
                            n0Var2 = n0Var;
                        } else if (dVar instanceof p044q.g) {
                            n0Var2 = H.b.f1354c;
                        } else if (dVar instanceof p044q.d) {
                            n0Var2 = n0Var;
                        }
                    }
                    p030l.n0 n0Var4 = n0Var2;
                    C0376d c0376d2 = this.f1226m;
                    if (n0Var4 == null ? (objE = c0376d2.e(new O0.e(f3), this)) != aVar : (objE = C0376d.c(c0376d2, new O0.e(f3), n0Var4, null, this, 12)) != aVar) {
                        objE = mVar;
                    }
                    if (objE == aVar) {
                        return aVar;
                    }
                } else {
                    O0.e eVar = new O0.e(f3);
                    this.f1225l = 1;
                    if (c0376d.e(eVar, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return mVar;
    }
}
