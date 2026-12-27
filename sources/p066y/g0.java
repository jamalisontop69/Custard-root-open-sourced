package p066y;

import C.Y;
import E1.c;
import E1.f;
import F1.h;
import F1.k;
import I0.t;
import I0.z;
import J.C0132m;
import J.Z;
import J.r;
import M1.c0;
import V.o;
import androidx.compose.ui.input.key.a;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f7672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f7673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z f7674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f7675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f7676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f7677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ s0 f7678o;
    public final /* synthetic */ c p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f7679q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(T t2, Y y2, z zVar, boolean z2, boolean z3, t tVar, s0 s0Var, C0647s c0647s, int i2) {
        super(3);
        this.f7672i = t2;
        this.f7673j = y2;
        this.f7674k = zVar;
        this.f7675l = z2;
        this.f7676m = z3;
        this.f7677n = tVar;
        this.f7678o = s0Var;
        this.p = c0647s;
        this.f7679q = i2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(851809892);
        Object objK = rVar.K();
        Z z2 = C0132m.a;
        if (objK == z2) {
            objK = new C.g0();
            rVar.e0(objK);
        }
        C.g0 g0Var = (C.g0) objK;
        Object objK2 = rVar.K();
        if (objK2 == z2) {
            objK2 = new E();
            rVar.e0(objK2);
        }
        t tVar = this.f7677n;
        s0 s0Var = this.f7678o;
        f0 f0Var = new f0(this.f7672i, this.f7673j, this.f7674k, this.f7675l, this.f7676m, g0Var, tVar, s0Var, (E) objK2, this.p, this.f7679q);
        boolean zI = rVar.i(f0Var);
        Object objK3 = rVar.K();
        if (zI || objK3 == z2) {
            objK3 = new c0(1, f0Var, f0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 5);
            rVar.e0(objK3);
        }
        o oVarA = a.a((c) ((h) objK3));
        rVar.r(false);
        return oVarA;
    }
}
