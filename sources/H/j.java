package H;

import J.W0;
import p006c0.K;

/* JADX INFO: loaded from: classes.dex */
public final class j extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W0 f1383j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(W0 w2, int i2) {
        super(1);
        this.f1382i = i2;
        this.f1383j = w2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f1382i) {
            case 0:
                ((K) obj).a(((Number) this.f1383j.getValue()).floatValue());
                return p050s1.m.a;
            case 1:
                ((K) obj).a(((Number) this.f1383j.getValue()).floatValue());
                return p050s1.m.a;
            case 2:
                ((K) obj).a(((Number) this.f1383j.getValue()).floatValue());
                return p050s1.m.a;
            case 3:
                return (Float) ((E1.c) this.f1383j.getValue()).k(Float.valueOf(((Number) obj).floatValue()));
            default:
                ((E1.c) this.f1383j.getValue()).k(new p003b0.c(((p003b0.c) obj).a));
                return p050s1.m.a;
        }
    }
}
