package O1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f2393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f2394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f2395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ a[] f2396k;

    static {
        a aVar = new a("SUSPEND", 0);
        f2393h = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f2394i = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f2395j = aVar3;
        f2396k = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2396k.clone();
    }
}
