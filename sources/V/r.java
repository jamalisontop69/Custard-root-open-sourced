package V;

import M1.A;
import M1.InterfaceC0190y;
import M1.Y;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f3058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.c f3059n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3060o;
    public final /* synthetic */ E1.e p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(E1.c cVar, AtomicReference atomicReference, E1.e eVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3059n = cVar;
        this.f3060o = atomicReference;
        this.p = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((r) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        r rVar = new r(this.f3059n, this.f3060o, this.p, dVar);
        rVar.f3058m = obj;
        return rVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        q qVar;
        Y y2;
        q qVar2;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3057l;
        AtomicReference atomicReference = this.f3060o;
        try {
            if (i2 == 0) {
                S0.h.R(obj);
                InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f3058m;
                qVar = new q(A.i(interfaceC0190y.z()), this.f3059n.k(interfaceC0190y));
                q qVar3 = (q) atomicReference.getAndSet(qVar);
                if (qVar3 != null && (y2 = qVar3.a) != null) {
                    this.f3058m = qVar;
                    this.f3057l = 1;
                    if (A.c(y2, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qVar2 = (q) this.f3058m;
                    try {
                        S0.h.R(obj);
                        while (!atomicReference.compareAndSet(qVar2, null) && atomicReference.get() == qVar2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(qVar2, null) && atomicReference.get() == qVar2) {
                        }
                        throw th;
                    }
                }
                qVar = (q) this.f3058m;
                S0.h.R(obj);
            }
            E1.e eVar = this.p;
            Object obj2 = qVar.f3056b;
            this.f3058m = qVar;
            this.f3057l = 2;
            obj = eVar.i(obj2, this);
            if (obj == aVar) {
                return aVar;
            }
            qVar2 = qVar;
            while (!atomicReference.compareAndSet(qVar2, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            qVar2 = qVar;
            while (!atomicReference.compareAndSet(qVar2, null)) {
            }
            throw th;
        }
    }
}
