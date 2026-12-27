package p048s;

import E1.a;
import F1.k;
import p051t.x;

/* JADX INFO: loaded from: classes.dex */
public final class z extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f6487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6488k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i2, int i3, int i4) {
        super(0);
        this.f6486i = i4;
        this.f6487j = i2;
        this.f6488k = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f6486i) {
            case 0:
                return new x(this.f6487j, this.f6488k);
            default:
                return new x(this.f6487j, this.f6488k);
        }
    }
}
