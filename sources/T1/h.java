package T1;

import M1.O;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends O {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2980j;

    public h(int i2, int i3, long j2, String str) {
        this.f2980j = new c(i2, i3, j2, str);
    }

    @Override // M1.AbstractC0186u
    public final void d(p062w1.i iVar, Runnable runnable) {
        c.c(this.f2980j, runnable, false, 6);
    }
}
