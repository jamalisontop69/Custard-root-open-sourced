package androidx.compose.foundation;

import E1.f;
import F1.k;
import J.r;
import S0.h;
import V.o;
import p033m.n0;
import p039o.C0453m;
import p039o.N;

/* JADX INFO: loaded from: classes.dex */
public final class e extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n0 f4029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0453m f4031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f4033m = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n0 n0Var, boolean z2, C0453m c0453m, boolean z3) {
        super(3);
        this.f4029i = n0Var;
        this.f4030j = z2;
        this.f4031k = c0453m;
        this.f4032l = z3;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(1478351300);
        n0 n0Var = this.f4029i;
        boolean z2 = this.f4030j;
        C0453m c0453m = this.f4031k;
        boolean z3 = this.f4032l;
        o oVarG = h.L(new ScrollSemanticsElement(n0Var, z2, c0453m, z3), n0Var, this.f4033m ? N.f5872h : N.f5873i, z3, z2, c0453m, n0Var.f5521c, rVar).g(new ScrollingLayoutElement(n0Var, this.f4030j));
        rVar.r(false);
        return oVarG;
    }
}
