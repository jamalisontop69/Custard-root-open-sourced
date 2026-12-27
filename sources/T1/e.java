package T1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f2979k = new e(l.f2986c, l.f2987d, l.f2988e, l.a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // M1.AbstractC0186u
    public final String toString() {
        return "Dispatchers.Default";
    }
}
