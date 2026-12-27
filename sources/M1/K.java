package M1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class K implements Runnable, Comparable, H {
    private volatile Object _heap;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2216i;

    @Override // M1.H
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                R1.t tVar = A.f2198b;
                if (obj == tVar) {
                    return;
                }
                L l2 = obj instanceof L ? (L) obj : null;
                if (l2 != null) {
                    synchronized (l2) {
                        if (b() != null) {
                            l2.b(this.f2216i);
                        }
                    }
                }
                this._heap = tVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final R1.w b() {
        Object obj = this._heap;
        if (obj instanceof R1.w) {
            return (R1.w) obj;
        }
        return null;
    }

    public final int c(long j2, L l2, M m2) {
        synchronized (this) {
            if (this._heap == A.f2198b) {
                return 2;
            }
            synchronized (l2) {
                try {
                    K[] kArr = l2.a;
                    K k2 = kArr != null ? kArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = M.f2218n;
                    m2.getClass();
                    if (M.p.get(m2) != 0) {
                        return 1;
                    }
                    if (k2 == null) {
                        l2.f2217c = j2;
                    } else {
                        long j3 = k2.f2215h;
                        if (j3 - j2 < 0) {
                            j2 = j3;
                        }
                        if (j2 - l2.f2217c > 0) {
                            l2.f2217c = j2;
                        }
                    }
                    long j4 = this.f2215h;
                    long j5 = l2.f2217c;
                    if (j4 - j5 < 0) {
                        this.f2215h = j5;
                    }
                    l2.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j2 = this.f2215h - ((K) obj).f2215h;
        if (j2 > 0) {
            return 1;
        }
        return j2 < 0 ? -1 : 0;
    }

    public final void e(L l2) {
        if (this._heap == A.f2198b) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = l2;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f2215h + ']';
    }
}
