package p066y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final H f7523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final H f7524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final H f7525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ H[] f7526k;

    static {
        H h2 = new H("None", 0);
        f7523h = h2;
        H h3 = new H("Selection", 1);
        f7524i = h3;
        H h4 = new H("Cursor", 2);
        f7525j = h4;
        f7526k = new H[]{h2, h3, h4};
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f7526k.clone();
    }
}
