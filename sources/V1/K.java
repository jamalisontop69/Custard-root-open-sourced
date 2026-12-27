package V1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K f3094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final K f3095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ K[] f3096j;

    static {
        K k2 = new K("TOGGLE", 0);
        f3094h = k2;
        K k3 = new K("ACTION", 1);
        f3095i = k3;
        f3096j = new K[]{k2, k3};
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) f3096j.clone();
    }
}
