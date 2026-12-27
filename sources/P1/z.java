package P1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z f2533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z f2534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f2535j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ z[] f2536k;

    static {
        z zVar = new z("START", 0);
        f2533h = zVar;
        z zVar2 = new z("STOP", 1);
        f2534i = zVar2;
        z zVar3 = new z("STOP_AND_RESET_REPLAY_CACHE", 2);
        f2535j = zVar3;
        f2536k = new z[]{zVar, zVar2, zVar3};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f2536k.clone();
    }
}
