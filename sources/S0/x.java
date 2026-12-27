package S0;

import C.T;
import M1.C0183q;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.J;
import java.util.UUID;
import konata.app.R;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class x extends Dialog implements InterfaceC0293t, p002b.C, p041o1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.lifecycle.v f2811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final T f2812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p002b.A f2813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public E1.a f2814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v f2815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f2816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u f2817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2818o;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(E1.a aVar, v vVar, View view, O0.k kVar, O0.b bVar, UUID uuid) {
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT < 31) {
            vVar.getClass();
        }
        super(new ContextThemeWrapper(context, R.style.DialogWindowTheme), 0);
        this.f2812i = new T(this);
        p002b.A a = new p002b.A(new F.t(this, 7));
        this.f2813j = a;
        this.f2814k = aVar;
        this.f2815l = vVar;
        this.f2816m = view;
        float f2 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        this.f2818o = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.f2815l.getClass();
        S1.b.V(window, true);
        u uVar = new u(getContext(), window);
        uVar.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        uVar.setClipChildren(false);
        uVar.setElevation(bVar.t0(f2));
        uVar.setOutlineProvider(new w(0));
        this.f2817n = uVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            e(viewGroup);
        }
        setContentView(uVar);
        J.i(uVar, J.e(view));
        uVar.setTag(R.id.view_tree_view_model_store_owner, J.f(view));
        S1.b.U(uVar, S1.b.F(view));
        h(this.f2814k, this.f2815l, kVar);
        a.a(this, new p002b.B(true, new C0205b(this, 1)));
    }

    public static void d(x xVar) {
        F1.j.e(xVar, "this$0");
        super.onBackPressed();
    }

    public static final void e(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof u) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                e(viewGroup2);
            }
        }
    }

    @Override // p002b.C
    public final p002b.A a() {
        return this.f2813j;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        F1.j.e(view, "view");
        g();
        super.addContentView(view, layoutParams);
    }

    @Override // p041o1.f
    public final p041o1.e b() {
        return (p041o1.e) this.f2812i.f312d;
    }

    @Override // androidx.lifecycle.InterfaceC0293t
    public final androidx.lifecycle.v c() {
        return f();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final androidx.lifecycle.v f() {
        androidx.lifecycle.v vVar = this.f2811h;
        if (vVar != null) {
            return vVar;
        }
        androidx.lifecycle.v vVar2 = new androidx.lifecycle.v(this);
        this.f2811h = vVar2;
        return vVar2;
    }

    public final void g() {
        Window window = getWindow();
        F1.j.b(window);
        View decorView = window.getDecorView();
        F1.j.d(decorView, "window!!.decorView");
        J.i(decorView, this);
        Window window2 = getWindow();
        F1.j.b(window2);
        View decorView2 = window2.getDecorView();
        F1.j.d(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        F1.j.b(window3);
        View decorView3 = window3.getDecorView();
        F1.j.d(decorView3, "window!!.decorView");
        S1.b.U(decorView3, this);
    }

    public final void h(E1.a aVar, v vVar, O0.k kVar) {
        Window window;
        Window window2;
        this.f2814k = aVar;
        this.f2815l = vVar;
        vVar.getClass();
        boolean zB = o.b(this.f2816m);
        int i2 = 1;
        int iC = AbstractC0382j.c(1);
        if (iC != 0) {
            if (iC == 1) {
                zB = true;
            } else {
                if (iC != 2) {
                    throw new C0183q();
                }
                zB = false;
            }
        }
        Window window3 = getWindow();
        F1.j.b(window3);
        window3.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal = kVar.ordinal();
        if (iOrdinal == 0) {
            i2 = 0;
        } else if (iOrdinal != 1) {
            throw new C0183q();
        }
        u uVar = this.f2817n;
        uVar.setLayoutDirection(i2);
        boolean z2 = vVar.f2810c;
        if (z2 && !uVar.f2807r && (window2 = getWindow()) != null) {
            window2.setLayout(-2, -2);
        }
        uVar.f2807r = z2;
        if (Build.VERSION.SDK_INT >= 31 || (window = getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(this.f2818o);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f2813j.c();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            F1.j.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            p002b.A a = this.f2813j;
            a.getClass();
            a.f4299e = onBackInvokedDispatcher;
            a.d(a.f4301g);
        }
        this.f2812i.h(bundle);
        f().d(EnumC0288n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        F1.j.d(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f2812i.i(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        f().d(EnumC0288n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        f().d(EnumC0288n.ON_DESTROY);
        this.f2811h = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent && this.f2815l.f2809b) {
            this.f2814k.b();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog
    public final void setContentView(int i2) {
        g();
        super.setContentView(i2);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        F1.j.e(view, "view");
        g();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        F1.j.e(view, "view");
        g();
        super.setContentView(view, layoutParams);
    }
}
