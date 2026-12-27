package p007c1;

import X0.c;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class H extends M {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f4461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f4462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f4463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f4464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f4465l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f4466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c[] f4467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f4468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public P f4469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f4470g;

    public H(P p, WindowInsets windowInsets) {
        super(p);
        this.f4468e = null;
        this.f4466c = windowInsets;
    }

    private c r(int i2, boolean z2) {
        c cVarA = c.f3277e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                cVarA = c.a(cVarA, s(i3, z2));
            }
        }
        return cVarA;
    }

    private c t() {
        P p = this.f4469f;
        return p != null ? p.a.i() : c.f3277e;
    }

    private c u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f4461h) {
            w();
        }
        Method method = f4462i;
        if (method != null && f4463j != null && f4464k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f4464k.get(f4465l.get(objInvoke));
                if (rect != null) {
                    return c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    private static void w() {
        try {
            f4462i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f4463j = cls;
            f4464k = cls.getDeclaredField("mVisibleInsets");
            f4465l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f4464k.setAccessible(true);
            f4465l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f4461h = true;
    }

    @Override // p007c1.M
    public void d(View view) {
        c cVarU = u(view);
        if (cVarU == null) {
            cVarU = c.f3277e;
        }
        x(cVarU);
    }

    @Override // p007c1.M
    public c f(int i2) {
        return r(i2, false);
    }

    @Override // p007c1.M
    public c g(int i2) {
        return r(i2, true);
    }

    @Override // p007c1.M
    public final c k() {
        if (this.f4468e == null) {
            WindowInsets windowInsets = this.f4466c;
            this.f4468e = c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f4468e;
    }

    @Override // p007c1.M
    public boolean n() {
        return this.f4466c.isRound();
    }

    @Override // p007c1.M
    public boolean o(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !v(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // p007c1.M
    public void p(c[] cVarArr) {
        this.f4467d = cVarArr;
    }

    @Override // p007c1.M
    public void q(P p) {
        this.f4469f = p;
    }

    public c s(int i2, boolean z2) {
        c cVarI;
        int i3;
        if (i2 == 1) {
            return z2 ? c.b(0, Math.max(t().f3278b, k().f3278b), 0, 0) : c.b(0, k().f3278b, 0, 0);
        }
        if (i2 == 2) {
            if (z2) {
                c cVarT = t();
                c cVarI2 = i();
                return c.b(Math.max(cVarT.a, cVarI2.a), 0, Math.max(cVarT.f3279c, cVarI2.f3279c), Math.max(cVarT.f3280d, cVarI2.f3280d));
            }
            c cVarK = k();
            P p = this.f4469f;
            cVarI = p != null ? p.a.i() : null;
            int iMin = cVarK.f3280d;
            if (cVarI != null) {
                iMin = Math.min(iMin, cVarI.f3280d);
            }
            return c.b(cVarK.a, 0, cVarK.f3279c, iMin);
        }
        c cVar = c.f3277e;
        if (i2 == 8) {
            c[] cVarArr = this.f4467d;
            cVarI = cVarArr != null ? cVarArr[3] : null;
            if (cVarI != null) {
                return cVarI;
            }
            c cVarK2 = k();
            c cVarT2 = t();
            int i4 = cVarK2.f3280d;
            if (i4 > cVarT2.f3280d) {
                return c.b(0, 0, 0, i4);
            }
            c cVar2 = this.f4470g;
            return (cVar2 == null || cVar2.equals(cVar) || (i3 = this.f4470g.f3280d) <= cVarT2.f3280d) ? cVar : c.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return j();
        }
        if (i2 == 32) {
            return h();
        }
        if (i2 == 64) {
            return l();
        }
        if (i2 != 128) {
            return cVar;
        }
        P p2 = this.f4469f;
        C0322e c0322eE = p2 != null ? p2.a.e() : e();
        if (c0322eE == null) {
            return cVar;
        }
        DisplayCutout displayCutout = c0322eE.a;
        return c.b(AbstractC0320c.d(displayCutout), AbstractC0320c.f(displayCutout), AbstractC0320c.e(displayCutout), AbstractC0320c.c(displayCutout));
    }

    public boolean v(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !s(i2, false).equals(c.f3277e);
    }

    public void x(c cVar) {
        this.f4470g = cVar;
    }
}
