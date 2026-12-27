package p033m;

import E1.a;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k0 f5498j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(k0 k0Var, int i2) {
        super(0);
        this.f5497i = i2;
        this.f5498j = k0Var;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f5497i) {
            case 0:
                return Float.valueOf(this.f5498j.f5502u.f());
            default:
                return Float.valueOf(this.f5498j.f5502u.f5522d.g());
        }
    }
}
