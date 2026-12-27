package F;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import p006c0.C0316s;
import p006c0.I;

/* JADX INFO: loaded from: classes.dex */
public final class u extends View {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f744m = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f745n = new int[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H f746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Long f748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t f749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public E1.a f750l;

    private final void setRippleState(boolean z2) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f749k;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l2 = this.f748j;
        long jLongValue = jCurrentAnimationTimeMillis - (l2 != null ? l2.longValue() : 0L);
        if (z2 || jLongValue >= 5) {
            int[] iArr = z2 ? f744m : f745n;
            H h2 = this.f746h;
            if (h2 != null) {
                h2.setState(iArr);
            }
        } else {
            t tVar = new t(this, 0);
            this.f749k = tVar;
            postDelayed(tVar, 50L);
        }
        this.f748j = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(u uVar) {
        H h2 = uVar.f746h;
        if (h2 != null) {
            h2.setState(f745n);
        }
        uVar.f749k = null;
    }

    public final void b(p044q.l lVar, boolean z2, long j2, int i2, long j3, float f2, E1.a aVar) {
        if (this.f746h == null || !Boolean.valueOf(z2).equals(this.f747i)) {
            H h2 = new H(z2);
            setBackground(h2);
            this.f746h = h2;
            this.f747i = Boolean.valueOf(z2);
        }
        H h3 = this.f746h;
        F1.j.b(h3);
        this.f750l = aVar;
        Integer num = h3.f685j;
        if (num == null || num.intValue() != i2) {
            h3.f685j = Integer.valueOf(i2);
            G.a.a(h3, i2);
        }
        e(j2, j3, f2);
        if (z2) {
            h3.setHotspot(p003b0.c.d(lVar.a), p003b0.c.e(lVar.a));
        } else {
            h3.setHotspot(h3.getBounds().centerX(), h3.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f750l = null;
        t tVar = this.f749k;
        if (tVar != null) {
            removeCallbacks(tVar);
            t tVar2 = this.f749k;
            F1.j.b(tVar2);
            tVar2.run();
        } else {
            H h2 = this.f746h;
            if (h2 != null) {
                h2.setState(f745n);
            }
        }
        H h3 = this.f746h;
        if (h3 == null) {
            return;
        }
        h3.setVisible(false, false);
        unscheduleDrawable(h3);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j2, long j3, float f2) {
        H h2 = this.f746h;
        if (h2 == null) {
            return;
        }
        long jB = C0316s.b(K1.j.q(f2, 1.0f), j3);
        C0316s c0316s = h2.f684i;
        if (!(c0316s == null ? false : C0316s.c(c0316s.a, jB))) {
            h2.f684i = new C0316s(jB);
            h2.setColor(ColorStateList.valueOf(I.B(jB)));
        }
        Rect rect = new Rect(0, 0, H1.a.O(p003b0.f.d(j2)), H1.a.O(p003b0.f.b(j2)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        h2.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        E1.a aVar = this.f750l;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
