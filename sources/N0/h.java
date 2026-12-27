package N0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f2326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f2327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ h[] f2328j;

    static {
        h hVar = new h("Ltr", 0);
        f2326h = hVar;
        h hVar2 = new h("Rtl", 1);
        f2327i = hVar2;
        f2328j = new h[]{hVar, hVar2};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f2328j.clone();
    }
}
