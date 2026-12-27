package p066y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G f7519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G f7520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G f7521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ G[] f7522k;

    static {
        G g2 = new G("Cursor", 0);
        f7519h = g2;
        G g3 = new G("SelectionStart", 1);
        f7520i = g3;
        G g4 = new G("SelectionEnd", 2);
        f7521j = g4;
        f7522k = new G[]{g2, g3, g4};
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f7522k.clone();
    }
}
