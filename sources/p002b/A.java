package p002b;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0289o;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.v;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p000a0.e;
import p053t1.j;

/* JADX INFO: loaded from: classes.dex */
public final class A {
    public final Runnable a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4296b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f4297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f4298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f4299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4301g;

    public A(Runnable runnable) {
        this.a = runnable;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.f4298d = i2 >= 34 ? x.a.a(new t(this, 0), new t(this, 1), new u(this, 0), new u(this, 1)) : v.a.a(new u(this, 2));
        }
    }

    public final void a(InterfaceC0293t interfaceC0293t, s sVar) {
        F1.j.e(interfaceC0293t, "owner");
        F1.j.e(sVar, "onBackPressedCallback");
        v vVarC = interfaceC0293t.c();
        if (vVarC.f4287c == EnumC0289o.f4279h) {
            return;
        }
        sVar.f4346b.add(new y(this, vVarC, sVar));
        e();
        sVar.f4347c = new e(0, this, A.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 2);
    }

    public final void b() {
        Object objPrevious;
        if (this.f4297c == null) {
            j jVar = this.f4296b;
            ListIterator<E> listIterator = jVar.listIterator(jVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((s) objPrevious).a);
        }
        this.f4297c = null;
    }

    public final void c() {
        Object objPrevious;
        s sVar = this.f4297c;
        if (sVar == null) {
            j jVar = this.f4296b;
            ListIterator<E> listIterator = jVar.listIterator(jVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((s) objPrevious).a);
            sVar = (s) objPrevious;
        }
        this.f4297c = null;
        if (sVar != null) {
            sVar.a();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void d(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f4299e;
        OnBackInvokedCallback onBackInvokedCallback = this.f4298d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        v vVar = v.a;
        if (z2 && !this.f4300f) {
            vVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f4300f = true;
        } else {
            if (z2 || !this.f4300f) {
                return;
            }
            vVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f4300f = false;
        }
    }

    public final void e() {
        boolean z2 = this.f4301g;
        j jVar = this.f4296b;
        boolean z3 = false;
        if (!(jVar instanceof Collection) || !jVar.isEmpty()) {
            Iterator it = jVar.iterator();
            while (it.hasNext()) {
                if (((s) it.next()).a) {
                    z3 = true;
                    break;
                }
            }
        }
        this.f4301g = z3;
        if (z3 == z2 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z3);
    }
}
