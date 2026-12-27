package I0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final B f1645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final B f1646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final B f1647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final B f1648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ B[] f1649l;

    static {
        B b2 = new B("StartInput", 0);
        f1645h = b2;
        B b3 = new B("StopInput", 1);
        f1646i = b3;
        B b4 = new B("ShowKeyboard", 2);
        f1647j = b4;
        B b5 = new B("HideKeyboard", 3);
        f1648k = b5;
        f1649l = new B[]{b2, b3, b4, b5};
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f1649l.clone();
    }
}
