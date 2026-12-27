package W1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f3234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f3235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o f3236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f3237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o f3238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ o[] f3239m;

    static {
        o oVar = new o("IDLE", 0);
        f3234h = oVar;
        o oVar2 = new o("RUNNING", 1);
        f3235i = oVar2;
        o oVar3 = new o("DONE", 2);
        f3236j = oVar3;
        o oVar4 = new o("FAILED", 3);
        f3237k = oVar4;
        o oVar5 = new o("CANCELLED", 4);
        f3238l = oVar5;
        f3239m = new o[]{oVar, oVar2, oVar3, oVar4, oVar5};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f3239m.clone();
    }
}
