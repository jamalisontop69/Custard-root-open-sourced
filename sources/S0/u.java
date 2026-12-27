package S0;

import G.C0075h;
import J.C0114d;
import J.C0135n0;
import J.C0152w0;
import J.Z;
import android.content.Context;
import android.view.View;
import android.view.Window;
import p055u0.AbstractC0579a;

/* JADX INFO: loaded from: classes.dex */
public final class u extends AbstractC0579a {
    public final Window p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0135n0 f2806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2808s;

    public u(Context context, Window window) {
        super(context);
        this.p = window;
        this.f2806q = C0114d.M(s.a, Z.f1892m);
    }

    @Override // p055u0.AbstractC0579a
    public final void a(int i2, J.r rVar) {
        int i3;
        rVar.W(1735448596);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            ((E1.e) this.f2806q.getValue()).i(rVar, 0);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(i2, 1, this);
        }
    }

    @Override // p055u0.AbstractC0579a
    public final void d(boolean z2, int i2, int i3, int i4, int i5) {
        View childAt;
        super.d(z2, i2, i3, i4, i5);
        if (this.f2807r || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.p.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // p055u0.AbstractC0579a
    public final void e(int i2, int i3) {
        if (this.f2807r) {
            super.e(i2, i3);
            return;
        }
        super.e(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // p055u0.AbstractC0579a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f2808s;
    }
}
