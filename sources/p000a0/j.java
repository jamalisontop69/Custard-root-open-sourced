package p000a0;

import E1.c;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3951j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i2, int i3) {
        super(1);
        this.f3950i = i3;
        this.f3951j = i2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3950i) {
            case 0:
                Boolean boolC = d.C((t) obj, this.f3951j);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
            default:
                Boolean boolC2 = d.C((t) obj, this.f3951j);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : false);
        }
    }
}
