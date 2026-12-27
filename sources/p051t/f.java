package p051t;

import C.C0023l;
import E1.c;
import E1.e;
import S1.a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    public final t a = new t(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0023l f6517b = new C0023l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6518c;

    public f(c cVar) {
        cVar.k(this);
    }

    @Override // S1.a
    public final C0023l A() {
        return this.f6517b;
    }

    public final void Y(int i2, c cVar, e eVar, c cVar2, R.a aVar) {
        this.f6517b.a(i2, new e(cVar, eVar, cVar2, aVar));
        this.f6518c = true;
    }
}
