package p002b;

import F1.j;
import android.window.BackEvent;

/* JADX INFO: renamed from: b.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0295b {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4310d;

    public C0295b(BackEvent backEvent) {
        j.e(backEvent, "backEvent");
        C0294a c0294a = C0294a.a;
        float fD = c0294a.d(backEvent);
        float fE = c0294a.e(backEvent);
        float fB = c0294a.b(backEvent);
        int iC = c0294a.c(backEvent);
        this.a = fD;
        this.f4308b = fE;
        this.f4309c = fB;
        this.f4310d = iC;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.f4308b);
        sb.append(", progress=");
        sb.append(this.f4309c);
        sb.append(", swipeEdge=");
        return B.j.i(sb, this.f4310d, '}');
    }
}
