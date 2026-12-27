package p033m;

import E1.a;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n0 f5518j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(n0 n0Var, int i2) {
        super(0);
        this.f5517i = i2;
        this.f5518j = n0Var;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f5517i) {
            case 0:
                return Boolean.valueOf(this.f5518j.f() > 0);
            default:
                n0 n0Var = this.f5518j;
                return Boolean.valueOf(n0Var.a.g() < n0Var.f5522d.g());
        }
    }
}
