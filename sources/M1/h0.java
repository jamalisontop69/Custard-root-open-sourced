package M1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends R1.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R1.i f2254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R1.i f2255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f2256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2257e;

    public h0(R1.i iVar, i0 i0Var, S s2) {
        this.f2256d = i0Var;
        this.f2257e = s2;
        this.f2254b = iVar;
    }

    @Override // R1.b
    public final void b(Object obj, Object obj2) {
        R1.i iVar = (R1.i) obj;
        boolean z2 = obj2 == null;
        R1.i iVar2 = this.f2254b;
        R1.i iVar3 = z2 ? iVar2 : this.f2255c;
        if (iVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R1.i.f2703h;
            while (!atomicReferenceFieldUpdater.compareAndSet(iVar, this, iVar3)) {
                if (atomicReferenceFieldUpdater.get(iVar) != this) {
                    return;
                }
            }
            if (z2) {
                R1.i iVar4 = this.f2255c;
                F1.j.b(iVar4);
                iVar2.g(iVar4);
            }
        }
    }

    @Override // R1.b
    public final R1.t c(Object obj) {
        if (this.f2256d.R() == this.f2257e) {
            return null;
        }
        return R1.a.f2687e;
    }
}
