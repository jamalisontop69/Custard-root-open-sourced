package p039o;

import p030l.InterfaceC0385m;

/* JADX INFO: renamed from: o.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0435d {
    public static final C0433c a = C0433c.a;

    default float a(float f2, float f3, float f4) {
        a.getClass();
        float f5 = f3 + f2;
        if ((f2 >= 0.0f && f5 <= f4) || (f2 < 0.0f && f5 > f4)) {
            return 0.0f;
        }
        float f6 = f5 - f4;
        return Math.abs(f2) < Math.abs(f6) ? f2 : f6;
    }

    default InterfaceC0385m b() {
        a.getClass();
        return C0433c.f5952b;
    }
}
