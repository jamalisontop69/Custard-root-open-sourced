package p055u0;

import R0.k;
import S1.b;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import p052t0.D;

/* JADX INFO: renamed from: u0.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0584c0 extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f7234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f7235i;

    public C0584c0(Context context) {
        super(context);
        setClipChildren(false);
        this.f7234h = new HashMap();
        this.f7235i = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<k, D> getHolderToLayoutNode() {
        return this.f7234h;
    }

    public final HashMap<D, k> getLayoutNodeToHolder() {
        return this.f7235i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        for (k kVar : this.f7234h.keySet()) {
            kVar.layout(kVar.getLeft(), kVar.getTop(), kVar.getRight(), kVar.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (!(View.MeasureSpec.getMode(i2) == 1073741824)) {
            b.X("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (!(View.MeasureSpec.getMode(i3) == 1073741824)) {
            b.X("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
        for (k kVar : this.f7234h.keySet()) {
            int i5 = kVar.f2655y;
            if (i5 != Integer.MIN_VALUE && (i4 = kVar.f2656z) != Integer.MIN_VALUE) {
                kVar.measure(i5, i4);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            D d2 = (D) this.f7234h.get(childAt);
            if (childAt.isLayoutRequested() && d2 != null) {
                D.S(d2, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
