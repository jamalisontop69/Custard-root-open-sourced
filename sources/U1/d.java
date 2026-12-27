package U1;

import M1.A;
import M1.C0173g;
import R1.t;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3006h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public d(boolean z2) {
        super(z2 ? 1 : 0);
        this.owner$volatile = z2 ? null : e.a;
    }

    public final Object c(Object obj, p062w1.d dVar) {
        int i2;
        char c2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f3011g;
            int i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = this.a;
            if (i3 > i4) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i4) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i4));
            } else {
                c2 = 0;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3006h;
                if (i3 <= 0) {
                    if (obj != null) {
                        while (Math.max(atomicIntegerFieldUpdater.get(this), 0) == 0) {
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != e.a) {
                                if (obj2 != obj) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 1;
                                break;
                            }
                        }
                        if (c2 == 1) {
                            c2 = 2;
                            break;
                        }
                        if (c2 != 2) {
                        }
                    }
                    c2 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    break;
                }
            }
        }
        m mVar = m.a;
        if (c2 == 0) {
            return mVar;
        }
        if (c2 != 1) {
            if (c2 != 2) {
                throw new IllegalStateException("unexpected".toString());
            }
            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
        }
        C0173g c0173gJ = A.j(p056u1.c.e(dVar));
        try {
            a(new c(this, c0173gJ, obj));
            Object objQ = c0173gJ.q();
            p065x1.a aVar = p065x1.a.f7495h;
            if (objQ != aVar) {
                objQ = mVar;
            }
            return objQ == aVar ? objQ : mVar;
        } catch (Throwable th) {
            c0173gJ.B();
            throw th;
        }
    }

    public final void d(Object obj) {
        while (Math.max(h.f3011g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3006h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            t tVar = e.a;
            if (obj2 != tVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, tVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(A.h(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f3011g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f3006h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
