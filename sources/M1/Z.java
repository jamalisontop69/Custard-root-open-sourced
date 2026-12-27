package M1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Y f2232h;

    public Z(String str, Throwable th, Y y2) {
        super(str);
        this.f2232h = y2;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Z) {
                Z z2 = (Z) obj;
                if (!F1.j.a(z2.getMessage(), getMessage()) || !F1.j.a(z2.f2232h, this.f2232h) || !F1.j.a(z2.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        F1.j.b(message);
        int iHashCode = (this.f2232h.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f2232h;
    }
}
