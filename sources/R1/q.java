package R1;

import M1.A;
import M1.AbstractC0167a;

/* JADX INFO: loaded from: classes.dex */
public class q extends AbstractC0167a implements p068y1.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p062w1.d f2712k;

    public q(p062w1.d dVar, p062w1.i iVar) {
        super(iVar, true);
        this.f2712k = dVar;
    }

    @Override // M1.i0
    public void D(Object obj) {
        a.h(p056u1.c.e(this.f2712k), A.q(obj), null);
    }

    @Override // M1.i0
    public void E(Object obj) {
        this.f2712k.d(A.q(obj));
    }

    @Override // M1.i0
    public final boolean W() {
        return true;
    }

    @Override // p068y1.d
    public final p068y1.d r() {
        p062w1.d dVar = this.f2712k;
        if (dVar instanceof p068y1.d) {
            return (p068y1.d) dVar;
        }
        return null;
    }
}
