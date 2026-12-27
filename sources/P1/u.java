package P1;

import M1.C0173g;

/* JADX INFO: loaded from: classes.dex */
public final class u implements M1.H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f2513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p062w1.d f2516k;

    public u(w wVar, long j2, Object obj, C0173g c0173g) {
        this.f2513h = wVar;
        this.f2514i = j2;
        this.f2515j = obj;
        this.f2516k = c0173g;
    }

    @Override // M1.H
    public final void a() {
        w wVar = this.f2513h;
        synchronized (wVar) {
            if (this.f2514i < wVar.q()) {
                return;
            }
            Object[] objArr = wVar.f2526o;
            F1.j.b(objArr);
            long j2 = this.f2514i;
            if (objArr[((int) j2) & (objArr.length - 1)] != this) {
                return;
            }
            x.b(objArr, j2, x.a);
            wVar.l();
        }
    }
}
