package O1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {
    public final Throwable a;

    public h(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (F1.j.a(this.a, ((h) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // O1.i
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
