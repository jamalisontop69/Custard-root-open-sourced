package W1;

import V1.A;
import V1.y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3223h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f3225j;

    public /* synthetic */ k(r rVar, Context context) {
        this.f3225j = rVar;
        this.f3224i = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objT;
        byte b2;
        String string;
        switch (this.f3223h) {
            case 0:
                r rVar = this.f3225j;
                Context context = this.f3224i;
                try {
                    rVar.getClass();
                    try {
                        objT = S0.h.a;
                        break;
                    } catch (Throwable th) {
                        objT = S0.h.t(th);
                    }
                    if (objT instanceof p050s1.h) {
                        objT = null;
                    }
                    Context context2 = (Context) objT;
                    boolean zL = context2 != null ? r.L(context2) : false;
                    if (!zL) {
                        zL = r.v();
                    }
                    if (zL) {
                        rVar.G();
                        y.a(true);
                    }
                    if (!zL) {
                        b2 = context != null ? r.L(context) : false;
                    }
                    if (b2 != false && rVar.r() != o.f3235i) {
                        o oVarR = rVar.r();
                        o oVar = o.f3236j;
                        if (oVarR != oVar) {
                            rVar.f3245d.setValue("root active this boot");
                            rVar.a.setValue(oVar);
                            rVar.w("OK", "root already live this boot - nothing to run");
                            rVar.w("EXEC", "verified over adb: su -c id -> uid=0");
                            rVar.w("EXEC", "re-running the root engine on the same boot can crash VR");
                        }
                        rVar.G();
                        y.a(true);
                        Context context3 = S0.h.a;
                        if (context3 != null) {
                            new Thread(new A(context3, 1)).start();
                            break;
                        }
                    }
                    rVar.f3255n.set(false);
                    return;
                } catch (Throwable th2) {
                    rVar.f3255n.set(false);
                    throw th2;
                }
            default:
                Context context4 = this.f3224i;
                r rVar2 = this.f3225j;
                try {
                    r.f3242o.getClass();
                    if (r.K()) {
                        S0.h.a = context4.getApplicationContext();
                        S1.b.D(context4);
                        String strQ = S1.b.Q(context4);
                        if (strQ != null && (string = L1.i.r0(strQ).toString()) != null) {
                            String strW = L1.p.W(string, "'", "");
                            p050s1.f fVarK = S0.h.K("mkdir -p /data/misc/adb; touch /data/misc/adb/adb_keys; grep -qF '" + strW + "' /data/misc/adb/adb_keys || echo '" + strW + "' >> /data/misc/adb/adb_keys; chmod 640 /data/misc/adb/adb_keys; nohup setsid sh -c 'sleep 1; stop adbd; sleep 1; start adbd' </dev/null >/dev/null 2>&1 & echo BOOT_ROOT_READY");
                            boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
                            String str = (String) fVarK.f6500i;
                            if (zBooleanValue && L1.i.a0(str, "BOOT_ROOT_READY", false)) {
                                rVar2.w("OK", "boot root ready - adbd will launch the engine on every boot");
                            } else {
                                rVar2.w("ERR", "boot root setup failed (su exit " + (!zBooleanValue ? 1 : 0) + ")");
                            }
                        }
                    }
                    return;
                } catch (Exception e2) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "failed";
                    }
                    rVar2.w("ERR", "boot root setup: ".concat(message));
                    return;
                }
        }
    }

    public /* synthetic */ k(Context context, r rVar) {
        this.f3224i = context;
        this.f3225j = rVar;
    }
}
