package M1;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: M1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0169c extends AbstractC0167a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Thread f2235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final N f2236l;

    public C0169c(p062w1.i iVar, Thread thread, N n2) {
        super(iVar, true);
        this.f2235k = thread;
        this.f2236l = n2;
    }

    @Override // M1.i0
    public final void D(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f2235k;
        if (F1.j.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
