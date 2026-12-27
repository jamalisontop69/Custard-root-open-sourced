package Z1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f3923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f3924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f3925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f3926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f3927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f3928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f3929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ c[] f3930o;

    static {
        c cVar = new c("IDLE", 0);
        f3923h = cVar;
        c cVar2 = new c("CHECKING", 1);
        f3924i = cVar2;
        c cVar3 = new c("LATEST", 2);
        f3925j = cVar3;
        c cVar4 = new c("AVAILABLE", 3);
        f3926k = cVar4;
        c cVar5 = new c("DOWNLOADING", 4);
        f3927l = cVar5;
        c cVar6 = new c("INSTALLING", 5);
        f3928m = cVar6;
        c cVar7 = new c("ERROR", 6);
        f3929n = cVar7;
        f3930o = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f3930o.clone();
    }
}
