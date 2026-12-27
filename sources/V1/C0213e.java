package V1;

import J.InterfaceC0119f0;
import Y1.Q;

/* JADX INFO: renamed from: V1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0213e implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3110i;

    public /* synthetic */ C0213e(InterfaceC0119f0 interfaceC0119f0, int i2) {
        this.f3109h = i2;
        this.f3110i = interfaceC0119f0;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3109h) {
            case 0:
                this.f3110i.setValue(Boolean.FALSE);
                break;
            case 1:
                this.f3110i.setValue(Q.TERMINAL);
                break;
            case 2:
                this.f3110i.setValue(Boolean.FALSE);
                break;
            case 3:
                this.f3110i.setValue(Boolean.TRUE);
                break;
            case 4:
                this.f3110i.setValue(Boolean.FALSE);
                break;
            case 5:
                this.f3110i.setValue(Q.ADB);
                break;
            case 6:
                this.f3110i.setValue("pairing did not take, open the dialog again and retry");
                break;
            case 7:
                this.f3110i.setValue(Boolean.FALSE);
                break;
            case 8:
                this.f3110i.setValue(Boolean.TRUE);
                break;
            default:
                this.f3110i.setValue(Boolean.FALSE);
                break;
        }
        return p050s1.m.a;
    }
}
