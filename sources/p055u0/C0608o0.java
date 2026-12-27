package p055u0;

import F1.j;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import konata.app.R;
import p006c0.AbstractC0301c;
import p006c0.InterfaceC0315q;

/* JADX INFO: renamed from: u0.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0608o0 extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7301h;

    public C0608o0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(InterfaceC0315q interfaceC0315q, View view, long j2) {
        super.drawChild(AbstractC0301c.a(interfaceC0315q), view, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            j.c(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((O0) childAt).f7167o) {
                this.f7301h = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f7301h = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f7301h) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
