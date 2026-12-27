package F;

import J.C0114d;
import J.C0135n0;
import J.Z;
import M1.C0171e;
import M1.C0179m;
import M1.C0181o;
import M1.S;
import M1.X;
import M1.e0;
import p030l.AbstractC0377e;
import p030l.C0376d;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public p003b0.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p003b0.c f730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0376d f731f = AbstractC0377e.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0376d f732g = AbstractC0377e.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0376d f733h = AbstractC0377e.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0179m f734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0135n0 f735j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f736k;

    public p(p003b0.c cVar, float f2, boolean z2) {
        this.a = cVar;
        this.f727b = f2;
        this.f728c = z2;
        C0179m c0179m = new C0179m(true);
        c0179m.U(null);
        this.f734i = c0179m;
        Boolean bool = Boolean.FALSE;
        Z z3 = Z.f1892m;
        this.f735j = C0114d.M(bool, z3);
        this.f736k = C0114d.M(bool, z3);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p062w1.d dVar) throws Throwable {
        i iVar;
        Object objU;
        Object objD;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i2 = iVar.f714n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.f714n = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, dVar);
            }
        } else {
            iVar = new i(this, dVar);
        }
        Object obj = iVar.f712l;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = iVar.f714n;
        p050s1.m mVar = p050s1.m.a;
        if (i3 != 0) {
            if (i3 == 1) {
                this = iVar.f711k;
                S0.h.R(obj);
            } else if (i3 == 2) {
                this = iVar.f711k;
                S0.h.R(obj);
                iVar.f711k = null;
                iVar.f714n = 3;
                this.getClass();
                objD = M1.A.d(new o(this, null), iVar);
                if (objD != aVar) {
                    objD = mVar;
                }
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            return mVar;
        }
        S0.h.R(obj);
        iVar.f711k = this;
        iVar.f714n = 1;
        Object objD2 = M1.A.d(new m(this, null), iVar);
        if (objD2 != aVar) {
            objD2 = mVar;
        }
        if (objD2 == aVar) {
            return aVar;
        }
        this.f735j.setValue(Boolean.TRUE);
        iVar.f711k = this;
        iVar.f714n = 2;
        while (true) {
            C0179m c0179m = this.f734i;
            Object objR = c0179m.R();
            if (!(objR instanceof S)) {
                if (!(objR instanceof C0181o)) {
                    objU = M1.A.u(objR);
                    break;
                }
                throw ((C0181o) objR).a;
            }
            if (c0179m.e0(objR) >= 0) {
                e0 e0Var = new e0(p056u1.c.e(iVar), c0179m);
                e0Var.s();
                e0Var.x(new C0171e(M1.A.l(c0179m, false, new X(e0Var, 1), 3), 1));
                objU = e0Var.q();
                break;
            }
        }
        if (objU == aVar) {
            return aVar;
        }
        iVar.f711k = null;
        iVar.f714n = 3;
        this.getClass();
        objD = M1.A.d(new o(this, null), iVar);
        if (objD != aVar) {
            objD = mVar;
        }
        if (objD == aVar) {
            return aVar;
        }
        return mVar;
    }
}
