package M1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: M1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0180n {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0171e f2265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.c f2266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f2268e;

    public C0180n(Object obj, C0171e c0171e, E1.c cVar, Object obj2, Throwable th) {
        this.a = obj;
        this.f2265b = c0171e;
        this.f2266c = cVar;
        this.f2267d = obj2;
        this.f2268e = th;
    }

    public static C0180n a(C0180n c0180n, C0171e c0171e, CancellationException cancellationException, int i2) {
        Object obj = c0180n.a;
        if ((i2 & 2) != 0) {
            c0171e = c0180n.f2265b;
        }
        C0171e c0171e2 = c0171e;
        E1.c cVar = c0180n.f2266c;
        Object obj2 = c0180n.f2267d;
        Throwable th = cancellationException;
        if ((i2 & 16) != 0) {
            th = c0180n.f2268e;
        }
        c0180n.getClass();
        return new C0180n(obj, c0171e2, cVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0180n)) {
            return false;
        }
        C0180n c0180n = (C0180n) obj;
        return F1.j.a(this.a, c0180n.a) && F1.j.a(this.f2265b, c0180n.f2265b) && F1.j.a(this.f2266c, c0180n.f2266c) && F1.j.a(this.f2267d, c0180n.f2267d) && F1.j.a(this.f2268e, c0180n.f2268e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0171e c0171e = this.f2265b;
        int iHashCode2 = (iHashCode + (c0171e == null ? 0 : c0171e.hashCode())) * 31;
        E1.c cVar = this.f2266c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Object obj2 = this.f2267d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f2268e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.f2265b + ", onCancellation=" + this.f2266c + ", idempotentResume=" + this.f2267d + ", cancelCause=" + this.f2268e + ')';
    }

    public /* synthetic */ C0180n(Object obj, C0171e c0171e, E1.c cVar, CancellationException cancellationException, int i2) {
        this(obj, (i2 & 2) != 0 ? null : c0171e, (i2 & 4) != 0 ? null : cVar, (Object) null, (i2 & 16) != 0 ? null : cancellationException);
    }
}
