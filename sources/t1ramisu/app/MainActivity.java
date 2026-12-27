package t1ramisu.app;

import F1.j;
import J.C0114d;
import J.C0135n0;
import J.Z;
import S0.h;
import V0.a;
import V0.b;
import V1.s;
import W1.r;
import Y1.e1;
import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.J;
import p002b.D;
import p002b.E;
import p002b.l;
import p002b.m;
import p002b.o;
import p002b.p;
import p002b.q;
import p005c.d;
import p055u0.C0594h0;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends l {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0135n0 f6923z = C0114d.M(Boolean.FALSE, Z.f1892m);

    @Override // p002b.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int iCheckPermission;
        super.onCreate(bundle);
        C0135n0 c0135n0 = this.f6923z;
        Intent intent = getIntent();
        int i2 = 1;
        c0135n0.setValue(Boolean.valueOf(intent != null && intent.getBooleanExtra("t1ramisu.app.extra.SKIP_LOADING", false)));
        int i3 = m.a;
        D d2 = D.f4303j;
        E e2 = new E(0, 0, d2);
        E e3 = new E(m.a, m.f4343b, d2);
        View decorView = getWindow().getDecorView();
        j.d(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        j.d(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) d2.k(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        j.d(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) d2.k(resources2)).booleanValue();
        int i4 = Build.VERSION.SDK_INT;
        o qVar = i4 >= 30 ? new q() : new p();
        Window window = getWindow();
        j.d(window, "window");
        qVar.a(e2, e3, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        j.d(window2, "window");
        qVar.b(window2);
        r rVar = r.f3242o;
        rVar.f3253l = getApplicationInfo().nativeLibraryDir;
        h.a = getApplicationContext();
        if (i4 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.WRITE_SECURE_SETTINGS")) {
            iCheckPermission = checkPermission("android.permission.WRITE_SECURE_SETTINGS", Process.myPid(), Process.myUid());
        } else {
            iCheckPermission = a.a(new b(this).a) ? 0 : -1;
        }
        if (iCheckPermission == 0) {
            try {
                Settings.Global.putInt(getContentResolver(), "adb_wifi_enabled", 1);
            } catch (Throwable th) {
                h.t(th);
            }
        }
        e1.c(S1.b.M(this).f3081g);
        R.a aVar = new R.a(-1712681179, new s(this, rVar, i2), true);
        ViewGroup.LayoutParams layoutParams = d.a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C0594h0 c0594h0 = childAt instanceof C0594h0 ? (C0594h0) childAt : null;
        if (c0594h0 != null) {
            c0594h0.setParentCompositionContext(null);
            c0594h0.setContent(aVar);
            return;
        }
        C0594h0 c0594h1 = new C0594h0(this);
        c0594h1.setParentCompositionContext(null);
        c0594h1.setContent(aVar);
        View decorView2 = getWindow().getDecorView();
        if (J.e(decorView2) == null) {
            J.i(decorView2, this);
        }
        if (J.f(decorView2) == null) {
            decorView2.setTag(konata.app.R.id.view_tree_view_model_store_owner, this);
        }
        if (S1.b.F(decorView2) == null) {
            S1.b.U(decorView2, this);
        }
        setContentView(c0594h1, d.a);
    }

    @Override // p002b.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        j.e(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("t1ramisu.app.extra.SKIP_LOADING", false)) {
            this.f6923z.setValue(Boolean.TRUE);
        }
    }
}
