package p055u0;

import A.C0006g;
import A.z;
import A0.m;
import A0.n;
import A0.p;
import C.d0;
import E1.c;
import F.F;
import F.t;
import I0.A;
import I0.C;
import J.C0114d;
import J.C0135n0;
import J.C0149v;
import J.I;
import J.Z;
import L.d;
import M1.C0183q;
import M1.c0;
import O0.k;
import S0.w;
import T.C0208b;
import V.o;
import W.a;
import W.f;
import W1.q;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.InterfaceC0279e;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.J;
import androidx.lifecycle.v;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p000a0.e;
import p000a0.g;
import p006c0.B;
import p006c0.C0300b;
import p006c0.C0303e;
import p006c0.y;
import p007c1.AbstractC0335s;
import p021i.E;
import p021i.l;
import p021i.s;
import p030l.AbstractC0382j;
import p037n0.C0427e;
import p037n0.h;
import p037n0.u;
import p037n0.x;
import p046r0.O;
import p046r0.S;
import p046r0.T;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.C0547t;
import p052t0.D;
import p052t0.K;
import p052t0.P;
import p052t0.e0;
import p052t0.f0;
import p052t0.h0;
import p052t0.k0;
import p052t0.l0;
import p052t0.n0;
import p052t0.r;
import p053t1.C0554a;
import p062w1.i;
import p070z0.j;

/* JADX INFO: renamed from: u0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0618u extends ViewGroup implements f0, l0, x, InterfaceC0279e {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static Class f7340G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static Method f7341H0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f7342A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f7343A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f7344B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final r f7345B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0427e f7346C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final C0586d0 f7347C0;
    public final F D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f7348D0;
    public c E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final j f7349E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final a f7350F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final C0611q f7351F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f7352G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0593h f7353H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final h0 f7354I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f7355J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0584c0 f7356K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C0608o0 f7357L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public O0.a f7358M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f7359N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final P f7360O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final C0580a0 f7361P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f7362Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final int[] f7363R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final float[] f7364S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float[] f7365T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final float[] f7366U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f7367V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f7368W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f7369a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f7370b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C0135n0 f7371c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final I f7372d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public c f7373e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0595i f7374f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC0597j f7375g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7376h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC0599k f7377h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7378i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final C f7379i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p052t0.F f7380j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final A f7381j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f7382k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final AtomicReference f7383k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f7384l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final C0600k0 f7385l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f7386m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final C0615s0 f7387m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewOnDragListenerC0606n0 f7388n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final C0135n0 f7389n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final T0 f7390o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f7391o0;
    public final A.F p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final C0135n0 f7392p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final D f7393q;
    public final p025j0.b q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0618u f7394r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final p028k0.c f7395r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f7396s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final p049s0.c f7397s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final G f7398t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final U f7399t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public X.c f7400u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public MotionEvent f7401u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0591g f7402v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f7403v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0303e f7404w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final z f7405w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f f7406x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final d f7407x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f7408y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final RunnableC0614s f7409y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayList f7410z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final t f7411z0;

    /* JADX WARN: Type inference failed for: r2v17, types: [u0.i] */
    /* JADX WARN: Type inference failed for: r2v18, types: [u0.j] */
    /* JADX WARN: Type inference failed for: r2v19, types: [u0.k] */
    public C0618u(Context context, i iVar) {
        k kVar;
        super(context);
        this.f7376h = 9205357640488583168L;
        this.f7378i = true;
        this.f7380j = new p052t0.F();
        O0.d dVarA = K1.j.a(context);
        Z z2 = Z.f1890k;
        this.f7382k = C0114d.M(dVarA, z2);
        A0.d dVar = new A0.d();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(dVar);
        this.f7384l = new b(new c0(1, this, C0618u.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 3), new q(2, this, C0618u.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0, 2), new c0(1, this, C0618u.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 4), new e(0, this, C0618u.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 5), new e(0, this, C0618u.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 6), new H.f(0, 1, C0618u.class, this, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"));
        ViewOnDragListenerC0606n0 viewOnDragListenerC0606n0 = new ViewOnDragListenerC0606n0();
        this.f7386m = iVar;
        this.f7388n = viewOnDragListenerC0606n0;
        this.f7390o = new T0();
        o oVarA = androidx.compose.ui.input.key.a.a(new C0609p(this, 0));
        o oVarA2 = androidx.compose.ui.input.rotary.a.a();
        this.p = new A.F(12);
        D d2 = new D(3, 0, false);
        d2.Y(T.f6283b);
        d2.V(getDensity());
        d2.Z(emptySemanticsElement.g(oVarA2).g(oVarA).g(((b) getFocusOwner()).f4175i).g(viewOnDragListenerC0606n0.f7298c));
        this.f7393q = d2;
        this.f7394r = this;
        this.f7396s = new n(getRoot(), dVar);
        G g2 = new G(this);
        this.f7398t = g2;
        this.f7400u = new X.c(this, new e(0, this, M.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 4));
        C0591g c0591g = new C0591g();
        Object systemService = context.getSystemService("accessibility");
        F1.j.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f7402v = c0591g;
        this.f7404w = new C0303e(this);
        this.f7406x = new f();
        this.f7408y = new ArrayList();
        this.f7346C = new C0427e();
        D root = getRoot();
        F f2 = new F();
        f2.f679b = root;
        C0547t c0547t = (C0547t) root.D.f1997c;
        I0.n nVar = new I0.n();
        nVar.a = c0547t;
        nVar.f1704b = new h(0);
        s sVar = new s();
        sVar.a = E.a;
        sVar.f4936b = l.a;
        sVar.f4937c = p024j.a.f4986c;
        sVar.d(E.f(10));
        nVar.f1705c = sVar;
        f2.f680c = nVar;
        f2.f681d = new A.F(25);
        f2.f682e = new r();
        this.D = f2;
        this.E = C0605n.f7292j;
        this.f7350F = new a(this, getAutofillTree());
        this.f7353H = new C0593h(context);
        this.f7354I = new h0(new C0609p(this, 1));
        this.f7360O = new P(getRoot());
        this.f7361P = new C0580a0(ViewConfiguration.get(context));
        this.f7362Q = H1.a.b(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f7363R = new int[]{0, 0};
        this.f7364S = B.a();
        this.f7365T = B.a();
        this.f7366U = B.a();
        this.f7367V = -1L;
        this.f7369a0 = 9187343241974906880L;
        this.f7370b0 = true;
        Z z3 = Z.f1892m;
        this.f7371c0 = C0114d.M(null, z3);
        this.f7372d0 = C0114d.D(new r(this, 1));
        this.f7374f0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: u0.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.J();
            }
        };
        this.f7375g0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: u0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.J();
            }
        };
        this.f7377h0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: u0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z4) {
                p028k0.c cVar = this.a.f7395r0;
                int i2 = z4 ? 1 : 2;
                cVar.getClass();
                cVar.a.setValue(new p028k0.a(i2));
            }
        };
        C c2 = new C(getView(), this);
        this.f7379i0 = c2;
        this.f7381j0 = new A(c2);
        this.f7383k0 = new AtomicReference(null);
        this.f7385l0 = new C0600k0(getTextInputService());
        this.f7387m0 = new C0615s0();
        this.f7389n0 = C0114d.M(p031l0.c.q(context), z2);
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = Build.VERSION.SDK_INT;
        this.f7391o0 = i2 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        k kVar2 = k.f2388h;
        if (layoutDirection != 0) {
            kVar = layoutDirection != 1 ? null : k.f2389i;
        } else {
            kVar = kVar2;
        }
        this.f7392p0 = C0114d.M(kVar != null ? kVar : kVar2, z3);
        this.q0 = new p025j0.b(this);
        this.f7395r0 = new p028k0.c(isInTouchMode() ? 1 : 2);
        this.f7397s0 = new p049s0.c(this);
        this.f7399t0 = new U(this);
        this.f7405w0 = new z(18);
        this.f7407x0 = new d(new E1.a[16]);
        this.f7409y0 = new RunnableC0614s(this);
        this.f7411z0 = new t(this, 10);
        this.f7345B0 = new r(this, 0);
        this.f7347C0 = new C0586d0();
        addOnAttachStateChangeListener(this.f7400u);
        setWillNotDraw(false);
        setFocusable(true);
        L.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        p007c1.r.a(this, g2);
        setOnDragListener(viewOnDragListenerC0606n0);
        getRoot().e(this);
        H.a.a(this);
        this.f7349E0 = i2 >= 31 ? new j() : null;
        this.f7351F0 = new C0611q(this);
    }

    public static final void a(C0618u c0618u, int i2, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iE;
        G g2 = c0618u.f7398t;
        if (F1.j.a(str, g2.E)) {
            int iE2 = g2.f7090C.e(i2);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        if (!F1.j.a(str, g2.f7091F) || (iE = g2.D.e(i2)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iE);
    }

    @p050s1.a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0601l get_viewTreeOwners() {
        return (C0601l) this.f7371c0.getValue();
    }

    public static final boolean h(C0618u c0618u, p000a0.b bVar, p003b0.d dVar) {
        Integer numJ;
        if (c0618u.isFocused() || c0618u.hasFocus()) {
            return true;
        }
        return super.requestFocus((bVar == null || (numJ = p000a0.d.J(bVar.a)) == null) ? 130 : numJ.intValue(), dVar != null ? p006c0.I.z(dVar) : null);
    }

    public static void i(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof C0618u) {
                ((C0618u) childAt).w();
            } else if (childAt instanceof ViewGroup) {
                i((ViewGroup) childAt);
            }
        }
    }

    public static long j(int i2) {
        long j2;
        long j3;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                j2 = ((long) 0) << 32;
                size = Integer.MAX_VALUE;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j3 = size;
                j2 = j3 << 32;
            }
            return j2 | j3;
        }
        j2 = ((long) 0) << 32;
        j3 = size;
        return j2 | j3;
    }

    public static void n(D d2) {
        d2.A();
        d dVarW = d2.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                n((D) objArr[i3]);
                i3++;
            } while (i3 < i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public static boolean p(MotionEvent motionEvent) {
        boolean z2;
        float x2 = motionEvent.getX();
        if (Float.isInfinite(x2) || Float.isNaN(x2)) {
            z2 = true;
        } else {
            float y2 = motionEvent.getY();
            if (Float.isInfinite(y2) || Float.isNaN(y2)) {
                z2 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z2 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (!z2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 1; i2 < pointerCount; i2++) {
                float x3 = motionEvent.getX(i2);
                if (Float.isInfinite(x3) || Float.isNaN(x3)) {
                    z2 = true;
                } else {
                    float y3 = motionEvent.getY(i2);
                    if (Float.isInfinite(y3) || Float.isNaN(y3) || !C0625x0.a.a(motionEvent, i2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    break;
                }
            }
        }
        return z2;
    }

    private void setDensity(O0.b bVar) {
        this.f7382k.setValue(bVar);
    }

    private void setFontFamilyResolver(H0.e eVar) {
        this.f7389n0.setValue(eVar);
    }

    private void setLayoutDirection(k kVar) {
        this.f7392p0.setValue(kVar);
    }

    private final void set_viewTreeOwners(C0601l c0601l) {
        this.f7371c0.setValue(c0601l);
    }

    public final void A(D d2, boolean z2, boolean z3) {
        P p = this.f7360O;
        if (!z2) {
            p.getClass();
            int iC = AbstractC0382j.c(d2.E.f6725c);
            if (iC == 0 || iC == 1 || iC == 2 || iC == 3) {
                return;
            }
            if (iC != 4) {
                throw new C0183q();
            }
            K k2 = d2.E;
            if (!z3 && d2.F() == k2.f6739r.f6723z && (k2.f6726d || k2.f6727e)) {
                return;
            }
            k2.f6727e = true;
            k2.f6728f = true;
            if (!d2.f6648N && k2.f6739r.f6723z) {
                D dT = d2.t();
                if ((dT == null || !dT.E.f6727e) && (dT == null || !dT.E.f6726d)) {
                    p.f6757b.n(d2, false);
                }
                if (p.f6759d) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        p.getClass();
        int iC2 = AbstractC0382j.c(d2.E.f6725c);
        if (iC2 != 0) {
            if (iC2 == 1) {
                return;
            }
            if (iC2 != 2) {
                if (iC2 == 3) {
                    return;
                }
                if (iC2 != 4) {
                    throw new C0183q();
                }
            }
        }
        K k3 = d2.E;
        if ((k3.f6729g || k3.f6730h) && !z3) {
            return;
        }
        k3.f6730h = true;
        k3.f6731i = true;
        k3.f6727e = true;
        k3.f6728f = true;
        if (d2.f6648N) {
            return;
        }
        D dT2 = d2.t();
        boolean zA = F1.j.a(d2.G(), Boolean.TRUE);
        z zVar = p.f6757b;
        if (zA && ((dT2 == null || !dT2.E.f6729g) && (dT2 == null || !dT2.E.f6730h))) {
            zVar.n(d2, true);
        } else if (d2.F() && ((dT2 == null || !dT2.E.f6727e) && (dT2 == null || !dT2.E.f6726d))) {
            zVar.n(d2, false);
        }
        if (p.f6759d) {
            return;
        }
        E(null);
    }

    public final void B() {
        G g2 = this.f7398t;
        g2.f7119y = true;
        if (g2.r() && !g2.f7095J) {
            g2.f7095J = true;
            g2.f7107l.post(g2.f7096K);
        }
        X.c cVar = this.f7400u;
        cVar.f3268o = true;
        if (!cVar.g() || cVar.f3275w) {
            return;
        }
        cVar.f3275w = true;
        cVar.f3270r.post(cVar.f3276x);
    }

    public final void C() {
        if (this.f7368W) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f7367V) {
            this.f7367V = jCurrentAnimationTimeMillis;
            C0586d0 c0586d0 = this.f7347C0;
            float[] fArr = this.f7365T;
            c0586d0.a(this, fArr);
            M.q(fArr, this.f7366U);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f7363R;
            view.getLocationOnScreen(iArr);
            float f2 = iArr[0];
            float f3 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f7369a0 = S1.b.v(f2 - iArr[0], f3 - iArr[1]);
        }
    }

    public final void D(e0 e0Var) {
        z zVar;
        Reference referencePoll;
        d dVar;
        if (this.f7357L != null) {
            w wVar = O0.f7156w;
        }
        do {
            zVar = this.f7405w0;
            referencePoll = ((ReferenceQueue) zVar.f89j).poll();
            dVar = (d) zVar.f88i;
            if (referencePoll != null) {
                dVar.m(referencePoll);
            }
        } while (referencePoll != null);
        dVar.b(new WeakReference(e0Var, (ReferenceQueue) zVar.f89j));
    }

    public final void E(D d2) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (d2 != null) {
            while (d2 != null && d2.E.f6739r.f6715r == 1) {
                if (!this.f7359N) {
                    D dT = d2.t();
                    if (dT == null) {
                        break;
                    }
                    long j2 = ((C0547t) dT.D.f1997c).f6277k;
                    if (O0.a.f(j2) && O0.a.e(j2)) {
                        break;
                    }
                }
                d2 = d2.t();
            }
            if (d2 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j2) {
        C();
        float fD = p003b0.c.d(j2) - p003b0.c.d(this.f7369a0);
        float fE = p003b0.c.e(j2) - p003b0.c.e(this.f7369a0);
        return B.b(S1.b.v(fD, fE), this.f7366U);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        int iC = 0;
        if (this.f7348D0) {
            this.f7348D0 = false;
            int metaState = motionEvent.getMetaState();
            this.f7390o.getClass();
            T0.f7185b.setValue(new p037n0.w(metaState));
        }
        C0427e c0427e = this.f7346C;
        z zVarA = c0427e.a(motionEvent, this);
        F f2 = this.D;
        if (zVarA != null) {
            List list = (List) zVarA.f88i;
            int size = list.size() - 1;
            if (size < 0) {
                obj = null;
                break;
            }
            while (true) {
                int i2 = size - 1;
                obj = list.get(size);
                if (((u) obj).f5733e) {
                    break;
                }
                if (i2 < 0) {
                    obj = null;
                    break;
                }
                size = i2;
            }
            u uVar = (u) obj;
            if (uVar != null) {
                this.f7376h = uVar.f5732d;
            }
            iC = f2.c(zVarA, this, q(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iC & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                c0427e.f5691c.delete(pointerId);
                c0427e.f5690b.delete(pointerId);
            }
        } else {
            f2.d();
        }
        return iC;
    }

    public final void H(MotionEvent motionEvent, int i2, long j2, boolean z2) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i2 != 9 && i2 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((actionIndex < 0 || i5 < actionIndex) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long jS = s(S1.b.v(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = p003b0.c.d(jS);
            pointerCoords.y = p003b0.c.e(jS);
            i5++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j2 : motionEvent.getDownTime(), j2, i2, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z2 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        z zVarA = this.f7346C.a(motionEventObtain, this);
        F1.j.b(zVarA);
        this.D.c(zVarA, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void I(C0006g c0006g, p062w1.d dVar) {
        C0616t c0616t;
        if (dVar instanceof C0616t) {
            c0616t = (C0616t) dVar;
            int i2 = c0616t.f7335m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0616t.f7335m = i2 - Integer.MIN_VALUE;
            } else {
                c0616t = new C0616t(this, dVar);
            }
        } else {
            c0616t = new C0616t(this, dVar);
        }
        Object obj = c0616t.f7333k;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = c0616t.f7335m;
        if (i3 == 0) {
            S0.h.R(obj);
            AtomicReference atomicReference = this.f7383k0;
            C0609p c0609p = new C0609p(this, 2);
            c0616t.f7335m = 1;
            if (M1.A.d(new V.r(c0609p, atomicReference, c0006g, null), c0616t) == aVar) {
                return;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        throw new C0183q();
    }

    public final void J() {
        int[] iArr = this.f7363R;
        getLocationOnScreen(iArr);
        long j2 = this.f7362Q;
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        boolean z2 = false;
        int i4 = iArr[0];
        if (i2 != i4 || i3 != iArr[1]) {
            this.f7362Q = H1.a.b(i4, iArr[1]);
            if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
                getRoot().E.f6739r.q0();
                z2 = true;
            }
        }
        this.f7360O.a(z2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        a aVar = this.f7350F;
        if (aVar != null) {
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = sparseArray.keyAt(i2);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                W.d dVar = W.d.a;
                if (dVar.d(autofillValue)) {
                    dVar.i(autofillValue).toString();
                    B.j.o(aVar.f3185b.a.get(Integer.valueOf(iKeyAt)));
                } else {
                    if (dVar.b(autofillValue)) {
                        throw new D1.a("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (dVar.c(autofillValue)) {
                        throw new D1.a("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (dVar.e(autofillValue)) {
                        throw new D1.a("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0279e
    public final void b(InterfaceC0293t interfaceC0293t) {
        setShowLayoutBounds(C0615s0.a());
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.f7398t.f(false, i2, this.f7376h);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.f7398t.f(true, i2, this.f7376h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z2;
        if (!isAttachedToWindow()) {
            n(getRoot());
        }
        t(true);
        synchronized (T.n.f2890b) {
            p021i.B b2 = ((C0208b) T.n.f2897i.get()).f2857h;
            z2 = b2 != null && b2.h();
        }
        if (z2) {
            T.n.a();
        }
        this.f7342A = true;
        A.F f2 = this.p;
        C0300b c0300b = (C0300b) f2.f23i;
        Canvas canvas2 = c0300b.a;
        c0300b.a = canvas;
        getRoot().j(c0300b, null);
        ((C0300b) f2.f23i).a = canvas2;
        if (true ^ this.f7408y.isEmpty()) {
            int size = this.f7408y.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e0) this.f7408y.get(i2)).j();
            }
        }
        if (O0.f7155A) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f7408y.clear();
        this.f7342A = false;
        ArrayList arrayList = this.f7410z;
        if (arrayList != null) {
            this.f7408y.addAll(arrayList);
            arrayList.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01db  */
    /* JADX WARN: Code duplicated, block: B:155:0x021b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0225  */
    /* JADX WARN: Code duplicated, block: B:160:0x0230  */
    /* JADX WARN: Code duplicated, block: B:163:0x0234  */
    /* JADX WARN: Code duplicated, block: B:184:0x0271  */
    /* JADX WARN: Code duplicated, block: B:186:0x0278  */
    /* JADX WARN: Code duplicated, block: B:188:0x0282  */
    /* JADX WARN: Code duplicated, block: B:189:0x028d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0292 A[LOOP:13: B:185:0x0276->B:192:0x0292, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        p042p0.a aVar;
        V.n nVarF;
        d dVar;
        V.n nVarF2;
        d dVar2;
        int size;
        int i2;
        c cVar;
        boolean zBooleanValue;
        c cVar2;
        boolean zBooleanValue2;
        c cVar3;
        boolean zBooleanValue3;
        int size2;
        C0149v c0149v;
        V.n nVarF3;
        C0149v c0149v2;
        if (this.f7343A0) {
            t tVar = this.f7411z0;
            removeCallbacks(tVar);
            if (motionEvent.getActionMasked() == 8) {
                this.f7343A0 = false;
            } else {
                tVar.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f2 = -motionEvent.getAxisValue(26);
            getContext();
            float fB = AbstractC0335s.b(viewConfiguration) * f2;
            getContext();
            p042p0.b bVar = new p042p0.b(fB, AbstractC0335s.a(viewConfiguration) * f2, motionEvent.getDeviceId(), motionEvent.getEventTime());
            b bVar2 = (b) getFocusOwner();
            if (!(!bVar2.f4173g.a())) {
                throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.".toString());
            }
            p000a0.t tVarG = p000a0.d.g(bVar2.f4172f);
            if (tVarG != null) {
                V.n nVar = tVarG.f3044h;
                if (!nVar.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                D dT = AbstractC0534f.t(tVarG);
                loop0: while (true) {
                    if (dT == null) {
                        nVarF3 = null;
                        break;
                    }
                    if ((((V.n) dT.D.f2000f).f3047k & 16384) != 0) {
                        while (nVar != null) {
                            if ((nVar.f3046j & 16384) != 0) {
                                d dVar3 = null;
                                nVarF3 = nVar;
                                while (nVarF3 != null) {
                                    if (nVarF3 instanceof p042p0.a) {
                                        break loop0;
                                    }
                                    if ((nVarF3.f3046j & 16384) != 0 && (nVarF3 instanceof AbstractC0541m)) {
                                        int i3 = 0;
                                        for (V.n nVar2 = ((AbstractC0541m) nVarF3).f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
                                            if ((nVar2.f3046j & 16384) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    nVarF3 = nVar2;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new d(new V.n[16]);
                                                    }
                                                    if (nVarF3 != null) {
                                                        dVar3.b(nVarF3);
                                                        nVarF3 = null;
                                                    }
                                                    dVar3.b(nVar2);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    nVarF3 = AbstractC0534f.f(dVar3);
                                }
                            }
                            nVar = nVar.f3048l;
                        }
                    }
                    dT = dT.t();
                    nVar = (dT == null || (c0149v2 = dT.D) == null) ? null : (n0) c0149v2.f1999e;
                }
                aVar = (p042p0.a) nVarF3;
            } else {
                aVar = null;
            }
            if (aVar == null) {
                return false;
            }
            p042p0.a aVar2 = aVar;
            V.n nVar3 = aVar2.f3044h;
            if (!nVar3.f3055t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            V.n nVar4 = nVar3.f3048l;
            D dT2 = AbstractC0534f.t(aVar);
            ArrayList arrayList = null;
            while (dT2 != null) {
                if ((((V.n) dT2.D.f2000f).f3047k & 16384) != 0) {
                    while (nVar4 != null) {
                        if ((nVar4.f3046j & 16384) != 0) {
                            V.n nVarF4 = nVar4;
                            d dVar4 = null;
                            while (nVarF4 != null) {
                                if (nVarF4 instanceof p042p0.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nVarF4);
                                } else if ((nVarF4.f3046j & 16384) != 0 && (nVarF4 instanceof AbstractC0541m)) {
                                    int i4 = 0;
                                    for (V.n nVar5 = ((AbstractC0541m) nVarF4).f6854v; nVar5 != null; nVar5 = nVar5.f3049m) {
                                        if ((nVar5.f3046j & 16384) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nVarF4 = nVar5;
                                            } else {
                                                if (dVar4 == null) {
                                                    dVar4 = new d(new V.n[16]);
                                                }
                                                if (nVarF4 != null) {
                                                    dVar4.b(nVarF4);
                                                    nVarF4 = null;
                                                }
                                                dVar4.b(nVar5);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nVarF4 = AbstractC0534f.f(dVar4);
                            }
                        }
                        nVar4 = nVar4.f3048l;
                    }
                }
                dT2 = dT2.t();
                nVar4 = (dT2 == null || (c0149v = dT2.D) == null) ? null : (n0) c0149v.f1999e;
            }
            if (arrayList != null && (size2 = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i5 = size2 - 1;
                    c cVar4 = ((p042p0.a) arrayList.get(size2)).f6115v;
                    if (!(cVar4 != null ? ((Boolean) cVar4.k(bVar)).booleanValue() : false)) {
                        if (i5 < 0) {
                            break;
                        }
                        size2 = i5;
                    }
                }
                nVarF = aVar2.f3044h;
                dVar = null;
                while (nVarF != null) {
                    if (nVarF instanceof p042p0.a) {
                        cVar3 = ((p042p0.a) nVarF).f6115v;
                        if (cVar3 != null) {
                            zBooleanValue3 = ((Boolean) cVar3.k(bVar)).booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        if (zBooleanValue3) {
                        }
                    } else if ((nVarF.f3046j & 16384) == 0) {
                    }
                    nVarF = AbstractC0534f.f(dVar);
                }
                nVarF2 = aVar2.f3044h;
                dVar2 = null;
                while (nVarF2 != null) {
                    if (nVarF2 instanceof p042p0.a) {
                        cVar2 = ((p042p0.a) nVarF2).f6114u;
                        if (cVar2 != null) {
                            zBooleanValue2 = ((Boolean) cVar2.k(bVar)).booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        if (zBooleanValue2) {
                        }
                    } else if ((nVarF2.f3046j & 16384) == 0) {
                    }
                    nVarF2 = AbstractC0534f.f(dVar2);
                }
                if (arrayList != null) {
                    return false;
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    cVar = ((p042p0.a) arrayList.get(i2)).f6114u;
                    if (cVar != null) {
                        zBooleanValue = ((Boolean) cVar.k(bVar)).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                    }
                }
                return false;
            }
            nVarF = aVar2.f3044h;
            dVar = null;
            while (nVarF != null) {
                if (nVarF instanceof p042p0.a) {
                    cVar3 = ((p042p0.a) nVarF).f6115v;
                    if (cVar3 != null) {
                        zBooleanValue3 = ((Boolean) cVar3.k(bVar)).booleanValue();
                    } else {
                        zBooleanValue3 = false;
                    }
                    if (zBooleanValue3) {
                    }
                } else if ((nVarF.f3046j & 16384) == 0 && (nVarF instanceof AbstractC0541m)) {
                    int i6 = 0;
                    for (V.n nVar6 = ((AbstractC0541m) nVarF).f6854v; nVar6 != null; nVar6 = nVar6.f3049m) {
                        if ((nVar6.f3046j & 16384) != 0) {
                            i6++;
                            if (i6 == 1) {
                                nVarF = nVar6;
                            } else {
                                if (dVar == null) {
                                    dVar = new d(new V.n[16]);
                                }
                                if (nVarF != null) {
                                    dVar.b(nVarF);
                                    nVarF = null;
                                }
                                dVar.b(nVar6);
                            }
                        }
                    }
                    if (i6 == 1) {
                    }
                }
                nVarF = AbstractC0534f.f(dVar);
            }
            nVarF2 = aVar2.f3044h;
            dVar2 = null;
            while (nVarF2 != null) {
                if (nVarF2 instanceof p042p0.a) {
                    cVar2 = ((p042p0.a) nVarF2).f6114u;
                    if (cVar2 != null) {
                        zBooleanValue2 = ((Boolean) cVar2.k(bVar)).booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    if (zBooleanValue2) {
                    }
                } else if ((nVarF2.f3046j & 16384) == 0 && (nVarF2 instanceof AbstractC0541m)) {
                    int i7 = 0;
                    for (V.n nVar7 = ((AbstractC0541m) nVarF2).f6854v; nVar7 != null; nVar7 = nVar7.f3049m) {
                        if ((nVar7.f3046j & 16384) != 0) {
                            i7++;
                            if (i7 == 1) {
                                nVarF2 = nVar7;
                            } else {
                                if (dVar2 == null) {
                                    dVar2 = new d(new V.n[16]);
                                }
                                if (nVarF2 != null) {
                                    dVar2.b(nVarF2);
                                    nVarF2 = null;
                                }
                                dVar2.b(nVar7);
                            }
                        }
                    }
                    if (i7 == 1) {
                    }
                }
                nVarF2 = AbstractC0534f.f(dVar2);
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            while (i2 < size) {
                cVar = ((p042p0.a) arrayList.get(i2)).f6114u;
                if (cVar != null) {
                    zBooleanValue = ((Boolean) cVar.k(bVar)).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                }
            }
            return false;
        }
        if ((m(motionEvent) & 1) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iX;
        C0149v c0149v;
        boolean z2;
        boolean z3 = this.f7343A0;
        t tVar = this.f7411z0;
        if (z3) {
            removeCallbacks(tVar);
            tVar.run();
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        G g2 = this.f7398t;
        AccessibilityManager accessibilityManager = g2.f7102g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            C0618u c0618u = g2.f7099d;
            if (action == 7 || action == 9) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                c0618u.t(true);
                r rVar = new r();
                D root = c0618u.getRoot();
                long jV = S1.b.v(x2, y2);
                C0149v c0149v2 = root.D;
                p052t0.Z z4 = (p052t0.Z) c0149v2.f1998d;
                p006c0.K k2 = p052t0.Z.f6787N;
                ((p052t0.Z) c0149v2.f1998d).U0(p052t0.Z.f6791R, z4.N0(jV, true), rVar, true, true);
                V.n nVar = (V.n) p053t1.l.q0(rVar);
                D dT = nVar != null ? AbstractC0534f.t(nVar) : null;
                if (dT == null || (c0149v = dT.D) == null || !c0149v.f(8)) {
                    iX = Integer.MIN_VALUE;
                } else {
                    m mVarG = K1.j.g(dT, false);
                    p052t0.Z zC = mVarG.c();
                    if (zC != null ? zC.X0() : false) {
                        z2 = false;
                    } else if (mVarG.f133d.f125h.containsKey(p.f166m)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 && c0618u.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(dT) == null) {
                        iX = g2.x(dT.f6652i);
                    } else {
                        iX = Integer.MIN_VALUE;
                    }
                }
                c0618u.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i2 = g2.f7100e;
                if (i2 != iX) {
                    g2.f7100e = iX;
                    G.B(g2, iX, 128, null, 12);
                    G.B(g2, i2, 256, null, 12);
                }
            } else if (action == 10) {
                int i3 = g2.f7100e;
                if (i3 == Integer.MIN_VALUE) {
                    c0618u.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i3 != Integer.MIN_VALUE) {
                    g2.f7100e = Integer.MIN_VALUE;
                    G.B(g2, Integer.MIN_VALUE, 128, null, 12);
                    G.B(g2, i3, 256, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && q(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.f7401u0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f7401u0 = MotionEvent.obtainNoHistory(motionEvent);
                this.f7343A0 = true;
                postDelayed(tVar, 8L);
                return false;
            }
        } else if (!r(motionEvent)) {
            return false;
        }
        return (m(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((b) getFocusOwner()).b(keyEvent, new d0(this, 10, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f7390o.getClass();
        T0.f7185b.setValue(new p037n0.w(metaState));
        return ((b) getFocusOwner()).b(keyEvent, g.f3941j) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0149v c0149v;
        if (isFocused()) {
            b bVar = (b) getFocusOwner();
            if (!(!bVar.f4173g.a())) {
                throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.".toString());
            }
            p000a0.t tVarG = p000a0.d.g(bVar.f4172f);
            if (tVarG != null) {
                V.n nVar = tVarG.f3044h;
                if (!nVar.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                D dT = AbstractC0534f.t(tVarG);
                while (dT != null) {
                    if ((((V.n) dT.D.f2000f).f3047k & 131072) != 0) {
                        while (nVar != null) {
                            if ((nVar.f3046j & 131072) != 0) {
                                V.n nVarF = nVar;
                                d dVar = null;
                                while (nVarF != null) {
                                    if ((nVarF.f3046j & 131072) != 0 && (nVarF instanceof AbstractC0541m)) {
                                        int i2 = 0;
                                        for (V.n nVar2 = ((AbstractC0541m) nVarF).f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
                                            if ((nVar2.f3046j & 131072) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nVarF = nVar2;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new d(new V.n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        dVar.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    dVar.b(nVar2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nVarF = AbstractC0534f.f(dVar);
                                }
                            }
                            nVar = nVar.f3048l;
                        }
                    }
                    dT = dT.t();
                    nVar = (dT == null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f7343A0) {
            t tVar = this.f7411z0;
            removeCallbacks(tVar);
            MotionEvent motionEvent2 = this.f7401u0;
            F1.j.b(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f7343A0 = false;
            } else {
                tVar.run();
            }
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !r(motionEvent)) {
            return false;
        }
        int iM = m(motionEvent);
        if ((iM & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iM & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i2) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i2));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i2) {
        if (view != null) {
            p003b0.d dVarD = p000a0.d.d(view);
            p000a0.b bVarK = p000a0.d.K(i2);
            if (F1.j.a(((b) getFocusOwner()).c(bVarK != null ? bVarK.a : 6, dVarD, C0605n.f7293k), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i2);
    }

    public final C0584c0 getAndroidViewsHandler$ui_release() {
        if (this.f7356K == null) {
            C0584c0 c0584c0 = new C0584c0(getContext());
            this.f7356K = c0584c0;
            addView(c0584c0, -1);
            requestLayout();
        }
        C0584c0 c0584c1 = this.f7356K;
        F1.j.b(c0584c1);
        return c0584c1;
    }

    public W.b getAutofill() {
        return this.f7350F;
    }

    public f getAutofillTree() {
        return this.f7406x;
    }

    public final c getConfigurationChangeObserver() {
        return this.E;
    }

    public final X.c getContentCaptureManager$ui_release() {
        return this.f7400u;
    }

    public i getCoroutineContext() {
        return this.f7386m;
    }

    public O0.b getDensity() {
        return (O0.b) this.f7382k.getValue();
    }

    public Y.a getDragAndDropManager() {
        return this.f7388n;
    }

    public p000a0.h getFocusOwner() {
        return this.f7384l;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        p050s1.m mVar;
        p003b0.d dVarX = x();
        if (dVarX != null) {
            rect.left = Math.round(dVarX.a);
            rect.top = Math.round(dVarX.f4366b);
            rect.right = Math.round(dVarX.f4367c);
            rect.bottom = Math.round(dVarX.f4368d);
            mVar = p050s1.m.a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public H0.e getFontFamilyResolver() {
        return (H0.e) this.f7389n0.getValue();
    }

    public H0.d getFontLoader() {
        return this.f7387m0;
    }

    public y getGraphicsContext() {
        return this.f7404w;
    }

    public p025j0.a getHapticFeedBack() {
        return this.q0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f7360O.f6757b.t();
    }

    public p028k0.b getInputModeManager() {
        return this.f7395r0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f7367V;
    }

    @Override // android.view.View, android.view.ViewParent
    public k getLayoutDirection() {
        return (k) this.f7392p0.getValue();
    }

    public long getMeasureIteration() {
        P p = this.f7360O;
        if (p.f6758c) {
            return p.f6762g;
        }
        S1.b.X("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public p049s0.c getModifierLocalManager() {
        return this.f7397s0;
    }

    public O getPlacementScope() {
        int i2 = S.f6282b;
        return new p046r0.E(this, 1);
    }

    public p037n0.p getPointerIconService() {
        return this.f7351F0;
    }

    public D getRoot() {
        return this.f7393q;
    }

    public l0 getRootForTest() {
        return this.f7394r;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        j jVar;
        if (Build.VERSION.SDK_INT < 31 || (jVar = this.f7349E0) == null) {
            return false;
        }
        return ((Boolean) jVar.a.getValue()).booleanValue();
    }

    public n getSemanticsOwner() {
        return this.f7396s;
    }

    public p052t0.F getSharedDrawScope() {
        return this.f7380j;
    }

    public boolean getShowLayoutBounds() {
        return this.f7355J;
    }

    public h0 getSnapshotObserver() {
        return this.f7354I;
    }

    public I0 getSoftwareKeyboardController() {
        return this.f7385l0;
    }

    public A getTextInputService() {
        return this.f7381j0;
    }

    public J0 getTextToolbar() {
        return this.f7399t0;
    }

    public View getView() {
        return this;
    }

    public M0 getViewConfiguration() {
        return this.f7361P;
    }

    public final C0601l getViewTreeOwners() {
        return (C0601l) this.f7372d0.getValue();
    }

    public S0 getWindowInfo() {
        return this.f7390o;
    }

    public final e0 k(E1.e eVar, E1.a aVar, p013f0.b bVar) {
        Reference referencePoll;
        d dVar;
        Object obj;
        if (bVar != null) {
            return new C0613r0(bVar, null, this, eVar, aVar);
        }
        do {
            z zVar = this.f7405w0;
            referencePoll = ((ReferenceQueue) zVar.f89j).poll();
            dVar = (d) zVar.f88i;
            if (referencePoll != null) {
                dVar.m(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!dVar.l()) {
                obj = null;
                break;
            }
            obj = ((Reference) dVar.n(dVar.f2163j - 1)).get();
        } while (obj == null);
        e0 e0Var = (e0) obj;
        if (e0Var != null) {
            e0Var.e(eVar, aVar);
            return e0Var;
        }
        if (isHardwareAccelerated()) {
            return new C0613r0(getGraphicsContext().b(), getGraphicsContext(), this, eVar, aVar);
        }
        if (isHardwareAccelerated() && this.f7370b0) {
            try {
                return new E0(this, eVar, aVar);
            } catch (Throwable unused) {
                this.f7370b0 = false;
            }
        }
        if (this.f7357L == null) {
            if (!O0.f7159z) {
                M.z(new View(getContext()));
            }
            C0608o0 c0608o0 = O0.f7155A ? new C0608o0(getContext()) : new P0(getContext());
            this.f7357L = c0608o0;
            addView(c0608o0, -1);
        }
        C0608o0 c0608o1 = this.f7357L;
        F1.j.b(c0608o1);
        return new O0(this, c0608o1, eVar, aVar);
    }

    public final void l(D d2, boolean z2) {
        this.f7360O.f(d2, z2);
    }

    public final int m(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f7365T;
        removeCallbacks(this.f7409y0);
        try {
            this.f7367V = AnimationUtils.currentAnimationTimeMillis();
            this.f7347C0.a(this, fArr);
            M.q(fArr, this.f7366U);
            long jB = B.b(S1.b.v(motionEvent.getX(), motionEvent.getY()), fArr);
            this.f7369a0 = S1.b.v(motionEvent.getRawX() - p003b0.c.d(jB), motionEvent.getRawY() - p003b0.c.e(jB));
            boolean z2 = true;
            this.f7368W = true;
            t(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f7401u0;
                boolean z3 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                F f2 = this.D;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            f2.d();
                        } else if (motionEvent2.getActionMasked() != 10 && z3) {
                            H(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z4 = motionEvent.getToolType(0) == 3;
                if (!z3 && z4 && actionMasked2 != 3 && actionMasked2 != 9 && q(motionEvent)) {
                    H(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.f7401u0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.f7401u0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C0427e c0427e = this.f7346C;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c0427e.f5691c.delete(pointerId);
                            c0427e.f5690b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.f7401u0;
                        float x2 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.f7401u0;
                        boolean z5 = (x2 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.f7401u0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z2 = false;
                        }
                        if (z5 || z2) {
                            if (pointerId >= 0) {
                                c0427e.f5691c.delete(pointerId);
                                c0427e.f5690b.delete(pointerId);
                            }
                            ((h) ((I0.n) f2.f680c).f1704b).a.g();
                        }
                    }
                }
                this.f7401u0 = MotionEvent.obtainNoHistory(motionEvent);
                int iG = G(motionEvent);
                Trace.endSection();
                this.f7368W = false;
                return iG;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.f7368W = false;
            throw th2;
        }
    }

    public final void o(D d2) {
        int i2 = 0;
        this.f7360O.p(d2, false);
        d dVarW = d2.w();
        int i3 = dVarW.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVarW.f2161h;
            do {
                o((D) objArr[i2]);
                i2++;
            } while (i2 < i3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC0293t interfaceC0293t;
        v vVarC;
        InterfaceC0293t interfaceC0293t2;
        InterfaceC0293t interfaceC0293t3;
        super.onAttachedToWindow();
        this.f7390o.a.setValue(Boolean.valueOf(hasWindowFocus()));
        o(getRoot());
        n(getRoot());
        getSnapshotObserver().a.d();
        a aVar = this.f7350F;
        if (aVar != null) {
            W.e.a.a(aVar);
        }
        InterfaceC0293t interfaceC0293tE = J.e(this);
        p041o1.f fVarF = S1.b.F(this);
        C0601l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (interfaceC0293tE != null && fVarF != null && (interfaceC0293tE != (interfaceC0293t3 = viewTreeOwners.a) || fVarF != interfaceC0293t3))) {
            if (interfaceC0293tE == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (fVarF == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (interfaceC0293t = viewTreeOwners.a) != null && (vVarC = interfaceC0293t.c()) != null) {
                vVarC.f(this);
            }
            interfaceC0293tE.c().a(this);
            C0601l c0601l = new C0601l(interfaceC0293tE, fVarF);
            set_viewTreeOwners(c0601l);
            c cVar = this.f7373e0;
            if (cVar != null) {
                cVar.k(c0601l);
            }
            this.f7373e0 = null;
        }
        int i2 = isInTouchMode() ? 1 : 2;
        p028k0.c cVar2 = this.f7395r0;
        cVar2.getClass();
        cVar2.a.setValue(new p028k0.a(i2));
        C0601l viewTreeOwners2 = getViewTreeOwners();
        v vVarC2 = (viewTreeOwners2 == null || (interfaceC0293t2 = viewTreeOwners2.a) == null) ? null : interfaceC0293t2.c();
        if (vVarC2 == null) {
            S1.b.Z("No lifecycle owner exists");
            throw null;
        }
        vVarC2.a(this);
        vVarC2.a(this.f7400u);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f7374f0);
        getViewTreeObserver().addOnScrollChangedListener(this.f7375g0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f7377h0);
        if (Build.VERSION.SDK_INT >= 31) {
            J.a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        V.q qVar = (V.q) this.f7383k0.get();
        T t2 = (T) (qVar != null ? qVar.f3056b : null);
        if (t2 == null) {
            return this.f7379i0.f1652d;
        }
        V.q qVar2 = (V.q) t2.f7184k.get();
        C0617t0 c0617t0 = (C0617t0) (qVar2 != null ? qVar2.f3056b : null);
        return c0617t0 != null && (c0617t0.f7339e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(K1.j.a(getContext()));
        int i2 = Build.VERSION.SDK_INT;
        if ((i2 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f7391o0) {
            this.f7391o0 = i2 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(p031l0.c.q(getContext()));
        }
        this.E.k(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i2 = 8;
        int i3 = 3;
        V.q qVar = (V.q) this.f7383k0.get();
        InputConnection rVar = null;
        T t2 = (T) (qVar != null ? qVar.f3056b : null);
        if (t2 != null) {
            V.q qVar2 = (V.q) t2.f7184k.get();
            C0617t0 c0617t0 = (C0617t0) (qVar2 != null ? qVar2.f3056b : null);
            if (c0617t0 != null) {
                synchronized (c0617t0.f7337c) {
                    if (!c0617t0.f7339e) {
                        A.J jA = c0617t0.a.a(editorInfo);
                        C0554a c0554a = new C0554a(c0617t0, i2);
                        rVar = Build.VERSION.SDK_INT >= 34 ? new I0.r(jA, c0554a) : new I0.q(jA, c0554a);
                        c0617t0.f7338d.b(new WeakReference(rVar));
                    }
                }
            }
            return rVar;
        }
        C c2 = this.f7379i0;
        if (!c2.f1652d) {
            return null;
        }
        I0.m mVar = c2.f1656h;
        I0.z zVar = c2.f1655g;
        int i4 = mVar.f1702e;
        boolean zA = I0.l.a(i4, 1);
        boolean z2 = mVar.a;
        int i5 = 0;
        if (zA) {
            if (z2) {
                i5 = 6;
            }
        } else if (I0.l.a(i4, 0)) {
            i5 = 1;
        } else if (I0.l.a(i4, 2)) {
            i5 = 2;
        } else if (I0.l.a(i4, 6)) {
            i5 = 5;
        } else if (I0.l.a(i4, 5)) {
            i5 = 7;
        } else if (I0.l.a(i4, 3)) {
            i5 = 3;
        } else if (I0.l.a(i4, 4)) {
            i5 = 4;
        } else {
            if (!I0.l.a(i4, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
            i5 = 6;
        }
        editorInfo.imeOptions = i5;
        int i6 = mVar.f1701d;
        if (I0.p.a(i6, 1)) {
            editorInfo.inputType = 1;
        } else if (I0.p.a(i6, 2)) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (I0.p.a(i6, 3)) {
            editorInfo.inputType = 2;
        } else if (I0.p.a(i6, 4)) {
            editorInfo.inputType = 3;
        } else if (I0.p.a(i6, 5)) {
            editorInfo.inputType = 17;
        } else if (I0.p.a(i6, 6)) {
            editorInfo.inputType = 33;
        } else if (I0.p.a(i6, 7)) {
            editorInfo.inputType = 129;
        } else if (I0.p.a(i6, 8)) {
            editorInfo.inputType = 18;
        } else {
            if (!I0.p.a(i6, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type".toString());
            }
            editorInfo.inputType = 8194;
        }
        if (!z2) {
            int i7 = editorInfo.inputType;
            if ((i7 & 1) == 1) {
                editorInfo.inputType = i7 | 131072;
                if (I0.l.a(mVar.f1702e, 1)) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i8 = mVar.f1699b;
            if (I0.o.a(i8, 1)) {
                editorInfo.inputType |= 4096;
            } else if (I0.o.a(i8, 2)) {
                editorInfo.inputType |= 8192;
            } else if (I0.o.a(i8, 3)) {
                editorInfo.inputType |= 16384;
            }
            if (mVar.f1700c) {
                editorInfo.inputType |= 32768;
            }
        }
        long j2 = zVar.f1717b;
        int i9 = C0.J.f524c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        S1.a.L(editorInfo, zVar.a.a);
        editorInfo.imeOptions |= 33554432;
        if (p020h1.i.c()) {
            p020h1.i.a().g(editorInfo);
        }
        I0.v vVar = new I0.v(c2.f1655g, new A.F(c2, i3), c2.f1656h.f1700c);
        c2.f1657i.add(new WeakReference(vVar));
        return vVar;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        X.c cVar = this.f7400u;
        cVar.getClass();
        X.a.a.b(cVar, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC0293t interfaceC0293t;
        super.onDetachedFromWindow();
        T.t tVar = getSnapshotObserver().a;
        p006c0.v vVar = tVar.f2920g;
        if (vVar != null) {
            vVar.b();
        }
        tVar.b();
        C0601l viewTreeOwners = getViewTreeOwners();
        v vVarC = (viewTreeOwners == null || (interfaceC0293t = viewTreeOwners.a) == null) ? null : interfaceC0293t.c();
        if (vVarC == null) {
            S1.b.Z("No lifecycle owner exists");
            throw null;
        }
        vVarC.f(this.f7400u);
        vVarC.f(this);
        a aVar = this.f7350F;
        if (aVar != null) {
            W.e.a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f7374f0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f7375g0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f7377h0);
        if (Build.VERSION.SDK_INT >= 31) {
            J.a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        if (z2 || hasFocus()) {
            return;
        }
        b bVar = (b) getFocusOwner();
        C.T t2 = bVar.f4174h;
        boolean z3 = t2.f310b;
        p000a0.t tVar = bVar.f4172f;
        if (z3) {
            p000a0.d.e(tVar, true, true);
            return;
        }
        try {
            t2.f310b = true;
            p000a0.d.e(tVar, true, true);
        } finally {
            C.T.b(t2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        this.f7360O.j(this.f7345B0);
        this.f7358M = null;
        J();
        if (this.f7356K != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        P p = this.f7360O;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                o(getRoot());
            }
            long j2 = j(i2);
            int i4 = (int) (j2 >>> 32);
            int i5 = (int) (j2 & 4294967295L);
            long j3 = j(i3);
            int i6 = (int) (4294967295L & j3);
            int iMin = Math.min((int) (j3 >>> 32), 262142);
            int iMin2 = Integer.MAX_VALUE;
            int iMin3 = i6 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i6, 262142);
            int iH = p031l0.c.h(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i5 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iH, i5);
            }
            long jA = p031l0.c.a(Math.min(iH, i4), iMin2, iMin, iMin3);
            O0.a aVar = this.f7358M;
            if (aVar == null) {
                this.f7358M = new O0.a(jA);
                this.f7359N = false;
            } else if (!O0.a.b(aVar.a, jA)) {
                this.f7359N = true;
            }
            p.q(jA);
            p.l();
            setMeasuredDimension(getRoot().E.f6739r.f6274h, getRoot().E.f6739r.f6275i);
            if (this.f7356K != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().E.f6739r.f6274h, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().E.f6739r.f6275i, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        a aVar;
        if (viewStructure == null || (aVar = this.f7350F) == null) {
            return;
        }
        W.c cVar = W.c.a;
        f fVar = aVar.f3185b;
        int iA = cVar.a(viewStructure, fVar.a.size());
        for (Map.Entry entry : fVar.a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            B.j.o(entry.getValue());
            ViewStructure viewStructureB = cVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                W.d dVar = W.d.a;
                AutofillId autofillIdA = dVar.a(viewStructure);
                F1.j.b(autofillIdA);
                dVar.g(viewStructureB, autofillIdA, iIntValue);
                cVar.d(viewStructureB, iIntValue, aVar.a.getContext().getPackageName(), null, null);
                dVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        k kVar;
        if (this.f7378i) {
            k kVar2 = k.f2388h;
            if (i2 != 0) {
                kVar = i2 != 1 ? null : k.f2389i;
            } else {
                kVar = kVar2;
            }
            if (kVar != null) {
                kVar2 = kVar;
            }
            setLayoutDirection(kVar2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        j jVar;
        if (Build.VERSION.SDK_INT < 31 || (jVar = this.f7349E0) == null) {
            return;
        }
        jVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        X.c cVar = this.f7400u;
        cVar.getClass();
        X.a.a.c(cVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        boolean zA;
        this.f7390o.a.setValue(Boolean.valueOf(z2));
        this.f7348D0 = true;
        super.onWindowFocusChanged(z2);
        if (!z2 || getShowLayoutBounds() == (zA = C0615s0.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        n(getRoot());
    }

    public final boolean q(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return 0.0f <= x2 && x2 <= ((float) getWidth()) && 0.0f <= y2 && y2 <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f7401u0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i2, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((b) getFocusOwner()).f4172f.J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i2, rect);
        }
        if (iOrdinal != 3) {
            throw new C0183q();
        }
        p000a0.b bVarK = p000a0.d.K(i2);
        int i3 = bVarK != null ? bVarK.a : 7;
        Boolean boolC = ((b) getFocusOwner()).c(i3, rect != null ? new p003b0.d(rect.left, rect.top, rect.right, rect.bottom) : null, new p000a0.j(i3, 1));
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public final long s(long j2) {
        C();
        long jB = B.b(j2, this.f7365T);
        return S1.b.v(p003b0.c.d(this.f7369a0) + p003b0.c.d(jB), p003b0.c.e(this.f7369a0) + p003b0.c.e(jB));
    }

    public void setAccessibilityEventBatchIntervalMillis(long j2) {
        this.f7398t.f7103h = j2;
    }

    public final void setConfigurationChangeObserver(c cVar) {
        this.E = cVar;
    }

    public final void setContentCaptureManager$ui_release(X.c cVar) {
        this.f7400u = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [V.n] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [V.n] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public void setCoroutineContext(i iVar) {
        int i2;
        int i3;
        this.f7386m = iVar;
        V.n nVar = (V.n) getRoot().D.f2000f;
        if (nVar instanceof p037n0.F) {
            ((p037n0.F) nVar).K0();
        }
        V.n nVar2 = nVar.f3044h;
        if (!nVar2.f3055t) {
            S1.b.Y("visitSubtree called on an unattached node");
            throw null;
        }
        V.n nVar3 = nVar2.f3049m;
        D dT = AbstractC0534f.t(nVar);
        int[] iArrCopyOf = new int[16];
        d[] dVarArr = new d[16];
        int i4 = 0;
        while (dT != null) {
            if (nVar3 == null) {
                nVar3 = (V.n) dT.D.f2000f;
            }
            if ((nVar3.f3047k & 16) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f3046j & 16) != 0) {
                        ?? F2 = nVar3;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof k0) {
                                k0 k0Var = (k0) F2;
                                if (k0Var instanceof p037n0.F) {
                                    ((p037n0.F) k0Var).K0();
                                }
                            } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                                V.n nVar4 = ((AbstractC0541m) F2).f6854v;
                                int i5 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar4 != null) {
                                    if ((nVar4.f3046j & 16) != 0) {
                                        i5++;
                                        dVar = dVar;
                                        if (i5 == 1) {
                                            F2 = nVar4;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new V.n[16]);
                                            }
                                            if (F2 != 0) {
                                                dVar.b(F2);
                                                F2 = 0;
                                            }
                                            dVar.b(nVar4);
                                        }
                                    }
                                    nVar4 = nVar4.f3049m;
                                    F2 = F2;
                                    dVar = dVar;
                                }
                                if (i5 == 1) {
                                }
                            }
                            F2 = AbstractC0534f.f(dVar);
                        }
                    }
                    nVar3 = nVar3.f3049m;
                }
            }
            d dVarW = dT.w();
            if (!dVarW.k()) {
                if (i4 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    F1.j.d(iArrCopyOf, "copyOf(this, newSize)");
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    F1.j.d(objArrCopyOf, "copyOf(this, newSize)");
                    dVarArr = (d[]) objArrCopyOf;
                }
                iArrCopyOf[i4] = dVarW.f2163j - 1;
                dVarArr[i4] = dVarW;
                i4++;
            }
            if (i4 <= 0 || (i3 = iArrCopyOf[(i2 = i4 - 1)]) < 0) {
                dT = null;
            } else {
                if (i4 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()".toString());
                }
                d dVar2 = dVarArr[i2];
                F1.j.b(dVar2);
                if (i3 > 0) {
                    iArrCopyOf[i2] = iArrCopyOf[i2] - 1;
                } else if (i3 == 0) {
                    dVarArr[i2] = null;
                    i4--;
                }
                dT = (D) dVar2.f2161h[i3];
            }
            nVar3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j2) {
        this.f7367V = j2;
    }

    public final void setOnViewTreeOwnersAvailable(c cVar) {
        C0601l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.k(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f7373e0 = cVar;
    }

    public void setShowLayoutBounds(boolean z2) {
        this.f7355J = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(boolean z2) {
        r rVar;
        P p = this.f7360O;
        if (p.f6757b.t() || ((d) p.f6760e.f88i).l()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z2) {
                try {
                    rVar = this.f7345B0;
                } finally {
                    Trace.endSection();
                }
            } else {
                rVar = null;
            }
            if (p.j(rVar)) {
                requestLayout();
            }
            p.a(false);
            if (this.f7344B) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f7344B = false;
            }
        }
    }

    public final void u(D d2, long j2) {
        P p = this.f7360O;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            p.k(d2, j2);
            if (!p.f6757b.t()) {
                p.a(false);
                if (this.f7344B) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f7344B = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void v(e0 e0Var, boolean z2) {
        ArrayList arrayList = this.f7408y;
        if (!z2) {
            if (this.f7342A) {
                return;
            }
            arrayList.remove(e0Var);
            ArrayList arrayList2 = this.f7410z;
            if (arrayList2 != null) {
                arrayList2.remove(e0Var);
                return;
            }
            return;
        }
        if (!this.f7342A) {
            arrayList.add(e0Var);
            return;
        }
        ArrayList arrayList3 = this.f7410z;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f7410z = arrayList3;
        }
        arrayList3.add(e0Var);
    }

    public final void w() {
        if (this.f7352G) {
            T.t tVar = getSnapshotObserver().a;
            synchronized (tVar.f2919f) {
                try {
                    d dVar = tVar.f2919f;
                    int i2 = dVar.f2163j;
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        T.s sVar = (T.s) dVar.f2161h[i4];
                        sVar.e();
                        if (!(sVar.f2908f.f4964e != 0)) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr = dVar.f2161h;
                            objArr[i4 - i3] = objArr[i4];
                        }
                    }
                    int i5 = i2 - i3;
                    p053t1.k.a0(dVar.f2161h, i5, i2);
                    dVar.f2163j = i5;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f7352G = false;
        }
        C0584c0 c0584c0 = this.f7356K;
        if (c0584c0 != null) {
            i(c0584c0);
        }
        while (this.f7407x0.l()) {
            int i6 = this.f7407x0.f2163j;
            for (int i7 = 0; i7 < i6; i7++) {
                Object[] objArr2 = this.f7407x0.f2161h;
                E1.a aVar = (E1.a) objArr2[i7];
                objArr2[i7] = null;
                if (aVar != null) {
                    aVar.b();
                }
            }
            this.f7407x0.o(0, i6);
        }
    }

    public final p003b0.d x() {
        if (isFocused()) {
            p000a0.t tVarG = p000a0.d.g(((b) getFocusOwner()).f4172f);
            if (tVarG != null) {
                return p000a0.d.j(tVarG);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return p000a0.d.d(viewFindFocus);
        }
        return null;
    }

    public final void y(D d2) {
        G g2 = this.f7398t;
        g2.f7119y = true;
        if (g2.r()) {
            g2.t(d2);
        }
        X.c cVar = this.f7400u;
        cVar.f3268o = true;
        if (cVar.g() && cVar.p.add(d2)) {
            cVar.f3269q.y(p050s1.m.a);
        }
    }

    public final void z(D d2, boolean z2, boolean z3, boolean z4) {
        D dT;
        D dT2;
        p052t0.I i2;
        p052t0.E e2;
        P p = this.f7360O;
        if (!z2) {
            if (p.p(d2, z3) && z4) {
                E(d2);
                return;
            }
            return;
        }
        p.getClass();
        if (d2.f6653j == null) {
            S1.b.Y("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        K k2 = d2.E;
        int iC = AbstractC0382j.c(k2.f6725c);
        if (iC != 0) {
            if (iC == 1) {
                return;
            }
            if (iC != 2 && iC != 3) {
                if (iC != 4) {
                    throw new C0183q();
                }
                if (!k2.f6729g || z3) {
                    k2.f6729g = true;
                    k2.f6726d = true;
                    if (d2.f6648N) {
                        return;
                    }
                    boolean zA = F1.j.a(d2.G(), Boolean.TRUE);
                    z zVar = p.f6757b;
                    if ((zA || (k2.f6729g && (d2.r() == 1 || !((i2 = k2.f6740s) == null || (e2 = i2.f6696x) == null || !e2.f())))) && ((dT = d2.t()) == null || !dT.E.f6729g)) {
                        zVar.n(d2, true);
                    } else if ((d2.F() || P.h(d2)) && ((dT2 = d2.t()) == null || !dT2.E.f6726d)) {
                        zVar.n(d2, false);
                    }
                    if (p.f6759d || !z4) {
                        return;
                    }
                    E(d2);
                    return;
                }
                return;
            }
        }
        p.f6763h.b(new p052t0.O(d2, true, z3));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        F1.j.b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i2, layoutParams, true);
    }

    public C0591g getAccessibilityManager() {
        return this.f7402v;
    }

    public C0593h getClipboardManager() {
        return this.f7353H;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i2;
        layoutParamsGenerateDefaultLayoutParams.height = i3;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i2, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
