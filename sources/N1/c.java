package N1;

import A.z;
import M1.A;
import M1.AbstractC0186u;
import M1.C0173g;
import M1.InterfaceC0172f;
import R1.h;
import android.animation.ValueAnimator;
import android.view.View;
import p007c1.C;
import p007c1.y;
import p062w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2339h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f2341j;

    public c(C0173g c0173g, d dVar) {
        this.f2340i = c0173g;
        this.f2341j = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2339h) {
            case 0:
                ((InterfaceC0172f) this.f2340i).m((d) this.f2341j);
                break;
            case 1:
                int i2 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f2340i).run();
                    } catch (Throwable th) {
                        A.k(th, j.f7487h);
                    }
                    h hVar = (h) this.f2341j;
                    Runnable runnableK = hVar.k();
                    if (runnableK == null) {
                        break;
                    } else {
                        this.f2340i = runnableK;
                        i2++;
                        if (i2 >= 16) {
                            AbstractC0186u abstractC0186u = hVar.f2698j;
                            if (abstractC0186u.h()) {
                                abstractC0186u.d(hVar, this);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                y.g((View) this.f2340i);
                ((ValueAnimator) this.f2341j).start();
                break;
        }
    }

    public c(h hVar, Runnable runnable) {
        this.f2341j = hVar;
        this.f2340i = runnable;
    }

    public c(View view, C c2, z zVar, ValueAnimator valueAnimator) {
        this.f2340i = view;
        this.f2341j = valueAnimator;
    }
}
