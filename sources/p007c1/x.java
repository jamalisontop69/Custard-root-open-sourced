package p007c1;

import A.z;
import X0.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;
import p045r.D;

/* JADX INFO: loaded from: classes.dex */
public final class x implements View.OnApplyWindowInsetsListener {
    public final D a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P f4493b;

    public x(View view, D d2) {
        P pB;
        this.a = d2;
        int i2 = r.a;
        P pA = AbstractC0330m.a(view);
        if (pA != null) {
            pB = (Build.VERSION.SDK_INT >= 30 ? new F(pA) : new E(pA)).b();
        } else {
            pB = null;
        }
        this.f4493b = pB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        M m2;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f4493b = P.b(view, windowInsets);
            return y.h(view, windowInsets);
        }
        P pB = P.b(view, windowInsets);
        if (this.f4493b == null) {
            int i2 = r.a;
            this.f4493b = AbstractC0330m.a(view);
        }
        if (this.f4493b == null) {
            this.f4493b = pB;
            return y.h(view, windowInsets);
        }
        D dI = y.i(view);
        if (dI != null && Objects.equals(dI.f6132h, windowInsets)) {
            return y.h(view, windowInsets);
        }
        P p = this.f4493b;
        int i3 = 1;
        int i4 = 0;
        while (true) {
            m2 = pB.a;
            if (i3 > 256) {
                break;
            }
            if (!m2.f(i3).equals(p.a.f(i3))) {
                i4 |= i3;
            }
            i3 <<= 1;
        }
        if (i4 == 0) {
            return y.h(view, windowInsets);
        }
        P p2 = this.f4493b;
        if ((i4 & 8) != 0) {
            interpolator = m2.f(8).f3280d > p2.a.f(8).f3280d ? y.f4494d : y.f4495e;
        } else {
            interpolator = y.f4496f;
        }
        C c2 = new C(i4, interpolator, 160L);
        c2.a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c2.a.a());
        c cVarF = m2.f(i4);
        c cVarF2 = p2.a.f(i4);
        int iMin = Math.min(cVarF.a, cVarF2.a);
        int i5 = cVarF.f3278b;
        int i6 = cVarF2.f3278b;
        int iMin2 = Math.min(i5, i6);
        int i7 = cVarF.f3279c;
        int i8 = cVarF2.f3279c;
        int iMin3 = Math.min(i7, i8);
        int i9 = cVarF.f3280d;
        int i10 = i4;
        int i11 = cVarF2.f3280d;
        z zVar = new z(c.b(iMin, iMin2, iMin3, Math.min(i9, i11)), 10, c.b(Math.max(cVarF.a, cVarF2.a), Math.max(i5, i6), Math.max(i7, i8), Math.max(i9, i11)));
        y.e(view, windowInsets, false);
        duration.addUpdateListener(new v(c2, pB, p2, i10, view));
        duration.addListener(new w(view, c2));
        ViewTreeObserverOnPreDrawListenerC0324g viewTreeObserverOnPreDrawListenerC0324g = new ViewTreeObserverOnPreDrawListenerC0324g(view, new N1.c(view, c2, zVar, duration));
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0324g);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0324g);
        this.f4493b = pB;
        return y.h(view, windowInsets);
    }
}
