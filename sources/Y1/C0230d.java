package Y1;

import J.InterfaceC0119f0;

/* JADX INFO: renamed from: Y1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0230d implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Exception f3579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3580j;

    public /* synthetic */ C0230d(Exception exc, InterfaceC0119f0 interfaceC0119f0, int i2) {
        this.f3578h = i2;
        this.f3579i = exc;
        this.f3580j = interfaceC0119f0;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3578h) {
            case 0:
                String message = this.f3579i.getMessage();
                if (message == null) {
                    message = "pairing crashed";
                }
                this.f3580j.setValue(message);
                break;
            default:
                String message2 = this.f3579i.getMessage();
                if (message2 == null) {
                    message2 = "connect crashed";
                }
                this.f3580j.setValue(message2);
                break;
        }
        return p050s1.m.a;
    }
}
