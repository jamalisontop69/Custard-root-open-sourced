package p007c1;

import X0.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f4488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P f4489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f4491e;

    public v(C c2, P p, P p2, int i2, View view) {
        this.a = c2;
        this.f4488b = p;
        this.f4489c = p2;
        this.f4490d = i2;
        this.f4491e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C c2 = this.a;
        c2.a.c(animatedFraction);
        float fB = c2.a.b();
        PathInterpolator pathInterpolator = y.f4494d;
        int i2 = Build.VERSION.SDK_INT;
        P p = this.f4488b;
        G f2 = i2 >= 30 ? new F(p) : new E(p);
        int i3 = 1;
        while (i3 <= 256) {
            if ((this.f4490d & i3) == 0) {
                f2.c(i3, p.a.f(i3));
            } else {
                c cVarF = p.a.f(i3);
                c cVarF2 = this.f4489c.a.f(i3);
                int i4 = cVarF.a;
                float f3 = 1.0f - fB;
                int i5 = (int) (((double) ((i4 - cVarF2.a) * f3)) + 0.5d);
                int i6 = cVarF2.f3278b;
                int i7 = cVarF.f3278b;
                int i8 = (int) (((double) ((i7 - i6) * f3)) + 0.5d);
                int i9 = cVarF2.f3279c;
                int i10 = cVarF.f3279c;
                int i11 = (int) (((double) ((i10 - i9) * f3)) + 0.5d);
                int i12 = cVarF2.f3280d;
                int i13 = cVarF.f3280d;
                int i14 = (int) (((double) ((i13 - i12) * f3)) + 0.5d);
                int iMax = Math.max(0, i4 - i5);
                int iMax2 = Math.max(0, i7 - i8);
                int iMax3 = Math.max(0, i10 - i11);
                int iMax4 = Math.max(0, i13 - i14);
                f2.c(i3, (iMax == i5 && iMax2 == i8 && iMax3 == i11 && iMax4 == i14) ? cVarF : c.b(iMax, iMax2, iMax3, iMax4));
            }
            i3 <<= 1;
            fB = fB;
            p = p;
            c2 = c2;
        }
        P pB = f2.b();
        Collections.singletonList(c2);
        y.f(this.f4491e, pB);
    }
}
