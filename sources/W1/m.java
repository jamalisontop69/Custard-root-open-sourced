package W1;

import F1.u;
import J.InterfaceC0119f0;
import Y1.C0272y0;
import Y1.V;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3231j;

    public /* synthetic */ m(Object obj, int i2, Object obj2) {
        this.f3229h = i2;
        this.f3230i = obj;
        this.f3231j = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    @Override // E1.a
    public final Object b() {
        Object objT;
        Object objT2;
        boolean z2;
        switch (this.f3229h) {
            case 0:
                try {
                    objT = Boolean.valueOf(((r) this.f3230i).f3248g.add((V) this.f3231j));
                    break;
                } catch (Throwable th) {
                    objT = S0.h.t(th);
                }
                return new p050s1.i(objT);
            case 1:
                String str = (String) this.f3230i;
                String str2 = (String) this.f3231j;
                T.q qVar = X1.c.f3289f;
                synchronized (qVar) {
                    String str3 = X1.c.f3290g.format(new Date());
                    F1.j.d(str3, "format(...)");
                    qVar.add(new V(str3, str, str2));
                    while (true) {
                        T.q qVar2 = X1.c.f3289f;
                        if (qVar2.size() > 150) {
                            qVar2.remove(0);
                        }
                    }
                }
                return p050s1.m.a;
            case 2:
                ArrayList arrayList = (ArrayList) this.f3230i;
                ArrayList arrayList2 = (ArrayList) this.f3231j;
                synchronized (X1.g.a) {
                    T.q qVar3 = X1.g.f3306b;
                    qVar3.clear();
                    T.q qVar4 = X1.g.f3307c;
                    qVar4.clear();
                    qVar3.addAll(arrayList);
                    qVar4.addAll(arrayList2);
                    X1.g.f3308d.setValue(Boolean.TRUE);
                }
                return p050s1.m.a;
            case 3:
                ((InterfaceC0119f0) this.f3231j).setValue(((u) this.f3230i).f805h != null ? "connected" : "could not connect, check wireless debugging on the headset");
                return p050s1.m.a;
            case 4:
                ((InterfaceC0119f0) this.f3231j).setValue(((c) this.f3230i).a);
                return p050s1.m.a;
            case 5:
                T.q qVar5 = (T.q) this.f3230i;
                qVar5.add(0, (String) this.f3231j);
                if (qVar5.size() > 8) {
                    qVar5.remove(qVar5.size() - 1);
                }
                return p050s1.m.a;
            default:
                String str4 = ((C0272y0) this.f3231j).f3877d;
                Context context = (Context) this.f3230i;
                if (str4 == null || L1.i.g0(str4)) {
                    Toast.makeText(context, "Could not open Meta settings", 0).show();
                } else {
                    PackageManager packageManager = context.getPackageManager();
                    ArrayList<Intent> arrayList3 = new ArrayList();
                    arrayList3.add(new Intent(str4).setPackage("com.oculus.settings"));
                    arrayList3.add(new Intent(str4));
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.oculus.settings");
                    if (launchIntentForPackage != null) {
                        arrayList3.add(launchIntentForPackage);
                    }
                    arrayList3.add(new Intent("android.settings.SETTINGS"));
                    if (arrayList3.isEmpty()) {
                        Toast.makeText(context, "Could not open Meta settings", 0).show();
                    } else {
                        for (Intent intent : arrayList3) {
                            intent.addFlags(268435456);
                            try {
                                if (intent.resolveActivity(packageManager) == null) {
                                    z2 = false;
                                } else {
                                    context.startActivity(intent);
                                    z2 = true;
                                }
                                objT2 = Boolean.valueOf(z2);
                            } catch (Throwable th2) {
                                objT2 = S0.h.t(th2);
                            }
                            Object obj = Boolean.FALSE;
                            if (objT2 instanceof p050s1.h) {
                                objT2 = obj;
                            }
                            if (((Boolean) objT2).booleanValue()) {
                            }
                        }
                        Toast.makeText(context, "Could not open Meta settings", 0).show();
                    }
                }
                return p050s1.m.a;
        }
    }
}
