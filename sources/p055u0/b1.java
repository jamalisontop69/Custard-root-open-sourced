package p055u0;

import F1.u;
import J.C0139p0;
import J.D0;
import J.V;
import M1.A;
import M1.EnumC0191z;
import M1.InterfaceC0172f;
import M1.InterfaceC0190y;
import R1.d;
import android.view.View;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.r;
import java.util.List;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f7224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0139p0 f7225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D0 f7226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u f7227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f7228l;

    public b1(d dVar, C0139p0 c0139p0, D0 d2, u uVar, View view) {
        this.f7224h = dVar;
        this.f7225i = c0139p0;
        this.f7226j = d2;
        this.f7227k = uVar;
        this.f7228l = view;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        boolean z2;
        int i2 = Y0.a[enumC0288n.ordinal()];
        InterfaceC0172f interfaceC0172fU = null;
        if (i2 == 1) {
            A.p(this.f7224h, null, EnumC0191z.f2288k, new a1(this.f7227k, this.f7226j, interfaceC0293t, this, this.f7228l, null), 1);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    return;
                }
                this.f7226j.t();
                return;
            } else {
                D0 d2 = this.f7226j;
                synchronized (d2.f1756b) {
                    d2.f1770q = true;
                }
                return;
            }
        }
        C0139p0 c0139p0 = this.f7225i;
        if (c0139p0 != null) {
            V v2 = (V) c0139p0.f1941j;
            synchronized (v2.a) {
                try {
                    synchronized (v2.a) {
                        z2 = v2.f1882d;
                    }
                    if (!z2) {
                        List list = v2.f1880b;
                        v2.f1880b = v2.f1881c;
                        v2.f1881c = list;
                        v2.f1882d = true;
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            ((p062w1.d) list.get(i3)).d(m.a);
                        }
                        list.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        D0 d3 = this.f7226j;
        synchronized (d3.f1756b) {
            if (d3.f1770q) {
                d3.f1770q = false;
                interfaceC0172fU = d3.u();
            }
        }
        if (interfaceC0172fU != null) {
            interfaceC0172fU.d(m.a);
        }
    }
}
