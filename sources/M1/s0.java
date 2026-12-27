package M1;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {
    public static final ThreadLocal a = new ThreadLocal();

    public static N a() {
        ThreadLocal threadLocal = a;
        N n2 = (N) threadLocal.get();
        if (n2 != null) {
            return n2;
        }
        C0170d c0170d = new C0170d(Thread.currentThread());
        threadLocal.set(c0170d);
        return c0170d;
    }
}
