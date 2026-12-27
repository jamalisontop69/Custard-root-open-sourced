package V1;

import Y1.AbstractC0264u0;
import Y1.C0232e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3073h;

    public /* synthetic */ E(int i2) {
        this.f3073h = i2;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        p050s1.f fVar;
        switch (this.f3073h) {
            case 0:
                Thread.sleep(350L);
                try {
                    S0.h.J("reboot");
                } catch (Throwable th) {
                    S0.h.t(th);
                    return;
                }
                break;
            case 1:
                X1.c.g(new C0216h(4));
                X1.c.e("INFO", "script injector started");
                while (X1.c.a.get()) {
                    try {
                        X1.c.f();
                    } catch (Exception e2) {
                        String message = e2.getMessage();
                        if (message == null) {
                            message = "crashed";
                        }
                        X1.c.e("ERR", "injector: ".concat(message));
                    }
                    try {
                        Thread.sleep(2000L);
                    } catch (InterruptedException unused) {
                    }
                    break;
                }
                X1.c.g(new C0216h(5));
                X1.c.e("WARN", "script injector stopped");
                break;
            default:
                try {
                    fVar = S0.h.K("id");
                } catch (Throwable th2) {
                    Boolean bool = Boolean.FALSE;
                    String message2 = th2.getMessage();
                    if (message2 == null) {
                        message2 = "root probe failed";
                    }
                    fVar = new p050s1.f(bool, message2);
                }
                int i2 = 1;
                AbstractC0264u0.d(new C0232e(i2, (String) fVar.f6500i, ((Boolean) fVar.f6499h).booleanValue()));
                AbstractC0264u0.f3816g = false;
                break;
        }
    }
}
