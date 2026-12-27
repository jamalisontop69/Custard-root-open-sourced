package U1;

import R1.r;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f3018e;

    public j(long j2, j jVar, int i2) {
        super(j2, jVar, i2);
        this.f3018e = new AtomicReferenceArray(i.f3017f);
    }

    @Override // R1.r
    public final int f() {
        return i.f3017f;
    }

    @Override // R1.r
    public final void g(int i2, p062w1.i iVar) {
        this.f3018e.set(i2, i.f3016e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f2714c + ", hashCode=" + hashCode() + ']';
    }
}
