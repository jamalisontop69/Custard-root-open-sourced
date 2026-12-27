package p055u0;

import A.G;
import I0.A;
import M1.C0183q;
import M1.InterfaceC0190y;
import S0.h;
import V.r;
import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import p039o.C0436d0;
import p062w1.d;
import p062w1.i;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class T implements InterfaceC0190y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f7181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f7182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0190y f7183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReference f7184k = new AtomicReference(null);

    public T(View view, A a, InterfaceC0190y interfaceC0190y) {
        this.f7181h = view;
        this.f7182i = a;
        this.f7183j = interfaceC0190y;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(G g2, d dVar) {
        Q q2;
        if (dVar instanceof Q) {
            q2 = (Q) dVar;
            int i2 = q2.f7177m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q2.f7177m = i2 - Integer.MIN_VALUE;
            } else {
                q2 = new Q(this, dVar);
            }
        } else {
            q2 = new Q(this, dVar);
        }
        Object obj = q2.f7175k;
        a aVar = a.f7495h;
        int i3 = q2.f7177m;
        if (i3 == 0) {
            h.R(obj);
            AtomicReference atomicReference = this.f7184k;
            C0436d0 c0436d0 = new C0436d0(g2, 8, this);
            S s2 = new S(this, null);
            q2.f7177m = 1;
            if (M1.A.d(new r(c0436d0, atomicReference, s2, null), q2) == aVar) {
                return;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        throw new C0183q();
    }

    @Override // M1.InterfaceC0190y
    public final i z() {
        return this.f7183j.z();
    }
}
