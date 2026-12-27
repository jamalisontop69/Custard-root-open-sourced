package A;

import M1.InterfaceC0190y;
import M1.Y;
import M1.p0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f81l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f82m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, p062w1.d dVar) {
        super(2, dVar);
        this.f82m = rVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((q) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        q qVar = new q(this.f82m, dVar);
        qVar.f81l = obj;
        return qVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        boolean z2;
        S0.h.R(obj);
        InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f81l;
        r rVar = this.f82m;
        Y y2 = (Y) rVar.a.getAndSet(null);
        AtomicReference atomicReference = rVar.a;
        p0 p0VarP = M1.A.p(interfaceC0190y, null, null, new p(y2, rVar, null), 3);
        while (!atomicReference.compareAndSet(null, p0VarP)) {
            if (atomicReference.get() != null) {
                z2 = false;
                return Boolean.valueOf(z2);
            }
        }
        z2 = true;
        return Boolean.valueOf(z2);
    }
}
