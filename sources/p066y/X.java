package p066y;

import E1.a;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class X extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b0 f7584j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(b0 b0Var, int i2) {
        super(0);
        this.f7583i = i2;
        this.f7584j = b0Var;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f7583i) {
            case 0:
                this.f7584j.a();
                break;
            default:
                this.f7584j.onCancel();
                break;
        }
        return m.a;
    }
}
