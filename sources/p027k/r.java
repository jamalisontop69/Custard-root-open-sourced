package p027k;

import E1.a;
import F1.k;
import p030l.k0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k0 f5080j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(k0 k0Var, int i2) {
        super(0);
        this.f5079i = i2;
        this.f5080j = k0Var;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f5079i) {
            case 0:
                k0 k0Var = this.f5080j;
                Object objC = k0Var.c();
                x xVar = x.f5090j;
                return Boolean.valueOf(objC == xVar && k0Var.f5261d.getValue() == xVar);
            default:
                return Long.valueOf(this.f5080j.b());
        }
    }
}
