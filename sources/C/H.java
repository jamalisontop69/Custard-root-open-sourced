package C;

import F.C0060h;
import J.InterfaceC0119f0;
import J.W0;
import p030l.C0388p;
import p054u.InterfaceC0578y;

/* JADX INFO: loaded from: classes.dex */
public final class H extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W0 f284j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(W0 w2, int i2) {
        super(0);
        this.f283i = i2;
        this.f284j = w2;
    }

    @Override // E1.a
    public final Object b() {
        W0 w2 = this.f284j;
        switch (this.f283i) {
            case 0:
                return new p003b0.c(((p003b0.c) w2.getValue()).a);
            case 1:
                C0388p c0388p = M.a;
                return new p003b0.c(((p003b0.c) w2.getValue()).a);
            case 2:
                return (C0060h) w2.getValue();
            case 3:
                return Boolean.valueOf(((Number) w2.getValue()).floatValue() > 0.0f);
            case 4:
                return Boolean.valueOf(((Number) w2.getValue()).floatValue() > 0.0f);
            case 5:
                return new p048s.h((E1.c) w2.getValue());
            case 6:
                return new p051t.f((E1.c) w2.getValue());
            case 7:
                return (InterfaceC0578y) ((E1.a) w2.getValue()).b();
            default:
                Boolean bool = (Boolean) ((InterfaceC0119f0) w2).getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
