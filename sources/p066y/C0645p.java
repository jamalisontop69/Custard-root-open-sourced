package p066y;

import C.Y;
import C.f0;
import C.r;
import C0.J;
import C0.K;
import E1.e;
import F1.k;
import I0.G;
import I0.t;
import I0.z;
import J.C0132m;
import K1.j;
import M1.C0183q;
import O0.b;
import R.f;
import V.a;
import V.l;
import V.o;
import androidx.compose.foundation.layout.d;
import p039o.N;
import p050s1.m;
import p057v.c;

/* JADX INFO: renamed from: y.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0645p extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f7737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ K f7738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p0 f7741m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f7742n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f7743o;
    public final /* synthetic */ o p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ o f7744q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ o f7745r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ o f7746s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c f7747t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Y f7748u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f7749v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f7750w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ E1.c f7751x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ t f7752y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ b f7753z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0645p(T t2, K k2, int i2, int i3, p0 p0Var, z zVar, r rVar, o oVar, o oVar2, o oVar3, o oVar4, c cVar, Y y2, boolean z2, boolean z3, E1.c cVar2, t tVar, b bVar) {
        super(2);
        this.f7737i = t2;
        this.f7738j = k2;
        this.f7739k = i2;
        this.f7740l = i3;
        this.f7741m = p0Var;
        this.f7742n = zVar;
        this.f7743o = rVar;
        this.p = oVar;
        this.f7744q = oVar2;
        this.f7745r = oVar3;
        this.f7746s = oVar4;
        this.f7747t = cVar;
        this.f7748u = y2;
        this.f7749v = z2;
        this.f7750w = z3;
        this.f7751x = cVar2;
        this.f7752y = tVar;
        this.f7753z = bVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        o u0Var;
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            l lVar = l.f3043b;
            T t2 = this.f7737i;
            o oVarD = d.d(lVar, ((O0.e) t2.f7556g.getValue()).f2383h, 0.0f, 2);
            int i2 = this.f7739k;
            int i3 = this.f7740l;
            K k2 = this.f7738j;
            o oVarB = a.b(oVarD, new I(i2, i3, k2));
            boolean zI = rVar.i(t2);
            Object objK = rVar.K();
            if (zI || objK == C0132m.a) {
                objK = new p052t0.Y(t2, 6);
                rVar.e0(objK);
            }
            E1.a aVar = (E1.a) objK;
            p0 p0Var = this.f7741m;
            N n2 = (N) p0Var.f7758e.getValue();
            z zVar = this.f7742n;
            long j2 = zVar.f1717b;
            int i4 = J.f524c;
            int iE = (int) (j2 >> 32);
            long j3 = p0Var.f7757d;
            if (iE == ((int) (j3 >> 32))) {
                int i5 = (int) (j2 & 4294967295L);
                iE = i5 != ((int) (4294967295L & j3)) ? i5 : J.e(j2);
            }
            p0Var.f7757d = zVar.f1717b;
            G gL = O.l(this.f7743o, zVar.a);
            int iOrdinal = n2.ordinal();
            if (iOrdinal == 0) {
                u0Var = new u0(p0Var, iE, gL, aVar);
            } else {
                if (iOrdinal != 1) {
                    throw new C0183q();
                }
                u0Var = new J(p0Var, iE, gL, aVar);
            }
            j.h(androidx.compose.foundation.relocation.a.a(a.b(S1.a.s(oVarB).g(u0Var).g(this.p).g(this.f7744q), new f0(k2, 4)).g(this.f7745r).g(this.f7746s), this.f7747t), f.b(-363167407, new C0644o(this.f7748u, this.f7737i, this.f7749v, this.f7750w, this.f7751x, this.f7742n, this.f7752y, this.f7753z, this.f7740l), rVar), rVar, 48);
        }
        return m.a;
    }
}
