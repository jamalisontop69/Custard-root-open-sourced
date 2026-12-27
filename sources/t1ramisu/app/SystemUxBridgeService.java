package t1ramisu.app;

import F1.j;
import S0.h;
import X1.g;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import t1ramisu.app.SystemUxBridgeService;

/* JADX INFO: loaded from: classes.dex */
public final class SystemUxBridgeService extends Service {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f6924j = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HandlerThread f6925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Messenger f6926i;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Object objT;
        int callingUid = Binder.getCallingUid();
        if (callingUid != Process.myUid()) {
            try {
                objT = getPackageManager().getPackagesForUid(callingUid);
            } catch (Throwable th) {
                objT = h.t(th);
            }
            if (objT instanceof p050s1.h) {
                objT = null;
            }
            String[] strArr = (String[]) objT;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!j.a(str, "com.oculus.systemux")) {
                    }
                }
            }
            return null;
        }
        Messenger messenger = this.f6926i;
        if (messenger != null) {
            return messenger.getBinder();
        }
        j.h("messenger");
        throw null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        h.a = getApplicationContext();
        try {
            Context applicationContext = getApplicationContext();
            j.d(applicationContext, "getApplicationContext(...)");
            h.v(applicationContext);
        } catch (Throwable th) {
            h.t(th);
        }
        try {
            g gVar = g.a;
            Context applicationContext2 = getApplicationContext();
            j.d(applicationContext2, "getApplicationContext(...)");
            g.b(applicationContext2);
        } catch (Throwable th2) {
            h.t(th2);
        }
        HandlerThread handlerThread = new HandlerThread("tiramisu-ux-bridge");
        handlerThread.start();
        this.f6925h = handlerThread;
        HandlerThread handlerThread2 = this.f6925h;
        if (handlerThread2 != null) {
            this.f6926i = new Messenger(new Handler(handlerThread2.getLooper(), new Handler.Callback() { // from class: V1.G
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    Bundle bundleC;
                    SystemUxBridgeService systemUxBridgeService = this.a;
                    int i2 = SystemUxBridgeService.f6924j;
                    F1.j.e(message, "msg");
                    if (message.what == 1) {
                        Bundle data = message.getData();
                        if (data == null) {
                            data = new Bundle();
                        }
                        String string = data.getString("method");
                        if (string == null) {
                            string = "";
                        }
                        try {
                            Context applicationContext3 = systemUxBridgeService.getApplicationContext();
                            F1.j.d(applicationContext3, "getApplicationContext(...)");
                            bundleC = S1.a.C(applicationContext3, string, data);
                        } catch (Throwable th3) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("ok", false);
                            String message2 = th3.getMessage();
                            if (message2 == null) {
                                message2 = "bridge error";
                            }
                            bundle.putString("error", message2);
                            String message3 = th3.getMessage();
                            bundle.putString("message", message3 != null ? message3 : "bridge error");
                            bundleC = bundle;
                        }
                        try {
                            Messenger messenger = message.replyTo;
                            if (messenger != null) {
                                Message messageObtain = Message.obtain((Handler) null, 2);
                                messageObtain.setData(bundleC);
                                messenger.send(messageObtain);
                            }
                        } catch (Throwable th4) {
                            S0.h.t(th4);
                        }
                    }
                    return true;
                }
            }));
        } else {
            j.h("thread");
            throw null;
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            HandlerThread handlerThread = this.f6925h;
            if (handlerThread == null) {
                j.h("thread");
                throw null;
            }
            handlerThread.quitSafely();
            super.onDestroy();
        } catch (Throwable th) {
            h.t(th);
        }
    }
}
