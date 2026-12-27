package t1ramisu.app.update;

import F1.j;
import J.C0135n0;
import Z1.c;
import Z1.d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class UpdateReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        j.e(context, "context");
        j.e(intent, "intent");
        if (intent.getIntExtra("android.content.pm.extra.STATUS", -1) == 0) {
            C0135n0 c0135n0 = d.a;
            d.a.setValue(c.f3925j);
            d.f("Update installed");
            return;
        }
        C0135n0 c0135n1 = d.a;
        d.a.setValue(c.f3929n);
        d.f("Install did not finish");
    }
}
