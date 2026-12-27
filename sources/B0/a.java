package B0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ a[] f260j;

    static {
        a aVar = new a("On", 0);
        f258h = aVar;
        a aVar2 = new a("Off", 1);
        f259i = aVar2;
        f260j = new a[]{aVar, aVar2, new a("Indeterminate", 2)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f260j.clone();
    }
}
