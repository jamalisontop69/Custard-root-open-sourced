package J;

import M1.C0173g;
import M1.InterfaceC0172f;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1775h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0172f f1776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f1777j;

    public E(E1.c cVar, C0173g c0173g) {
        this.f1776i = c0173g;
        this.f1777j = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        Object objT;
        Object objT2;
        InterfaceC0172f interfaceC0172f = this.f1776i;
        E1.c cVar = this.f1777j;
        switch (this.f1775h) {
            case 0:
                F f2 = F.f1778h;
                try {
                    objT2 = cVar.k(Long.valueOf(j2));
                } catch (Throwable th) {
                    objT2 = S0.h.t(th);
                }
                interfaceC0172f.d(objT2);
                break;
            default:
                try {
                    objT = cVar.k(Long.valueOf(j2));
                } catch (Throwable th2) {
                    objT = S0.h.t(th2);
                }
                interfaceC0172f.d(objT);
                break;
        }
    }

    public E(C0173g c0173g, C0139p0 c0139p0, E1.c cVar) {
        this.f1776i = c0173g;
        this.f1777j = cVar;
    }
}
