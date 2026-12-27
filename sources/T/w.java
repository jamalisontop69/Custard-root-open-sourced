package T;

import J.C0118f;

/* JADX INFO: loaded from: classes.dex */
public abstract class w implements v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0118f f2929h = new C0118f(0);

    public final boolean e(int i2) {
        return (this.f2929h.get() & i2) != 0;
    }

    public final void f(int i2) {
        C0118f c0118f;
        int i3;
        do {
            c0118f = this.f2929h;
            i3 = c0118f.get();
            if ((i3 & i2) != 0) {
                return;
            }
        } while (!c0118f.compareAndSet(i3, i3 | i2));
    }
}
