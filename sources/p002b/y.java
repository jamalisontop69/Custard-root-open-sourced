package p002b;

import F1.j;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.r;
import androidx.lifecycle.v;
import p000a0.e;

/* JADX INFO: loaded from: classes.dex */
public final class y implements r, InterfaceC0296c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f4355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f4356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z f4357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A f4358k;

    public y(A a, v vVar, s sVar) {
        j.e(sVar, "onBackPressedCallback");
        this.f4358k = a;
        this.f4355h = vVar;
        this.f4356i = sVar;
        vVar.a(this);
    }

    @Override // p002b.InterfaceC0296c
    public final void cancel() {
        this.f4355h.f(this);
        s sVar = this.f4356i;
        sVar.getClass();
        sVar.f4346b.remove(this);
        z zVar = this.f4357j;
        if (zVar != null) {
            zVar.cancel();
        }
        this.f4357j = null;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        if (enumC0288n != EnumC0288n.ON_START) {
            if (enumC0288n != EnumC0288n.ON_STOP) {
                if (enumC0288n == EnumC0288n.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                z zVar = this.f4357j;
                if (zVar != null) {
                    zVar.cancel();
                    return;
                }
                return;
            }
        }
        A a = this.f4358k;
        a.getClass();
        s sVar = this.f4356i;
        j.e(sVar, "onBackPressedCallback");
        a.f4296b.c(sVar);
        z zVar2 = new z(a, sVar);
        sVar.f4346b.add(zVar2);
        a.e();
        sVar.f4347c = new e(0, a, A.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 3);
        this.f4357j = zVar2;
    }
}
