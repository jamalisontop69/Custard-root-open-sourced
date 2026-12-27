package V1;

import J.C0114d;
import J.Z;
import Y1.AbstractC0264u0;
import Y1.Q;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: V1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0216h implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3115h;

    public /* synthetic */ C0216h(int i2) {
        this.f3115h = i2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3115h) {
            case 0:
                return C0114d.M(Q.ROOT, Z.f1892m);
            case 1:
                return new Handler(Looper.getMainLooper());
            case 2:
                return new Handler(Looper.getMainLooper());
            case 3:
                W1.i.f3217i.getClass();
                return W1.b.e();
            case 4:
                X1.c.f3287d.setValue(Boolean.TRUE);
                return p050s1.m.a;
            case 5:
                X1.c.f3287d.setValue(Boolean.FALSE);
                return p050s1.m.a;
            case 6:
                X1.c.f3288e.setValue(0);
                return p050s1.m.a;
            case 7:
                X1.c.f3288e.setValue(0);
                return p050s1.m.a;
            case 8:
                return new Handler(Looper.getMainLooper());
            case 9:
                AbstractC0264u0.c(true);
                AbstractC0264u0.b(true);
                return p050s1.m.a;
            case 10:
                AbstractC0264u0.c(true);
                return p050s1.m.a;
            case 11:
                AbstractC0264u0.b(false);
                return p050s1.m.a;
            case 12:
                return Float.valueOf(Z1.d.f3931b.g());
            default:
                AbstractC0264u0.f3811b.clear();
                return p050s1.m.a;
        }
    }
}
