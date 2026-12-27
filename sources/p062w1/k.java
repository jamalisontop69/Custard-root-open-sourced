package p062w1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p050s1.h;
import p065x1.a;
import p068y1.d;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d, d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f7488i = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f7489h;
    private volatile Object result;

    public k(Object obj, d dVar) {
        this.f7489h = dVar;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        a aVar = a.f7496i;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7488i;
            a aVar2 = a.f7495h;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return a.f7495h;
        }
        if (obj == a.f7497j) {
            return a.f7495h;
        }
        if (obj instanceof h) {
            throw ((h) obj).f6501h;
        }
        return obj;
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        while (true) {
            Object obj2 = this.result;
            a aVar = a.f7496i;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7488i;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            a aVar2 = a.f7495h;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7488i;
            a aVar3 = a.f7497j;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f7489h.d(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    @Override // p068y1.d
    public final d r() {
        d dVar = this.f7489h;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final String toString() {
        return "SafeContinuation for " + this.f7489h;
    }

    @Override // p062w1.d
    public final i v() {
        return this.f7489h.v();
    }
}
