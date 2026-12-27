package p008d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f4502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f4503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f4504e = 0;

    static {
        long j2 = 3;
        long j3 = j2 << 32;
        a = (((long) 0) & 4294967295L) | j3;
        f4501b = (((long) 1) & 4294967295L) | j3;
        f4502c = j3 | (((long) 2) & 4294967295L);
        f4503d = (j2 & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        if (a(j2, a)) {
            return "Rgb";
        }
        if (a(j2, f4501b)) {
            return "Xyz";
        }
        if (a(j2, f4502c)) {
            return "Lab";
        }
        return a(j2, f4503d) ? "Cmyk" : "Unknown";
    }
}
