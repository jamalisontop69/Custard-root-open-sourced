package p062w1;

import E1.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f7479h;

    public a(h hVar) {
        this.f7479h = hVar;
    }

    @Override // p062w1.g
    public final h getKey() {
        return this.f7479h;
    }

    @Override // p062w1.i
    public final i j(i iVar) {
        return p058v0.a.d(this, iVar);
    }

    @Override // p062w1.i
    public g n(h hVar) {
        return p058v0.a.b(this, hVar);
    }

    @Override // p062w1.i
    public i q(h hVar) {
        return p058v0.a.c(this, hVar);
    }

    @Override // p062w1.i
    public final Object u(Object obj, e eVar) {
        return eVar.i(obj, this);
    }
}
