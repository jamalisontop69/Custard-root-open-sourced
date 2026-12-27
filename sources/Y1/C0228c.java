package Y1;

import J.InterfaceC0119f0;

/* JADX INFO: renamed from: Y1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0228c implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3570j;

    public /* synthetic */ C0228c(String str, InterfaceC0119f0 interfaceC0119f0, int i2) {
        this.f3568h = i2;
        this.f3569i = str;
        this.f3570j = interfaceC0119f0;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3568h) {
            case 0:
                this.f3570j.setValue(this.f3569i != null ? "connected" : "paired, waiting for connect");
                break;
            default:
                this.f3570j.setValue(this.f3569i);
                break;
        }
        return p050s1.m.a;
    }
}
