package S0;

import G.C0075h;
import J.AbstractC0145t;
import J.C0114d;
import J.C0135n0;
import J.C0152w0;
import J.I;
import J.Z;
import M1.C0183q;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.J;
import java.util.UUID;
import konata.app.R;
import p055u0.AbstractC0579a;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AbstractC0579a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public O0.i f2824A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final I f2825B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Rect f2826C;
    public final T.t D;
    public Object E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C0135n0 f2827F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f2828G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int[] f2829H;
    public E1.a p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C f2830q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f2831r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f2832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A f2833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final WindowManager f2834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final WindowManager.LayoutParams f2835v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public B f2836w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public O0.k f2837x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0135n0 f2838y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0135n0 f2839z;

    public z(E1.a aVar, C c2, String str, View view, O0.b bVar, B b2, UUID uuid) {
        A a = new A();
        super(view.getContext());
        this.p = aVar;
        this.f2830q = c2;
        this.f2831r = str;
        this.f2832s = view;
        this.f2833t = a;
        Object systemService = view.getContext().getSystemService("window");
        F1.j.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f2834u = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        C c3 = this.f2830q;
        boolean zB = o.b(view);
        boolean z2 = c3.f2755b;
        int i2 = c3.a;
        if (z2 && zB) {
            i2 |= 8192;
        } else if (z2 && !zB) {
            i2 &= -8193;
        }
        layoutParams.flags = i2;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f2835v = layoutParams;
        this.f2836w = b2;
        this.f2837x = O0.k.f2388h;
        Z z3 = Z.f1892m;
        this.f2838y = C0114d.M(null, z3);
        this.f2839z = C0114d.M(null, z3);
        this.f2825B = C0114d.D(new A.y(this, 15));
        this.f2826C = new Rect();
        this.D = new T.t(new l(this, 2));
        setId(android.R.id.content);
        J.i(this, J.e(view));
        setTag(R.id.view_tree_view_model_store_owner, J.f(view));
        S1.b.U(this, S1.b.F(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.t0((float) 8));
        setOutlineProvider(new w(1));
        this.f2827F = C0114d.M(t.a, z3);
        this.f2829H = new int[2];
    }

    private final E1.e getContent() {
        return (E1.e) this.f2827F.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p046r0.r getParentLayoutCoordinates() {
        return (p046r0.r) this.f2839z.getValue();
    }

    private final void setContent(E1.e eVar) {
        this.f2827F.setValue(eVar);
    }

    private final void setParentLayoutCoordinates(p046r0.r rVar) {
        this.f2839z.setValue(rVar);
    }

    @Override // p055u0.AbstractC0579a
    public final void a(int i2, J.r rVar) {
        int i3;
        rVar.W(-857613600);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            getContent().i(rVar, 0);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(i2, 2, this);
        }
    }

    @Override // p055u0.AbstractC0579a
    public final void d(boolean z2, int i2, int i3, int i4, int i5) {
        super.d(z2, i2, i3, i4, i5);
        this.f2830q.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f2835v;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f2833t.getClass();
        this.f2834u.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.f2830q.f2756c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                E1.a aVar = this.p;
                if (aVar != null) {
                    aVar.b();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p055u0.AbstractC0579a
    public final void e(int i2, int i3) {
        this.f2830q.getClass();
        super.e(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f2825B.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f2835v;
    }

    public final O0.k getParentLayoutDirection() {
        return this.f2837x;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final O0.j m0getPopupContentSizebOM6tXw() {
        return (O0.j) this.f2838y.getValue();
    }

    public final B getPositionProvider() {
        return this.f2836w;
    }

    @Override // p055u0.AbstractC0579a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f2828G;
    }

    public AbstractC0579a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f2831r;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void h(AbstractC0145t abstractC0145t, E1.e eVar) {
        setParentCompositionContext(abstractC0145t);
        setContent(eVar);
        this.f2828G = true;
    }

    public final void i(E1.a aVar, C c2, String str, O0.k kVar) {
        int i2;
        this.p = aVar;
        this.f2831r = str;
        if (!F1.j.a(this.f2830q, c2)) {
            c2.getClass();
            WindowManager.LayoutParams layoutParams = this.f2835v;
            this.f2830q = c2;
            boolean zB = o.b(this.f2832s);
            boolean z2 = c2.f2755b;
            int i3 = c2.a;
            if (z2 && zB) {
                i3 |= 8192;
            } else if (z2 && !zB) {
                i3 &= -8193;
            }
            layoutParams.flags = i3;
            this.f2833t.getClass();
            this.f2834u.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = kVar.ordinal();
        if (iOrdinal != 0) {
            i2 = 1;
            if (iOrdinal != 1) {
                throw new C0183q();
            }
        } else {
            i2 = 0;
        }
        super.setLayoutDirection(i2);
    }

    public final void j() {
        p046r0.r parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.M()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jI = parentLayoutCoordinates.i();
            long jA = parentLayoutCoordinates.A(0L);
            long jB = H1.a.b(Math.round(p003b0.c.d(jA)), Math.round(p003b0.c.e(jA)));
            int i2 = (int) (jB >> 32);
            int i3 = (int) (jB & 4294967295L);
            O0.i iVar = new O0.i(i2, i3, ((int) (jI >> 32)) + i2, ((int) (jI & 4294967295L)) + i3);
            if (iVar.equals(this.f2824A)) {
                return;
            }
            this.f2824A = iVar;
            l();
        }
    }

    public final void k(p046r0.r rVar) {
        setParentLayoutCoordinates(rVar);
        j();
    }

    public final void l() {
        O0.j jVarM0getPopupContentSizebOM6tXw;
        O0.i iVar = this.f2824A;
        if (iVar == null || (jVarM0getPopupContentSizebOM6tXw = m0getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        A a = this.f2833t;
        a.getClass();
        View view = this.f2832s;
        Rect rect = this.f2826C;
        view.getWindowVisibleDisplayFrame(rect);
        long jD = K1.j.d(rect.right - rect.left, rect.bottom - rect.top);
        F1.t tVar = new F1.t();
        tVar.f804h = 0L;
        this.D.c(this, d.f2772o, new y(tVar, this, iVar, jD, jVarM0getPopupContentSizebOM6tXw.a));
        WindowManager.LayoutParams layoutParams = this.f2835v;
        long j2 = tVar.f804h;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        if (this.f2830q.f2758e) {
            a.a(this, (int) (jD >> 32), (int) (jD & 4294967295L));
        }
        a.getClass();
        this.f2834u.updateViewLayout(this, layoutParams);
    }

    @Override // p055u0.AbstractC0579a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D.d();
        if (!this.f2830q.f2756c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.E == null) {
            this.E = q.a(this.p);
        }
        q.b(this, this.E);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        T.t tVar = this.D;
        p006c0.v vVar = tVar.f2920g;
        if (vVar != null) {
            vVar.b();
        }
        tVar.b();
        if (Build.VERSION.SDK_INT >= 33) {
            q.c(this, this.E);
        }
        this.E = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f2830q.f2757d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            E1.a aVar = this.p;
            if (aVar != null) {
                aVar.b();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        E1.a aVar2 = this.p;
        if (aVar2 != null) {
            aVar2.b();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
    }

    public final void setParentLayoutDirection(O0.k kVar) {
        this.f2837x = kVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m1setPopupContentSizefhxjrPA(O0.j jVar) {
        this.f2838y.setValue(jVar);
    }

    public final void setPositionProvider(B b2) {
        this.f2836w = b2;
    }

    public final void setTestTag(String str) {
        this.f2831r = str;
    }
}
