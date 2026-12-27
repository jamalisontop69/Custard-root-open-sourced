package p002b;

import A.F;
import C.T;
import S0.h;
import S1.b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.E;
import androidx.lifecycle.EnumC0289o;
import androidx.lifecycle.InterfaceC0284j;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.J;
import androidx.lifecycle.K;
import androidx.lifecycle.S;
import androidx.lifecycle.v;
import d.a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import konata.app.R;
import p007c1.r;
import p041o1.e;
import p041o1.f;
import p050s1.j;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Activity implements S, InterfaceC0284j, f, C, InterfaceC0293t {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f4326y = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f4327h = new v(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f4328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final F f4329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final T f4330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F f4331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f4332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f4333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f4334o;
    public final CopyOnWriteArrayList p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f4335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f4336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f4337s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList f4338t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f4339u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4340v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4341w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j f4342x;

    public l() {
        a aVar = new a();
        this.f4328i = aVar;
        MainActivity mainActivity = (MainActivity) this;
        this.f4329j = new F(13);
        T t2 = new T(this);
        this.f4330k = t2;
        this.f4332m = new i(mainActivity);
        this.f4333n = b.K(new k(mainActivity, 2));
        new AtomicInteger();
        this.f4334o = new j();
        this.p = new CopyOnWriteArrayList();
        this.f4335q = new CopyOnWriteArrayList();
        this.f4336r = new CopyOnWriteArrayList();
        this.f4337s = new CopyOnWriteArrayList();
        this.f4338t = new CopyOnWriteArrayList();
        this.f4339u = new CopyOnWriteArrayList();
        v vVar = this.f4327h;
        if (vVar == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
        }
        vVar.a(new C0297d(mainActivity, 0));
        this.f4327h.a(new C0297d(mainActivity, 1));
        this.f4327h.a(new p041o1.b(mainActivity, 3));
        t2.g();
        EnumC0289o enumC0289o = this.f4327h.f4287c;
        if (enumC0289o != EnumC0289o.f4280i && enumC0289o != EnumC0289o.f4281j) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (((e) t2.f312d).b() == null) {
            K k2 = new K((e) t2.f312d, mainActivity);
            ((e) t2.f312d).c("androidx.lifecycle.internal.SavedStateHandlesProvider", k2);
            this.f4327h.a(new p041o1.b(k2, 2));
        }
        ((e) t2.f312d).c("android:support:activity-result", new androidx.lifecycle.F(mainActivity, 1));
        C0298e c0298e = new C0298e(mainActivity);
        Context context = aVar.f4499b;
        if (context != null) {
            c0298e.a(context);
        }
        aVar.a.add(c0298e);
        b.K(new k(mainActivity, 0));
        this.f4342x = b.K(new k(mainActivity, 3));
    }

    @Override // p002b.C
    public final A a() {
        return (A) this.f4342x.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        View decorView = getWindow().getDecorView();
        F1.j.d(decorView, "window.decorView");
        this.f4332m.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p041o1.f
    public final e b() {
        return (e) this.f4330k.f312d;
    }

    @Override // androidx.lifecycle.InterfaceC0293t
    public final v c() {
        return this.f4327h;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        F1.j.e(keyEvent, "event");
        F1.j.d(getWindow().getDecorView(), "window.decorView");
        int i2 = r.a;
        return i(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        F1.j.e(keyEvent, "event");
        F1.j.d(getWindow().getDecorView(), "window.decorView");
        int i2 = r.a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public final F e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
        }
        if (this.f4331l == null) {
            h hVar = (h) getLastNonConfigurationInstance();
            if (hVar != null) {
                this.f4331l = hVar.a;
            }
            if (this.f4331l == null) {
                this.f4331l = new F(11);
            }
        }
        F f2 = this.f4331l;
        F1.j.b(f2);
        return f2;
    }

    public final void f() {
        View decorView = getWindow().getDecorView();
        F1.j.d(decorView, "window.decorView");
        J.i(decorView, this);
        View decorView2 = getWindow().getDecorView();
        F1.j.d(decorView2, "window.decorView");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        F1.j.d(decorView3, "window.decorView");
        b.U(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        F1.j.d(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        F1.j.d(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final void g(Bundle bundle) {
        super.onCreate(bundle);
        int i2 = E.f4242h;
        J.h(this);
    }

    public final void h(Bundle bundle) {
        F1.j.e(bundle, "outState");
        EnumC0289o enumC0289o = EnumC0289o.f4281j;
        v vVar = this.f4327h;
        vVar.c("setCurrentState");
        vVar.e(enumC0289o);
        super.onSaveInstanceState(bundle);
    }

    public final boolean i(KeyEvent keyEvent) {
        F1.j.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (this.f4334o.a(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        F1.j.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((p004b1.a) it.next()).a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f4330k.h(bundle);
        a aVar = this.f4328i;
        aVar.getClass();
        aVar.f4499b = this;
        Iterator it = aVar.a.iterator();
        while (it.hasNext()) {
            ((C0298e) it.next()).a(this);
        }
        g(bundle);
        int i2 = E.f4242h;
        J.h(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        F1.j.e(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f4329j.f23i).iterator();
        if (!it.hasNext()) {
            return true;
        }
        B.j.o(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        F1.j.e(menuItem, "item");
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4329j.f23i).iterator();
        if (!it.hasNext()) {
            return false;
        }
        B.j.o(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2) {
        if (this.f4340v) {
            return;
        }
        Iterator it = this.f4337s.iterator();
        while (it.hasNext()) {
            ((p004b1.a) it.next()).a(new H0.a(6, false));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        F1.j.e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f4336r.iterator();
        while (it.hasNext()) {
            ((p004b1.a) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) {
        F1.j.e(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f4329j.f23i).iterator();
        if (it.hasNext()) {
            B.j.o(it.next());
            throw null;
        }
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2) {
        if (this.f4341w) {
            return;
        }
        Iterator it = this.f4338t.iterator();
        while (it.hasNext()) {
            ((p004b1.a) it.next()).a(new H0.a(7, false));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        F1.j.e(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f4329j.f23i).iterator();
        if (!it.hasNext()) {
            return true;
        }
        B.j.o(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        F1.j.e(strArr, "permissions");
        F1.j.e(iArr, "grantResults");
        if (this.f4334o.a(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        h hVar;
        F f2 = this.f4331l;
        if (f2 == null && (hVar = (h) getLastNonConfigurationInstance()) != null) {
            f2 = hVar.a;
        }
        if (f2 == null) {
            return null;
        }
        h hVar2 = new h();
        hVar2.a = f2;
        return hVar2;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        F1.j.e(bundle, "outState");
        v vVar = this.f4327h;
        if (vVar instanceof v) {
            F1.j.c(vVar, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            EnumC0289o enumC0289o = EnumC0289o.f4281j;
            vVar.c("setCurrentState");
            vVar.e(enumC0289o);
        }
        h(bundle);
        this.f4330k.i(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator it = this.f4335q.iterator();
        while (it.hasNext()) {
            ((p004b1.a) it.next()).a(Integer.valueOf(i2));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f4339u.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (h.A()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            r rVar = (r) this.f4333n.getValue();
            synchronized (rVar.a) {
                try {
                    rVar.f4344b = true;
                    Iterator it = rVar.f4345c.iterator();
                    while (it.hasNext()) {
                        ((E1.a) it.next()).b();
                    }
                    rVar.f4345c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i2) {
        f();
        View decorView = getWindow().getDecorView();
        F1.j.d(decorView, "window.decorView");
        this.f4332m.a(decorView);
        super.setContentView(i2);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i2) {
        F1.j.e(intent, "intent");
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) throws IntentSender.SendIntentException {
        F1.j.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        F1.j.e(intent, "intent");
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        F1.j.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        f();
        View decorView = getWindow().getDecorView();
        F1.j.d(decorView, "window.decorView");
        this.f4332m.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        F1.j.e(configuration, "newConfig");
        this.f4340v = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.f4340v = false;
            Iterator it = this.f4337s.iterator();
            while (it.hasNext()) {
                ((p004b1.a) it.next()).a(new H0.a(6, false));
            }
        } catch (Throwable th) {
            this.f4340v = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        F1.j.e(configuration, "newConfig");
        this.f4341w = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.f4341w = false;
            Iterator it = this.f4338t.iterator();
            while (it.hasNext()) {
                ((p004b1.a) it.next()).a(new H0.a(7, false));
            }
        } catch (Throwable th) {
            this.f4341w = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        View decorView = getWindow().getDecorView();
        F1.j.d(decorView, "window.decorView");
        this.f4332m.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
