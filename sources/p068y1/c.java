package p068y1;

import F1.j;
import M1.C0173g;
import R1.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p062w1.d;
import p062w1.e;
import p062w1.g;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f7855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient d f7856j;

    public c(d dVar, i iVar) {
        super(dVar);
        this.f7855i = iVar;
    }

    @Override // p068y1.a
    public void p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d dVar = this.f7856j;
        if (dVar != null && dVar != this) {
            g gVarN = v().n(e.f7485h);
            j.b(gVarN);
            R1.g gVar = (R1.g) dVar;
            do {
                atomicReferenceFieldUpdater = R1.g.f2692o;
            } while (atomicReferenceFieldUpdater.get(gVar) == a.f2686d);
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            C0173g c0173g = obj instanceof C0173g ? (C0173g) obj : null;
            if (c0173g != null) {
                c0173g.n();
            }
        }
        this.f7856j = b.f7854h;
    }

    @Override // p062w1.d
    public i v() {
        i iVar = this.f7855i;
        j.b(iVar);
        return iVar;
    }

    public c(d dVar) {
        this(dVar, dVar != null ? dVar.v() : null);
    }
}
