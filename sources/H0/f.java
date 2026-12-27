package H0;

import A.F;
import A.I;
import A.z;
import C.C0034x;
import M1.A;
import M1.q0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {
    public final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f1428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f1429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f1430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f1431e;

    public f(a aVar, b bVar) {
        z zVar = g.a;
        a aVar2 = g.f1432b;
        p062w1.j jVar = p062w1.j.f7487h;
        i iVar = new i();
        N1.d dVar = K0.i.a;
        h hVar = i.a;
        hVar.getClass();
        A.a(p058v0.a.d(hVar, dVar).j(jVar).j(new q0(null)));
        F f2 = new F(2);
        this.a = aVar;
        this.f1428b = bVar;
        this.f1429c = zVar;
        this.f1430d = iVar;
        this.f1431e = f2;
        new I(this, 2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final t a(s sVar) {
        t tVar;
        z zVar = this.f1429c;
        C0034x c0034x = new C0034x(this, 5, sVar);
        synchronized (((a) zVar.f88i)) {
            tVar = (t) ((G0.b) zVar.f89j).a(sVar);
            if (tVar == null) {
                try {
                    tVar = (t) c0034x.k(new C0034x(zVar, 6, sVar));
                    synchronized (((a) zVar.f88i)) {
                        if (((G0.b) zVar.f89j).a(sVar) == null && tVar.f1448i) {
                            ((G0.b) zVar.f89j).b(sVar, tVar);
                        }
                    }
                } catch (Exception e2) {
                    throw new IllegalStateException("Could not load font", e2);
                }
            } else if (!tVar.f1448i) {
                tVar = (t) c0034x.k(new C0034x(zVar, 6, sVar));
                synchronized (((a) zVar.f88i)) {
                    if (((G0.b) zVar.f89j).a(sVar) == null) {
                        ((G0.b) zVar.f89j).b(sVar, tVar);
                    }
                }
            }
        }
        return tVar;
    }

    public final t b(r rVar, l lVar, int i2, int i3) {
        q qVar = this.f1428b;
        qVar.getClass();
        l lVarA = qVar.a(lVar);
        this.a.getClass();
        return a(new s(rVar, lVarA, i2, i3, null));
    }
}
