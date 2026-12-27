package A;

import C.Y;
import android.os.CancellationSignal;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f84b;

    public /* synthetic */ u(Object obj, int i2) {
        this.a = i2;
        this.f84b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.a) {
            case 0:
                Y y2 = (Y) this.f84b;
                if (y2 != null) {
                    T t2 = y2.f327d;
                    if (t2 != null) {
                        t2.f(C0.J.f523b);
                    }
                    T t3 = y2.f327d;
                    if (t3 != null) {
                        t3.g(C0.J.f523b);
                        break;
                    }
                }
                break;
            default:
                ((M1.Y) this.f84b).a(null);
                break;
        }
    }
}
