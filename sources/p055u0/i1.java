package p055u0;

import E1.e;
import J.C0151w;
import J.InterfaceC0143s;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.r;
import androidx.lifecycle.v;
import konata.app.R;
import p039o.C0436d0;

/* JADX INFO: loaded from: classes.dex */
public final class i1 implements InterfaceC0143s, r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0618u f7278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0143s f7279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f7281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f7282l = AbstractC0592g0.a;

    public i1(C0618u c0618u, C0151w c0151w) {
        this.f7278h = c0618u;
        this.f7279i = c0151w;
    }

    @Override // J.InterfaceC0143s
    public final void a() {
        if (!this.f7280j) {
            this.f7280j = true;
            this.f7278h.getView().setTag(R.id.wrapped_composition_tag, null);
            v vVar = this.f7281k;
            if (vVar != null) {
                vVar.f(this);
            }
        }
        this.f7279i.a();
    }

    @Override // J.InterfaceC0143s
    public final void e(e eVar) {
        this.f7278h.setOnViewTreeOwnersAvailable(new C0436d0(this, 12, eVar));
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        if (enumC0288n == EnumC0288n.ON_DESTROY) {
            a();
        } else {
            if (enumC0288n != EnumC0288n.ON_CREATE || this.f7280j) {
                return;
            }
            e(this.f7282l);
        }
    }
}
