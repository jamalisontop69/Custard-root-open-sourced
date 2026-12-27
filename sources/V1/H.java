package V1;

import android.content.Context;
import android.content.SharedPreferences;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class H {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3082h;

    public H(boolean z2, boolean z3, boolean z4, boolean z5, int i2, boolean z6, String str, boolean z7) {
        this.a = z2;
        this.f3076b = z3;
        this.f3077c = z4;
        this.f3078d = z5;
        this.f3079e = i2;
        this.f3080f = z6;
        this.f3081g = str;
        this.f3082h = z7;
    }

    public static H a(H h2, boolean z2, boolean z3, boolean z4, boolean z5, int i2, String str, boolean z6, int i3) {
        boolean z7 = (i3 & 1) != 0 ? h2.a : z2;
        boolean z8 = (i3 & 2) != 0 ? h2.f3076b : z3;
        boolean z9 = (i3 & 4) != 0 ? h2.f3077c : z4;
        boolean z10 = (i3 & 8) != 0 ? h2.f3078d : z5;
        int i4 = (i3 & 16) != 0 ? h2.f3079e : i2;
        boolean z11 = h2.f3080f;
        String str2 = (i3 & 64) != 0 ? h2.f3081g : str;
        boolean z12 = (i3 & 128) != 0 ? h2.f3082h : z6;
        h2.getClass();
        F1.j.e(str2, "theme");
        return new H(z7, z8, z9, z10, i4, z11, str2, z12);
    }

    public final void b(Context context) {
        F1.j.e(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("tiramisu_settings", 0);
        F1.j.d(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putBoolean("root_on_boot", this.a).putBoolean("auto_open_manager", this.f3076b).putBoolean("keep_screen_on", this.f3077c).putBoolean("auto_shell_on_root", this.f3078d).putInt("crash_stalls", this.f3079e).putBoolean("frida", this.f3080f).putString("theme", this.f3081g).putBoolean("auto_check_updates", this.f3082h).apply();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return this.a == h2.a && this.f3076b == h2.f3076b && this.f3077c == h2.f3077c && this.f3078d == h2.f3078d && this.f3079e == h2.f3079e && this.f3080f == h2.f3080f && F1.j.a(this.f3081g, h2.f3081g) && this.f3082h == h2.f3082h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3082h) + B.j.c(B.j.d(AbstractC0382j.a(this.f3079e, B.j.d(B.j.d(B.j.d(Boolean.hashCode(this.a) * 31, 31, this.f3076b), 31, this.f3077c), 31, this.f3078d), 31), 31, this.f3080f), 31, this.f3081g);
    }

    public final String toString() {
        return "TiramisuSettings(rootOnBoot=" + this.a + ", autoOpenManager=" + this.f3076b + ", keepScreenOn=" + this.f3077c + ", autoShellOnRoot=" + this.f3078d + ", crashStalls=" + this.f3079e + ", frida=" + this.f3080f + ", theme=" + this.f3081g + ", autoCheckUpdates=" + this.f3082h + ")";
    }
}
