package p052t0;

import E1.a;
import F1.j;
import F1.k;
import p046r0.O;
import p050s1.m;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class H extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K f6680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f0 f6681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f6682k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k2, f0 f0Var, long j2) {
        super(0);
        this.f6680i = k2;
        this.f6681j = f0Var;
        this.f6682k = j2;
    }

    @Override // E1.a
    public final Object b() {
        N nO0;
        K k2 = this.f6680i;
        O placementScope = null;
        if (AbstractC0534f.p(k2.a)) {
            Z z2 = k2.a().f6806v;
            if (z2 != null) {
                placementScope = z2.p;
            }
        } else {
            Z z3 = k2.a().f6806v;
            if (z3 != null && (nO0 = z3.O0()) != null) {
                placementScope = nO0.p;
            }
        }
        if (placementScope == null) {
            placementScope = ((C0618u) this.f6681j).getPlacementScope();
        }
        N nO1 = k2.a().O0();
        j.b(nO1);
        O.e(placementScope, nO1, this.f6682k);
        return m.a;
    }
}
