package V0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public b(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }
}
