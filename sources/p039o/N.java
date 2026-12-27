package p039o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final N f5872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final N f5873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ N[] f5874j;

    static {
        N n2 = new N("Vertical", 0);
        f5872h = n2;
        N n3 = new N("Horizontal", 1);
        f5873i = n3;
        f5874j = new N[]{n2, n3};
    }

    public static N valueOf(String str) {
        return (N) Enum.valueOf(N.class, str);
    }

    public static N[] values() {
        return (N[]) f5874j.clone();
    }
}
