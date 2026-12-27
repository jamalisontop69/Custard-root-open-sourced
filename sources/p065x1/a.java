package p065x1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f7495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f7497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ a[] f7498k;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f7495h = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f7496i = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f7497j = aVar3;
        f7498k = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f7498k.clone();
    }
}
