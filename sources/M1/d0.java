package M1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 extends R1.i implements V, H, S {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i0 f2238k;

    @Override // M1.H
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        i0 i0VarK = k();
        while (true) {
            Object objR = i0VarK.R();
            if (objR instanceof d0) {
                if (objR != this) {
                    return;
                }
                I i2 = A.f2206j;
                do {
                    atomicReferenceFieldUpdater2 = i0.f2259h;
                    if (atomicReferenceFieldUpdater2.compareAndSet(i0VarK, objR, i2)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(i0VarK) == objR);
            } else {
                if (!(objR instanceof S) || ((S) objR).c() == null) {
                    return;
                }
                while (true) {
                    Object objH = h();
                    if (objH instanceof R1.o) {
                        R1.i iVar = ((R1.o) objH).a;
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    F1.j.c(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    R1.i iVar2 = (R1.i) objH;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = R1.i.f2705j;
                    R1.o oVar = (R1.o) atomicReferenceFieldUpdater3.get(iVar2);
                    if (oVar == null) {
                        oVar = new R1.o(iVar2);
                        atomicReferenceFieldUpdater3.set(iVar2, oVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = R1.i.f2703h;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objH, oVar)) {
                            iVar2.f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objH);
                }
            }
        }
    }

    @Override // M1.S
    public final boolean b() {
        return true;
    }

    @Override // M1.S
    public final k0 c() {
        return null;
    }

    public Y getParent() {
        return k();
    }

    public final i0 k() {
        i0 i0Var = this.f2238k;
        if (i0Var != null) {
            return i0Var;
        }
        F1.j.h("job");
        throw null;
    }

    @Override // R1.i
    public final String toString() {
        return getClass().getSimpleName() + '@' + A.h(this) + "[job@" + A.h(k()) + ']';
    }
}
