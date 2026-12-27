package p055u0;

import C0.C0037a;
import F1.u;
import J.AbstractC0145t;
import J.C0139p0;
import J.C0140q;
import J.D0;
import J.EnumC0154x0;
import J.InterfaceC0109a0;
import J.V;
import J.Z;
import J.r;
import M1.A;
import M1.P;
import N1.e;
import R.a;
import R1.d;
import S0.h;
import S1.b;
import V.p;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.J;
import androidx.lifecycle.v;
import java.lang.ref.WeakReference;
import konata.app.R;
import p052t0.f0;
import p062w1.i;
import p062w1.j;

/* JADX INFO: renamed from: u0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0579a extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f7209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IBinder f7210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i1 f7211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AbstractC0145t f7212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0140q f7213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7216o;

    public /* synthetic */ AbstractC0579a(Context context) {
        this(context, null, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC0145t abstractC0145t) {
        if (this.f7212k != abstractC0145t) {
            this.f7212k = abstractC0145t;
            if (abstractC0145t != null) {
                this.f7209h = null;
            }
            i1 i1Var = this.f7211j;
            if (i1Var != null) {
                i1Var.a();
                this.f7211j = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f7210i != iBinder) {
            this.f7210i = iBinder;
            this.f7209h = null;
        }
    }

    public abstract void a(int i2, r rVar);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i2, layoutParams);
    }

    public final void b() {
        if (this.f7215n) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f7211j == null) {
            try {
                this.f7215n = true;
                this.f7211j = k1.a(this, f(), new a(-656146368, new C0037a(this, 12), true));
            } finally {
                this.f7215n = false;
            }
        }
    }

    public void d(boolean z2, int i2, int i3, int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i4 - i2) - getPaddingRight(), (i5 - i3) - getPaddingBottom());
        }
    }

    public void e(int i2, int i3) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i2, i3);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i2)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i3)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [J.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [J.t] */
    /* JADX WARN: Type inference failed for: r1v15, types: [J.D0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [J.t] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v36 */
    public final AbstractC0145t f() {
        i iVar;
        C0139p0 c0139p0;
        AbstractC0145t abstractC0145t;
        int i2 = 2;
        ?? B2 = this.f7212k;
        if (B2 == 0) {
            B2 = e1.b(this);
            if (B2 == 0) {
                ViewParent parent = getParent();
                B2 = B2;
                while (B2 == 0 && (parent instanceof View)) {
                    AbstractC0145t abstractC0145tB = e1.b((View) parent);
                    parent = parent.getParent();
                    B2 = abstractC0145tB;
                }
            }
            if (B2 != 0) {
                ?? r3 = (!(B2 instanceof D0) || ((EnumC0154x0) ((D0) B2).f1771r.getValue()).compareTo(EnumC0154x0.f2035i) > 0) ? B2 : 0;
                if (r3 != 0) {
                    this.f7209h = new WeakReference(r3);
                }
            } else {
                B2 = 0;
            }
            if (B2 == 0) {
                WeakReference weakReference = this.f7209h;
                if (weakReference == null || (abstractC0145t = (AbstractC0145t) weakReference.get()) == null) {
                    B2 = 0;
                } else {
                    boolean z2 = abstractC0145t instanceof D0;
                    B2 = abstractC0145t;
                    if (z2) {
                        int iCompareTo = ((EnumC0154x0) ((D0) abstractC0145t).f1771r.getValue()).compareTo(EnumC0154x0.f2035i);
                        B2 = abstractC0145t;
                        if (iCompareTo <= 0) {
                            B2 = 0;
                        }
                    }
                }
                if (B2 == 0) {
                    if (!isAttachedToWindow()) {
                        b.Y("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC0145t abstractC0145tB2 = e1.b(view);
                    if (abstractC0145tB2 == null) {
                        ((U0) W0.a.get()).getClass();
                        i iVar2 = j.f7487h;
                        p050s1.j jVar = Y.f7195t;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            iVar = (i) Y.f7195t.getValue();
                        } else {
                            iVar = (i) Y.f7196u.get();
                            if (iVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                            }
                        }
                        i iVarJ = iVar.j(iVar2);
                        InterfaceC0109a0 interfaceC0109a0 = (InterfaceC0109a0) iVarJ.n(Z.f1888i);
                        if (interfaceC0109a0 != null) {
                            c0139p0 = new C0139p0(interfaceC0109a0);
                            V v2 = (V) c0139p0.f1941j;
                            synchronized (v2.a) {
                                v2.f1882d = false;
                            }
                        } else {
                            c0139p0 = null;
                        }
                        u uVar = new u();
                        i c0623w0 = (p) iVarJ.n(V.b.f3034v);
                        if (c0623w0 == null) {
                            c0623w0 = new C0623w0();
                            uVar.f805h = c0623w0;
                        }
                        if (c0139p0 != null) {
                            iVar2 = c0139p0;
                        }
                        i iVarJ2 = iVarJ.j(iVar2).j(c0623w0);
                        D0 d2 = new D0(iVarJ2);
                        synchronized (d2.f1756b) {
                            d2.f1770q = true;
                        }
                        d dVarA = A.a(iVarJ2);
                        InterfaceC0293t interfaceC0293tE = J.e(view);
                        v vVarC = interfaceC0293tE != null ? interfaceC0293tE.c() : null;
                        if (vVarC == null) {
                            b.Z("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new X0(view, d2));
                        vVarC.a(new b1(dVarA, c0139p0, d2, uVar, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, d2);
                        P p = P.f2224h;
                        Handler handler = view.getHandler();
                        int i3 = e.a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0624x(A.p(p, new N1.d(handler, "windowRecomposer cleanup", false).f2345m, null, new V0(d2, view, null), 2), i2));
                        B2 = d2;
                    } else {
                        if (!(abstractC0145tB2 instanceof D0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
                        }
                        B2 = (D0) abstractC0145tB2;
                    }
                    ?? r2 = ((EnumC0154x0) B2.f1771r.getValue()).compareTo(EnumC0154x0.f2035i) > 0 ? B2 : 0;
                    if (r2 != 0) {
                        this.f7209h = new WeakReference(r2);
                    }
                }
            }
        }
        return B2;
    }

    public final boolean getHasComposition() {
        return this.f7211j != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f7214m;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f7216o || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        d(z2, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        c();
        e(i2, i3);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i2);
    }

    public final void setParentCompositionContext(AbstractC0145t abstractC0145t) {
        setParentContext(abstractC0145t);
    }

    public final void setShowLayoutBounds(boolean z2) {
        this.f7214m = z2;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C0618u) ((f0) childAt)).setShowLayoutBounds(z2);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z2) {
        super.setTransitionGroup(z2);
        this.f7216o = true;
    }

    public final void setViewCompositionStrategy(L0 l2) {
        C0140q c0140q = this.f7213l;
        if (c0140q != null) {
            c0140q.b();
        }
        ((M) l2).getClass();
        ViewOnAttachStateChangeListenerC0624x viewOnAttachStateChangeListenerC0624x = new ViewOnAttachStateChangeListenerC0624x(this, 1);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0624x);
        C.r rVar = new C.r(11);
        h.z(this).a.add(rVar);
        this.f7213l = new C0140q(this, viewOnAttachStateChangeListenerC0624x, rVar, 6);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractC0579a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC0624x viewOnAttachStateChangeListenerC0624x = new ViewOnAttachStateChangeListenerC0624x(this, 1);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0624x);
        C.r rVar = new C.r(11);
        h.z(this).a.add(rVar);
        this.f7213l = new C0140q(this, viewOnAttachStateChangeListenerC0624x, rVar, 6);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        b();
        super.addView(view, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z2) {
        b();
        return super.addViewInLayout(view, i2, layoutParams, z2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        b();
        super.addView(view, i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i2, layoutParams);
    }
}
