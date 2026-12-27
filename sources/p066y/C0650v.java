package p066y;

import C.Y;
import C0.J;
import E1.c;
import F1.j;
import F1.k;
import H1.a;
import I0.F;
import I0.t;
import I0.z;
import J.C0135n0;
import p003b0.d;
import p046r0.r;
import p050s1.m;
import p053t1.C0554a;
import p055u0.S0;
import p055u0.T0;

/* JADX INFO: renamed from: y.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0650v extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f7827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f7828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S0 f7829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y f7830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z f7831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f7832n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0650v(T t2, boolean z2, S0 s2, Y y2, z zVar, t tVar) {
        super(1);
        this.f7827i = t2;
        this.f7828j = z2;
        this.f7829k = s2;
        this.f7830l = y2;
        this.f7831m = zVar;
        this.f7832n = tVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        F f2;
        r rVar;
        r rVar2;
        r rVar3 = (r) obj;
        T t2 = this.f7827i;
        t2.f7557h = rVar3;
        r0 r0VarD = t2.d();
        if (r0VarD != null) {
            r0VarD.f7799b = rVar3;
        }
        if (this.f7828j) {
            H hA = t2.a();
            H h2 = H.f7524i;
            C0135n0 c0135n0 = t2.f7564o;
            z zVar = this.f7831m;
            Y y2 = this.f7830l;
            if (hA == h2) {
                if (((Boolean) t2.f7561l.getValue()).booleanValue() && ((T0) this.f7829k).a()) {
                    y2.t();
                } else {
                    y2.m();
                }
                t2.f7562m.setValue(Boolean.valueOf(p031l0.c.I(y2, true)));
                t2.f7563n.setValue(Boolean.valueOf(p031l0.c.I(y2, false)));
                c0135n0.setValue(Boolean.valueOf(J.b(zVar.f1717b)));
            } else if (t2.a() == H.f7525j) {
                c0135n0.setValue(Boolean.valueOf(p031l0.c.I(y2, true)));
            }
            O.q(t2, zVar, this.f7832n);
            r0 r0VarD2 = t2.d();
            if (r0VarD2 != null && (f2 = t2.f7554e) != null && t2.b() && (rVar = r0VarD2.f7799b) != null && rVar.M() && (rVar2 = r0VarD2.f7800c) != null) {
                C0554a c0554a = new C0554a(rVar, 10);
                d dVarR = a.R(rVar);
                d dVarD = rVar.d(rVar2, false);
                if (j.a((F) f2.a.f1644b.get(), f2)) {
                    f2.f1666b.f(this.f7831m, this.f7832n, r0VarD2.a, c0554a, dVarR, dVarD);
                }
            }
        }
        return m.a;
    }
}
