package P1;

import M1.C0173g;

/* JADX INFO: loaded from: classes.dex */
public final class y extends Q1.d {
    public long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0173g f2532b;

    @Override // Q1.d
    public final boolean a(Q1.b bVar) {
        w wVar = (w) bVar;
        if (this.a >= 0) {
            return false;
        }
        long j2 = wVar.p;
        if (j2 < wVar.f2527q) {
            wVar.f2527q = j2;
        }
        this.a = j2;
        return true;
    }

    @Override // Q1.d
    public final p062w1.d[] b(Q1.b bVar) {
        long j2 = this.a;
        this.a = -1L;
        this.f2532b = null;
        return ((w) bVar).w(j2);
    }
}
