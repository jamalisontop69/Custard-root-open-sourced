package p007c1;

import X0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class E extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f4459c;

    public E() {
        this.f4459c = new WindowInsets.Builder();
    }

    @Override // p007c1.G
    public P b() {
        a();
        P pB = P.b(null, this.f4459c.build());
        pB.a.p(this.f4460b);
        return pB;
    }

    @Override // p007c1.G
    public void d(c cVar) {
        this.f4459c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // p007c1.G
    public void e(c cVar) {
        this.f4459c.setSystemGestureInsets(cVar.d());
    }

    @Override // p007c1.G
    public void f(c cVar) {
        this.f4459c.setSystemWindowInsets(cVar.d());
    }

    @Override // p007c1.G
    public void g(c cVar) {
        this.f4459c.setTappableElementInsets(cVar.d());
    }

    public void h(c cVar) {
        this.f4459c.setStableInsets(cVar.d());
    }

    public E(P p) {
        WindowInsets.Builder builder;
        super(p);
        WindowInsets windowInsetsA = p.a();
        if (windowInsetsA != null) {
            builder = new WindowInsets.Builder(windowInsetsA);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f4459c = builder;
    }
}
