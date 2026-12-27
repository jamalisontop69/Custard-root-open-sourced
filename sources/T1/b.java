package T1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f2961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f2962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f2963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f2964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f2965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ b[] f2966m;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f2961h = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f2962i = bVar2;
        b bVar3 = new b("PARKING", 2);
        f2963j = bVar3;
        b bVar4 = new b("DORMANT", 3);
        f2964k = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f2965l = bVar5;
        f2966m = new b[]{bVar, bVar2, bVar3, bVar4, bVar5};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f2966m.clone();
    }
}
