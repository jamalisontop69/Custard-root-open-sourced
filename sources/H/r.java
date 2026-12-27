package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f1423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ r[] f1424i;

    /* JADX INFO: Fake field, exist only in values array */
    r EF0;

    static {
        r rVar = new r("Filled", 0);
        r rVar2 = new r("Outlined", 1);
        f1423h = rVar2;
        f1424i = new r[]{rVar, rVar2};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f1424i.clone();
    }
}
