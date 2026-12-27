package V1;

import J.InterfaceC0119f0;
import Y1.C0232e;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3063h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3067l;

    public /* synthetic */ B(Context context, InterfaceC0119f0 interfaceC0119f0, Handler handler, InterfaceC0119f0 interfaceC0119f1) {
        this.f3064i = context;
        this.f3065j = interfaceC0119f0;
        this.f3066k = handler;
        this.f3067l = interfaceC0119f1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objT;
        switch (this.f3063h) {
            case 0:
                try {
                    this.f3064i.startActivity(((Intent) this.f3066k).addFlags(268435456));
                    objT = p050s1.m.a;
                } catch (Throwable th) {
                    objT = S0.h.t(th);
                }
                if (!(objT instanceof p050s1.h)) {
                    ((AtomicBoolean) this.f3067l).set(true);
                }
                ((CountDownLatch) this.f3065j).countDown();
                break;
            default:
                Context context = this.f3064i;
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) this.f3065j;
                Handler handler = (Handler) this.f3066k;
                S1.b.f(context, interfaceC0119f0, handler);
                S1.b.e(handler, new C0232e(0, (InterfaceC0119f0) this.f3067l, W1.r.f3242o.t()));
                break;
        }
    }

    public /* synthetic */ B(CountDownLatch countDownLatch, Context context, Intent intent, AtomicBoolean atomicBoolean) {
        this.f3065j = countDownLatch;
        this.f3064i = context;
        this.f3066k = intent;
        this.f3067l = atomicBoolean;
    }
}
