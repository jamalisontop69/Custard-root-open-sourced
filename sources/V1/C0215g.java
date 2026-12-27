package V1;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: V1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0215g implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3114i;

    public /* synthetic */ C0215g(Context context, int i2) {
        this.f3113h = i2;
        this.f3114i = context;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3113h) {
            case 0:
                S0.h.E(this.f3114i);
                break;
            case 1:
                S0.h.E(this.f3114i);
                break;
            default:
                Context context = this.f3114i;
                for (Object obj : p053t1.m.a0(new Intent().setClassName("com.android.settings", "com.android.settings.Settings$WirelessDebuggingActivity").addFlags(268435456), new Intent().setClassName("com.android.settings", "com.android.settings.Settings$DevelopmentSettingsDashboardActivity").addFlags(268435456), new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").addFlags(268435456))) {
                    F1.j.d(obj, "next(...)");
                    try {
                        context.startActivity((Intent) obj);
                        break;
                    } catch (ActivityNotFoundException | Exception unused) {
                    }
                }
                break;
        }
        return p050s1.m.a;
    }
}
