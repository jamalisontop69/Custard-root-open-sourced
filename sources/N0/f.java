package N0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f2322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f2323c;

    static {
        a(0.0f);
        a(0.5f);
        a = 0.5f;
        a(-1.0f);
        f2322b = -1.0f;
        a(1.0f);
        f2323c = 1.0f;
    }

    public static void a(float f2) {
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }
}
