package N1;

import C.C0034x;
import F1.j;
import M1.AbstractC0186u;
import M1.C0173g;
import M1.C0187v;
import M1.D;
import M1.G;
import M1.Y;
import R1.m;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0186u implements D {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f2342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f2345m;

    public d(Handler handler, String str, boolean z2) {
        this.f2342j = handler;
        this.f2343k = str;
        this.f2344l = z2;
        this.f2345m = z2 ? this : new d(handler, str, true);
    }

    @Override // M1.D
    public final void c(long j2, C0173g c0173g) {
        c cVar = new c(c0173g, this);
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.f2342j.postDelayed(cVar, j2)) {
            c0173g.u(new C0034x(this, 12, cVar));
        } else {
            k(c0173g.f2248l, cVar);
        }
    }

    @Override // M1.AbstractC0186u
    public final void d(i iVar, Runnable runnable) {
        if (this.f2342j.post(runnable)) {
            return;
        }
        k(iVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f2342j == this.f2342j && dVar.f2344l == this.f2344l) {
                return true;
            }
        }
        return false;
    }

    @Override // M1.AbstractC0186u
    public final boolean h() {
        return (this.f2344l && j.a(Looper.myLooper(), this.f2342j.getLooper())) ? false : true;
    }

    public final int hashCode() {
        return (this.f2344l ? 1231 : 1237) ^ System.identityHashCode(this.f2342j);
    }

    public final void k(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        Y y2 = (Y) iVar.n(C0187v.f2280i);
        if (y2 != null) {
            y2.a(cancellationException);
        }
        G.f2211b.d(iVar, runnable);
    }

    @Override // M1.AbstractC0186u
    public final String toString() {
        d dVar;
        String str;
        T1.e eVar = G.a;
        d dVar2 = m.a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f2345m;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f2343k;
        if (string == null) {
            string = this.f2342j.toString();
        }
        if (!this.f2344l) {
            return string;
        }
        return string + ".immediate";
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
