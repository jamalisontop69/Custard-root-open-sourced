package Y1;

import J.C0114d;
import J.C0135n0;
import V1.C0216h;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: Y1.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0264u0 {
    public static final Handler a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T.q f3811b = new T.q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final T.q f3812c = new T.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0135n0 f3813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0135n0 f3814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile int f3815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f3816g;

    static {
        Boolean bool = Boolean.FALSE;
        J.Z z2 = J.Z.f1892m;
        f3813d = C0114d.M(bool, z2);
        f3814e = C0114d.M(bool, z2);
    }

    public static void a(final String str, final int i2) {
        F1.j.e(str, "text");
        d(new E1.a() { // from class: Y1.s0
            @Override // E1.a
            public final Object b() {
                p050s1.f fVar = new p050s1.f(Integer.valueOf(i2), str);
                T.q qVar = AbstractC0264u0.f3811b;
                qVar.add(fVar);
                if (qVar.size() > 1200) {
                    qVar.g(0, 400);
                }
                return p050s1.m.a;
            }
        });
    }

    public static void b(boolean z2) {
        if (f3816g) {
            return;
        }
        f3816g = true;
        if (!z2) {
            d(new C0216h(10));
        }
        if (!z2) {
            a("retrying root connection...", 2);
        }
        new Thread(new V1.E(2)).start();
    }

    public static void c(boolean z2) {
        f3814e.setValue(Boolean.valueOf(z2));
    }

    public static void d(E1.a aVar) {
        if (F1.j.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.b();
        } else {
            a.post(new R0.a(aVar, 6));
        }
    }
}
