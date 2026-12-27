package p046r0;

import E1.e;
import F1.k;
import J.AbstractC0145t;
import p050s1.m;
import p052t0.D;

/* JADX INFO: loaded from: classes.dex */
public final class X extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f6286j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Y y2, int i2) {
        super(2);
        this.f6285i = i2;
        this.f6286j = y2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f6285i) {
            case 0:
                this.f6286j.a().f6252i = (AbstractC0145t) obj2;
                break;
            case 1:
                D dA = this.f6286j.a();
                ((D) obj).Y(new A(dA, (e) obj2, dA.f6265w));
                break;
            default:
                D d2 = (D) obj;
                D d3 = d2.f6640F;
                Y y2 = this.f6286j;
                if (d3 == null) {
                    d3 = new D(d2, y2.a);
                    d2.f6640F = d3;
                }
                y2.f6287b = d3;
                y2.a().e();
                D dA2 = y2.a();
                b0 b0Var = dA2.f6253j;
                b0 b0Var2 = y2.a;
                if (b0Var != b0Var2) {
                    dA2.f6253j = b0Var2;
                    dA2.f(false);
                    D.S(dA2.f6251h, false, 7);
                }
                break;
        }
        return m.a;
    }
}
