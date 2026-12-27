package J;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: J.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0154x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0154x0 f2034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0154x0 f2035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC0154x0 f2036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC0154x0 f2037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC0154x0 f2038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC0154x0 f2039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ EnumC0154x0[] f2040n;

    static {
        EnumC0154x0 enumC0154x0 = new EnumC0154x0("ShutDown", 0);
        f2034h = enumC0154x0;
        EnumC0154x0 enumC0154x1 = new EnumC0154x0("ShuttingDown", 1);
        f2035i = enumC0154x1;
        EnumC0154x0 enumC0154x2 = new EnumC0154x0("Inactive", 2);
        f2036j = enumC0154x2;
        EnumC0154x0 enumC0154x3 = new EnumC0154x0("InactivePendingWork", 3);
        f2037k = enumC0154x3;
        EnumC0154x0 enumC0154x4 = new EnumC0154x0("Idle", 4);
        f2038l = enumC0154x4;
        EnumC0154x0 enumC0154x5 = new EnumC0154x0("PendingWork", 5);
        f2039m = enumC0154x5;
        f2040n = new EnumC0154x0[]{enumC0154x0, enumC0154x1, enumC0154x2, enumC0154x3, enumC0154x4, enumC0154x5};
    }

    public static EnumC0154x0 valueOf(String str) {
        return (EnumC0154x0) Enum.valueOf(EnumC0154x0.class, str);
    }

    public static EnumC0154x0[] values() {
        return (EnumC0154x0[]) f2040n.clone();
    }
}
