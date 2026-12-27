package T1;

import M1.A;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f2984j;

    public k(Runnable runnable, long j2, j jVar) {
        super(j2, jVar);
        this.f2984j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f2984j.run();
        } finally {
            this.f2982i.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f2984j;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(A.h(runnable));
        sb.append(", ");
        sb.append(this.f2981h);
        sb.append(", ");
        sb.append(this.f2982i);
        sb.append(']');
        return sb.toString();
    }
}
