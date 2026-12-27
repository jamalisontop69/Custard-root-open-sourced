package p002b;

import F1.j;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.r;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A f4313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f4314i;

    public /* synthetic */ f(A a, MainActivity mainActivity) {
        this.f4313h = a;
        this.f4314i = mainActivity;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        A a = this.f4313h;
        j.e(a, "$dispatcher");
        l lVar = this.f4314i;
        j.e(lVar, "this$0");
        if (enumC0288n == EnumC0288n.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = g.a.a(lVar);
            j.e(onBackInvokedDispatcherA, "invoker");
            a.f4299e = onBackInvokedDispatcherA;
            a.d(a.f4301g);
        }
    }
}
