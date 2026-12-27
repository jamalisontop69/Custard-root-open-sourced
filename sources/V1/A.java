package V1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3062i;

    public /* synthetic */ A(Context context, int i2) {
        this.f3061h = i2;
        this.f3062i = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object objT;
        Object objT2;
        Object objT3;
        Object objT4;
        switch (this.f3061h) {
            case 0:
                Context context = this.f3062i;
                W1.b bVar = W1.b.a;
                PackageManager packageManager = context.getPackageManager();
                ArrayList arrayList = new ArrayList();
                try {
                    objT = packageManager.getLaunchIntentForPackage("konata.app");
                } catch (Throwable th) {
                    objT = S0.h.t(th);
                }
                if (objT instanceof p050s1.h) {
                    objT = null;
                }
                Intent intent = (Intent) objT;
                if (intent != null) {
                    arrayList.add(intent);
                }
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.LAUNCHER");
                intent2.setPackage("konata.app");
                arrayList.add(intent2);
                arrayList.add(new Intent().setClassName("konata.app", "com.goingpara.app.ManagerActivity"));
                Iterator it = arrayList.iterator();
                F1.j.d(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    F1.j.d(next, "next(...)");
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    new Handler(Looper.getMainLooper()).post(new B(countDownLatch, context, (Intent) next, atomicBoolean));
                    try {
                        countDownLatch.await(3L, TimeUnit.SECONDS);
                    } catch (Throwable th2) {
                        S0.h.t(th2);
                    }
                    if (atomicBoolean.get()) {
                        break;
                    }
                    break;
                }
                S0.h.a = context;
                try {
                    objT2 = bVar.f(context);
                } catch (Throwable th3) {
                    objT2 = S0.h.t(th3);
                }
                if (objT2 instanceof p050s1.h) {
                    objT2 = null;
                }
                String str = (String) objT2;
                if (str != null) {
                    try {
                        objT4 = bVar.l(context, str, "am start --user 0 -n konata.app/com.goingpara.app.ManagerActivity 2>&1; rc=$?; if [ $rc -ne 0 ]; then monkey -p konata.app -c android.intent.category.LAUNCHER 1 2>&1; fi", 20);
                    } catch (Throwable th4) {
                        objT4 = S0.h.t(th4);
                    }
                    W1.a aVar = (W1.a) (objT4 instanceof p050s1.h ? null : objT4);
                    if (aVar != null && aVar.a == 0 && S0.h.B(aVar.f3205b)) {
                    }
                }
                try {
                    objT3 = S0.h.K("am start --user 0 -n konata.app/com.goingpara.app.ManagerActivity 2>&1; rc=$?; if [ $rc -ne 0 ]; then monkey -p konata.app -c android.intent.category.LAUNCHER 1 2>&1; fi");
                } catch (Throwable th5) {
                    objT3 = S0.h.t(th5);
                }
                Throwable thA = p050s1.i.a(objT3);
                if (thA != null) {
                    Boolean bool = Boolean.FALSE;
                    String message = thA.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    objT3 = new p050s1.f(bool, message);
                }
                p050s1.f fVar = (p050s1.f) objT3;
                boolean zBooleanValue = ((Boolean) fVar.f6499h).booleanValue();
                String str2 = (String) fVar.f6500i;
                if (!zBooleanValue || !S0.h.B(str2)) {
                    SimpleDateFormat simpleDateFormat = D.a;
                    D.e("could not open custard manager");
                }
                break;
            case 1:
                try {
                    S0.h.l(this.f3062i);
                } catch (Throwable th6) {
                    S0.h.t(th6);
                    return;
                }
                break;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new A(this.f3062i, 3));
                break;
            default:
                p038n1.f.s(this.f3062i, new p038n1.d(), p038n1.f.a, false);
                break;
        }
    }
}
