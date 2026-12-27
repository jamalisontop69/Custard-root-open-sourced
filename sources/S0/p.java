package S0;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements OnBackInvokedCallback {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E1.a f2802b;

    public /* synthetic */ p(E1.a aVar, int i2) {
        this.a = i2;
        this.f2802b = aVar;
    }

    public final void onBackInvoked() {
        int i2 = this.a;
        E1.a aVar = this.f2802b;
        switch (i2) {
            case 0:
                if (aVar != null) {
                    aVar.b();
                }
                break;
            default:
                F1.j.e(aVar, "$onBackInvoked");
                aVar.b();
                break;
        }
    }
}
